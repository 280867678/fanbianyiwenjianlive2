package com.amazonaws.http;

import com.amazonaws.logging.Log;
import com.amazonaws.logging.LogFactory;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import org.apache.http.entity.BasicHttpEntity;
import org.apache.http.entity.InputStreamEntity;

class RepeatableInputStreamRequestEntity extends BasicHttpEntity {
    private static final Log log = LogFactory.getLog(AmazonHttpClient.class);
    private InputStream content;
    private boolean firstAttempt = true;
    private InputStreamEntity inputStreamRequestEntity;
    private IOException originalException;

    public boolean isChunked() {
        return false;
    }

    RepeatableInputStreamRequestEntity(com.amazonaws.Request<?> r7) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.searchTryCatchDominators(ProcessTryCatchRegions.java:75)
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.process(ProcessTryCatchRegions.java:45)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.postProcessRegions(RegionMakerVisitor.java:63)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:58)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:31)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r6 = this;
        r6.<init>();
        r0 = 1;
        r6.firstAttempt = r0;
        r0 = 0;
        r6.setChunked(r0);
        r0 = -1;
        r2 = r7.getHeaders();	 Catch:{ NumberFormatException -> 0x001f }
        r3 = "Content-Length";	 Catch:{ NumberFormatException -> 0x001f }
        r2 = r2.get(r3);	 Catch:{ NumberFormatException -> 0x001f }
        r2 = (java.lang.String) r2;	 Catch:{ NumberFormatException -> 0x001f }
        if (r2 == 0) goto L_0x0026;	 Catch:{ NumberFormatException -> 0x001f }
    L_0x001a:
        r0 = java.lang.Long.parseLong(r2);	 Catch:{ NumberFormatException -> 0x001f }
        goto L_0x0026;
    L_0x001f:
        r2 = log;
        r3 = "Unable to parse content length from request.  Buffering contents in memory.";
        r2.warn(r3);
    L_0x0026:
        r2 = r7.getHeaders();
        r3 = "Content-Type";
        r2 = r2.get(r3);
        r2 = (java.lang.String) r2;
        r3 = "UploadThroughput";
        r4 = "UploadByteCount";
        r3 = com.amazonaws.metrics.internal.ServiceMetricTypeGuesser.guessThroughputMetricType(r7, r3, r4);
        if (r3 != 0) goto L_0x0048;
    L_0x003c:
        r3 = new org.apache.http.entity.InputStreamEntity;
        r4 = r7.getContent();
        r3.<init>(r4, r0);
        r6.inputStreamRequestEntity = r3;
        goto L_0x0053;
    L_0x0048:
        r4 = new com.amazonaws.metrics.MetricInputStreamEntity;
        r5 = r7.getContent();
        r4.<init>(r3, r5, r0);
        r6.inputStreamRequestEntity = r4;
    L_0x0053:
        r3 = r6.inputStreamRequestEntity;
        r3.setContentType(r2);
        r7 = r7.getContent();
        r6.content = r7;
        r7 = r6.content;
        r6.setContent(r7);
        r6.setContentType(r2);
        r6.setContentLength(r0);
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.amazonaws.http.RepeatableInputStreamRequestEntity.<init>(com.amazonaws.Request):void");
    }

    public boolean isRepeatable() {
        if (!this.content.markSupported()) {
            if (!this.inputStreamRequestEntity.isRepeatable()) {
                return false;
            }
        }
        return true;
    }

    public void writeTo(OutputStream outputStream) throws IOException {
        try {
            if (!this.firstAttempt && isRepeatable()) {
                this.content.reset();
            }
            this.firstAttempt = false;
            this.inputStreamRequestEntity.writeTo(outputStream);
        } catch (OutputStream outputStream2) {
            if (this.originalException == null) {
                this.originalException = outputStream2;
            }
            throw this.originalException;
        }
    }
}
