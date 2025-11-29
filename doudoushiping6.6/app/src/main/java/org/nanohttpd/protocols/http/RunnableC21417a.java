package org.nanohttpd.protocols.http;

import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.util.logging.Level;

/* renamed from: org.nanohttpd.protocols.http.a */
/* loaded from: classes.dex */
public class RunnableC21417a implements Runnable {

    /* renamed from: a */
    private final NanoHTTPD f66177a;

    /* renamed from: b */
    private final InputStream f66178b;

    /* renamed from: c */
    private final Socket f66179c;

    public RunnableC21417a(NanoHTTPD nanoHTTPD, InputStream inputStream, Socket socket) {
        this.f66177a = nanoHTTPD;
        this.f66178b = inputStream;
        this.f66179c = socket;
    }

    /* renamed from: a */
    public void m1614a() {
        NanoHTTPD.m1646a(this.f66178b);
        NanoHTTPD.m1646a(this.f66179c);
    }

    @Override // java.lang.Runnable
    public void run() {
        OutputStream outputStream = null;
        try {
            try {
                outputStream = this.f66179c.getOutputStream();
                C21421b bVar = new C21421b(this.f66177a, this.f66177a.m1620l().mo1574b(), this.f66178b, outputStream, this.f66179c.getInetAddress());
                while (!this.f66179c.isClosed()) {
                    bVar.mo1587a();
                }
            } catch (Exception e) {
                if ((!(e instanceof SocketException) || !"NanoHttpd Shutdown".equals(e.getMessage())) && !(e instanceof SocketTimeoutException)) {
                    NanoHTTPD.f66165k.log(Level.SEVERE, "Communication with the client broken, or an bug in the handler code", (Throwable) e);
                }
            }
        } finally {
            NanoHTTPD.m1646a(outputStream);
            NanoHTTPD.m1646a(this.f66178b);
            NanoHTTPD.m1646a(this.f66179c);
            this.f66177a.f66170p.mo1564a(this);
        }
    }
}
