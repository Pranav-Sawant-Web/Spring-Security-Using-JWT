#!/bin/bash

echo "Starting Login App..."
echo

echo "Starting Spring Boot Backend..."
gnome-terminal -- bash -c "mvn spring-boot:run; exec bash" &

echo "Waiting for backend to start..."
sleep 10

echo "Starting React Frontend..."
cd frontend
gnome-terminal -- bash -c "npm install && npm start; exec bash" &

echo
echo "Both applications are starting..."
echo "Backend: http://localhost:8090"
echo "Frontend: http://localhost:3000"
echo
echo "Press Ctrl+C to stop all processes"
wait
