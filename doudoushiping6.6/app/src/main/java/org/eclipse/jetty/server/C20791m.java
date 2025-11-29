package org.eclipse.jetty.server;

import java.io.IOException;
import javax.servlet.ServletInputStream;
import org.eclipse.jetty.http.C20554m;
import org.eclipse.jetty.p561io.AbstractC20592e;
import org.eclipse.jetty.p561io.EofException;

/* renamed from: org.eclipse.jetty.server.m */
/* loaded from: classes.dex */
public class C20791m extends ServletInputStream {

    /* renamed from: a */
    protected final AbstractC20675b f64665a;

    /* renamed from: b */
    protected final C20554m f64666b;

    public C20791m(AbstractC20675b bVar) {
        this.f64665a = bVar;
        this.f64666b = (C20554m) bVar.m5048b();
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        byte[] bArr = new byte[1];
        if (read(bArr, 0, 1) < 0) {
            return -1;
        }
        return bArr[0] & 255;
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i, int i2) throws IOException {
        AbstractC20592e a = this.f64666b.m5644a(this.f64665a.m5063G());
        if (a != null) {
            return a.mo5458a(bArr, i, i2);
        }
        if (!this.f64665a.m5033v()) {
            return -1;
        }
        throw new EofException("early EOF");
    }

    @Override // java.io.InputStream
    public int available() throws IOException {
        return this.f64666b.m5629s();
    }
}
