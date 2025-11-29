package com.amazonaws.metrics;

import com.amazonaws.internal.MetricAware;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import org.apache.http.entity.InputStreamEntity;

/* loaded from: classes2.dex */
public class MetricInputStreamEntity extends InputStreamEntity {

    /* renamed from: a */
    private static final int f6455a = 2048;

    /* renamed from: b */
    private final ByteThroughputHelper f6456b;

    public MetricInputStreamEntity(ThroughputMetricType throughputMetricType, InputStream inputStream, long j) {
        super(inputStream, j);
        this.f6456b = new ByteThroughputHelper(throughputMetricType);
    }

    public void writeTo(OutputStream outputStream) throws IOException {
        if (!(outputStream instanceof MetricAware) || !((MetricAware) outputStream).mo65812d()) {
            m65811a(outputStream);
        } else {
            MetricInputStreamEntity.super.writeTo(outputStream);
        }
    }

    /* renamed from: a */
    private void m65811a(OutputStream outputStream) throws IOException {
        int read;
        if (outputStream != null) {
            InputStream content = getContent();
            long contentLength = getContentLength();
            try {
                byte[] bArr = new byte[2048];
                if (contentLength < 0) {
                    while (true) {
                        int read2 = content.read(bArr);
                        if (read2 == -1) {
                            break;
                        }
                        long a = this.f6456b.m65826a();
                        outputStream.write(bArr, 0, read2);
                        this.f6456b.mo65824a(read2, a);
                    }
                } else {
                    while (contentLength > 0 && (read = content.read(bArr, 0, (int) Math.min(2048L, contentLength))) != -1) {
                        long a2 = this.f6456b.m65826a();
                        outputStream.write(bArr, 0, read);
                        this.f6456b.mo65824a(read, a2);
                        contentLength -= read;
                    }
                }
            } finally {
                this.f6456b.m65825b();
                content.close();
            }
        } else {
            throw new IllegalArgumentException("Output stream may not be null");
        }
    }
}
