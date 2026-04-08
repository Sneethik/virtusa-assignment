import os
from datetime import datetime

counts = {
    "ERROR": 0,
    "CRITICAL": 0,
    "FAILED LOGIN": 0
}

important_lines = []

with open("server.log", "r") as file:
    for line in file:
        line = line.strip()

        if "ERROR" in line:
            counts["ERROR"] += 1
            important_lines.append(line)

        elif "CRITICAL" in line:
            counts["CRITICAL"] += 1
            important_lines.append(line)

        elif "FAILED LOGIN" in line:
            counts["FAILED LOGIN"] += 1
            important_lines.append(line)

date = datetime.now().strftime("%Y-%m-%d")
output_file = f"security_alert_{date}.txt"

with open(output_file, "w") as f:
    for line in important_lines:
        f.write(line + "\n")

print("Summary:")
for key in counts:
    print(key, ":", counts[key])

size = os.path.getsize(output_file)
print("Alert file created:", output_file)
print("File size:", size, "bytes")