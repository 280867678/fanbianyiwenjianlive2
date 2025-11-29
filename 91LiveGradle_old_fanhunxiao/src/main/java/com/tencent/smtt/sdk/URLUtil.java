package com.tencent.smtt.sdk;

public final class URLUtil {
    public static String composeSearchUrl(String str, String str2, String str3) {
        C4714w a = C4714w.m2839a();
        return (a == null || !a.mo52500b()) ? android.webkit.URLUtil.composeSearchUrl(str, str2, str3) : a.mo52501c().mo52507a(str, str2, str3);
    }

    public static byte[] decode(byte[] bArr) throws IllegalArgumentException {
        C4714w a = C4714w.m2839a();
        return (a == null || !a.mo52500b()) ? android.webkit.URLUtil.decode(bArr) : a.mo52501c().mo52517a(bArr);
    }

    public static final String guessFileName(String str, String str2, String str3) {
        C4714w a = C4714w.m2839a();
        return (a == null || !a.mo52500b()) ? android.webkit.URLUtil.guessFileName(str, str2, str3) : a.mo52501c().mo52520b(str, str2, str3);
    }

    public static String guessUrl(String str) {
        C4714w a = C4714w.m2839a();
        return (a == null || !a.mo52500b()) ? android.webkit.URLUtil.guessUrl(str) : a.mo52501c().mo52553m(str);
    }

    public static boolean isAboutUrl(String str) {
        C4714w a = C4714w.m2839a();
        return (a == null || !a.mo52500b()) ? android.webkit.URLUtil.isAboutUrl(str) : a.mo52501c().mo52562q(str);
    }

    public static boolean isAssetUrl(String str) {
        C4714w a = C4714w.m2839a();
        return (a == null || !a.mo52500b()) ? android.webkit.URLUtil.isAssetUrl(str) : a.mo52501c().mo52556n(str);
    }

    public static boolean isContentUrl(String str) {
        C4714w a = C4714w.m2839a();
        return (a == null || !a.mo52500b()) ? android.webkit.URLUtil.isContentUrl(str) : a.mo52501c().mo52568w(str);
    }

    @Deprecated
    public static boolean isCookielessProxyUrl(String str) {
        C4714w a = C4714w.m2839a();
        return (a == null || !a.mo52500b()) ? android.webkit.URLUtil.isCookielessProxyUrl(str) : a.mo52501c().mo52558o(str);
    }

    public static boolean isDataUrl(String str) {
        C4714w a = C4714w.m2839a();
        return (a == null || !a.mo52500b()) ? android.webkit.URLUtil.isDataUrl(str) : a.mo52501c().mo52563r(str);
    }

    public static boolean isFileUrl(String str) {
        C4714w a = C4714w.m2839a();
        return (a == null || !a.mo52500b()) ? android.webkit.URLUtil.isFileUrl(str) : a.mo52501c().mo52560p(str);
    }

    public static boolean isHttpUrl(String str) {
        C4714w a = C4714w.m2839a();
        return (a == null || !a.mo52500b()) ? android.webkit.URLUtil.isHttpUrl(str) : a.mo52501c().mo52565t(str);
    }

    public static boolean isHttpsUrl(String str) {
        C4714w a = C4714w.m2839a();
        return (a == null || !a.mo52500b()) ? android.webkit.URLUtil.isHttpsUrl(str) : a.mo52501c().mo52566u(str);
    }

    public static boolean isJavaScriptUrl(String str) {
        C4714w a = C4714w.m2839a();
        return (a == null || !a.mo52500b()) ? android.webkit.URLUtil.isJavaScriptUrl(str) : a.mo52501c().mo52564s(str);
    }

    public static boolean isNetworkUrl(String str) {
        C4714w a = C4714w.m2839a();
        return (a == null || !a.mo52500b()) ? android.webkit.URLUtil.isNetworkUrl(str) : a.mo52501c().mo52567v(str);
    }

    public static boolean isValidUrl(String str) {
        C4714w a = C4714w.m2839a();
        return (a == null || !a.mo52500b()) ? android.webkit.URLUtil.isValidUrl(str) : a.mo52501c().mo52569x(str);
    }

    public static String stripAnchor(String str) {
        C4714w a = C4714w.m2839a();
        return (a == null || !a.mo52500b()) ? android.webkit.URLUtil.stripAnchor(str) : a.mo52501c().mo52570y(str);
    }
}
