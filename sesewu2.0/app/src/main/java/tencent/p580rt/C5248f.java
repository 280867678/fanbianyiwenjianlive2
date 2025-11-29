package tencent.p580rt;

import com.umeng.analytics.pro.UContent;
import java.lang.reflect.Field;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.annotation.Nullable;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;
import tencent.p332jt.Protocol;
import tencent.p583s1.outline;
import tencent.p642tt.BasicCertificateChainCleaner;
import tencent.p642tt.BasicTrustRootIndex;
import tencent.p642tt.CertificateChainCleaner;
import tencent.p642tt.TrustRootIndex;
import tencent.p704vt.C5969f;

/* compiled from: Platform.java */
/* renamed from: tencent.rt.f */
/* loaded from: classes.dex */
public class C5248f {

    /* renamed from: a */
    public static final C5248f f20090a;

    /* renamed from: b */
    public static final Logger f20091b;

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0092, code lost:
        if (r0 != null) goto L25;
     */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0029  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0127  */
    static {
        /*
            Method dump skipped, instructions count: 316
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p580rt.C5248f.<clinit>():void");
    }

    /* renamed from: b */
    public static List<String> m3690b(List<Protocol> list) {
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i = 0; i < size; i++) {
            Protocol b0Var = list.get(i);
            if (b0Var != Protocol.HTTP_1_0) {
                arrayList.add(b0Var.toString());
            }
        }
        return arrayList;
    }

    /* renamed from: e */
    public static byte[] m3687e(List<Protocol> list) {
        C5969f fVar = new C5969f();
        int size = list.size();
        for (int i = 0; i < size; i++) {
            Protocol b0Var = list.get(i);
            if (b0Var != Protocol.HTTP_1_0) {
                fVar.m2112y0(b0Var.toString().length());
                fVar.m2133E0(b0Var.toString());
            }
        }
        return fVar.mo2065w();
    }

    /* renamed from: l */
    public static boolean m3680l() {
        return "Dalvik".equals(System.getProperty("java.vm.name"));
    }

    @Nullable
    /* renamed from: p */
    public static <T> T m3676p(Object obj, Class<T> cls, String str) {
        Object p;
        for (Class<?> cls2 = obj.getClass(); cls2 != Object.class; cls2 = cls2.getSuperclass()) {
            try {
                Field declaredField = cls2.getDeclaredField(str);
                declaredField.setAccessible(true);
                Object obj2 = declaredField.get(obj);
                if (!cls.isInstance(obj2)) {
                    return null;
                }
                return cls.cast(obj2);
            } catch (IllegalAccessException unused) {
                throw new AssertionError();
            } catch (NoSuchFieldException unused2) {
            }
        }
        if (str.equals("delegate") || (p = m3676p(obj, Object.class, "delegate")) == null) {
            return null;
        }
        return (T) m3676p(p, cls, str);
    }

    /* renamed from: a */
    public void mo3691a(SSLSocket sSLSocket) {
    }

    /* renamed from: c */
    public CertificateChainCleaner mo3689c(X509TrustManager x509TrustManager) {
        return new BasicCertificateChainCleaner(mo3688d(x509TrustManager));
    }

    /* renamed from: d */
    public TrustRootIndex mo3688d(X509TrustManager x509TrustManager) {
        return new BasicTrustRootIndex(x509TrustManager.getAcceptedIssuers());
    }

    /* renamed from: f */
    public void mo3686f(SSLSocketFactory sSLSocketFactory) {
    }

    /* renamed from: g */
    public void mo3685g(SSLSocket sSLSocket, @Nullable String str, List<Protocol> list) {
    }

    /* renamed from: h */
    public void mo3684h(Socket socket, InetSocketAddress inetSocketAddress, int i) {
        socket.connect(inetSocketAddress, i);
    }

    /* renamed from: i */
    public SSLContext mo3683i() {
        try {
            return SSLContext.getInstance("TLS");
        } catch (NoSuchAlgorithmException e) {
            throw new IllegalStateException("No TLS provider", e);
        }
    }

    @Nullable
    /* renamed from: j */
    public String mo3682j(SSLSocket sSLSocket) {
        return null;
    }

    @Nullable
    /* renamed from: k */
    public Object mo3681k(String str) {
        if (f20091b.isLoggable(Level.FINE)) {
            return new Throwable(str);
        }
        return null;
    }

    /* renamed from: m */
    public boolean mo3679m(String str) {
        return true;
    }

    /* renamed from: n */
    public void mo3678n(int i, String str, @Nullable Throwable th) {
        f20091b.log(i == 5 ? Level.WARNING : Level.INFO, str, th);
    }

    /* renamed from: o */
    public void mo3677o(String str, Object obj) {
        if (obj == null) {
            str = outline.m3662D(str, " To see where this was allocated, set the OkHttpClient logger level to FINE: Logger.getLogger(OkHttpClient.class.getName()).setLevel(Level.FINE);");
        }
        mo3678n(5, str, (Throwable) obj);
    }

    @Nullable
    /* renamed from: q */
    public X509TrustManager mo3675q(SSLSocketFactory sSLSocketFactory) {
        try {
            Object p = m3676p(sSLSocketFactory, Class.forName("sun.security.ssl.SSLContextImpl"), UContent.f3484Q);
            if (p == null) {
                return null;
            }
            return (X509TrustManager) m3676p(p, X509TrustManager.class, "trustManager");
        } catch (ClassNotFoundException unused) {
            return null;
        }
    }

    public String toString() {
        return getClass().getSimpleName();
    }
}
