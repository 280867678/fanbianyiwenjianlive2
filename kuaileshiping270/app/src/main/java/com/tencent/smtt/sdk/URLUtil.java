package com.tencent.smtt.sdk;

/* loaded from: classes4.dex */
public final class URLUtil {
    public static String composeSearchUrl(String str, String str2, String str3) {
        C2661x a = C2661x.m354a();
        return (a == null || !a.m351b()) ? android.webkit.URLUtil.composeSearchUrl(str, str2, str3) : a.m349c().m336a(str, str2, str3);
    }

    public static byte[] decode(byte[] bArr) throws IllegalArgumentException {
        C2661x a = C2661x.m354a();
        return (a == null || !a.m351b()) ? android.webkit.URLUtil.decode(bArr) : a.m349c().m332a(bArr);
    }

    public static final String guessFileName(String str, String str2, String str3) {
        C2661x a = C2661x.m354a();
        return (a == null || !a.m351b()) ? android.webkit.URLUtil.guessFileName(str, str2, str3) : a.m349c().m326b(str, str2, str3);
    }

    public static String guessUrl(String str) {
        C2661x a = C2661x.m354a();
        return (a == null || !a.m351b()) ? android.webkit.URLUtil.guessUrl(str) : a.m349c().m296m(str);
    }

    public static boolean isAboutUrl(String str) {
        C2661x a = C2661x.m354a();
        return (a == null || !a.m351b()) ? android.webkit.URLUtil.isAboutUrl(str) : a.m349c().m288q(str);
    }

    public static boolean isAssetUrl(String str) {
        C2661x a = C2661x.m354a();
        return (a == null || !a.m351b()) ? android.webkit.URLUtil.isAssetUrl(str) : a.m349c().m294n(str);
    }

    public static boolean isContentUrl(String str) {
        C2661x a = C2661x.m354a();
        return (a == null || !a.m351b()) ? android.webkit.URLUtil.isContentUrl(str) : a.m349c().m282w(str);
    }

    @Deprecated
    public static boolean isCookielessProxyUrl(String str) {
        C2661x a = C2661x.m354a();
        return (a == null || !a.m351b()) ? android.webkit.URLUtil.isCookielessProxyUrl(str) : a.m349c().m292o(str);
    }

    public static boolean isDataUrl(String str) {
        C2661x a = C2661x.m354a();
        return (a == null || !a.m351b()) ? android.webkit.URLUtil.isDataUrl(str) : a.m349c().m287r(str);
    }

    public static boolean isFileUrl(String str) {
        C2661x a = C2661x.m354a();
        return (a == null || !a.m351b()) ? android.webkit.URLUtil.isFileUrl(str) : a.m349c().m290p(str);
    }

    public static boolean isHttpUrl(String str) {
        C2661x a = C2661x.m354a();
        return (a == null || !a.m351b()) ? android.webkit.URLUtil.isHttpUrl(str) : a.m349c().m285t(str);
    }

    public static boolean isHttpsUrl(String str) {
        C2661x a = C2661x.m354a();
        return (a == null || !a.m351b()) ? android.webkit.URLUtil.isHttpsUrl(str) : a.m349c().m284u(str);
    }

    public static boolean isJavaScriptUrl(String str) {
        C2661x a = C2661x.m354a();
        return (a == null || !a.m351b()) ? android.webkit.URLUtil.isJavaScriptUrl(str) : a.m349c().m286s(str);
    }

    public static boolean isNetworkUrl(String str) {
        C2661x a = C2661x.m354a();
        return (a == null || !a.m351b()) ? android.webkit.URLUtil.isNetworkUrl(str) : a.m349c().m283v(str);
    }

    public static boolean isValidUrl(String str) {
        C2661x a = C2661x.m354a();
        return (a == null || !a.m351b()) ? android.webkit.URLUtil.isValidUrl(str) : a.m349c().m281x(str);
    }

    public static String stripAnchor(String str) {
        C2661x a = C2661x.m354a();
        return (a == null || !a.m351b()) ? android.webkit.URLUtil.stripAnchor(str) : a.m349c().m280y(str);
    }
}
