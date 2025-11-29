package p446h.p447i0.p456k.p457i;

import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import p421f.p435x.p437c.C7256g;
import p421f.p435x.p437c.C7261l;
import p446h.p447i0.p456k.C7489h;

/* renamed from: h.i0.k.i.l */
/* loaded from: classes2.dex */
public final class C7512l extends C7498f {

    /* renamed from: h */
    public static final C7513a f30108h = new C7513a(null);

    /* renamed from: i */
    private final Class<? super SSLSocketFactory> f30109i;

    /* renamed from: j */
    private final Class<?> f30110j;

    /* renamed from: h.i0.k.i.l$a */
    /* loaded from: classes2.dex */
    public static final class C7513a {
        private C7513a() {
        }

        public /* synthetic */ C7513a(C7256g c7256g) {
            this();
        }

        /* renamed from: b */
        public static /* synthetic */ AbstractC7511k m874b(C7513a c7513a, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = "com.android.org.conscrypt";
            }
            return c7513a.m875a(str);
        }

        /* renamed from: a */
        public final AbstractC7511k m875a(String str) {
            C7261l.m1863e(str, "packageName");
            try {
                Class<?> cls = Class.forName(str + ".OpenSSLSocketImpl");
                Class<?> cls2 = Class.forName(str + ".OpenSSLSocketFactoryImpl");
                Class<?> cls3 = Class.forName(str + ".SSLParametersImpl");
                C7261l.m1864d(cls3, "paramsClass");
                return new C7512l(cls, cls2, cls3);
            } catch (Exception e) {
                C7489h.f30081c.m908g().m920k("unable to load android socket classes", 5, e);
                return null;
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7512l(Class<? super SSLSocket> cls, Class<? super SSLSocketFactory> cls2, Class<?> cls3) {
        super(cls);
        C7261l.m1863e(cls, "sslSocketClass");
        C7261l.m1863e(cls2, "sslSocketFactoryClass");
        C7261l.m1863e(cls3, "paramClass");
        this.f30109i = cls2;
        this.f30110j = cls3;
    }
}
