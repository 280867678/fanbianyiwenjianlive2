package org.apache.http.impl.execchain;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.SocketException;
import org.apache.http.HttpEntity;
import org.apache.http.HttpResponse;
import org.apache.http.conn.EofSensorInputStream;
import org.apache.http.conn.EofSensorWatcher;
import org.apache.http.entity.HttpEntityWrapper;

/* loaded from: classes3.dex */
public class ResponseEntityProxy extends HttpEntityWrapper implements EofSensorWatcher {

    /* renamed from: b */
    public final ConnectionHolder f43947b;

    public ResponseEntityProxy(HttpEntity httpEntity, ConnectionHolder connectionHolder) {
        super(httpEntity);
        this.f43947b = connectionHolder;
    }

    /* renamed from: a */
    public static void m811a(HttpResponse httpResponse, ConnectionHolder connectionHolder) {
        HttpEntity a = httpResponse.mo701a();
        if (a != null && a.isStreaming() && connectionHolder != null) {
            httpResponse.mo699a(new ResponseEntityProxy(a, connectionHolder));
        }
    }

    /* renamed from: b */
    public void m810b() {
        ConnectionHolder connectionHolder = this.f43947b;
        if (connectionHolder != null) {
            connectionHolder.mo831b();
        }
    }

    @Override // org.apache.http.conn.EofSensorWatcher
    /* renamed from: c */
    public boolean mo808c(InputStream inputStream) throws IOException {
        try {
            try {
                try {
                    boolean z = this.f43947b != null && !this.f43947b.m829c();
                    if (inputStream != null) {
                        try {
                            inputStream.close();
                        } catch (SocketException e) {
                            if (z) {
                                throw e;
                            }
                        }
                    }
                    m810b();
                    return false;
                } catch (IOException e2) {
                    m813a();
                    throw e2;
                }
            } catch (RuntimeException e3) {
                m813a();
                throw e3;
            }
        } finally {
            m807e();
        }
    }

    /* renamed from: e */
    public final void m807e() throws IOException {
        ConnectionHolder connectionHolder = this.f43947b;
        if (connectionHolder != null) {
            connectionHolder.close();
        }
    }

    @Override // org.apache.http.entity.HttpEntityWrapper, org.apache.http.HttpEntity
    public InputStream getContent() throws IOException {
        return new EofSensorInputStream(this.f42969a.getContent(), this);
    }

    @Override // org.apache.http.entity.HttpEntityWrapper, org.apache.http.HttpEntity
    public boolean isRepeatable() {
        return false;
    }

    public String toString() {
        return "ResponseEntityProxy{" + this.f42969a + '}';
    }

    @Override // org.apache.http.entity.HttpEntityWrapper, org.apache.http.HttpEntity
    public void writeTo(OutputStream outputStream) throws IOException {
        try {
            if (outputStream != null) {
                try {
                    this.f42969a.writeTo(outputStream);
                } catch (IOException e) {
                    m813a();
                    throw e;
                } catch (RuntimeException e2) {
                    m813a();
                    throw e2;
                }
            }
            m810b();
        } finally {
            m807e();
        }
    }

    @Override // org.apache.http.conn.EofSensorWatcher
    /* renamed from: b */
    public boolean mo809b(InputStream inputStream) throws IOException {
        m807e();
        return false;
    }

    /* renamed from: a */
    public final void m813a() {
        ConnectionHolder connectionHolder = this.f43947b;
        if (connectionHolder != null) {
            connectionHolder.mo834a();
        }
    }

    /* JADX WARN: Finally extract failed */
    @Override // org.apache.http.conn.EofSensorWatcher
    /* renamed from: a */
    public boolean mo812a(InputStream inputStream) throws IOException {
        try {
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (IOException e) {
                    m813a();
                    throw e;
                } catch (RuntimeException e2) {
                    m813a();
                    throw e2;
                }
            }
            m810b();
            m807e();
            return false;
        } catch (Throwable th) {
            m807e();
            throw th;
        }
    }
}
