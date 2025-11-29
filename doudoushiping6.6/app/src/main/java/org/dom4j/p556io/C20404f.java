package org.dom4j.p556io;

import java.io.IOException;
import java.io.Reader;
import java.io.StringReader;
import java.io.StringWriter;
import org.dom4j.AbstractC20392f;
import org.xml.sax.InputSource;

/* renamed from: org.dom4j.io.f */
/* loaded from: classes.dex */
class C20404f extends InputSource {

    /* renamed from: a */
    private AbstractC20392f f62860a;

    public C20404f() {
    }

    public C20404f(AbstractC20392f fVar) {
        this.f62860a = fVar;
        setSystemId(fVar.getName());
    }

    /* renamed from: a */
    public AbstractC20392f m6446a() {
        return this.f62860a;
    }

    /* renamed from: a */
    public void m6445a(AbstractC20392f fVar) {
        this.f62860a = fVar;
        setSystemId(fVar.getName());
    }

    @Override // org.xml.sax.InputSource
    public void setCharacterStream(Reader reader) throws UnsupportedOperationException {
        throw new UnsupportedOperationException();
    }

    @Override // org.xml.sax.InputSource
    public Reader getCharacterStream() {
        try {
            StringWriter stringWriter = new StringWriter();
            C20397aa aaVar = new C20397aa(stringWriter);
            aaVar.m6589a(this.f62860a);
            aaVar.m6563f();
            return new StringReader(stringWriter.toString());
        } catch (IOException e) {
            return new Reader() { // from class: org.dom4j.io.f.1
                @Override // java.io.Reader, java.io.Closeable, java.lang.AutoCloseable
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
