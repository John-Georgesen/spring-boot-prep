@echo off
curl -X POST http://localhost:8080/api/v1/duplicates ^
  -H "Content-Type: application/json" ^
  -d "[1,2,3,4]"