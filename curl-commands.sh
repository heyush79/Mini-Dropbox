#!/bin/bash

# Mini-Dropbox API Testing Commands

echo "=== Mini-Dropbox API Testing Commands ==="

# 1. Health Check
echo "1. Health Check:"
echo "curl -X GET http://localhost:8080/actuator/health"
echo ""

# 2. User Registration
echo "2. User Registration:"
echo "curl -X POST http://localhost:8080/api/auth/signup \\"
echo "  -H \"Content-Type: application/json\" \\"
echo "  -d '{\"username\":\"testuser\",\"email\":\"test@example.com\",\"password\":\"password123\"}'"
echo ""

# 3. User Login
echo "3. User Login:"
echo "curl -X POST http://localhost:8080/api/auth/signin \\"
echo "  -H \"Content-Type: application/json\" \\"
echo "  -d '{\"username\":\"testuser\",\"password\":\"password123\"}'"
echo ""

# 4. Upload File (requires JWT token)
echo "4. Upload File:"
echo "curl -X POST http://localhost:8080/api/files/upload \\"
echo "  -H \"Authorization: Bearer YOUR_JWT_TOKEN\" \\"
echo "  -F \"file=@/path/to/testfile.txt\""
echo ""

# 5. List Files
echo "5. List User Files:"
echo "curl -X GET http://localhost:8080/api/files \\"
echo "  -H \"Authorization: Bearer YOUR_JWT_TOKEN\""
echo ""

# 6. Download File
echo "6. Download File:"
echo "curl -X GET http://localhost:8080/api/files/download/FILE_ID \\"
echo "  -H \"Authorization: Bearer YOUR_JWT_TOKEN\" \\"
echo "  --output downloaded_file.txt"
echo ""

# 7. Delete File
echo "7. Delete File:"
echo "curl -X DELETE http://localhost:8080/api/files/FILE_ID \\"
echo "  -H \"Authorization: Bearer YOUR_JWT_TOKEN\""
echo ""

echo "=== Usage Instructions ==="
echo "1. Start your application: mvn spring-boot:run"
echo "2. Run health check first"
echo "3. Register a user"
echo "4. Login to get JWT token"
echo "5. Use JWT token in Authorization header for protected endpoints"
echo ""

# Make the script executable
chmod +x curl-commands.sh
