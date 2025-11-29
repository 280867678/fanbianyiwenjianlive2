package p451h.p452k0.p461k.p462i;

import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import p426f.p440x.p442c.C7598g;
import p426f.p440x.p442c.C7603l;
import p451h.p452k0.p461k.C7837h;

/* renamed from: h.k0.k.i.l */
/* loaded from: classes2.dex */
public final class C7860l extends C7846f {

    /* renamed from: h */
    public static final C7861a f30871h = new C7861a(null);

    /* renamed from: i */
    private final Class<? super SSLSocketFactory> f30872i;

    /* renamed from: j */
    private final Class<?> f30873j;

    /* renamed from: h.k0.k.i.l$a */
    /* loaded from: classes2.dex */
    public static final class C7861a {
        private C7861a() {
        }

        public /* synthetic */ C7861a(C7598g c7598g) {
            this();
        }

        /* renamed from: b */
        public static /* synthetic */ AbstractC7859k m974b(C7861a c7861a, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = "com.android.org.conscrypt";
            }
            return c7861a.m975a(str);
        }

        /* renamed from: a */
        public final AbstractC7859k m975a(String str) {
            C7603l.m1980e(str, "packageName");
            try {
                Class<?> cls = Class.forName(str + ".OpenSSLSocketImpl");
                Class<?> cls2 = Class.forName(str + ".OpenSSLSocketFactoryImpl");
                Class<?> cls3 = Class.forName(str + ".SSLParametersImpl");
                C7603l.m1981d(cls3, "paramsClass");
                return new C7860l(cls, cls2, cls3);
            } catch (Exception e) {
                C7837h.f30844c.m1008g().m1020k("unable to load android socket classes", 5, e);
                return null;
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7860l(Class<? super SSLSocket> cls, Class<? super SSLSocketFactory> cls2, Class<?> cls3) {
        super(cls);
        C7603l.m1980e(cls, "sslSocketClass");
        C7603l.m1980e(cls2, "sslSocketFactoryClass");
        C7603l.m1980e(cls3, "paramClass");
        this.f30872i = cls2;
        this.f30873j = cls3;
    }
}
