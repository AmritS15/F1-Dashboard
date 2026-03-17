#!/bin/bash
# Double-click launcher for Mac - opens F1 Dashboard

cd "$(dirname "$0")"
if [ -f "target/F1-Dashboard.jar" ]; then
    exec java -jar target/F1-Dashboard.jar
elif [ -f "F1-Dashboard.jar" ]; then
    exec java -jar F1-Dashboard.jar
else
    echo "Run 'mvn package' first to build, or copy F1-Dashboard.jar here."
    read -p "Press Enter to close..."
fi
