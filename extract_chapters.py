#!/usr/bin/env python3
import re
import os

# Read the main document
with open('/workspace/spec-doc/2024_85-VMV.md', 'r', encoding='utf-8') as f:
    content = f.read()

lines = content.split('\n')

# Find all chapter start positions (including bold formatting)
chapter_starts = []
for i, line in enumerate(lines):
    # Match patterns like "# **2** PŘÍJEM" or "# 1 ZÁKLADNÍ"
    match = re.match(r'^#\s+(?:\*\*)?(\d+)(?:\*\*)?\s+(.+)$', line)
    if match:
        chap_num = match.group(1)
        chap_title = match.group(2).strip()
        # Remove bold markers from title
        chap_title = chap_title.replace('**', '')
        chapter_starts.append((int(chap_num), chap_title, i))

# Sort by chapter number
chapter_starts.sort(key=lambda x: x[0])

# Create chapter files
os.makedirs('/workspace/doc/chapters', exist_ok=True)

for idx, (chap_num, chap_title, start_line) in enumerate(chapter_starts):
    if idx + 1 < len(chapter_starts):
        end_line = chapter_starts[idx + 1][2]
    else:
        end_line = len(lines)
    
    chapter_content = '\n'.join(lines[start_line:end_line])
    # Clean filename
    safe_title = chap_title.replace('/', '_').replace(' ', '_').lower()
    # Remove special chars but keep Czech letters
    safe_title = re.sub(r'[^\w_]', '', safe_title)
    filename = f'/workspace/doc/chapters/{chap_num}_{safe_title}.md'
    
    with open(filename, 'w', encoding='utf-8') as f:
        f.write(chapter_content)
    print(f"Created chapter {chap_num}: {filename}")

print(f"\nTotal chapters created: {len(chapter_starts)}")
