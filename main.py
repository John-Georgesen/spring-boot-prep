from fastapi import FastAPI, HTTPException
from pydantic import BaseModel, Field
from uuid import UUID, uuid4
from datetime import datetime
from enum import Enum
from typing import Dict, List

app = FastAPI()

# ---- Domain Models ----

class OrderStatus(str, Enum):
    PENDING = "PENDING"
    COMPLETED = "COMPLETED"
    CANCELLED = "CANCELLED"

class CreateOrderRequest(BaseModel):
    symbol: str = Field(..., min_length=1)
    quantity: int = Field(..., gt=0)
    price: float = Field(..., gt=0)

class Order(CreateOrderRequest):
    id: UUID
    status: OrderStatus
    created_at: datetime

# ---- In-memory storage ----

orders_db: Dict[UUID, Order] = {}

# ---- API Endpoints ----

@app.post("/api/v1/orders", response_model=Order)
def create_order(request: CreateOrderRequest):
    order = Order(
        id=uuid4(),
        symbol=request.symbol,
        quantity=request.quantity,
        price=request.price,
        status=OrderStatus.PENDING,
        created_at=datetime.utcnow()
    )

    orders_db[order.id] = order
    return order

@app.get("/api/v1/orders/{order_id}", response_model=Order)
def get_order(order_id: UUID):
    order = orders_db.get(order_id)
    if not order:
        raise HTTPException(status_code=404, detail="Order not found")
    return order

@app.get("/api/v1/orders", response_model=List[Order])
def list_orders():
    return list(orders_db.values())
