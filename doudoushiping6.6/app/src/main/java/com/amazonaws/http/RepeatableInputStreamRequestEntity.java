package com.amazonaws.http;

import com.amazonaws.Request;
import com.amazonaws.logging.Log;
import com.amazonaws.logging.LogFactory;
import com.amazonaws.metrics.MetricInputStreamEntity;
import com.amazonaws.metrics.ServiceMetricType;
import com.amazonaws.metrics.ThroughputMetricType;
import com.amazonaws.metrics.internal.ServiceMetricTypeGuesser;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import org.apache.http.entity.BasicHttpEntity;
import org.apache.http.entity.InputStreamEntity;

/* loaded from: classes2.dex */
class RepeatableInputStreamRequestEntity extends BasicHttpEntity {

    /* renamed from: d */
    private static final Log f6317d = LogFactory.m65837a(AmazonHttpClient.class);

    /* renamed from: a */
    private boolean f6318a = true;

    /* renamed from: b */
    private InputStreamEntity f6319b;

    /* renamed from: c */
    private InputStream f6320c;

    /* renamed from: e */
    private IOException f6321e;

    public boolean isChunked() {
        return false;
    }

    RepeatableInputStreamRequestEntity(Request<?> request) {
        setChunked(false);
        long j = -1;
        try {
            String str = request.mo66326b().get("Content-Length");
            if (str != null) {
                j = Long.parseLong(str);
            }
        } catch (NumberFormatException unused) {
            f6317d.mo65844d("Unable to parse content length from request.  Buffering contents in memory.");
        }
        String str2 = request.mo66326b().get("Content-Type");
        ThroughputMetricType guessThroughputMetricType = ServiceMetricTypeGuesser.guessThroughputMetricType(request, ServiceMetricType.f6462a, ServiceMetricType.f6463b);
        if (guessThroughputMetricType == null) {
            this.f6319b = new InputStreamEntity(request.mo66316h(), j);
        } else {
            this.f6319b = new MetricInputStreamEntity(guessThroughputMetricType, request.mo66316h(), j);
        }
        this.f6319b.setContentType(str2);
        this.f6320c = request.mo66316h();
        setContent(this.f6320c);
        setContentType(str2);
        setContentLength(j);
    }

    public boolean isRepeatable() {
        return this.f6320c.markSupported() || this.f6319b.isRepeatable();
    }

    public void writeTo(OutputStream outputStream) throws IOException {
        try {
            if (!this.f6318a && isRepeatable()) {
                this.f6320c.reset();
            }
            this.f6318a = false;
            this.f6319b.writeTo(outputStream);
        } catch (IOException e) {
            if (this.f6321e == null) {
                this.f6321e = e;
            }
            throw this.f6321e;
        }
    }
}
