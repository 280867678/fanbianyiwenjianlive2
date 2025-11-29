package com;

import arm.ek;
import arm.gk;
import arm.uj;
import java.net.Proxy;
import java.net.ProxySelector;
import java.security.GeneralSecurityException;
import java.security.KeyStore;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import javax.net.SocketFactory;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManager;
import javax.net.ssl.TrustManagerFactory;
import javax.net.ssl.X509TrustManager;

/* compiled from: ۖۖۖۢۢۢۖۢۢۖۢۖۖۢۢۢۖۢۖۢۖۢۢۖۢۖۖۖۢۖ */
/* renamed from: com.eA */
/* loaded from: classes6.dex */
public class C4547eA implements Cloneable {

    /* renamed from: A */
    public static final List<gk> f13220A = C8600oh.m42067a(EnumC5155fm.HTTP_2, EnumC5155fm.HTTP_1_1);

    /* renamed from: B */
    public static final List<uj> f13221B = C8600oh.m42067a(C11402qi.f39037f, C11402qi.f39038g);

    /* renamed from: a */
    public final C11479sF f13222a;

    /* renamed from: c */
    public final List<gk> f13224c;

    /* renamed from: d */
    public final List<uj> f13225d;

    /* renamed from: e */
    public final List<ek> f13226e;

    /* renamed from: f */
    public final List<ek> f13227f;

    /* renamed from: g */
    public final AbstractC2411ae f13228g;

    /* renamed from: h */
    public final ProxySelector f13229h;

    /* renamed from: i */
    public final AbstractC11467ru f13230i;

    /* renamed from: l */
    public final SocketFactory f13233l;

    /* renamed from: m */
    public final SSLSocketFactory f13234m;

    /* renamed from: n */
    public final AbstractC7610hu f13235n;

    /* renamed from: o */
    public final HostnameVerifier f13236o;

    /* renamed from: p */
    public final C8563nx f13237p;

    /* renamed from: q */
    public final AbstractC7716jI f13238q;

    /* renamed from: r */
    public final AbstractC7716jI f13239r;

    /* renamed from: s */
    public final C8586oT f13240s;

    /* renamed from: t */
    public final AbstractC12075ta f13241t;

    /* renamed from: u */
    public final boolean f13242u;

    /* renamed from: v */
    public final boolean f13243v;

    /* renamed from: w */
    public final boolean f13244w;

    /* renamed from: x */
    public final int f13245x;

    /* renamed from: y */
    public final int f13246y;

    /* renamed from: z */
    public final int f13247z;

    /* renamed from: b */
    public final Proxy f13223b = null;

    /* renamed from: j */
    public final C8026kw f13231j = null;

    /* renamed from: k */
    public final AbstractC11480sG f13232k = null;

    static {
        AbstractC4656ey.f13552a = new C4657ez();
    }

    public C4547eA() {
        boolean z;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        C11479sF sFVar = new C11479sF();
        List<gk> list = f13220A;
        List<uj> list2 = f13221B;
        C2412af afVar = new C2412af(AbstractC12068tK.f40983a);
        ProxySelector proxySelector = ProxySelector.getDefault();
        AbstractC11467ru ruVar = AbstractC11467ru.f39219a;
        SocketFactory socketFactory = SocketFactory.getDefault();
        C8604ol olVar = C8604ol.f27745a;
        C8563nx nxVar = C8563nx.f27619c;
        AbstractC7716jI jIVar = AbstractC7716jI.f25659a;
        C8586oT oTVar = new C8586oT();
        AbstractC12075ta taVar = AbstractC12075ta.f40991a;
        this.f13222a = sFVar;
        AbstractC7610hu huVar = null;
        this.f13224c = list;
        this.f13225d = list2;
        this.f13226e = C8600oh.m42068a(arrayList);
        this.f13227f = C8600oh.m42068a(arrayList2);
        this.f13228g = afVar;
        this.f13229h = proxySelector;
        this.f13230i = ruVar;
        this.f13233l = socketFactory;
        Iterator<uj> it2 = this.f13225d.iterator();
        loop0: while (true) {
            z = false;
            while (it2.hasNext()) {
                z = (z || it2.next().f39039a) ? true : z;
            }
        }
        if (!z) {
            this.f13234m = null;
        } else {
            try {
                TrustManagerFactory trustManagerFactory = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
                trustManagerFactory.init((KeyStore) null);
                TrustManager[] trustManagers = trustManagerFactory.getTrustManagers();
                if (trustManagers.length != 1 || !(trustManagers[0] instanceof X509TrustManager)) {
                    throw new IllegalStateException("Unexpected default trust managers:" + Arrays.toString(trustManagers));
                }
                X509TrustManager x509TrustManager = (X509TrustManager) trustManagers[0];
                try {
                    SSLContext sSLContext = SSLContext.getInstance("TLS");
                    sSLContext.init(null, new TrustManager[]{x509TrustManager}, null);
                    this.f13234m = sSLContext.getSocketFactory();
                    huVar = C7631hx.f25459a.mo44264a(x509TrustManager);
                } catch (GeneralSecurityException unused) {
                    throw new AssertionError();
                }
            } catch (GeneralSecurityException unused2) {
                throw new AssertionError();
            }
        }
        this.f13235n = huVar;
        this.f13236o = olVar;
        this.f13237p = !C8600oh.m42078a(nxVar.f27621b, huVar) ? new C8563nx(nxVar.f27620a, huVar) : nxVar;
        this.f13238q = jIVar;
        this.f13239r = jIVar;
        this.f13240s = oTVar;
        this.f13241t = taVar;
        this.f13242u = true;
        this.f13243v = true;
        this.f13244w = true;
        this.f13245x = 10000;
        this.f13246y = 10000;
        this.f13247z = 10000;
    }
}
