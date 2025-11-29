package e.j0.k.i;

import d.j.b.c;
import d.j.b.d;
import e.b0;
import e.j0.k.b;
import e.j0.k.h;
import e.j0.k.i.j;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.List;
import javax.net.ssl.SSLSocket;

/* loaded from: classes.dex */
public class f implements k {

    /* renamed from: a  reason: collision with root package name */
    public final Method f3355a;

    /* renamed from: b  reason: collision with root package name */
    public final Method f3356b;

    /* renamed from: c  reason: collision with root package name */
    public final Method f3357c;

    /* renamed from: d  reason: collision with root package name */
    public final Method f3358d;

    /* renamed from: e  reason: collision with root package name */
    public final Class<? super SSLSocket> f3359e;

    /* renamed from: g  reason: collision with root package name */
    public static final a f3354g = new a(null);

    /* renamed from: f  reason: collision with root package name */
    public static final j.a f3353f = new e("com.google.android.gms.org.conscrypt");

    /* loaded from: classes.dex */
    public static final class a {
        public a(c cVar) {
        }
    }

    static {
        d.d("com.google.android.gms.org.conscrypt", "packageName");
    }

    public f(Class<? super SSLSocket> cls) {
        d.d(cls, "sslSocketClass");
        this.f3359e = cls;
        Method declaredMethod = cls.getDeclaredMethod("setUseSessionTickets", Boolean.TYPE);
        d.c(declaredMethod, "sslSocketClass.getDeclar…:class.javaPrimitiveType)");
        this.f3355a = declaredMethod;
        this.f3356b = cls.getMethod("setHostname", String.class);
        this.f3357c = cls.getMethod("getAlpnSelectedProtocol", new Class[0]);
        this.f3358d = cls.getMethod("setAlpnProtocols", byte[].class);
    }

    @Override // e.j0.k.i.k
    public boolean a(SSLSocket sSLSocket) {
        d.d(sSLSocket, "sslSocket");
        return this.f3359e.isInstance(sSLSocket);
    }

    @Override // e.j0.k.i.k
    public String b(SSLSocket sSLSocket) {
        d.d(sSLSocket, "sslSocket");
        if (!a(sSLSocket)) {
            return null;
        }
        try {
            byte[] bArr = (byte[]) this.f3357c.invoke(sSLSocket, new Object[0]);
            if (bArr == null) {
                return null;
            }
            Charset charset = StandardCharsets.UTF_8;
            d.c(charset, "StandardCharsets.UTF_8");
            return new String(bArr, charset);
        } catch (IllegalAccessException e2) {
            throw new AssertionError(e2);
        } catch (NullPointerException e3) {
            if (d.a(e3.getMessage(), "ssl == null")) {
                return null;
            }
            throw e3;
        } catch (InvocationTargetException e4) {
            throw new AssertionError(e4);
        }
    }

    @Override // e.j0.k.i.k
    public boolean c() {
        b.a aVar = b.f3319g;
        return b.f3318f;
    }

    @Override // e.j0.k.i.k
    public void d(SSLSocket sSLSocket, String str, List<? extends b0> list) {
        d.d(sSLSocket, "sslSocket");
        d.d(list, "protocols");
        if (a(sSLSocket)) {
            try {
                this.f3355a.invoke(sSLSocket, Boolean.TRUE);
                if (str != null) {
                    this.f3356b.invoke(sSLSocket, str);
                }
                this.f3358d.invoke(sSLSocket, h.f3345c.b(list));
            } catch (IllegalAccessException e2) {
                throw new AssertionError(e2);
            } catch (InvocationTargetException e3) {
                throw new AssertionError(e3);
            }
        }
    }
}
