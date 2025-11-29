package p067e.p068a.p076p;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import p067e.p068a.p073n.SdkFilterInputStream;

/* renamed from: e.a.p.d */
/* loaded from: classes.dex */
public class MetricFilterInputStream extends SdkFilterInputStream {

    /* renamed from: b */
    public final ByteThroughputHelper f11871b;

    public MetricFilterInputStream(ThroughputMetricType kVar, InputStream inputStream) {
        super(inputStream);
        this.f11871b = new ByteThroughputHelper(kVar);
    }

    @Override // p067e.p068a.p073n.SdkFilterInputStream, p067e.p068a.p073n.MetricAware
    /* renamed from: a */
    public final boolean mo10770a() {
        return true;
    }

    @Override // p067e.p068a.p073n.SdkFilterInputStream, java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f11871b.m10782e();
        ((FilterInputStream) this).in.close();
        m10812c();
    }

    @Override // p067e.p068a.p073n.SdkFilterInputStream, java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr, int i, int i2) throws IOException {
        m10812c();
        long f = this.f11871b.m10781f();
        int read = ((FilterInputStream) this).in.read(bArr, i, i2);
        if (read > 0) {
            this.f11871b.mo10779a(read, f);
        }
        return read;
    }
}
