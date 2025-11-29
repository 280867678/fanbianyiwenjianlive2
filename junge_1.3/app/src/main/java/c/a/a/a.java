package c.a.a;

import android.content.Context;
import android.net.http.SslError;
import android.util.Log;
import android.webkit.SslErrorHandler;
import android.webkit.WebView;
import de.robv.android.xposed.IXposedHookLoadPackage;
import de.robv.android.xposed.XC_MethodHook;
import de.robv.android.xposed.XC_MethodReplacement;
import de.robv.android.xposed.XposedHelpers;
import de.robv.android.xposed.callbacks.XC_LoadPackage;
import java.net.Socket;
import java.security.KeyManagementException;
import java.security.KeyStore;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.List;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.KeyManager;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSession;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManager;
import javax.net.ssl.X509TrustManager;
import org.apache.http.conn.scheme.HostNameResolver;

/* loaded from: classes.dex */
public class a implements IXposedHookLoadPackage {

    /* renamed from: a  reason: collision with root package name */
    public String f2681a = "";

    /* renamed from: c.a.a.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public class C0055a extends XC_MethodHook {
        public C0055a() {
        }

        public void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            Object[] objArr = methodHookParam.args;
            objArr[0] = null;
            TrustManager[] trustManagerArr = new TrustManager[1];
            trustManagerArr[0] = new w(a.this, null);
            objArr[1] = trustManagerArr;
            objArr[2] = null;
        }
    }

    /* loaded from: classes.dex */
    public class b extends XC_MethodHook {
        public b() {
        }

        public void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            Context context = (Context) methodHookParam.args[0];
            a.this.b(context.getClassLoader());
            a.this.a(context.getClassLoader());
            a.this.c(context.getClassLoader());
        }
    }

    /* loaded from: classes.dex */
    public class c extends XC_MethodReplacement {
        public c(a aVar) {
        }

        public Object replaceHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            return 0;
        }
    }

    /* loaded from: classes.dex */
    public class d extends XC_MethodReplacement {
        public d(a aVar) {
        }

        public Object replaceHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            return new ArrayList();
        }
    }

    /* loaded from: classes.dex */
    public class e extends XC_MethodReplacement {
        public e(a aVar) {
        }

        public Object replaceHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            return new ArrayList();
        }
    }

    /* loaded from: classes.dex */
    public class f extends XC_MethodHook {
        public f() {
        }

        public void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            Object[] objArr = methodHookParam.args;
            a aVar = a.this;
            aVar.getClass();
            SSLSocketFactory sSLSocketFactory = null;
            try {
                SSLContext instance = SSLContext.getInstance("TLS");
                instance.init(null, new TrustManager[]{new w(aVar, null)}, null);
                sSLSocketFactory = instance.getSocketFactory();
            } catch (KeyManagementException | NoSuchAlgorithmException unused) {
            }
            objArr[0] = sSLSocketFactory;
        }
    }

    /* loaded from: classes.dex */
    public class g extends XC_MethodHook {
        public g() {
        }

        public void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            methodHookParam.args[0] = new v(a.this, null);
        }
    }

    /* loaded from: classes.dex */
    public class h extends XC_MethodReplacement {
        public h(a aVar) {
        }

        public Object replaceHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            return Boolean.TRUE;
        }
    }

    /* loaded from: classes.dex */
    public class i extends XC_MethodReplacement {
        public i(a aVar) {
        }

        public Object replaceHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            return null;
        }
    }

    /* loaded from: classes.dex */
    public class j extends XC_MethodReplacement {
        public j(a aVar) {
        }

        public Object replaceHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            return Boolean.TRUE;
        }
    }

    /* loaded from: classes.dex */
    public class k extends XC_MethodHook {
        public k() {
        }

        public void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            Object[] objArr = methodHookParam.args;
            String str = (String) objArr[0];
            KeyStore keyStore = (KeyStore) objArr[1];
            String str2 = (String) objArr[2];
            SecureRandom secureRandom = (SecureRandom) objArr[4];
            KeyManager[] keyManagerArr = keyStore != null ? (KeyManager[]) XposedHelpers.callStaticMethod(org.apache.http.conn.ssl.SSLSocketFactory.class, "createKeyManagers", new Object[]{keyStore, str2}) : null;
            TrustManager[] trustManagerArr = {new w(a.this, null)};
            XposedHelpers.setObjectField(methodHookParam.thisObject, "sslcontext", SSLContext.getInstance(str));
            XposedHelpers.callMethod(XposedHelpers.getObjectField(methodHookParam.thisObject, "sslcontext"), "init", new Object[]{keyManagerArr, trustManagerArr, secureRandom});
            Object obj = methodHookParam.thisObject;
            XposedHelpers.setObjectField(obj, "socketfactory", XposedHelpers.callMethod(XposedHelpers.getObjectField(obj, "sslcontext"), "getSocketFactory", new Object[0]));
        }
    }

    /* loaded from: classes.dex */
    public class l extends XC_MethodReplacement {
        public l(a aVar) {
        }

        public Object replaceHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            return Boolean.TRUE;
        }
    }

    /* loaded from: classes.dex */
    public class m extends XC_MethodReplacement {
        public m(a aVar) {
        }

        public Object replaceHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            return null;
        }
    }

    /* loaded from: classes.dex */
    public class n extends XC_MethodReplacement {
        public n(a aVar) {
        }

        public Object replaceHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            return (org.apache.http.conn.ssl.SSLSocketFactory) XposedHelpers.newInstance(org.apache.http.conn.ssl.SSLSocketFactory.class, new Object[0]);
        }
    }

    /* loaded from: classes.dex */
    public class o extends XC_MethodReplacement {
        public o(a aVar) {
        }

        public Object replaceHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            return Boolean.TRUE;
        }
    }

    /* loaded from: classes.dex */
    public class p extends XC_MethodHook {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ XC_LoadPackage.LoadPackageParam f2687b;

        public p(XC_LoadPackage.LoadPackageParam loadPackageParam) {
            this.f2687b = loadPackageParam;
        }

        public void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            boolean z;
            a.this.getClass();
            try {
                Class.forName("com.android.org.conscrypt.TrustManagerImpl");
                z = true;
            } catch (ClassNotFoundException unused) {
                z = false;
            }
            if (z) {
                Class findClass = XposedHelpers.findClass("com.android.org.conscrypt.TrustManagerImpl", this.f2687b.classLoader);
                TrustManager[] trustManagerArr = (TrustManager[]) methodHookParam.getResult();
                if (trustManagerArr.length > 0 && findClass.isInstance(trustManagerArr[0])) {
                    return;
                }
            }
            methodHookParam.setResult(new TrustManager[]{new w(a.this, null)});
        }
    }

    /* loaded from: classes.dex */
    public class q extends XC_MethodReplacement {
        public q(a aVar) {
        }

        public Object replaceHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            return null;
        }
    }

    /* loaded from: classes.dex */
    public class r extends XC_MethodReplacement {
        public r(a aVar) {
        }

        public Object replaceHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            return null;
        }
    }

    /* loaded from: classes.dex */
    public class s extends XC_MethodReplacement {
        public s(a aVar) {
        }

        public Object replaceHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            return null;
        }
    }

    /* loaded from: classes.dex */
    public class t extends XC_MethodReplacement {
        public t(a aVar) {
        }

        public Object replaceHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            ((SslErrorHandler) methodHookParam.args[1]).proceed();
            return null;
        }
    }

    /* loaded from: classes.dex */
    public class u extends XC_MethodReplacement {
        public u(a aVar) {
        }

        public Object replaceHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            return null;
        }
    }

    /* loaded from: classes.dex */
    public class v implements HostnameVerifier {
        public v(a aVar, k kVar) {
        }

        @Override // javax.net.ssl.HostnameVerifier
        public boolean verify(String str, SSLSession sSLSession) {
            return true;
        }
    }

    /* loaded from: classes.dex */
    public class w implements X509TrustManager {
        public w(a aVar, k kVar) {
        }

        @Override // javax.net.ssl.X509TrustManager
        public void checkClientTrusted(X509Certificate[] x509CertificateArr, String str) {
        }

        @Override // javax.net.ssl.X509TrustManager
        public void checkServerTrusted(X509Certificate[] x509CertificateArr, String str) {
        }

        @Override // javax.net.ssl.X509TrustManager
        public X509Certificate[] getAcceptedIssuers() {
            return new X509Certificate[0];
        }
    }

    public void a(ClassLoader classLoader) {
        StringBuilder i2 = b.a.a.a.a.i("Hooking AbstractVerifier.verify(String, String[], String[], boolean) for: ");
        i2.append(this.f2681a);
        Log.d("JustTrustMe", i2.toString());
        try {
            classLoader.loadClass("ch.boye.httpclientandroidlib.conn.ssl.AbstractVerifier");
            XposedHelpers.findAndHookMethod("ch.boye.httpclientandroidlib.conn.ssl.AbstractVerifier", classLoader, "verify", new Object[]{String.class, String[].class, String[].class, Boolean.TYPE, new m(this)});
        } catch (ClassNotFoundException unused) {
            StringBuilder i3 = b.a.a.a.a.i("httpclientandroidlib not found in ");
            i3.append(this.f2681a);
            i3.append("-- not hooking");
            Log.d("JustTrustMe", i3.toString());
        }
    }

    public void b(ClassLoader classLoader) {
        StringBuilder i2 = b.a.a.a.a.i("Hooking com.squareup.okhttp.CertificatePinner.check(String,List) (2.5) for: ");
        i2.append(this.f2681a);
        Log.d("JustTrustMe", i2.toString());
        try {
            classLoader.loadClass("com.squareup.okhttp.CertificatePinner");
            XposedHelpers.findAndHookMethod("com.squareup.okhttp.CertificatePinner", classLoader, "check", new Object[]{String.class, List.class, new h(this)});
        } catch (ClassNotFoundException unused) {
            StringBuilder i3 = b.a.a.a.a.i("OKHTTP 2.5 not found in ");
            i3.append(this.f2681a);
            i3.append("-- not hooking");
            Log.d("JustTrustMe", i3.toString());
        }
        StringBuilder i4 = b.a.a.a.a.i("Hooking okhttp3.CertificatePinner.check(String,List) (3.x) for: ");
        i4.append(this.f2681a);
        Log.d("JustTrustMe", i4.toString());
        try {
            classLoader.loadClass("okhttp3.CertificatePinner");
            XposedHelpers.findAndHookMethod("okhttp3.CertificatePinner", classLoader, "check", new Object[]{String.class, List.class, new i(this)});
        } catch (ClassNotFoundException unused2) {
            StringBuilder i5 = b.a.a.a.a.i("OKHTTP 3.x not found in ");
            i5.append(this.f2681a);
            i5.append(" -- not hooking");
            Log.d("JustTrustMe", i5.toString());
        }
        try {
            classLoader.loadClass("okhttp3.internal.tls.OkHostnameVerifier");
            XposedHelpers.findAndHookMethod("okhttp3.internal.tls.OkHostnameVerifier", classLoader, "verify", new Object[]{String.class, SSLSession.class, new j(this)});
        } catch (ClassNotFoundException unused3) {
            StringBuilder i6 = b.a.a.a.a.i("OKHTTP 3.x not found in ");
            i6.append(this.f2681a);
            i6.append(" -- not hooking OkHostnameVerifier.verify(String, SSLSession)");
            Log.d("JustTrustMe", i6.toString());
        }
        try {
            classLoader.loadClass("okhttp3.internal.tls.OkHostnameVerifier");
            XposedHelpers.findAndHookMethod("okhttp3.internal.tls.OkHostnameVerifier", classLoader, "verify", new Object[]{String.class, X509Certificate.class, new l(this)});
        } catch (ClassNotFoundException unused4) {
            StringBuilder i7 = b.a.a.a.a.i("OKHTTP 3.x not found in ");
            i7.append(this.f2681a);
            i7.append(" -- not hooking OkHostnameVerifier.verify(String, X509)(");
            Log.d("JustTrustMe", i7.toString());
        }
    }

    public void c(ClassLoader classLoader) {
        StringBuilder i2 = b.a.a.a.a.i("Hooking org.xutils.http.RequestParams.setSslSocketFactory(SSLSocketFactory) (3) for: ");
        i2.append(this.f2681a);
        Log.d("JustTrustMe", i2.toString());
        try {
            classLoader.loadClass("org.xutils.http.RequestParams");
            XposedHelpers.findAndHookMethod("org.xutils.http.RequestParams", classLoader, "setSslSocketFactory", new Object[]{SSLSocketFactory.class, new f()});
            XposedHelpers.findAndHookMethod("org.xutils.http.RequestParams", classLoader, "setHostnameVerifier", new Object[]{HostnameVerifier.class, new g()});
        } catch (Exception unused) {
            StringBuilder i3 = b.a.a.a.a.i("org.xutils.http.RequestParams not found in ");
            i3.append(this.f2681a);
            i3.append("-- not hooking");
            Log.d("JustTrustMe", i3.toString());
        }
    }

    public void handleLoadPackage(XC_LoadPackage.LoadPackageParam loadPackageParam) {
        boolean z;
        this.f2681a = loadPackageParam.packageName;
        StringBuilder i2 = b.a.a.a.a.i("Hooking SSLSocketFactory(String, KeyStore, String, KeyStore) for: ");
        i2.append(this.f2681a);
        Log.d("JustTrustMe", i2.toString());
        XposedHelpers.findAndHookConstructor(org.apache.http.conn.ssl.SSLSocketFactory.class, new Object[]{String.class, KeyStore.class, String.class, KeyStore.class, SecureRandom.class, HostNameResolver.class, new k()});
        Log.d("JustTrustMe", "Hooking static SSLSocketFactory(String, KeyStore, String, KeyStore) for: " + this.f2681a);
        XposedHelpers.findAndHookMethod("org.apache.http.conn.ssl.SSLSocketFactory", loadPackageParam.classLoader, "getSocketFactory", new Object[]{new n(this)});
        Log.d("JustTrustMe", "Hooking SSLSocketFactory(Socket) for: " + this.f2681a);
        XposedHelpers.findAndHookMethod("org.apache.http.conn.ssl.SSLSocketFactory", loadPackageParam.classLoader, "isSecure", new Object[]{Socket.class, new o(this)});
        Log.d("JustTrustMe", "Hooking TrustManagerFactory.getTrustManagers() for: " + this.f2681a);
        XposedHelpers.findAndHookMethod("javax.net.ssl.TrustManagerFactory", loadPackageParam.classLoader, "getTrustManagers", new Object[]{new p(loadPackageParam)});
        Log.d("JustTrustMe", "Hooking HttpsURLConnection.setDefaultHostnameVerifier for: " + this.f2681a);
        XposedHelpers.findAndHookMethod("javax.net.ssl.HttpsURLConnection", loadPackageParam.classLoader, "setDefaultHostnameVerifier", new Object[]{HostnameVerifier.class, new q(this)});
        Log.d("JustTrustMe", "Hooking HttpsURLConnection.setSSLSocketFactory for: " + this.f2681a);
        XposedHelpers.findAndHookMethod("javax.net.ssl.HttpsURLConnection", loadPackageParam.classLoader, "setSSLSocketFactory", new Object[]{SSLSocketFactory.class, new r(this)});
        Log.d("JustTrustMe", "Hooking HttpsURLConnection.setHostnameVerifier for: " + this.f2681a);
        XposedHelpers.findAndHookMethod("javax.net.ssl.HttpsURLConnection", loadPackageParam.classLoader, "setHostnameVerifier", new Object[]{HostnameVerifier.class, new s(this)});
        Log.d("JustTrustMe", "Hooking WebViewClient.onReceivedSslError(WebView, SslErrorHandler, SslError) for: " + this.f2681a);
        XposedHelpers.findAndHookMethod("android.webkit.WebViewClient", loadPackageParam.classLoader, "onReceivedSslError", new Object[]{WebView.class, SslErrorHandler.class, SslError.class, new t(this)});
        Log.d("JustTrustMe", "Hooking WebViewClient.onReceivedSslError(WebView, int, string, string) for: " + this.f2681a);
        XposedHelpers.findAndHookMethod("android.webkit.WebViewClient", loadPackageParam.classLoader, "onReceivedError", new Object[]{WebView.class, Integer.TYPE, String.class, String.class, new u(this)});
        XposedHelpers.findAndHookMethod("javax.net.ssl.SSLContext", loadPackageParam.classLoader, "init", new Object[]{KeyManager[].class, TrustManager[].class, SecureRandom.class, new C0055a()});
        XposedHelpers.findAndHookMethod("android.app.Application", loadPackageParam.classLoader, "attach", new Object[]{Context.class, new b()});
        try {
            Class.forName("com.android.org.conscrypt.TrustManagerImpl");
            z = true;
        } catch (ClassNotFoundException unused) {
            z = false;
        }
        if (z) {
            StringBuilder i3 = b.a.a.a.a.i("Hooking com.android.org.conscrypt.TrustManagerImpl for: ");
            i3.append(this.f2681a);
            Log.d("JustTrustMe", i3.toString());
            XposedHelpers.findAndHookMethod("com.android.org.conscrypt.TrustManagerImpl", loadPackageParam.classLoader, "checkServerTrusted", new Object[]{X509Certificate[].class, String.class, new c(this)});
            XposedHelpers.findAndHookMethod("com.android.org.conscrypt.TrustManagerImpl", loadPackageParam.classLoader, "checkServerTrusted", new Object[]{X509Certificate[].class, String.class, String.class, new d(this)});
            XposedHelpers.findAndHookMethod("com.android.org.conscrypt.TrustManagerImpl", loadPackageParam.classLoader, "checkServerTrusted", new Object[]{X509Certificate[].class, String.class, SSLSession.class, new e(this)});
        }
    }
}
