import sys
import io
sys.stdout = io.TextIOWrapper(sys.stdout.buffer, encoding="utf-8")

from pypdf import PdfReader
reader = PdfReader("D:/Users/baruiqing/Desktop/requirement.pdf")
for i, page in enumerate(reader.pages, 1):
    text = page.extract_text()
    print(f"--- Page {i} ---")
    print(text)
    print()
