package com.dhh.websocket;

import java.util.concurrent.TimeUnit;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;
import okhttp3.C20164z;

/* renamed from: com.dhh.websocket.b */
/* loaded from: classes2.dex */
public final class C4497b {

    /* renamed from: a */
    protected long f13134a;

    /* renamed from: b */
    protected TimeUnit f13135b;

    /* renamed from: c */
    protected boolean f13136c;

    /* renamed from: d */
    protected String f13137d;

    /* renamed from: e */
    protected C20164z f13138e;

    /* renamed from: f */
    protected SSLSocketFactory f13139f;

    /* renamed from: g */
    protected X509TrustManager f13140g;

    private C4497b() {
        this.f13134a = 1L;
        this.f13135b = TimeUnit.SECONDS;
        this.f13136c = false;
        this.f13137d = "RxWebSocket";
        this.f13138e = new C20164z();
    }

    /* renamed from: com.dhh.websocket.b$a */
    /* loaded from: classes2.dex */
    public static final class C4499a {

        /* renamed from: a */
        private C4497b f13141a = new C4497b();

        /* renamed from: a */
        public C4499a m55536a(C20164z zVar) {
            this.f13141a.f13138e = zVar;
            return this;
        }

        /* renamed from: a */
        public C4499a m55537a(SSLSocketFactory sSLSocketFactory, X509TrustManager x509TrustManager) {
            C4497b bVar = this.f13141a;
            bVar.f13139f = sSLSocketFactory;
            bVar.f13140g = x509TrustManager;
            return this;
        }

        /* renamed from: a */
        public C4499a m55538a(long j, TimeUnit timeUnit) {
            C4497b bVar = this.f13141a;
            bVar.f13134a = j;
            bVar.f13135b = timeUnit;
            return this;
        }

        /* renamed from: a */
        public C4499a m55535a(boolean z) {
            this.f13141a.f13136c = z;
            return this;
        }

        /* renamed from: a */
        public C4499a m55534a(boolean z, String str) {
            C4497b bVar = this.f13141a;
            bVar.f13136c = z;
            bVar.f13137d = str;
            return this;
        }

        /* renamed from: a */
        public C4497b m55539a() {
            return this.f13141a;
        }
    }
}
