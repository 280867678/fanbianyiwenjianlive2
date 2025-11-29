package com.tencent.smtt.sdk;

/* loaded from: classes9.dex */
public final class URLUtil {
    public static String composeSearchUrl(String str, String str2, String str3) {
        C8615w a = C8615w.m526a();
        return (a == null || !a.m523b()) ? android.webkit.URLUtil.composeSearchUrl(str, str2, str3) : a.m521c().m508a(str, str2, str3);
    }

    public static byte[] decode(byte[] bArr) throws IllegalArgumentException {
        C8615w a = C8615w.m526a();
        return (a == null || !a.m523b()) ? android.webkit.URLUtil.decode(bArr) : a.m521c().m504a(bArr);
    }

    public static final String guessFileName(String str, String str2, String str3) {
        C8615w a = C8615w.m526a();
        return (a == null || !a.m523b()) ? android.webkit.URLUtil.guessFileName(str, str2, str3) : a.m521c().m498b(str, str2, str3);
    }

    public static String guessUrl(String str) {
        C8615w a = C8615w.m526a();
        return (a == null || !a.m523b()) ? android.webkit.URLUtil.guessUrl(str) : a.m521c().m468m(str);
    }

    public static boolean isAboutUrl(String str) {
        C8615w a = C8615w.m526a();
        return (a == null || !a.m523b()) ? android.webkit.URLUtil.isAboutUrl(str) : a.m521c().m460q(str);
    }

    public static boolean isAssetUrl(String str) {
        C8615w a = C8615w.m526a();
        return (a == null || !a.m523b()) ? android.webkit.URLUtil.isAssetUrl(str) : a.m521c().m466n(str);
    }

    public static boolean isContentUrl(String str) {
        C8615w a = C8615w.m526a();
        return (a == null || !a.m523b()) ? android.webkit.URLUtil.isContentUrl(str) : a.m521c().m454w(str);
    }

    @Deprecated
    public static boolean isCookielessProxyUrl(String str) {
        C8615w a = C8615w.m526a();
        return (a == null || !a.m523b()) ? android.webkit.URLUtil.isCookielessProxyUrl(str) : a.m521c().m464o(str);
    }

    public static boolean isDataUrl(String str) {
        C8615w a = C8615w.m526a();
        return (a == null || !a.m523b()) ? android.webkit.URLUtil.isDataUrl(str) : a.m521c().m459r(str);
    }

    public static boolean isFileUrl(String str) {
        C8615w a = C8615w.m526a();
        return (a == null || !a.m523b()) ? android.webkit.URLUtil.isFileUrl(str) : a.m521c().m462p(str);
    }

    public static boolean isHttpUrl(String str) {
        C8615w a = C8615w.m526a();
        return (a == null || !a.m523b()) ? android.webkit.URLUtil.isHttpUrl(str) : a.m521c().m457t(str);
    }

    public static boolean isHttpsUrl(String str) {
        C8615w a = C8615w.m526a();
        return (a == null || !a.m523b()) ? android.webkit.URLUtil.isHttpsUrl(str) : a.m521c().m456u(str);
    }

    public static boolean isJavaScriptUrl(String str) {
        C8615w a = C8615w.m526a();
        return (a == null || !a.m523b()) ? android.webkit.URLUtil.isJavaScriptUrl(str) : a.m521c().m458s(str);
    }

    public static boolean isNetworkUrl(String str) {
        C8615w a = C8615w.m526a();
        return (a == null || !a.m523b()) ? android.webkit.URLUtil.isNetworkUrl(str) : a.m521c().m455v(str);
    }

    public static boolean isValidUrl(String str) {
        C8615w a = C8615w.m526a();
        return (a == null || !a.m523b()) ? android.webkit.URLUtil.isValidUrl(str) : a.m521c().m453x(str);
    }

    public static String stripAnchor(String str) {
        C8615w a = C8615w.m526a();
        return (a == null || !a.m523b()) ? android.webkit.URLUtil.stripAnchor(str) : a.m521c().m452y(str);
    }
}
