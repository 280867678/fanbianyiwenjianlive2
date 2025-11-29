package com.amazonaws.services.p092s3.model;

import com.amazonaws.internal.MetricAware;
import com.amazonaws.internal.SdkFilterInputStream;
import com.amazonaws.logging.LogFactory;
import com.amazonaws.metrics.AwsSdkMetrics;
import com.amazonaws.metrics.MetricFilterInputStream;
import com.amazonaws.services.p092s3.metrics.S3ServiceMetric;
import java.io.IOException;
import java.io.InputStream;
import org.apache.http.client.methods.HttpRequestBase;

/* renamed from: com.amazonaws.services.s3.model.S3ObjectInputStream */
/* loaded from: classes2.dex */
public class S3ObjectInputStream extends SdkFilterInputStream {

    /* renamed from: a */
    private final HttpRequestBase f8796a;

    /* renamed from: b */
    private boolean f8797b;

    public S3ObjectInputStream(InputStream inputStream) {
        this(inputStream, null);
    }

    @Deprecated
    public S3ObjectInputStream(InputStream inputStream, HttpRequestBase httpRequestBase) {
        this(inputStream, httpRequestBase, m62532a(inputStream));
    }

    @Deprecated
    public S3ObjectInputStream(InputStream inputStream, HttpRequestBase httpRequestBase, boolean z) {
        super(z ? new MetricFilterInputStream(S3ServiceMetric.f8587f, inputStream) : inputStream);
        this.f8796a = httpRequestBase;
    }

    /* renamed from: a */
    private static boolean m62532a(InputStream inputStream) {
        if (!AwsSdkMetrics.isMetricsEnabled()) {
            return false;
        }
        if (inputStream instanceof MetricAware) {
            return !((MetricAware) inputStream).mo65812d();
        }
        return true;
    }

    @Override // com.amazonaws.internal.SdkFilterInputStream
    /* renamed from: g */
    public void mo62530g() {
        m62531b();
    }

    /* renamed from: b */
    private void m62531b() {
        try {
            close();
        } catch (IOException e) {
            LogFactory.m65837a(getClass()).mo65849b("FYI", e);
        }
    }

    @Deprecated
    /* renamed from: a */
    public HttpRequestBase m62533a() {
        return this.f8796a;
    }

    @Override // com.amazonaws.internal.SdkFilterInputStream, java.io.FilterInputStream, java.io.InputStream
    public int available() throws IOException {
        int available = super.available();
        if (available == 0) {
            return 1;
        }
        return available;
    }

    @Override // com.amazonaws.internal.SdkFilterInputStream, java.io.FilterInputStream, java.io.InputStream
    public int read() throws IOException {
        int read = super.read();
        if (read == -1) {
            this.f8797b = true;
        }
        return read;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr) throws IOException {
        return read(bArr, 0, bArr.length);
    }

    @Override // com.amazonaws.internal.SdkFilterInputStream, java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr, int i, int i2) throws IOException {
        int read = super.read(bArr, i, i2);
        if (read == -1) {
            this.f8797b = true;
        }
        return read;
    }

    @Override // com.amazonaws.internal.SdkFilterInputStream, java.io.FilterInputStream, java.io.InputStream
    public void reset() throws IOException {
        super.reset();
        this.f8797b = false;
    }
}
