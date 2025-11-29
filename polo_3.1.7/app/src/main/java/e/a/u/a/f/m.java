package e.a.u.a.f;

import com.amazonaws.logging.LogFactory;
import com.amazonaws.metrics.AwsSdkMetrics;
import e.a.n.a;
import e.a.n.c;
import e.a.p.d;
import java.io.IOException;
import java.io.InputStream;
import org.apache.http.client.methods.HttpRequestBase;

/* compiled from: S3ObjectInputStream.java */
/* loaded from: classes.dex */
public class m extends c {

    /* renamed from: b  reason: collision with root package name */
    public final HttpRequestBase f7815b;

    public m(InputStream inputStream) {
        this(inputStream, null);
    }

    public static boolean a(InputStream inputStream) {
        if (!AwsSdkMetrics.isMetricsEnabled()) {
            return false;
        }
        if (inputStream instanceof a) {
            return !((a) inputStream).a();
        }
        return true;
    }

    @Override // e.a.n.c, java.io.FilterInputStream, java.io.InputStream
    public int available() throws IOException {
        int available = super.available();
        if (available == 0) {
            return 1;
        }
        return available;
    }

    @Override // e.a.n.c
    public void b() {
        d();
    }

    public final void d() {
        try {
            close();
        } catch (IOException e2) {
            LogFactory.a(m.class).a("FYI", e2);
        }
    }

    @Deprecated
    public HttpRequestBase e() {
        return this.f7815b;
    }

    @Override // e.a.n.c, java.io.FilterInputStream, java.io.InputStream
    public int read() throws IOException {
        return super.read();
    }

    @Override // e.a.n.c, java.io.FilterInputStream, java.io.InputStream
    public void reset() throws IOException {
        super.reset();
    }

    @Deprecated
    public m(InputStream inputStream, HttpRequestBase httpRequestBase) {
        this(inputStream, httpRequestBase, a(inputStream));
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr) throws IOException {
        return read(bArr, 0, bArr.length);
    }

    @Deprecated
    public m(InputStream inputStream, HttpRequestBase httpRequestBase, boolean z) {
        super(z ? new d(e.a.u.a.e.a.f7802c, inputStream) : inputStream);
        this.f7815b = httpRequestBase;
    }

    @Override // e.a.n.c, java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr, int i2, int i3) throws IOException {
        return super.read(bArr, i2, i3);
    }
}
