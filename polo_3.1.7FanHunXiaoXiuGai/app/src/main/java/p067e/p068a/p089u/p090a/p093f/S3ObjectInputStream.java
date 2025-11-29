package p067e.p068a.p089u.p090a.p093f;

import com.amazonaws.logging.LogFactory;
import com.amazonaws.metrics.AwsSdkMetrics;
import java.io.IOException;
import java.io.InputStream;
import org.apache.http.client.methods.HttpRequestBase;
import p067e.p068a.p073n.MetricAware;
import p067e.p068a.p073n.SdkFilterInputStream;
import p067e.p068a.p076p.MetricFilterInputStream;
import p067e.p068a.p089u.p090a.p092e.S3ServiceMetric;

/* renamed from: e.a.u.a.f.m */
/* loaded from: classes.dex */
public class S3ObjectInputStream extends SdkFilterInputStream {

    /* renamed from: b */
    public final HttpRequestBase f12057b;

    public S3ObjectInputStream(InputStream inputStream) {
        this(inputStream, null);
    }

    /* renamed from: a */
    public static boolean m10556a(InputStream inputStream) {
        if (!AwsSdkMetrics.isMetricsEnabled()) {
            return false;
        }
        if (inputStream instanceof MetricAware) {
            return !((MetricAware) inputStream).mo10770a();
        }
        return true;
    }

    @Override // p067e.p068a.p073n.SdkFilterInputStream, java.io.FilterInputStream, java.io.InputStream
    public int available() throws IOException {
        int available = super.available();
        if (available == 0) {
            return 1;
        }
        return available;
    }

    @Override // p067e.p068a.p073n.SdkFilterInputStream
    /* renamed from: b */
    public void mo10555b() {
        m10554d();
    }

    /* renamed from: d */
    public final void m10554d() {
        try {
            close();
        } catch (IOException e) {
            LogFactory.m21444a(S3ObjectInputStream.class).mo10791a("FYI", e);
        }
    }

    @Deprecated
    /* renamed from: e */
    public HttpRequestBase m10553e() {
        return this.f12057b;
    }

    @Override // p067e.p068a.p073n.SdkFilterInputStream, java.io.FilterInputStream, java.io.InputStream
    public int read() throws IOException {
        return super.read();
    }

    @Override // p067e.p068a.p073n.SdkFilterInputStream, java.io.FilterInputStream, java.io.InputStream
    public void reset() throws IOException {
        super.reset();
    }

    @Deprecated
    public S3ObjectInputStream(InputStream inputStream, HttpRequestBase httpRequestBase) {
        this(inputStream, httpRequestBase, m10556a(inputStream));
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr) throws IOException {
        return read(bArr, 0, bArr.length);
    }

    @Deprecated
    public S3ObjectInputStream(InputStream inputStream, HttpRequestBase httpRequestBase, boolean z) {
        super(z ? new MetricFilterInputStream(S3ServiceMetric.f12044c, inputStream) : inputStream);
        this.f12057b = httpRequestBase;
    }

    @Override // p067e.p068a.p073n.SdkFilterInputStream, java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr, int i, int i2) throws IOException {
        return super.read(bArr, i, i2);
    }
}
