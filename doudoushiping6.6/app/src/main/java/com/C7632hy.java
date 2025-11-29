package com;

import android.util.Log;
import arm.gk;
import arm.mm;
import com.alipay.sdk.app.OpenAuthTask;
import java.io.EOFException;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.security.cert.X509Certificate;
import java.util.List;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.X509TrustManager;

/* compiled from: ۖۖۖۢۖۖۖۖۢۢۖۖۖۢۢۖۢۖۖۢۢۢۖۢۖۢۢۢۢۢ */
/* renamed from: com.hy */
/* loaded from: classes6.dex */
public class C7632hy extends C7631hx {

    /* renamed from: c */
    public final mm<Socket> f25461c;

    /* renamed from: d */
    public final mm<Socket> f25462d;

    /* renamed from: e */
    public final mm<Socket> f25463e;

    /* renamed from: f */
    public final mm<Socket> f25464f;

    /* renamed from: g */
    public final C7630hw f25465g;

    public C7632hy(Class<?> cls, mm<Socket> mmVar, mm<Socket> mmVar2, mm<Socket> mmVar3, mm<Socket> mmVar4) {
        Method method;
        Method method2;
        Method method3 = null;
        try {
            Class<?> cls2 = Class.forName("dalvik.system.CloseGuard");
            method3 = cls2.getMethod("get", new Class[0]);
            method = cls2.getMethod("open", String.class);
            method2 = cls2.getMethod("warnIfOpen", new Class[0]);
        } catch (Exception unused) {
            method2 = null;
            method = null;
        }
        this.f25465g = new C7630hw(method3, method, method2);
        this.f25461c = mmVar;
        this.f25462d = mmVar2;
        this.f25463e = mmVar3;
        this.f25464f = mmVar4;
    }

    /* renamed from: a */
    public static C7631hx m44269a() {
        Class<?> cls;
        C7720jM jMVar;
        C7720jM jMVar2;
        try {
            try {
                cls = Class.forName("com.android.org.conscrypt.SSLParametersImpl");
            } catch (ClassNotFoundException unused) {
                return null;
            }
        } catch (ClassNotFoundException unused2) {
            cls = Class.forName("org.apache.harmony.xnet.provider.jsse.SSLParametersImpl");
        }
        Class<?> cls2 = cls;
        C7720jM jMVar3 = new C7720jM(null, "setUseSessionTickets", Boolean.TYPE);
        C7720jM jMVar4 = new C7720jM(null, "setHostname", String.class);
        try {
            Class.forName("android.net.Network");
            jMVar2 = new C7720jM(byte[].class, "getAlpnSelectedProtocol", new Class[0]);
        } catch (ClassNotFoundException unused3) {
            jMVar2 = null;
        }
        try {
            jMVar = new C7720jM(null, "setAlpnProtocols", byte[].class);
        } catch (ClassNotFoundException unused4) {
            jMVar = null;
            return new C7632hy(cls2, jMVar3, jMVar4, jMVar2, jMVar);
        }
        return new C7632hy(cls2, jMVar3, jMVar4, jMVar2, jMVar);
    }

    @Override // com.C7631hx
    /* renamed from: a */
    public AbstractC7610hu mo44264a(X509TrustManager x509TrustManager) {
        try {
            Class<?> cls = Class.forName("android.net.http.X509TrustManagerExtensions");
            return new C7629hv(cls.getConstructor(X509TrustManager.class).newInstance(x509TrustManager), cls.getMethod("checkServerTrusted", X509Certificate[].class, String.class, String.class));
        } catch (Exception unused) {
            return super.mo44264a(x509TrustManager);
        }
    }

    @Override // com.C7631hx
    /* renamed from: a */
    public void mo44268a(int i, String str, Throwable th) {
        int min;
        int i2 = 5;
        if (i != 5) {
            i2 = 3;
        }
        if (th != null) {
            str = str + '\n' + Log.getStackTraceString(th);
        }
        int i3 = 0;
        int length = str.length();
        while (i3 < length) {
            int indexOf = str.indexOf(10, i3);
            if (indexOf == -1) {
                indexOf = length;
            }
            while (true) {
                min = Math.min(indexOf, i3 + OpenAuthTask.f5402d);
                Log.println(i2, "OkHttp", str.substring(i3, min));
                if (min >= indexOf) {
                    break;
                }
                i3 = min;
            }
            i3 = min + 1;
        }
    }

    @Override // com.C7631hx
    /* renamed from: a */
    public void mo44265a(Socket socket, InetSocketAddress inetSocketAddress, int i) {
        try {
            socket.connect(inetSocketAddress, i);
        } catch (AssertionError e) {
            if (C8600oh.m42079a(e)) {
                throw new IOException(e);
            }
            throw e;
        } catch (SecurityException e2) {
            IOException iOException = new IOException("Exception in connect");
            iOException.initCause(e2);
            throw iOException;
        }
    }

    @Override // com.C7631hx
    /* renamed from: a */
    public void mo43709a(SSLSocket sSLSocket, String str, List<gk> list) {
        if (str != null) {
            this.f25461c.m44011b(sSLSocket, true);
            this.f25462d.m44011b(sSLSocket, str);
        }
        mm<Socket> mmVar = this.f25464f;
        if (mmVar != null) {
            if (mmVar.m44013a(sSLSocket.getClass()) != null) {
                Object[] objArr = new Object[1];
                C13445tf tfVar = new C13445tf();
                int size = list.size();
                for (int i = 0; i < size; i++) {
                    EnumC5155fm fmVar = list.get(i);
                    if (fmVar != EnumC5155fm.HTTP_1_0) {
                        tfVar.writeByte(fmVar.toString().length());
                        tfVar.mo26147a(fmVar.toString());
                    }
                }
                try {
                    objArr[0] = tfVar.mo26135d(tfVar.f47023b);
                    this.f25464f.m44010c(sSLSocket, objArr);
                } catch (EOFException e) {
                    throw new AssertionError(e);
                }
            }
        }
    }

    @Override // com.C7631hx
    /* renamed from: b */
    public String mo43708b(SSLSocket sSLSocket) {
        byte[] bArr;
        mm<Socket> mmVar = this.f25463e;
        if (mmVar == null) {
            return null;
        }
        if ((mmVar.m44013a(sSLSocket.getClass()) != null) && (bArr = (byte[]) this.f25463e.m44010c(sSLSocket, new Object[0])) != null) {
            return new String(bArr, C8600oh.f27722d);
        }
        return null;
    }

    @Override // com.C7631hx
    /* renamed from: b */
    public boolean mo44263b(String str) {
        try {
            Class<?> cls = Class.forName("android.security.NetworkSecurityPolicy");
            return ((Boolean) cls.getMethod("isCleartextTrafficPermitted", String.class).invoke(cls.getMethod("getInstance", new Class[0]).invoke(null, new Object[0]), str)).booleanValue();
        } catch (ClassNotFoundException | NoSuchMethodException unused) {
            return true;
        } catch (IllegalAccessException | IllegalArgumentException | InvocationTargetException unused2) {
            throw new AssertionError();
        }
    }

    @Override // com.C7631hx
    /* renamed from: a */
    public Object mo44267a(String str) {
        C7630hw hwVar = this.f25465g;
        Method method = hwVar.f25456a;
        if (method == null) {
            return null;
        }
        try {
            Object invoke = method.invoke(null, new Object[0]);
            hwVar.f25457b.invoke(invoke, str);
            return invoke;
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // com.C7631hx
    /* renamed from: a */
    public void mo44266a(String str, Object obj) {
        C7630hw hwVar = this.f25465g;
        if (hwVar != null) {
            boolean z = false;
            if (obj != null) {
                try {
                    hwVar.f25458c.invoke(obj, new Object[0]);
                    z = true;
                } catch (Exception unused) {
                }
            }
            if (!z) {
                mo44268a(5, str, (Throwable) null);
                return;
            }
            return;
        }
        throw null;
    }
}
