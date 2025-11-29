package p446h.p447i0.p456k;

import android.annotation.SuppressLint;
import android.os.Build;
import android.security.NetworkSecurityPolicy;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.X509TrustManager;
import p421f.p425s.C7170l;
import p421f.p435x.p437c.C7256g;
import p421f.p435x.p437c.C7261l;
import p446h.EnumC7298b0;
import p446h.p447i0.p456k.p457i.AbstractC7511k;
import p446h.p447i0.p456k.p457i.C7491a;
import p446h.p447i0.p456k.p457i.C7493b;
import p446h.p447i0.p456k.p457i.C7498f;
import p446h.p447i0.p456k.p457i.C7501g;
import p446h.p447i0.p456k.p457i.C7506i;
import p446h.p447i0.p456k.p457i.C7509j;
import p446h.p447i0.p459m.AbstractC7518c;

/* renamed from: h.i0.k.a */
/* loaded from: classes2.dex */
public final class C7472a extends C7489h {

    /* renamed from: d */
    private static final boolean f30049d;

    /* renamed from: e */
    public static final C7473a f30050e = new C7473a(null);

    /* renamed from: f */
    private final List<AbstractC7511k> f30051f;

    /* renamed from: h.i0.k.a$a */
    /* loaded from: classes2.dex */
    public static final class C7473a {
        private C7473a() {
        }

        public /* synthetic */ C7473a(C7256g c7256g) {
            this();
        }

        /* renamed from: a */
        public final C7489h m951a() {
            if (m950b()) {
                return new C7472a();
            }
            return null;
        }

        /* renamed from: b */
        public final boolean m950b() {
            return C7472a.f30049d;
        }
    }

    static {
        f30049d = C7489h.f30081c.m907h() && Build.VERSION.SDK_INT >= 29;
    }

    public C7472a() {
        List m1977j;
        m1977j = C7170l.m1977j(C7491a.f30082a.m903a(), new C7509j(C7498f.f30091b.m890d()), new C7509j(C7506i.f30105b.m883a()), new C7509j(C7501g.f30099b.m888a()));
        ArrayList arrayList = new ArrayList();
        for (Object obj : m1977j) {
            if (((AbstractC7511k) obj).mo878b()) {
                arrayList.add(obj);
            }
        }
        this.f30051f = arrayList;
    }

    @Override // p446h.p447i0.p456k.C7489h
    /* renamed from: c */
    public AbstractC7518c mo928c(X509TrustManager x509TrustManager) {
        C7261l.m1863e(x509TrustManager, "trustManager");
        C7493b m901a = C7493b.f30083b.m901a(x509TrustManager);
        return m901a != null ? m901a : super.mo928c(x509TrustManager);
    }

    @Override // p446h.p447i0.p456k.C7489h
    /* renamed from: e */
    public void mo926e(SSLSocket sSLSocket, String str, List<? extends EnumC7298b0> list) {
        Object obj;
        C7261l.m1863e(sSLSocket, "sslSocket");
        C7261l.m1863e(list, "protocols");
        Iterator<T> it = this.f30051f.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (((AbstractC7511k) obj).mo879a(sSLSocket)) {
                break;
            }
        }
        AbstractC7511k abstractC7511k = (AbstractC7511k) obj;
        if (abstractC7511k != null) {
            abstractC7511k.mo876d(sSLSocket, str, list);
        }
    }

    @Override // p446h.p447i0.p456k.C7489h
    /* renamed from: h */
    public String mo923h(SSLSocket sSLSocket) {
        Object obj;
        C7261l.m1863e(sSLSocket, "sslSocket");
        Iterator<T> it = this.f30051f.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (((AbstractC7511k) obj).mo879a(sSLSocket)) {
                break;
            }
        }
        AbstractC7511k abstractC7511k = (AbstractC7511k) obj;
        if (abstractC7511k != null) {
            return abstractC7511k.mo877c(sSLSocket);
        }
        return null;
    }

    @Override // p446h.p447i0.p456k.C7489h
    @SuppressLint({"NewApi"})
    /* renamed from: j */
    public boolean mo921j(String str) {
        C7261l.m1863e(str, "hostname");
        return NetworkSecurityPolicy.getInstance().isCleartextTrafficPermitted(str);
    }
}
