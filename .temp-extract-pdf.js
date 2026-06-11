const fs = require("fs");
import("pdfjs-dist/legacy/build/pdf.mjs").then(async (pdfjsLib) => {
    const data = new Uint8Array(fs.readFileSync("D:\\Users\\baruiqing\\Desktop\\requirement.pdf"));
    const doc = await pdfjsLib.getDocument({ data }).promise;
    let text = "";
    for (let i = 1; i <= doc.numPages; i++) {
        const page = await doc.getPage(i);
        const content = await page.getTextContent();
        const pageText = content.items.map(item => item.str).join(" ");
        text += "--- Page " + i + " ---\n" + pageText + "\n\n";
    }
    process.stdout.write(text);
}).catch(e => { process.stderr.write(e.message); });
