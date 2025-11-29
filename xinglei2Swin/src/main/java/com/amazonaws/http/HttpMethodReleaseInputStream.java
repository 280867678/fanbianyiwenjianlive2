package com.amazonaws.http;

import com.amazonaws.internal.SdkInputStream;
import com.amazonaws.logging.Log;
import com.amazonaws.logging.LogFactory;
import java.io.IOException;
import java.io.InputStream;
import org.apache.http.HttpEntityEnclosingRequest;
import org.apache.http.client.methods.AbortableHttpRequest;

public class HttpMethodReleaseInputStream extends SdkInputStream {
    private static final Log log = LogFactory.getLog(HttpMethodReleaseInputStream.class);
    private boolean alreadyReleased;
    private HttpEntityEnclosingRequest httpRequest;
    private InputStream in;
    private boolean underlyingStreamConsumed;

    public HttpMethodReleaseInputStream(org.apache.http.HttpEntityEnclosingRequest r4) {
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
        r3 = this;
        r3.<init>();
        r3.httpRequest = r4;
        r0 = r4.getEntity();	 Catch:{ IOException -> 0x0010 }
        r0 = r0.getContent();	 Catch:{ IOException -> 0x0010 }
        r3.in = r0;	 Catch:{ IOException -> 0x0010 }
        goto L_0x0035;
    L_0x0010:
        r0 = move-exception;
        r1 = log;
        r1 = r1.isWarnEnabled();
        if (r1 == 0) goto L_0x0020;
    L_0x0019:
        r1 = log;
        r2 = "Unable to obtain HttpMethod's response data stream";
        r1.warn(r2, r0);
    L_0x0020:
        r4 = r4.getEntity();	 Catch:{ Exception -> 0x002b }
        r4 = r4.getContent();	 Catch:{ Exception -> 0x002b }
        r4.close();	 Catch:{ Exception -> 0x002b }
    L_0x002b:
        r4 = new java.io.ByteArrayInputStream;
        r0 = 0;
        r0 = new byte[r0];
        r4.<init>(r0);
        r3.in = r4;
    L_0x0035:
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.amazonaws.http.HttpMethodReleaseInputStream.<init>(org.apache.http.HttpEntityEnclosingRequest):void");
    }

    public HttpEntityEnclosingRequest getHttpRequest() {
        return this.httpRequest;
    }

    protected void releaseConnection() throws IOException {
        if (!this.alreadyReleased) {
            if (!this.underlyingStreamConsumed) {
                HttpEntityEnclosingRequest httpEntityEnclosingRequest = this.httpRequest;
                if (httpEntityEnclosingRequest instanceof AbortableHttpRequest) {
                    ((AbortableHttpRequest) httpEntityEnclosingRequest).abort();
                }
            }
            this.in.close();
            this.alreadyReleased = true;
        }
    }

    public int read() throws IOException {
        try {
            int read = this.in.read();
            if (read == -1) {
                this.underlyingStreamConsumed = true;
                if (!this.alreadyReleased) {
                    releaseConnection();
                    if (log.isDebugEnabled()) {
                        log.debug("Released HttpMethod as its response data stream is fully consumed");
                    }
                }
            }
            return read;
        } catch (Throwable e) {
            releaseConnection();
            if (log.isDebugEnabled()) {
                log.debug("Released HttpMethod as its response data stream threw an exception", e);
            }
            throw e;
        }
    }

    public int read(byte[] bArr, int i, int i2) throws IOException {
        try {
            bArr = this.in.read(bArr, i, i2);
            if (bArr == -1) {
                this.underlyingStreamConsumed = true;
                if (this.alreadyReleased == 0) {
                    releaseConnection();
                    if (log.isDebugEnabled() != 0) {
                        log.debug("Released HttpMethod as its response data stream is fully consumed");
                    }
                }
            }
            return bArr;
        } catch (byte[] bArr2) {
            releaseConnection();
            if (log.isDebugEnabled() != 0) {
                log.debug("Released HttpMethod as its response data stream threw an exception", bArr2);
            }
            throw bArr2;
        }
    }

    public int available() throws IOException {
        try {
            return this.in.available();
        } catch (Throwable e) {
            releaseConnection();
            if (log.isDebugEnabled()) {
                log.debug("Released HttpMethod as its response data stream threw an exception", e);
            }
            throw e;
        }
    }

    public void close() throws IOException {
        if (!this.alreadyReleased) {
            releaseConnection();
            if (log.isDebugEnabled()) {
                log.debug("Released HttpMethod as its response data stream is closed");
            }
        }
        this.in.close();
    }

    protected void finalize() throws Throwable {
        if (!this.alreadyReleased) {
            if (log.isWarnEnabled()) {
                log.warn("Attempting to release HttpMethod in finalize() as its response data stream has gone out of scope. This attempt will not always succeed and cannot be relied upon! Please ensure S3 response data streams are always fully consumed or closed to avoid HTTP connection starvation.");
            }
            releaseConnection();
            if (log.isWarnEnabled()) {
                log.warn("Successfully released HttpMethod in finalize(). You were lucky this time... Please ensure S3 response data streams are always fully consumed or closed.");
            }
        }
        super.finalize();
    }

    protected InputStream getWrappedInputStream() {
        return this.in;
    }
}
