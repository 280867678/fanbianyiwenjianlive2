package com.one.cucumber.retrofit;

import com.one.cucumber.constants.C8915i;
import java.security.SecureRandom;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.TimeUnit;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSession;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManager;
import javax.net.ssl.X509TrustManager;
import okhttp3.C20006i;
import okhttp3.C20135l;
import okhttp3.C20164z;
import retrofit2.C21807s;
import retrofit2.adapter.rxjava2.C21718g;

/* renamed from: com.one.cucumber.retrofit.o */
/* loaded from: classes4.dex */
public class C9326o {

    /* renamed from: b */
    private static final int f30967b = 10;

    /* renamed from: c */
    private static final int f30968c = -1;

    /* renamed from: a */
    private C21807s f30969a;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.one.cucumber.retrofit.o$b */
    /* loaded from: classes4.dex */
    public static class C9329b {

        /* renamed from: a */
        private static final C9326o f30970a = new C9326o(1001);

        /* renamed from: b */
        private static final C9326o f30971b = new C9326o();

        /* renamed from: c */
        private static final C9326o f30972c = new C9326o(1002);

        /* renamed from: d */
        private static final C9326o f30973d = new C9326o(1003);

        /* renamed from: e */
        private static final C9326o f30974e = new C9326o(1004);

        /* renamed from: f */
        private static final C9326o f30975f = new C9326o(1022);

        /* renamed from: g */
        private static final C9326o f30976g = new C9326o(1005);

        /* renamed from: h */
        private static final C9326o f30977h = new C9326o(1023);

        /* renamed from: i */
        private static final C9326o f30978i = new C9326o(1007);

        private C9329b() {
        }
    }

    /* renamed from: a */
    public static final C9326o m40402a(int i) {
        if (i == -1) {
            return C9329b.f30971b;
        }
        if (i == 1007) {
            return C9329b.f30978i;
        }
        if (i == 1022) {
            return C9329b.f30975f;
        }
        if (i == 1023) {
            return C9329b.f30977h;
        }
        switch (i) {
            case 1001:
                return C9329b.f30970a;
            case 1002:
                return C9329b.f30972c;
            case 1003:
                return C9329b.f30973d;
            case 1004:
                return C9329b.f30974e;
            case 1005:
                return C9329b.f30976g;
            default:
                return null;
        }
    }

    /* renamed from: a */
    public static final C9326o m40403a() {
        return m40402a(-1);
    }

    private C9326o() {
        String a = C8915i.m41417a(1004);
        if (!a.endsWith("/")) {
            a = a + "/";
        }
        List<C20006i> b = C20135l.f62199b.m7859b();
        if (!b.contains(C20006i.f61550az)) {
            ArrayList arrayList = new ArrayList(b);
            arrayList.add(C20006i.f61550az);
            b = arrayList;
        }
        C20135l c = new C20135l.C20136a(C20135l.f62199b).m7851a((C20006i[]) b.toArray(new C20006i[0])).m7848c();
        C20164z.C20166a aVar = new C20164z.C20166a();
        aVar.m7545a(m40400c(), new C9328a()).m7547a(m40399d()).m7524c(10L, TimeUnit.SECONDS).m7531b(10L, TimeUnit.SECONDS);
        if (a.startsWith("https")) {
            aVar.m7529b(Collections.singletonList(c));
        }
        C21807s.C21809a a2 = new C21807s.C21809a().m269a(a).m265a(aVar.m7525c());
        a2.m264a(C21718g.m407a());
        this.f30969a = a2.m260c();
    }

    private C9326o(int i) {
        String a = C8915i.m41417a(i);
        if (!a.endsWith("/")) {
            a = a + "/";
        }
        List<C20006i> b = C20135l.f62199b.m7859b();
        if (!b.contains(C20006i.f61550az)) {
            ArrayList arrayList = new ArrayList(b);
            arrayList.add(C20006i.f61550az);
            b = arrayList;
        }
        C20135l c = new C20135l.C20136a(C20135l.f62199b).m7851a((C20006i[]) b.toArray(new C20006i[0])).m7848c();
        C20164z.C20166a aVar = new C20164z.C20166a();
        aVar.m7545a(m40400c(), new C9328a()).m7547a(m40399d()).m7524c(10L, TimeUnit.SECONDS).m7531b(10L, TimeUnit.SECONDS);
        if (a.startsWith("https")) {
            aVar.m7529b(Collections.singletonList(c));
        }
        if (i == 1003) {
            aVar.m7534a(new C9313k());
        } else if (i != -1) {
            aVar.m7534a(new C9311j(i));
        }
        C21807s.C21809a a2 = new C21807s.C21809a().m269a(a).m265a(aVar.m7525c());
        a2.m264a(C21718g.m407a());
        if (i == 1003) {
            a2.m263a(C9308g.m40438a());
        } else if (i != -1) {
            a2.m263a(C9305d.m40442a());
        }
        this.f30969a = a2.m260c();
    }

    /* renamed from: b */
    public AbstractC9303b m40401b() {
        return (AbstractC9303b) this.f30969a.m285a(AbstractC9303b.class);
    }

    /* renamed from: c */
    public static SSLSocketFactory m40400c() {
        try {
            SSLContext sSLContext = SSLContext.getInstance("TLS");
            sSLContext.init(null, new TrustManager[]{new C9328a()}, new SecureRandom());
            return sSLContext.getSocketFactory();
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: com.one.cucumber.retrofit.o$a */
    /* loaded from: classes4.dex */
    public static class C9328a implements X509TrustManager {
        @Override // javax.net.ssl.X509TrustManager
        public void checkClientTrusted(X509Certificate[] x509CertificateArr, String str) throws CertificateException {
        }

        @Override // javax.net.ssl.X509TrustManager
        public void checkServerTrusted(X509Certificate[] x509CertificateArr, String str) throws CertificateException {
        }

        @Override // javax.net.ssl.X509TrustManager
        public X509Certificate[] getAcceptedIssuers() {
            return new X509Certificate[0];
        }
    }

    /* renamed from: d */
    public static HostnameVerifier m40399d() {
        return new HostnameVerifier() { // from class: com.one.cucumber.retrofit.o.1
            @Override // javax.net.ssl.HostnameVerifier
            public boolean verify(String str, SSLSession sSLSession) {
                return true;
            }
        };
    }
}
