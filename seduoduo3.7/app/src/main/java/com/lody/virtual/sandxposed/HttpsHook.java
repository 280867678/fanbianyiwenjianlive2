package com.lody.virtual.sandxposed;

import android.content.Context;
import android.net.http.SslError;
import android.util.Log;
import android.webkit.SslErrorHandler;
import android.webkit.WebView;
import de.robv.android.xposed.XC_MethodHook;
import de.robv.android.xposed.XC_MethodReplacement;
import de.robv.android.xposed.XposedHelpers;
import java.io.IOException;
import java.net.Socket;
import java.net.UnknownHostException;
import java.security.KeyManagementException;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.security.UnrecoverableKeyException;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.List;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.KeyManager;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSession;
import javax.net.ssl.TrustManager;
import javax.net.ssl.X509TrustManager;
import org.apache.http.conn.ClientConnectionManager;
import org.apache.http.conn.scheme.HostNameResolver;
import org.apache.http.conn.scheme.PlainSocketFactory;
import org.apache.http.conn.scheme.Scheme;
import org.apache.http.conn.scheme.SchemeRegistry;
import org.apache.http.conn.ssl.SSLSocketFactory;
import org.apache.http.impl.client.DefaultHttpClient;
import org.apache.http.impl.conn.SingleClientConnManager;
import org.apache.http.impl.conn.tsccm.ThreadSafeClientConnManager;
import org.apache.http.params.HttpParams;

/* loaded from: classes2.dex */
public class HttpsHook {
    public static final String TAG = "sandxposed222https";
    public String currentPackageName = "";

    /* loaded from: classes2.dex */
    class ImSureItsLegitTrustManager implements X509TrustManager {
        public ImSureItsLegitTrustManager() {
        }

        @Override // javax.net.ssl.X509TrustManager
        public void checkClientTrusted(X509Certificate[] x509CertificateArr, String str) throws CertificateException {
        }

        @Override // javax.net.ssl.X509TrustManager
        public void checkServerTrusted(X509Certificate[] x509CertificateArr, String str) throws CertificateException {
        }

        @Override // javax.net.ssl.X509TrustManager
        public X509Certificate[] getAcceptedIssuers() {
            return new X509Certificate[0];
        }
    }

    /* loaded from: classes2.dex */
    public class TrustAllSSLSocketFactory extends SSLSocketFactory {
        public SSLContext sslContext = SSLContext.getInstance(SSLSocketFactory.TLS);

        public TrustAllSSLSocketFactory(KeyStore keyStore) throws NoSuchAlgorithmException, KeyManagementException, KeyStoreException, UnrecoverableKeyException {
            super(keyStore);
            this.sslContext.init(null, new TrustManager[]{new X509TrustManager() { // from class: com.lody.virtual.sandxposed.HttpsHook.TrustAllSSLSocketFactory.1
                @Override // javax.net.ssl.X509TrustManager
                public void checkClientTrusted(X509Certificate[] x509CertificateArr, String str) throws CertificateException {
                }

                @Override // javax.net.ssl.X509TrustManager
                public void checkServerTrusted(X509Certificate[] x509CertificateArr, String str) throws CertificateException {
                }

                @Override // javax.net.ssl.X509TrustManager
                public X509Certificate[] getAcceptedIssuers() {
                    return null;
                }
            }}, null);
        }

        @Override // org.apache.http.conn.ssl.SSLSocketFactory, org.apache.http.conn.scheme.LayeredSocketFactory
        public Socket createSocket(Socket socket, String str, int i, boolean z) throws IOException, UnknownHostException {
            return this.sslContext.getSocketFactory().createSocket(socket, str, i, z);
        }

        @Override // org.apache.http.conn.ssl.SSLSocketFactory, org.apache.http.conn.scheme.SocketFactory
        public Socket createSocket() throws IOException {
            return this.sslContext.getSocketFactory().createSocket();
        }
    }

    public ClientConnectionManager getCCM(Object obj, HttpParams httpParams) {
        String simpleName = obj.getClass().getSimpleName();
        if (simpleName.equals("SingleClientConnManager")) {
            return getSCCM();
        }
        if (simpleName.equals("ThreadSafeClientConnManager")) {
            return getTSCCM(httpParams);
        }
        return null;
    }

    public ClientConnectionManager getSCCM() {
        try {
            KeyStore keyStore = KeyStore.getInstance(KeyStore.getDefaultType());
            keyStore.load(null, null);
            TrustAllSSLSocketFactory trustAllSSLSocketFactory = new TrustAllSSLSocketFactory(keyStore);
            trustAllSSLSocketFactory.setHostnameVerifier(SSLSocketFactory.ALLOW_ALL_HOSTNAME_VERIFIER);
            SchemeRegistry schemeRegistry = new SchemeRegistry();
            schemeRegistry.m1817a(new Scheme("http", PlainSocketFactory.m1825a(), 80));
            schemeRegistry.m1817a(new Scheme("https", trustAllSSLSocketFactory, 443));
            return new SingleClientConnManager(null, schemeRegistry);
        } catch (Exception unused) {
            return null;
        }
    }

    public ClientConnectionManager getTSCCM(HttpParams httpParams) {
        try {
            KeyStore keyStore = KeyStore.getInstance(KeyStore.getDefaultType());
            keyStore.load(null, null);
            TrustAllSSLSocketFactory trustAllSSLSocketFactory = new TrustAllSSLSocketFactory(keyStore);
            trustAllSSLSocketFactory.setHostnameVerifier(SSLSocketFactory.ALLOW_ALL_HOSTNAME_VERIFIER);
            SchemeRegistry schemeRegistry = new SchemeRegistry();
            schemeRegistry.m1817a(new Scheme("http", PlainSocketFactory.m1825a(), 80));
            schemeRegistry.m1817a(new Scheme("https", trustAllSSLSocketFactory, 443));
            return new ThreadSafeClientConnManager(httpParams, schemeRegistry);
        } catch (Exception unused) {
            return null;
        }
    }

    public void handleLoadPackage(final Context context) throws Throwable {
        this.currentPackageName = context.getPackageName();
        Log.d(TAG, "Hooking DefaultHTTPClient for: " + this.currentPackageName);
        XposedHelpers.m6093a(DefaultHttpClient.class, new XC_MethodHook() { // from class: com.lody.virtual.sandxposed.HttpsHook.1
            @Override // de.robv.android.xposed.XC_MethodHook
            public void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) throws Throwable {
                XposedHelpers.m6089a(methodHookParam.thisObject, "defaultParams", (Object) null);
                XposedHelpers.m6089a(methodHookParam.thisObject, "connManager", HttpsHook.this.getSCCM());
            }
        });
        Log.d(TAG, "Hooking DefaultHTTPClient(HttpParams) for: " + this.currentPackageName);
        XposedHelpers.m6093a(DefaultHttpClient.class, HttpParams.class, new XC_MethodHook() { // from class: com.lody.virtual.sandxposed.HttpsHook.2
            @Override // de.robv.android.xposed.XC_MethodHook
            public void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) throws Throwable {
                XposedHelpers.m6089a(methodHookParam.thisObject, "defaultParams", (HttpParams) methodHookParam.f35125c[0]);
                XposedHelpers.m6089a(methodHookParam.thisObject, "connManager", HttpsHook.this.getSCCM());
            }
        });
        Log.d(TAG, "Hooking DefaultHTTPClient(ClientConnectionManager, HttpParams) for: " + this.currentPackageName);
        XposedHelpers.m6093a(DefaultHttpClient.class, ClientConnectionManager.class, HttpParams.class, new XC_MethodHook() { // from class: com.lody.virtual.sandxposed.HttpsHook.3
            @Override // de.robv.android.xposed.XC_MethodHook
            public void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) throws Throwable {
                HttpParams httpParams = (HttpParams) methodHookParam.f35125c[1];
                XposedHelpers.m6089a(methodHookParam.thisObject, "defaultParams", httpParams);
                XposedHelpers.m6089a(methodHookParam.thisObject, "connManager", HttpsHook.this.getCCM(methodHookParam.f35125c[0], httpParams));
            }
        });
        Log.d(TAG, "Hooking SSLSocketFactory(String, KeyStore, String, KeyStore) for: " + this.currentPackageName);
        XposedHelpers.m6093a(SSLSocketFactory.class, String.class, KeyStore.class, String.class, KeyStore.class, SecureRandom.class, HostNameResolver.class, new XC_MethodHook() { // from class: com.lody.virtual.sandxposed.HttpsHook.4
            @Override // de.robv.android.xposed.XC_MethodHook
            public void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) throws Throwable {
                Object[] objArr = methodHookParam.f35125c;
                String str = (String) objArr[0];
                KeyStore keyStore = (KeyStore) objArr[1];
                String str2 = (String) objArr[2];
                SecureRandom secureRandom = (SecureRandom) objArr[4];
                KeyManager[] keyManagerArr = keyStore != null ? (KeyManager[]) XposedHelpers.m6095a((Class<?>) SSLSocketFactory.class, "createKeyManagers", keyStore, str2) : null;
                TrustManager[] trustManagerArr = {new ImSureItsLegitTrustManager()};
                XposedHelpers.m6089a(methodHookParam.thisObject, "sslcontext", SSLContext.getInstance(str));
                XposedHelpers.m6088a(XposedHelpers.m6076b(methodHookParam.thisObject, "sslcontext"), "init", keyManagerArr, trustManagerArr, secureRandom);
                Object obj = methodHookParam.thisObject;
                XposedHelpers.m6089a(obj, "socketfactory", XposedHelpers.m6088a(XposedHelpers.m6076b(obj, "sslcontext"), "getSocketFactory", new Object[0]));
            }
        });
        Log.d(TAG, "Hooking static SSLSocketFactory(String, KeyStore, String, KeyStore) for: " + this.currentPackageName);
        XposedHelpers.m6086a("org.apache.http.conn.ssl.SSLSocketFactory", context.getClassLoader(), "getSocketFactory", new XC_MethodReplacement() { // from class: com.lody.virtual.sandxposed.HttpsHook.5
            @Override // de.robv.android.xposed.XC_MethodReplacement
            public Object replaceHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) throws Throwable {
                return (SSLSocketFactory) XposedHelpers.m6072c(SSLSocketFactory.class, new Object[0]);
            }
        });
        Log.d(TAG, "Hooking SSLSocketFactory(Socket) for: " + this.currentPackageName);
        XposedHelpers.m6086a("org.apache.http.conn.ssl.SSLSocketFactory", context.getClassLoader(), "isSecure", Socket.class, new XC_MethodReplacement() { // from class: com.lody.virtual.sandxposed.HttpsHook.6
            @Override // de.robv.android.xposed.XC_MethodReplacement
            public Object replaceHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) throws Throwable {
                return true;
            }
        });
        Log.d(TAG, "Hooking TrustManagerFactory.getTrustManagers() for: " + this.currentPackageName);
        XposedHelpers.m6086a("javax.net.ssl.TrustManagerFactory", context.getClassLoader(), "getTrustManagers", new XC_MethodHook() { // from class: com.lody.virtual.sandxposed.HttpsHook.7
            @Override // de.robv.android.xposed.XC_MethodHook
            public void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) throws Throwable {
                if (HttpsHook.this.hasTrustManagerImpl()) {
                    Class<?> a = XposedHelpers.m6087a("com.android.org.conscrypt.TrustManagerImpl", context.getClassLoader());
                    TrustManager[] trustManagerArr = (TrustManager[]) methodHookParam.m6120a();
                    if (trustManagerArr.length > 0 && a.isInstance(trustManagerArr[0])) {
                        return;
                    }
                }
                methodHookParam.m6119a(new TrustManager[]{new ImSureItsLegitTrustManager()});
            }
        });
        Log.d(TAG, "Hooking HttpsURLConnection.setDefaultHostnameVerifier for: " + this.currentPackageName);
        XposedHelpers.m6086a("javax.net.ssl.HttpsURLConnection", context.getClassLoader(), "setDefaultHostnameVerifier", HostnameVerifier.class, new XC_MethodReplacement() { // from class: com.lody.virtual.sandxposed.HttpsHook.8
            @Override // de.robv.android.xposed.XC_MethodReplacement
            public Object replaceHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) throws Throwable {
                return null;
            }
        });
        Log.d(TAG, "Hooking HttpsURLConnection.setSSLSocketFactory for: " + this.currentPackageName);
        XposedHelpers.m6086a("javax.net.ssl.HttpsURLConnection", context.getClassLoader(), "setSSLSocketFactory", javax.net.ssl.SSLSocketFactory.class, new XC_MethodReplacement() { // from class: com.lody.virtual.sandxposed.HttpsHook.9
            @Override // de.robv.android.xposed.XC_MethodReplacement
            public Object replaceHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) throws Throwable {
                return null;
            }
        });
        Log.d(TAG, "Hooking HttpsURLConnection.setHostnameVerifier for: " + this.currentPackageName);
        XposedHelpers.m6086a("javax.net.ssl.HttpsURLConnection", context.getClassLoader(), "setHostnameVerifier", HostnameVerifier.class, new XC_MethodReplacement() { // from class: com.lody.virtual.sandxposed.HttpsHook.10
            @Override // de.robv.android.xposed.XC_MethodReplacement
            public Object replaceHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) throws Throwable {
                return null;
            }
        });
        Log.d(TAG, "Hooking WebViewClient.onReceivedSslError(WebView, SslErrorHandler, SslError) for: " + this.currentPackageName);
        XposedHelpers.m6086a("android.webkit.WebViewClient", context.getClassLoader(), "onReceivedSslError", WebView.class, SslErrorHandler.class, SslError.class, new XC_MethodReplacement() { // from class: com.lody.virtual.sandxposed.HttpsHook.11
            @Override // de.robv.android.xposed.XC_MethodReplacement
            public Object replaceHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) throws Throwable {
                ((SslErrorHandler) methodHookParam.f35125c[1]).proceed();
                return null;
            }
        });
        Log.d(TAG, "Hooking WebViewClient.onReceivedSslError(WebView, int, string, string) for: " + this.currentPackageName);
        XposedHelpers.m6086a("android.webkit.WebViewClient", context.getClassLoader(), "onReceivedError", WebView.class, Integer.TYPE, String.class, String.class, new XC_MethodReplacement() { // from class: com.lody.virtual.sandxposed.HttpsHook.12
            @Override // de.robv.android.xposed.XC_MethodReplacement
            public Object replaceHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) throws Throwable {
                return null;
            }
        });
        XposedHelpers.m6086a("android.app.Application", context.getClassLoader(), "attach", Context.class, new XC_MethodHook() { // from class: com.lody.virtual.sandxposed.HttpsHook.13
            @Override // de.robv.android.xposed.XC_MethodHook
            public void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) throws Throwable {
                Context context2 = (Context) methodHookParam.f35125c[0];
                HttpsHook.this.processOkHttp(context2.getClassLoader());
                HttpsHook.this.processHttpClientAndroidLib(context2.getClassLoader());
            }
        });
        if (hasTrustManagerImpl()) {
            Log.d(TAG, "Hooking com.android.org.conscrypt.TrustManagerImpl.checkServerTrusted(X509Certificate[]) for: " + this.currentPackageName);
            XposedHelpers.m6086a("com.android.org.conscrypt.TrustManagerImpl", context.getClassLoader(), "checkServerTrusted", X509Certificate[].class, String.class, String.class, new XC_MethodReplacement() { // from class: com.lody.virtual.sandxposed.HttpsHook.14
                @Override // de.robv.android.xposed.XC_MethodReplacement
                public Object replaceHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) throws Throwable {
                    return new ArrayList();
                }
            });
        }
    }

    public boolean hasTrustManagerImpl() {
        try {
            Class.forName("com.android.org.conscrypt.TrustManagerImpl");
            return true;
        } catch (ClassNotFoundException unused) {
            return false;
        }
    }

    public void processHttpClientAndroidLib(ClassLoader classLoader) {
        Log.d(TAG, "Hooking AbstractVerifier.verify(String, String[], String[], boolean) for: " + this.currentPackageName);
        try {
            classLoader.loadClass("ch.boye.httpclientandroidlib.conn.ssl.AbstractVerifier");
            XposedHelpers.m6086a("ch.boye.httpclientandroidlib.conn.ssl.AbstractVerifier", classLoader, "verify", String.class, String[].class, String[].class, Boolean.TYPE, new XC_MethodReplacement() { // from class: com.lody.virtual.sandxposed.HttpsHook.19
                @Override // de.robv.android.xposed.XC_MethodReplacement
                public Object replaceHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) throws Throwable {
                    return null;
                }
            });
        } catch (ClassNotFoundException unused) {
            Log.d(TAG, "httpclientandroidlib not found in " + this.currentPackageName + "-- not hooking");
        }
    }

    public void processOkHttp(ClassLoader classLoader) {
        Log.d(TAG, "Hooking com.squareup.okhttp.CertificatePinner.check(String,List) (2.5) for: " + this.currentPackageName);
        try {
            classLoader.loadClass("com.squareup.okhttp.CertificatePinner");
            XposedHelpers.m6086a("com.squareup.okhttp.CertificatePinner", classLoader, "check", String.class, List.class, new XC_MethodReplacement() { // from class: com.lody.virtual.sandxposed.HttpsHook.15
                @Override // de.robv.android.xposed.XC_MethodReplacement
                public Object replaceHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) throws Throwable {
                    return true;
                }
            });
        } catch (ClassNotFoundException unused) {
            Log.d(TAG, "OKHTTP 2.5 not found in " + this.currentPackageName + "-- not hooking");
        }
        Log.d(TAG, "Hooking okhttp3.CertificatePinner.check(String,List) (3.x) for: " + this.currentPackageName);
        try {
            classLoader.loadClass("okhttp3.CertificatePinner");
            XposedHelpers.m6086a("okhttp3.CertificatePinner", classLoader, "check", String.class, List.class, new XC_MethodReplacement() { // from class: com.lody.virtual.sandxposed.HttpsHook.16
                @Override // de.robv.android.xposed.XC_MethodReplacement
                public Object replaceHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) throws Throwable {
                    return null;
                }
            });
        } catch (ClassNotFoundException unused2) {
            Log.d(TAG, "OKHTTP 3.x not found in " + this.currentPackageName + " -- not hooking");
        }
        try {
            classLoader.loadClass("okhttp3.internal.tls.OkHostnameVerifier");
            XposedHelpers.m6086a("okhttp3.internal.tls.OkHostnameVerifier", classLoader, "verify", String.class, SSLSession.class, new XC_MethodReplacement() { // from class: com.lody.virtual.sandxposed.HttpsHook.17
                @Override // de.robv.android.xposed.XC_MethodReplacement
                public Object replaceHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) throws Throwable {
                    return true;
                }
            });
        } catch (ClassNotFoundException unused3) {
            Log.d(TAG, "OKHTTP 3.x not found in " + this.currentPackageName + " -- not hooking OkHostnameVerifier.verify(String, SSLSession)");
        }
        try {
            classLoader.loadClass("okhttp3.internal.tls.OkHostnameVerifier");
            XposedHelpers.m6086a("okhttp3.internal.tls.OkHostnameVerifier", classLoader, "verify", String.class, X509Certificate.class, new XC_MethodReplacement() { // from class: com.lody.virtual.sandxposed.HttpsHook.18
                @Override // de.robv.android.xposed.XC_MethodReplacement
                public Object replaceHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) throws Throwable {
                    return true;
                }
            });
        } catch (ClassNotFoundException unused4) {
            Log.d(TAG, "OKHTTP 3.x not found in " + this.currentPackageName + " -- not hooking OkHostnameVerifier.verify(String, X509)(");
        }
    }
}
