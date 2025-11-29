package p448h.p449i0.p458k;

import android.annotation.SuppressLint;
import android.os.Build;
import android.security.NetworkSecurityPolicy;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.X509TrustManager;
import p423f.p427s.C7143l;
import p423f.p437x.p439c.C7229g;
import p423f.p437x.p439c.C7234l;
import p448h.EnumC7271b0;
import p448h.p449i0.p458k.p459i.AbstractC7484k;
import p448h.p449i0.p458k.p459i.C7464a;
import p448h.p449i0.p458k.p459i.C7466b;
import p448h.p449i0.p458k.p459i.C7471f;
import p448h.p449i0.p458k.p459i.C7474g;
import p448h.p449i0.p458k.p459i.C7479i;
import p448h.p449i0.p458k.p459i.C7482j;
import p448h.p449i0.p461m.AbstractC7491c;

/* renamed from: h.i0.k.a */
/* loaded from: classes2.dex */
public final class C7445a extends C7462h {

    /* renamed from: d */
    private static final boolean f27200d;

    /* renamed from: e */
    public static final C7446a f27201e = new C7446a(null);

    /* renamed from: f */
    private final List<AbstractC7484k> f27202f;

    /* renamed from: h.i0.k.a$a */
    /* loaded from: classes2.dex */
    public static final class C7446a {
        private C7446a() {
        }

        public /* synthetic */ C7446a(C7229g c7229g) {
            this();
        }

        /* renamed from: a */
        public final C7462h mo25732a() {
            if (mo25733b()) {
                return new C7445a();
            }
            return null;
        }

        /* renamed from: b */
        public final boolean mo25733b() {
            return C7445a.f27200d;
        }
    }

    static {
        f27200d = C7462h.f27232c.mo25767h() && Build.VERSION.SDK_INT >= 29;
    }

    public C7445a() {
        List m30489j;
        m30489j = C7143l.m30489j(C7464a.f27233a.mo25772a(), new C7482j(C7471f.f27242b.mo25784d()), new C7482j(C7479i.f27256b.mo25791a()), new C7482j(C7474g.f27250b.mo25787a()));
        ArrayList arrayList = new ArrayList();
        for (Object obj : m30489j) {
            if (((AbstractC7484k) obj).mo25769b()) {
                arrayList.add(obj);
            }
        }
        this.f27202f = arrayList;
    }

    @Override // p448h.p449i0.p458k.C7462h
    /* renamed from: c */
    public AbstractC7491c mo25728c(X509TrustManager x509TrustManager) {
        C7234l.m30617e(x509TrustManager, "trustManager");
        C7466b mo25777a = C7466b.f27234b.mo25777a(x509TrustManager);
        return mo25777a != null ? mo25777a : super.mo25728c(x509TrustManager);
    }

    @Override // p448h.p449i0.p458k.C7462h
    /* renamed from: e */
    public void mo25729e(SSLSocket sSLSocket, String str, List<? extends EnumC7271b0> list) {
        Object obj;
        C7234l.m30617e(sSLSocket, "sslSocket");
        C7234l.m30617e(list, "protocols");
        Iterator<T> it = this.f27202f.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (((AbstractC7484k) obj).mo25768a(sSLSocket)) {
                break;
            }
        }
        AbstractC7484k abstractC7484k = (AbstractC7484k) obj;
        if (abstractC7484k != null) {
            abstractC7484k.mo25771d(sSLSocket, str, list);
        }
    }

    @Override // p448h.p449i0.p458k.C7462h
    /* renamed from: h */
    public String mo25730h(SSLSocket sSLSocket) {
        Object obj;
        C7234l.m30617e(sSLSocket, "sslSocket");
        Iterator<T> it = this.f27202f.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (((AbstractC7484k) obj).mo25768a(sSLSocket)) {
                break;
            }
        }
        AbstractC7484k abstractC7484k = (AbstractC7484k) obj;
        if (abstractC7484k != null) {
            return abstractC7484k.mo25770c(sSLSocket);
        }
        return null;
    }

    @Override // p448h.p449i0.p458k.C7462h
    @SuppressLint({"NewApi"})
    /* renamed from: j */
    public boolean mo25731j(String str) {
        C7234l.m30617e(str, "hostname");
        return NetworkSecurityPolicy.getInstance().isCleartextTrafficPermitted(str);
    }
}
