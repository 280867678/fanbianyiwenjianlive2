package com.amazonaws.services.s3.model;

import com.amazonaws.internal.MetricAware;
import com.amazonaws.internal.SdkFilterInputStream;
import com.amazonaws.logging.LogFactory;
import com.amazonaws.metrics.AwsSdkMetrics;
import com.amazonaws.metrics.MetricFilterInputStream;
import com.amazonaws.services.s3.metrics.S3ServiceMetric;
import java.io.IOException;
import java.io.InputStream;
import org.apache.http.client.methods.HttpRequestBase;

public class S3ObjectInputStream extends SdkFilterInputStream {
    private boolean eof;
    private final HttpRequestBase httpRequest;

    public S3ObjectInputStream(InputStream inputStream) {
        this(inputStream, null);
    }

    @Deprecated
    public S3ObjectInputStream(InputStream inputStream, HttpRequestBase httpRequestBase) {
        this(inputStream, httpRequestBase, wrapWithByteCounting(inputStream));
    }

    @Deprecated
    public S3ObjectInputStream(InputStream inputStream, HttpRequestBase httpRequestBase, boolean z) {
        if (z) {
            inputStream = new MetricFilterInputStream(S3ServiceMetric.S3_DOWLOAD_THROUGHPUT, inputStream);
        }
        super(inputStream);
        this.httpRequest = httpRequestBase;
    }

    private static boolean wrapWithByteCounting(InputStream inputStream) {
        if (!AwsSdkMetrics.isMetricsEnabled()) {
            return null;
        }
        if (inputStream instanceof MetricAware) {
            return ((MetricAware) inputStream).isMetricActivated() ^ 1;
        }
        return true;
    }

    public void abort() {
        doAbort();
    }

    private void doAbort() {
        try {
            close();
        } catch (Throwable e) {
            LogFactory.getLog(S3ObjectInputStream.class).debug("FYI", e);
        }
    }

    @Deprecated
    public HttpRequestBase getHttpRequest() {
        return this.httpRequest;
    }

    public int available() throws IOException {
        int available = super.available();
        return available == 0 ? 1 : available;
    }

    public int read() throws IOException {
        int read = super.read();
        if (read == -1) {
            this.eof = true;
        }
        return read;
    }

    public int read(byte[] bArr) throws IOException {
        return read(bArr, 0, bArr.length);
    }

    public int read(byte[] bArr, int i, int i2) throws IOException {
        bArr = super.read(bArr, i, i2);
        if (bArr == -1) {
            this.eof = true;
        }
        return bArr;
    }

    public void reset() throws IOException {
        super.reset();
        this.eof = false;
    }
}
