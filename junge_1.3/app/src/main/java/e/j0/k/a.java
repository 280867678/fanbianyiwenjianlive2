package e.j0.k;

import android.annotation.SuppressLint;
import android.net.http.X509TrustManagerExtensions;
import android.os.Build;
import android.security.NetworkSecurityPolicy;
import d.g.e;
import d.j.b.d;
import e.b0;
import e.j0.k.i.b;
import e.j0.k.i.f;
import e.j0.k.i.g;
import e.j0.k.i.i;
import e.j0.k.i.j;
import e.j0.k.i.k;
import e.j0.m.c;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.X509TrustManager;

/* loaded from: classes.dex */
public final class a extends h {

    /* renamed from: e  reason: collision with root package name */
    public static final boolean f3315e;

    /* renamed from: f  reason: collision with root package name */
    public static final a f3316f = null;

    /* renamed from: d  reason: collision with root package name */
    public final List<k> f3317d;

    static {
        f3315e = h.f3345c.c() && Build.VERSION.SDK_INT >= 29;
    }

    public a() {
        k[] kVarArr = new k[4];
        kVarArr[0] = d.a("Dalvik", System.getProperty("java.vm.name")) && Build.VERSION.SDK_INT >= 29 ? new e.j0.k.i.a() : null;
        f.a aVar = f.f3354g;
        kVarArr[1] = new j(f.f3353f);
        kVarArr[2] = new j(i.f3364a);
        kVarArr[3] = new j(g.f3360a);
        List g2 = e.g(kVarArr);
        ArrayList arrayList = new ArrayList();
        Iterator it = ((ArrayList) g2).iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (((k) next).c()) {
                arrayList.add(next);
            }
        }
        this.f3317d = arrayList;
    }

    @Override // e.j0.k.h
    public c b(X509TrustManager x509TrustManager) {
        X509TrustManagerExtensions x509TrustManagerExtensions;
        d.d(x509TrustManager, "trustManager");
        d.d(x509TrustManager, "trustManager");
        b bVar = null;
        try {
            x509TrustManagerExtensions = new X509TrustManagerExtensions(x509TrustManager);
        } catch (IllegalArgumentException unused) {
            x509TrustManagerExtensions = null;
        }
        if (x509TrustManagerExtensions != null) {
            bVar = new b(x509TrustManager, x509TrustManagerExtensions);
        }
        return bVar != null ? bVar : super.b(x509TrustManager);
    }

    @Override // e.j0.k.h
    public void d(SSLSocket sSLSocket, String str, List<? extends b0> list) {
        Object obj;
        d.d(sSLSocket, "sslSocket");
        d.d(list, "protocols");
        Iterator<T> it = this.f3317d.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (((k) obj).a(sSLSocket)) {
                break;
            }
        }
        k kVar = (k) obj;
        if (kVar != null) {
            kVar.d(sSLSocket, str, list);
        }
    }

    @Override // e.j0.k.h
    public String f(SSLSocket sSLSocket) {
        Object obj;
        d.d(sSLSocket, "sslSocket");
        Iterator<T> it = this.f3317d.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (((k) obj).a(sSLSocket)) {
                break;
            }
        }
        k kVar = (k) obj;
        if (kVar != null) {
            return kVar.b(sSLSocket);
        }
        return null;
    }

    @Override // e.j0.k.h
    @SuppressLint({"NewApi"})
    public boolean h(String str) {
        d.d(str, "hostname");
        return NetworkSecurityPolicy.getInstance().isCleartextTrafficPermitted(str);
    }
}
