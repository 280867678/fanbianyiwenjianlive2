package org.apache.http.impl.bootstrap;

import java.net.ServerSocket;
import java.net.Socket;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicBoolean;
import org.apache.http.ExceptionLogger;
import org.apache.http.HttpConnectionFactory;
import org.apache.http.HttpServerConnection;
import org.apache.http.config.SocketConfig;
import org.apache.http.protocol.HttpService;

/* loaded from: classes3.dex */
public class RequestListener implements Runnable {

    /* renamed from: a */
    public final SocketConfig f43199a;

    /* renamed from: b */
    public final ServerSocket f43200b;

    /* renamed from: c */
    public final HttpService f43201c;

    /* renamed from: d */
    public final HttpConnectionFactory<? extends HttpServerConnection> f43202d;

    /* renamed from: e */
    public final ExceptionLogger f43203e;

    /* renamed from: f */
    public final ExecutorService f43204f;

    /* renamed from: g */
    public final AtomicBoolean f43205g;

    /* renamed from: a */
    public boolean m1526a() {
        return this.f43205g.get();
    }

    @Override // java.lang.Runnable
    public void run() {
        while (!m1526a() && !Thread.interrupted()) {
            try {
                Socket accept = this.f43200b.accept();
                accept.setSoTimeout(this.f43199a.m1869e());
                accept.setKeepAlive(this.f43199a.m1868f());
                accept.setTcpNoDelay(this.f43199a.m1866h());
                if (this.f43199a.m1872a() > 0) {
                    accept.setReceiveBufferSize(this.f43199a.m1872a());
                }
                if (this.f43199a.m1871c() > 0) {
                    accept.setSendBufferSize(this.f43199a.m1871c());
                }
                if (this.f43199a.m1870d() >= 0) {
                    accept.setSoLinger(true, this.f43199a.m1870d());
                }
                this.f43204f.execute(new Worker(this.f43201c, this.f43202d.mo1673a(accept), this.f43203e));
            } catch (Exception e) {
                this.f43203e.mo2116a(e);
                return;
            }
        }
    }
}
