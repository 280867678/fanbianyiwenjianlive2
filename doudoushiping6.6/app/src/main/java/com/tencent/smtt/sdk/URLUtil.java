package com.tencent.smtt.sdk;

/* loaded from: classes5.dex */
public final class URLUtil {
    public static String composeSearchUrl(String str, String str2, String str3) {
        C13253w a = C13253w.m26727a();
        return (a == null || !a.m26724b()) ? android.webkit.URLUtil.composeSearchUrl(str, str2, str3) : a.m26722c().m26709a(str, str2, str3);
    }

    public static byte[] decode(byte[] bArr) throws IllegalArgumentException {
        C13253w a = C13253w.m26727a();
        return (a == null || !a.m26724b()) ? android.webkit.URLUtil.decode(bArr) : a.m26722c().m26705a(bArr);
    }

    public static final String guessFileName(String str, String str2, String str3) {
        C13253w a = C13253w.m26727a();
        return (a == null || !a.m26724b()) ? android.webkit.URLUtil.guessFileName(str, str2, str3) : a.m26722c().m26699b(str, str2, str3);
    }

    public static String guessUrl(String str) {
        C13253w a = C13253w.m26727a();
        return (a == null || !a.m26724b()) ? android.webkit.URLUtil.guessUrl(str) : a.m26722c().m26669m(str);
    }

    public static boolean isAboutUrl(String str) {
        C13253w a = C13253w.m26727a();
        return (a == null || !a.m26724b()) ? android.webkit.URLUtil.isAboutUrl(str) : a.m26722c().m26661q(str);
    }

    public static boolean isAssetUrl(String str) {
        C13253w a = C13253w.m26727a();
        return (a == null || !a.m26724b()) ? android.webkit.URLUtil.isAssetUrl(str) : a.m26722c().m26667n(str);
    }

    public static boolean isContentUrl(String str) {
        C13253w a = C13253w.m26727a();
        return (a == null || !a.m26724b()) ? android.webkit.URLUtil.isContentUrl(str) : a.m26722c().m26655w(str);
    }

    @Deprecated
    public static boolean isCookielessProxyUrl(String str) {
        C13253w a = C13253w.m26727a();
        return (a == null || !a.m26724b()) ? android.webkit.URLUtil.isCookielessProxyUrl(str) : a.m26722c().m26665o(str);
    }

    public static boolean isDataUrl(String str) {
        C13253w a = C13253w.m26727a();
        return (a == null || !a.m26724b()) ? android.webkit.URLUtil.isDataUrl(str) : a.m26722c().m26660r(str);
    }

    public static boolean isFileUrl(String str) {
        C13253w a = C13253w.m26727a();
        return (a == null || !a.m26724b()) ? android.webkit.URLUtil.isFileUrl(str) : a.m26722c().m26663p(str);
    }

    public static boolean isHttpUrl(String str) {
        C13253w a = C13253w.m26727a();
        return (a == null || !a.m26724b()) ? android.webkit.URLUtil.isHttpUrl(str) : a.m26722c().m26658t(str);
    }

    public static boolean isHttpsUrl(String str) {
        C13253w a = C13253w.m26727a();
        return (a == null || !a.m26724b()) ? android.webkit.URLUtil.isHttpsUrl(str) : a.m26722c().m26657u(str);
    }

    public static boolean isJavaScriptUrl(String str) {
        C13253w a = C13253w.m26727a();
        return (a == null || !a.m26724b()) ? android.webkit.URLUtil.isJavaScriptUrl(str) : a.m26722c().m26659s(str);
    }

    public static boolean isNetworkUrl(String str) {
        C13253w a = C13253w.m26727a();
        return (a == null || !a.m26724b()) ? android.webkit.URLUtil.isNetworkUrl(str) : a.m26722c().m26656v(str);
    }

    public static boolean isValidUrl(String str) {
        C13253w a = C13253w.m26727a();
        return (a == null || !a.m26724b()) ? android.webkit.URLUtil.isValidUrl(str) : a.m26722c().m26654x(str);
    }

    public static String stripAnchor(String str) {
        C13253w a = C13253w.m26727a();
        return (a == null || !a.m26724b()) ? android.webkit.URLUtil.stripAnchor(str) : a.m26722c().m26653y(str);
    }
}
