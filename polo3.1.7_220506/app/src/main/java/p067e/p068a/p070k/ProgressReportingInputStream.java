package p067e.p068a.p070k;

import java.io.IOException;
import java.io.InputStream;
import p067e.p068a.p073n.SdkFilterInputStream;

/* renamed from: e.a.k.d */
/* loaded from: classes.dex */
public class ProgressReportingInputStream extends SdkFilterInputStream {

    /* renamed from: b */
    public int f11814b = 8192;

    /* renamed from: c */
    public final ProgressListenerCallbackExecutor f11815c;

    /* renamed from: d */
    public int f11816d;

    /* renamed from: e */
    public boolean f11817e;

    public ProgressReportingInputStream(InputStream inputStream, ProgressListenerCallbackExecutor cVar) {
        super(inputStream);
        this.f11815c = cVar;
    }

    /* renamed from: a */
    public void m10885a(boolean z) {
        this.f11817e = z;
    }

    /* renamed from: b */
    public void m10884b(int i) {
        this.f11814b = i * 1024;
    }

    @Override // p067e.p068a.p073n.SdkFilterInputStream, java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        int i = this.f11816d;
        if (i > 0) {
            this.f11815c.m10889a(new ProgressEvent(i));
            this.f11816d = 0;
        }
        super.close();
    }

    /* renamed from: d */
    public final void m10883d() {
        if (this.f11817e) {
            ProgressEvent aVar = new ProgressEvent(this.f11816d);
            aVar.m10892a(4);
            this.f11816d = 0;
            this.f11815c.m10889a(aVar);
        }
    }

    @Override // p067e.p068a.p073n.SdkFilterInputStream, java.io.FilterInputStream, java.io.InputStream
    public int read() throws IOException {
        int read = super.read();
        if (read == -1) {
            m10883d();
        } else {
            m10886a(1);
        }
        return read;
    }

    @Override // p067e.p068a.p073n.SdkFilterInputStream, java.io.FilterInputStream, java.io.InputStream
    public void reset() throws IOException {
        super.reset();
        ProgressEvent aVar = new ProgressEvent(this.f11816d);
        aVar.m10892a(32);
        this.f11815c.m10889a(aVar);
        this.f11816d = 0;
    }

    /* renamed from: a */
    public final void m10886a(int i) {
        this.f11816d += i;
        int i2 = this.f11816d;
        if (i2 >= this.f11814b) {
            this.f11815c.m10889a(new ProgressEvent(i2));
            this.f11816d = 0;
        }
    }

    @Override // p067e.p068a.p073n.SdkFilterInputStream, java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr, int i, int i2) throws IOException {
        int read = super.read(bArr, i, i2);
        if (read == -1) {
            m10883d();
        }
        if (read != -1) {
            m10886a(read);
        }
        return read;
    }
}
