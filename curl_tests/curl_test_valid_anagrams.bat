@echo off
curl -X POST http://localhost:8080/api/v1/valid-anagrams ^
  -H "Content-Type: application/json" ^
  -d "{\"s1\": \"racecar\", \"s2\": \"carrace\"}"