package org.nanohttpd.protocols.http;

import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.util.logging.Level;

/* renamed from: org.nanohttpd.protocols.http.d */
/* loaded from: classes.dex */
public class RunnableC21430d implements Runnable {

    /* renamed from: a */
    private NanoHTTPD f66223a;

    /* renamed from: b */
    private final int f66224b;

    /* renamed from: c */
    private IOException f66225c;

    /* renamed from: d */
    private boolean f66226d = false;

    public RunnableC21430d(NanoHTTPD nanoHTTPD, int i) {
        this.f66223a = nanoHTTPD;
        this.f66224b = i;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            this.f66223a.m1626f().bind(this.f66223a.f66167m != null ? new InetSocketAddress(this.f66223a.f66167m, this.f66223a.f66168n) : new InetSocketAddress(this.f66223a.f66168n));
            this.f66226d = true;
            do {
                try {
                    Socket accept = this.f66223a.m1626f().accept();
                    if (this.f66224b > 0) {
                        accept.setSoTimeout(this.f66224b);
                    }
                    this.f66223a.f66170p.mo1562b(this.f66223a.m1644a(accept, accept.getInputStream()));
                } catch (IOException e) {
                    NanoHTTPD.f66165k.log(Level.FINE, "Communication with the client broken", (Throwable) e);
                }
            } while (!this.f66223a.m1626f().isClosed());
        } catch (IOException e2) {
            this.f66225c = e2;
        }
    }

    /* renamed from: a */
    public IOException m1568a() {
        return this.f66225c;
    }

    /* renamed from: b */
    public boolean m1567b() {
        return this.f66226d;
    }
}
