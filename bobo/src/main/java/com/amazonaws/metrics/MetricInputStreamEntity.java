package com.amazonaws.metrics;

import com.amazonaws.internal.MetricAware;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import org.apache.http.entity.InputStreamEntity;

public class MetricInputStreamEntity extends InputStreamEntity {
    private static final int BUFFER_SIZE = 2048;
    private final ByteThroughputHelper helper;

    public MetricInputStreamEntity(ThroughputMetricType throughputMetricType, InputStream inputStream, long j) {
        super(inputStream, j);
        this.helper = new ByteThroughputHelper(throughputMetricType);
    }

    public void writeTo(OutputStream outputStream) throws IOException {
        if (!(outputStream instanceof MetricAware) || !((MetricAware) outputStream).isMetricActivated()) {
            writeToWithMetrics(outputStream);
        } else {
            MetricInputStreamEntity.super.writeTo(outputStream);
        }
    }

    private void writeToWithMetrics(OutputStream outputStream) throws IOException {
        if (outputStream != null) {
            InputStream content = getContent();
            long contentLength = getContentLength();
            try {
                byte[] bArr = new byte[2048];
                if (contentLength < 0) {
                    while (true) {
                        int read = content.read(bArr);
                        if (read == -1) {
                            break;
                        }
                        long startTiming = this.helper.startTiming();
                        outputStream.write(bArr, 0, read);
                        this.helper.increment(read, startTiming);
                    }
                } else {
                    while (true) {
                        if (contentLength <= 0) {
                            break;
                        }
                        int read2 = content.read(bArr, 0, (int) Math.min(2048L, contentLength));
                        if (read2 == -1) {
                            break;
                        }
                        long startTiming2 = this.helper.startTiming();
                        outputStream.write(bArr, 0, read2);
                        this.helper.increment(read2, startTiming2);
                        contentLength -= (long) read2;
                    }
                }
            } finally {
                this.helper.reportMetrics();
                content.close();
            }
        } else {
            throw new IllegalArgumentException("Output stream may not be null");
        }
    }
}
