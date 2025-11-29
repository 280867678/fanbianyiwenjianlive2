package p448h.p449i0.p458k.p459i;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.List;
import javax.net.ssl.SSLSocket;
import p423f.p426c0.C7095p;
import p423f.p437x.p439c.C7229g;
import p423f.p437x.p439c.C7234l;
import p448h.EnumC7271b0;
import p448h.p449i0.p458k.C7447b;
import p448h.p449i0.p458k.C7462h;
import p448h.p449i0.p458k.p459i.C7482j;

/* renamed from: h.i0.k.i.f */
/* loaded from: classes2.dex */
public class C7471f implements AbstractC7484k {

    /* renamed from: a */
    private static final C7482j.AbstractC7483a f27241a;

    /* renamed from: b */
    public static final C7472a f27242b;

    /* renamed from: c */
    private final Method f27243c;

    /* renamed from: d */
    private final Method f27244d;

    /* renamed from: e */
    private final Method f27245e;

    /* renamed from: f */
    private final Method f27246f;

    /* renamed from: g */
    private final Class<? super SSLSocket> f27247g;

    /* renamed from: h.i0.k.i.f$a */
    /* loaded from: classes2.dex */
    public static final class C7472a {

        /* renamed from: h.i0.k.i.f$a$a */
        /* loaded from: classes2.dex */
        public static final class C7473a implements C7482j.AbstractC7483a {

            /* renamed from: a */
            final /* synthetic */ String f27248a;

            C7473a(String str) {
                this.f27248a = str;
            }

            @Override // p448h.p449i0.p458k.p459i.C7482j.AbstractC7483a
            /* renamed from: a */
            public boolean mo25785a(SSLSocket sSLSocket) {
                boolean m30328z;
                C7234l.m30617e(sSLSocket, "sslSocket");
                String name = sSLSocket.getClass().getName();
                C7234l.m30616d(name, "sslSocket.javaClass.name");
                m30328z = C7095p.m30328z(name, this.f27248a + '.', false, 2, null);
                return m30328z;
            }

            @Override // p448h.p449i0.p458k.p459i.C7482j.AbstractC7483a
            /* renamed from: b */
            public AbstractC7484k mo25786b(SSLSocket sSLSocket) {
                C7234l.m30617e(sSLSocket, "sslSocket");
                return C7471f.f27242b.m31753b(sSLSocket.getClass());
            }
        }

        private C7472a() {
        }

        public /* synthetic */ C7472a(C7229g c7229g) {
            this();
        }

        /* renamed from: b */
        public final C7471f m31753b(Class<? super SSLSocket> cls) {
            Class<? super SSLSocket> cls2 = cls;
            while (cls2 != null && (!C7234l.m30613a(cls2.getSimpleName(), "OpenSSLSocketImpl"))) {
                cls2 = cls2.getSuperclass();
                if (cls2 == null) {
                    throw new AssertionError("No OpenSSLSocketImpl superclass of socket of type " + cls);
                }
            }
            C7234l.m30615c(cls2);
            return new C7471f(cls2);
        }

        /* renamed from: c */
        public final C7482j.AbstractC7483a mo25783c(String str) {
            C7234l.m30617e(str, "packageName");
            return new C7473a(str);
        }

        /* renamed from: d */
        public final C7482j.AbstractC7483a mo25784d() {
            return C7471f.f27241a;
        }
    }

    static {
        C7472a c7472a = new C7472a(null);
        f27242b = c7472a;
        f27241a = c7472a.mo25783c("com.google.android.gms.org.conscrypt");
    }

    public C7471f(Class<? super SSLSocket> cls) {
        C7234l.m30617e(cls, "sslSocketClass");
        this.f27247g = cls;
        Method declaredMethod = cls.getDeclaredMethod("setUseSessionTickets", Boolean.TYPE);
        C7234l.m30616d(declaredMethod, "sslSocketClass.getDeclar…:class.javaPrimitiveType)");
        this.f27243c = declaredMethod;
        this.f27244d = cls.getMethod("setHostname", String.class);
        this.f27245e = cls.getMethod("getAlpnSelectedProtocol", new Class[0]);
        this.f27246f = cls.getMethod("setAlpnProtocols", byte[].class);
    }

    @Override // p448h.p449i0.p458k.p459i.AbstractC7484k
    /* renamed from: a */
    public boolean mo25768a(SSLSocket sSLSocket) {
        C7234l.m30617e(sSLSocket, "sslSocket");
        return this.f27247g.isInstance(sSLSocket);
    }

    @Override // p448h.p449i0.p458k.p459i.AbstractC7484k
    /* renamed from: b */
    public boolean mo25769b() {
        return C7447b.f27204e.mo25739b();
    }

    @Override // p448h.p449i0.p458k.p459i.AbstractC7484k
    /* renamed from: c */
    public String mo25770c(SSLSocket sSLSocket) {
        C7234l.m30617e(sSLSocket, "sslSocket");
        if (!mo25768a(sSLSocket)) {
            return null;
        }
        try {
            byte[] bArr = (byte[]) this.f27245e.invoke(sSLSocket, new Object[0]);
            if (bArr == null) {
                return null;
            }
            Charset charset = StandardCharsets.UTF_8;
            C7234l.m30616d(charset, "StandardCharsets.UTF_8");
            return new String(bArr, charset);
        } catch (IllegalAccessException e) {
            throw new AssertionError(e);
        } catch (NullPointerException e2) {
            if (!C7234l.m30613a(e2.getMessage(), "ssl == null")) {
                throw e2;
            }
            return null;
        } catch (InvocationTargetException e3) {
            throw new AssertionError(e3);
        }
    }

    @Override // p448h.p449i0.p458k.p459i.AbstractC7484k
    /* renamed from: d */
    public void mo25771d(SSLSocket sSLSocket, String str, List<? extends EnumC7271b0> list) {
        C7234l.m30617e(sSLSocket, "sslSocket");
        C7234l.m30617e(list, "protocols");
        if (mo25768a(sSLSocket)) {
            try {
                this.f27243c.invoke(sSLSocket, Boolean.TRUE);
                if (str != null) {
                    this.f27244d.invoke(sSLSocket, str);
                }
                this.f27246f.invoke(sSLSocket, C7462h.f27232c.mo25765c(list));
            } catch (IllegalAccessException e) {
                throw new AssertionError(e);
            } catch (InvocationTargetException e2) {
                throw new AssertionError(e2);
            }
        }
    }
}
