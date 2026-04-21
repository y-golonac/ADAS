#!/usr/bin/env python3
import re
import os

# Read the main document
with open('/workspace/spec-doc/2024_85-VMV.md', 'r', encoding='utf-8') as f:
    content = f.read()

lines = content.split('\n')

# Find requirements in table format
# Pattern: | X.Y.Z | Description |
req_pattern = r'^\|\s*(\d+)\.(\d+)\.(\d+)\s*\|\s*(.+?)\s*\|$'

requirements = {}  # chapter -> list of (num, sub_num, req_num, text)

for i, line in enumerate(lines):
    match = re.match(req_pattern, line)
    if match:
        chap = int(match.group(1))
        sub = match.group(2)
        req = match.group(3)
        text = match.group(4).strip()
        
        # Skip cancelled requirements
        if 'zrušen' in text.lower():
            continue
            
        if chap not in requirements:
            requirements[chap] = []
        requirements[chap].append((sub, req, text))

# Create requirement files
for chap, reqs in requirements.items():
    chap_dir = f'/workspace/doc/requirements/{chap}'
    os.makedirs(chap_dir, exist_ok=True)
    
    for sub, req, text in reqs:
        # Create file for each requirement
        filename = f'{chap_dir}/r{chap}.{sub}.{req}.md'
        content = f"""# Požadavek {chap}.{sub}.{req}

{text}
"""
        with open(filename, 'w', encoding='utf-8') as f:
            f.write(content)

print(f"Created requirement files for chapters: {sorted(requirements.keys())}")
total_reqs = sum(len(reqs) for reqs in requirements.values())
print(f"Total requirements: {total_reqs}")
