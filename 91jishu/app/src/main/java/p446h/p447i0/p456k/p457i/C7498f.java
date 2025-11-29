package p446h.p447i0.p456k.p457i;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.List;
import javax.net.ssl.SSLSocket;
import p421f.p424c0.C7122p;
import p421f.p435x.p437c.C7256g;
import p421f.p435x.p437c.C7261l;
import p446h.EnumC7298b0;
import p446h.p447i0.p456k.C7474b;
import p446h.p447i0.p456k.C7489h;
import p446h.p447i0.p456k.p457i.C7509j;

/* renamed from: h.i0.k.i.f */
/* loaded from: classes2.dex */
public class C7498f implements AbstractC7511k {

    /* renamed from: a */
    private static final C7509j.AbstractC7510a f30090a;

    /* renamed from: b */
    public static final C7499a f30091b;

    /* renamed from: c */
    private final Method f30092c;

    /* renamed from: d */
    private final Method f30093d;

    /* renamed from: e */
    private final Method f30094e;

    /* renamed from: f */
    private final Method f30095f;

    /* renamed from: g */
    private final Class<? super SSLSocket> f30096g;

    /* renamed from: h.i0.k.i.f$a */
    /* loaded from: classes2.dex */
    public static final class C7499a {

        /* renamed from: h.i0.k.i.f$a$a */
        /* loaded from: classes2.dex */
        public static final class C7500a implements C7509j.AbstractC7510a {

            /* renamed from: a */
            final /* synthetic */ String f30097a;

            C7500a(String str) {
                this.f30097a = str;
            }

            @Override // p446h.p447i0.p456k.p457i.C7509j.AbstractC7510a
            /* renamed from: a */
            public boolean mo881a(SSLSocket sSLSocket) {
                boolean m2132z;
                C7261l.m1863e(sSLSocket, "sslSocket");
                String name = sSLSocket.getClass().getName();
                C7261l.m1864d(name, "sslSocket.javaClass.name");
                m2132z = C7122p.m2132z(name, this.f30097a + '.', false, 2, null);
                return m2132z;
            }

            @Override // p446h.p447i0.p456k.p457i.C7509j.AbstractC7510a
            /* renamed from: b */
            public AbstractC7511k mo880b(SSLSocket sSLSocket) {
                C7261l.m1863e(sSLSocket, "sslSocket");
                return C7498f.f30091b.m892b(sSLSocket.getClass());
            }
        }

        private C7499a() {
        }

        public /* synthetic */ C7499a(C7256g c7256g) {
            this();
        }

        /* renamed from: b */
        public final C7498f m892b(Class<? super SSLSocket> cls) {
            Class<? super SSLSocket> cls2 = cls;
            while (cls2 != null && (!C7261l.m1867a(cls2.getSimpleName(), "OpenSSLSocketImpl"))) {
                cls2 = cls2.getSuperclass();
                if (cls2 == null) {
                    throw new AssertionError("No OpenSSLSocketImpl superclass of socket of type " + cls);
                }
            }
            C7261l.m1865c(cls2);
            return new C7498f(cls2);
        }

        /* renamed from: c */
        public final C7509j.AbstractC7510a m891c(String str) {
            C7261l.m1863e(str, "packageName");
            return new C7500a(str);
        }

        /* renamed from: d */
        public final C7509j.AbstractC7510a m890d() {
            return C7498f.f30090a;
        }
    }

    static {
        C7499a c7499a = new C7499a(null);
        f30091b = c7499a;
        f30090a = c7499a.m891c("com.google.android.gms.org.conscrypt");
    }

    public C7498f(Class<? super SSLSocket> cls) {
        C7261l.m1863e(cls, "sslSocketClass");
        this.f30096g = cls;
        Method declaredMethod = cls.getDeclaredMethod("setUseSessionTickets", Boolean.TYPE);
        C7261l.m1864d(declaredMethod, "sslSocketClass.getDeclar…:class.javaPrimitiveType)");
        this.f30092c = declaredMethod;
        this.f30093d = cls.getMethod("setHostname", String.class);
        this.f30094e = cls.getMethod("getAlpnSelectedProtocol", new Class[0]);
        this.f30095f = cls.getMethod("setAlpnProtocols", byte[].class);
    }

    @Override // p446h.p447i0.p456k.p457i.AbstractC7511k
    /* renamed from: a */
    public boolean mo879a(SSLSocket sSLSocket) {
        C7261l.m1863e(sSLSocket, "sslSocket");
        return this.f30096g.isInstance(sSLSocket);
    }

    @Override // p446h.p447i0.p456k.p457i.AbstractC7511k
    /* renamed from: b */
    public boolean mo878b() {
        return C7474b.f30053e.m947b();
    }

    @Override // p446h.p447i0.p456k.p457i.AbstractC7511k
    /* renamed from: c */
    public String mo877c(SSLSocket sSLSocket) {
        C7261l.m1863e(sSLSocket, "sslSocket");
        if (!mo879a(sSLSocket)) {
            return null;
        }
        try {
            byte[] bArr = (byte[]) this.f30094e.invoke(sSLSocket, new Object[0]);
            if (bArr == null) {
                return null;
            }
            Charset charset = StandardCharsets.UTF_8;
            C7261l.m1864d(charset, "StandardCharsets.UTF_8");
            return new String(bArr, charset);
        } catch (IllegalAccessException e) {
            throw new AssertionError(e);
        } catch (NullPointerException e2) {
            if (!C7261l.m1867a(e2.getMessage(), "ssl == null")) {
                throw e2;
            }
            return null;
        } catch (InvocationTargetException e3) {
            throw new AssertionError(e3);
        }
    }

    @Override // p446h.p447i0.p456k.p457i.AbstractC7511k
    /* renamed from: d */
    public void mo876d(SSLSocket sSLSocket, String str, List<? extends EnumC7298b0> list) {
        C7261l.m1863e(sSLSocket, "sslSocket");
        C7261l.m1863e(list, "protocols");
        if (mo879a(sSLSocket)) {
            try {
                this.f30092c.invoke(sSLSocket, Boolean.TRUE);
                if (str != null) {
                    this.f30093d.invoke(sSLSocket, str);
                }
                this.f30095f.invoke(sSLSocket, C7489h.f30081c.m912c(list));
            } catch (IllegalAccessException e) {
                throw new AssertionError(e);
            } catch (InvocationTargetException e2) {
                throw new AssertionError(e2);
            }
        }
    }
}
