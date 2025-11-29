package com.amazonaws.metrics;

import com.amazonaws.internal.SdkFilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* loaded from: classes2.dex */
public class MetricFilterInputStream extends SdkFilterInputStream {

    /* renamed from: a */
    private final ByteThroughputHelper f6454a;

    @Override // com.amazonaws.internal.SdkFilterInputStream, com.amazonaws.internal.MetricAware
    /* renamed from: d */
    public final boolean mo65812d() {
        return true;
    }

    public MetricFilterInputStream(ThroughputMetricType throughputMetricType, InputStream inputStream) {
        super(inputStream);
        this.f6454a = new ByteThroughputHelper(throughputMetricType);
    }

    @Override // com.amazonaws.internal.SdkFilterInputStream, java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr, int i, int i2) throws IOException {
        m65899f();
        long a = this.f6454a.m65826a();
        int read = this.in.read(bArr, i, i2);
        if (read > 0) {
            this.f6454a.mo65824a(read, a);
        }
        return read;
    }

    @Override // com.amazonaws.internal.SdkFilterInputStream, java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f6454a.m65825b();
        this.in.close();
        m65899f();
    }
}
