package org.dom4j.p120io;

import java.io.IOException;
import java.io.Reader;
import java.io.StringReader;
import java.io.StringWriter;
import org.dom4j.Document;
import org.xml.sax.InputSource;

/* renamed from: org.dom4j.io.DocumentInputSource */
class DocumentInputSource extends InputSource {
    private Document document;

    public DocumentInputSource() {
    }

    public DocumentInputSource(Document document2) {
        this.document = document2;
        setSystemId(document2.getName());
    }

    public Document getDocument() {
        return this.document;
    }

    public void setDocument(Document document2) {
        this.document = document2;
        setSystemId(document2.getName());
    }

    public void setCharacterStream(Reader reader) throws UnsupportedOperationException {
        throw new UnsupportedOperationException();
    }

    public Reader getCharacterStream() {
        try {
            StringWriter stringWriter = new StringWriter();
            XMLWriter xMLWriter = new XMLWriter(stringWriter);
            xMLWriter.write(this.document);
            xMLWriter.flush();
            return new StringReader(stringWriter.toString());
        } catch (IOException e) {
            return new Reader() {
                /* class org.dom4j.p120io.DocumentInputSource.C50161 */

                @Override // java.io.Closeable, java.io.Reader, java.lang.AutoCloseable
                public void close() throws IOException {
                }

                @Override // java.io.Reader
                public int read(char[] cArr, int i, int i2) throws IOException {
                    throw e;
                }
            };
        }
    }
}
