package com.amazonaws.http;

import com.amazonaws.internal.SdkInputStream;
import com.amazonaws.logging.Log;
import com.amazonaws.logging.LogFactory;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import org.apache.http.HttpEntityEnclosingRequest;
import org.apache.http.client.methods.AbortableHttpRequest;

/* loaded from: classes2.dex */
public class HttpMethodReleaseInputStream extends SdkInputStream {

    /* renamed from: a */
    private static final Log f6281a = LogFactory.m65837a(HttpMethodReleaseInputStream.class);

    /* renamed from: b */
    private InputStream f6282b;

    /* renamed from: c */
    private HttpEntityEnclosingRequest f6283c;

    /* renamed from: d */
    private boolean f6284d;

    /* renamed from: e */
    private boolean f6285e;

    public HttpMethodReleaseInputStream(HttpEntityEnclosingRequest httpEntityEnclosingRequest) {
        this.f6283c = httpEntityEnclosingRequest;
        try {
            this.f6282b = httpEntityEnclosingRequest.getEntity().getContent();
        } catch (IOException e) {
            if (f6281a.mo65842e()) {
                f6281a.mo65843d("Unable to obtain HttpMethod's response data stream", e);
            }
            try {
                httpEntityEnclosingRequest.getEntity().getContent().close();
            } catch (Exception unused) {
            }
            this.f6282b = new ByteArrayInputStream(new byte[0]);
        }
    }

    /* renamed from: b */
    public HttpEntityEnclosingRequest m65976b() {
        return this.f6283c;
    }

    /* renamed from: c */
    protected void m65975c() throws IOException {
        if (!this.f6284d) {
            if (!this.f6285e) {
                AbortableHttpRequest abortableHttpRequest = this.f6283c;
                if (abortableHttpRequest instanceof AbortableHttpRequest) {
                    abortableHttpRequest.abort();
                }
            }
            this.f6282b.close();
            this.f6284d = true;
        }
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        try {
            int read = this.f6282b.read();
            if (read == -1) {
                this.f6285e = true;
                if (!this.f6284d) {
                    m65975c();
                    if (f6281a.mo65855a()) {
                        f6281a.mo65850b("Released HttpMethod as its response data stream is fully consumed");
                    }
                }
            }
            return read;
        } catch (IOException e) {
            m65975c();
            if (f6281a.mo65855a()) {
                f6281a.mo65849b("Released HttpMethod as its response data stream threw an exception", e);
            }
            throw e;
        }
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i, int i2) throws IOException {
        try {
            int read = this.f6282b.read(bArr, i, i2);
            if (read == -1) {
                this.f6285e = true;
                if (!this.f6284d) {
                    m65975c();
                    if (f6281a.mo65855a()) {
                        f6281a.mo65850b("Released HttpMethod as its response data stream is fully consumed");
                    }
                }
            }
            return read;
        } catch (IOException e) {
            m65975c();
            if (f6281a.mo65855a()) {
                f6281a.mo65849b("Released HttpMethod as its response data stream threw an exception", e);
            }
            throw e;
        }
    }

    @Override // java.io.InputStream
    public int available() throws IOException {
        try {
            return this.f6282b.available();
        } catch (IOException e) {
            m65975c();
            if (f6281a.mo65855a()) {
                f6281a.mo65849b("Released HttpMethod as its response data stream threw an exception", e);
            }
            throw e;
        }
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (!this.f6284d) {
            m65975c();
            if (f6281a.mo65855a()) {
                f6281a.mo65850b("Released HttpMethod as its response data stream is closed");
            }
        }
        this.f6282b.close();
    }

    protected void finalize() throws Throwable {
        if (!this.f6284d) {
            if (f6281a.mo65842e()) {
                f6281a.mo65844d("Attempting to release HttpMethod in finalize() as its response data stream has gone out of scope. This attempt will not always succeed and cannot be relied upon! Please ensure S3 response data streams are always fully consumed or closed to avoid HTTP connection starvation.");
            }
            m65975c();
            if (f6281a.mo65842e()) {
                f6281a.mo65844d("Successfully released HttpMethod in finalize(). You were lucky this time... Please ensure S3 response data streams are always fully consumed or closed.");
            }
        }
        super.finalize();
    }

    @Override // com.amazonaws.internal.SdkInputStream
    /* renamed from: a */
    protected InputStream mo63227a() {
        return this.f6282b;
    }
}
