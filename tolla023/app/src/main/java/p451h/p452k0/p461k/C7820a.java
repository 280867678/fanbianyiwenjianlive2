package p451h.p452k0.p461k;

import android.annotation.SuppressLint;
import android.os.Build;
import android.security.NetworkSecurityPolicy;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.X509TrustManager;
import p426f.p430s.C7512l;
import p426f.p440x.p442c.C7598g;
import p426f.p440x.p442c.C7603l;
import p451h.EnumC7641b0;
import p451h.p452k0.p461k.p462i.AbstractC7859k;
import p451h.p452k0.p461k.p462i.C7839a;
import p451h.p452k0.p461k.p462i.C7841b;
import p451h.p452k0.p461k.p462i.C7846f;
import p451h.p452k0.p461k.p462i.C7849g;
import p451h.p452k0.p461k.p462i.C7854i;
import p451h.p452k0.p461k.p462i.C7857j;
import p451h.p452k0.p464m.AbstractC7866c;

/* renamed from: h.k0.k.a */
/* loaded from: classes2.dex */
public final class C7820a extends C7837h {

    /* renamed from: d */
    private static final boolean f30812d;

    /* renamed from: e */
    public static final C7821a f30813e = new C7821a(null);

    /* renamed from: f */
    private final List<AbstractC7859k> f30814f;

    /* renamed from: h.k0.k.a$a */
    /* loaded from: classes2.dex */
    public static final class C7821a {
        private C7821a() {
        }

        public /* synthetic */ C7821a(C7598g c7598g) {
            this();
        }

        /* renamed from: a */
        public final C7837h m1051a() {
            if (m1050b()) {
                return new C7820a();
            }
            return null;
        }

        /* renamed from: b */
        public final boolean m1050b() {
            return C7820a.f30812d;
        }
    }

    static {
        f30812d = C7837h.f30844c.m1007h() && Build.VERSION.SDK_INT >= 29;
    }

    public C7820a() {
        List m2096k;
        m2096k = C7512l.m2096k(C7839a.f30845a.m1003a(), new C7857j(C7846f.f30854b.m990d()), new C7857j(C7854i.f30868b.m983a()), new C7857j(C7849g.f30862b.m988a()));
        ArrayList arrayList = new ArrayList();
        for (Object obj : m2096k) {
            if (((AbstractC7859k) obj).mo978b()) {
                arrayList.add(obj);
            }
        }
        this.f30814f = arrayList;
    }

    @Override // p451h.p452k0.p461k.C7837h
    /* renamed from: c */
    public AbstractC7866c mo1028c(X509TrustManager x509TrustManager) {
        C7603l.m1980e(x509TrustManager, "trustManager");
        C7841b m1001a = C7841b.f30846b.m1001a(x509TrustManager);
        return m1001a != null ? m1001a : super.mo1028c(x509TrustManager);
    }

    @Override // p451h.p452k0.p461k.C7837h
    /* renamed from: e */
    public void mo1026e(SSLSocket sSLSocket, String str, List<? extends EnumC7641b0> list) {
        Object obj;
        C7603l.m1980e(sSLSocket, "sslSocket");
        C7603l.m1980e(list, "protocols");
        Iterator<T> it = this.f30814f.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (((AbstractC7859k) obj).mo979a(sSLSocket)) {
                break;
            }
        }
        AbstractC7859k abstractC7859k = (AbstractC7859k) obj;
        if (abstractC7859k != null) {
            abstractC7859k.mo976d(sSLSocket, str, list);
        }
    }

    @Override // p451h.p452k0.p461k.C7837h
    /* renamed from: h */
    public String mo1023h(SSLSocket sSLSocket) {
        Object obj;
        C7603l.m1980e(sSLSocket, "sslSocket");
        Iterator<T> it = this.f30814f.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (((AbstractC7859k) obj).mo979a(sSLSocket)) {
                break;
            }
        }
        AbstractC7859k abstractC7859k = (AbstractC7859k) obj;
        if (abstractC7859k != null) {
            return abstractC7859k.mo977c(sSLSocket);
        }
        return null;
    }

    @Override // p451h.p452k0.p461k.C7837h
    @SuppressLint({"NewApi"})
    /* renamed from: j */
    public boolean mo1021j(String str) {
        C7603l.m1980e(str, "hostname");
        return NetworkSecurityPolicy.getInstance().isCleartextTrafficPermitted(str);
    }
}
