#!/bin/bash
# F1 Championship Dashboard - Launcher for Mac/Linux

SCRIPT_DIR="$(cd "$(dirname "${BASH_SOURCE[0]}")" && pwd)"
cd "$SCRIPT_DIR"

JAR="target/F1-Dashboard.jar"
if command -v mvn &> /dev/null; then
    echo "Building application..."
    mvn -q clean package -DskipTests
    java -jar "$JAR"
elif [ -f "$JAR" ]; then
    java -jar "$JAR"
else
    echo "Java and Maven required. Build first: mvn clean package"
    echo "Then run: java -jar target/F1-Dashboard.jar"
    exit 1
fi
