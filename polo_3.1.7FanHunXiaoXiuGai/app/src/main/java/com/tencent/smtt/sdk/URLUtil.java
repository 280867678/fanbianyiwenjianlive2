package com.tencent.smtt.sdk;

/* loaded from: classes2.dex */
public final class URLUtil {
    public static String composeSearchUrl(String str, String str2, String str3) {
        C3777w a = C3777w.m11466a();
        return (a == null || !a.m11463b()) ? android.webkit.URLUtil.composeSearchUrl(str, str2, str3) : a.m11461c().m11448a(str, str2, str3);
    }

    public static byte[] decode(byte[] bArr) throws IllegalArgumentException {
        C3777w a = C3777w.m11466a();
        return (a == null || !a.m11463b()) ? android.webkit.URLUtil.decode(bArr) : a.m11461c().m11444a(bArr);
    }

    public static final String guessFileName(String str, String str2, String str3) {
        C3777w a = C3777w.m11466a();
        return (a == null || !a.m11463b()) ? android.webkit.URLUtil.guessFileName(str, str2, str3) : a.m11461c().m11438b(str, str2, str3);
    }

    public static String guessUrl(String str) {
        C3777w a = C3777w.m11466a();
        return (a == null || !a.m11463b()) ? android.webkit.URLUtil.guessUrl(str) : a.m11461c().m11408m(str);
    }

    public static boolean isAboutUrl(String str) {
        C3777w a = C3777w.m11466a();
        return (a == null || !a.m11463b()) ? android.webkit.URLUtil.isAboutUrl(str) : a.m11461c().m11400q(str);
    }

    public static boolean isAssetUrl(String str) {
        C3777w a = C3777w.m11466a();
        return (a == null || !a.m11463b()) ? android.webkit.URLUtil.isAssetUrl(str) : a.m11461c().m11406n(str);
    }

    public static boolean isContentUrl(String str) {
        C3777w a = C3777w.m11466a();
        return (a == null || !a.m11463b()) ? android.webkit.URLUtil.isContentUrl(str) : a.m11461c().m11394w(str);
    }

    @Deprecated
    public static boolean isCookielessProxyUrl(String str) {
        C3777w a = C3777w.m11466a();
        return (a == null || !a.m11463b()) ? android.webkit.URLUtil.isCookielessProxyUrl(str) : a.m11461c().m11404o(str);
    }

    public static boolean isDataUrl(String str) {
        C3777w a = C3777w.m11466a();
        return (a == null || !a.m11463b()) ? android.webkit.URLUtil.isDataUrl(str) : a.m11461c().m11399r(str);
    }

    public static boolean isFileUrl(String str) {
        C3777w a = C3777w.m11466a();
        return (a == null || !a.m11463b()) ? android.webkit.URLUtil.isFileUrl(str) : a.m11461c().m11402p(str);
    }

    public static boolean isHttpUrl(String str) {
        C3777w a = C3777w.m11466a();
        return (a == null || !a.m11463b()) ? android.webkit.URLUtil.isHttpUrl(str) : a.m11461c().m11397t(str);
    }

    public static boolean isHttpsUrl(String str) {
        C3777w a = C3777w.m11466a();
        return (a == null || !a.m11463b()) ? android.webkit.URLUtil.isHttpsUrl(str) : a.m11461c().m11396u(str);
    }

    public static boolean isJavaScriptUrl(String str) {
        C3777w a = C3777w.m11466a();
        return (a == null || !a.m11463b()) ? android.webkit.URLUtil.isJavaScriptUrl(str) : a.m11461c().m11398s(str);
    }

    public static boolean isNetworkUrl(String str) {
        C3777w a = C3777w.m11466a();
        return (a == null || !a.m11463b()) ? android.webkit.URLUtil.isNetworkUrl(str) : a.m11461c().m11395v(str);
    }

    public static boolean isValidUrl(String str) {
        C3777w a = C3777w.m11466a();
        return (a == null || !a.m11463b()) ? android.webkit.URLUtil.isValidUrl(str) : a.m11461c().m11393x(str);
    }

    public static String stripAnchor(String str) {
        C3777w a = C3777w.m11466a();
        return (a == null || !a.m11463b()) ? android.webkit.URLUtil.stripAnchor(str) : a.m11461c().m11392y(str);
    }
}
