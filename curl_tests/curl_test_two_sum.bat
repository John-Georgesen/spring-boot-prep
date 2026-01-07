@echo off
curl -X POST http://localhost:8080/api/v1/two-sum ^
  -H "Content-Type: application/json" ^
  -d "{\"nums\": [2,7,11,15], \"target\": 9}"