package org.apache.http.impl.bootstrap;

import java.io.IOException;
import org.apache.http.ExceptionLogger;
import org.apache.http.HttpServerConnection;
import org.apache.http.protocol.BasicHttpContext;
import org.apache.http.protocol.HttpCoreContext;
import org.apache.http.protocol.HttpService;

/* loaded from: classes3.dex */
public class Worker implements Runnable {

    /* renamed from: a */
    public final HttpService f43209a;

    /* renamed from: b */
    public final HttpServerConnection f43210b;

    /* renamed from: c */
    public final ExceptionLogger f43211c;

    public Worker(HttpService httpService, HttpServerConnection httpServerConnection, ExceptionLogger exceptionLogger) {
        this.f43209a = httpService;
        this.f43210b = httpServerConnection;
        this.f43211c = exceptionLogger;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            try {
                try {
                    BasicHttpContext basicHttpContext = new BasicHttpContext();
                    HttpCoreContext a = HttpCoreContext.m520a(basicHttpContext);
                    while (!Thread.interrupted() && this.f43210b.isOpen()) {
                        this.f43209a.m491a(this.f43210b, a);
                        basicHttpContext.mo489a();
                    }
                    this.f43210b.close();
                    this.f43210b.shutdown();
                } catch (Exception e) {
                    this.f43211c.mo2116a(e);
                    this.f43210b.shutdown();
                }
            } catch (Throwable th) {
                try {
                    this.f43210b.shutdown();
                } catch (IOException e2) {
                    this.f43211c.mo2116a(e2);
                }
                throw th;
            }
        } catch (IOException e3) {
            this.f43211c.mo2116a(e3);
        }
    }
}
