package com.tencent.smtt.sdk;

/* loaded from: classes2.dex */
public final class URLUtil {
    public static String composeSearchUrl(String str, String str2, String str3) {
        C4851u a = C4851u.m7803a();
        return (a == null || !a.m7800b()) ? android.webkit.URLUtil.composeSearchUrl(str, str2, str3) : a.m7798c().m7726a(str, str2, str3);
    }

    public static byte[] decode(byte[] bArr) throws IllegalArgumentException {
        C4851u a = C4851u.m7803a();
        return (a == null || !a.m7800b()) ? android.webkit.URLUtil.decode(bArr) : a.m7798c().m7722a(bArr);
    }

    public static final String guessFileName(String str, String str2, String str3) {
        C4851u a = C4851u.m7803a();
        return (a == null || !a.m7800b()) ? android.webkit.URLUtil.guessFileName(str, str2, str3) : a.m7798c().m7716b(str, str2, str3);
    }

    public static String guessUrl(String str) {
        C4851u a = C4851u.m7803a();
        return (a == null || !a.m7800b()) ? android.webkit.URLUtil.guessUrl(str) : a.m7798c().m7686m(str);
    }

    public static boolean isAboutUrl(String str) {
        C4851u a = C4851u.m7803a();
        return (a == null || !a.m7800b()) ? android.webkit.URLUtil.isAboutUrl(str) : a.m7798c().m7678q(str);
    }

    public static boolean isAssetUrl(String str) {
        C4851u a = C4851u.m7803a();
        return (a == null || !a.m7800b()) ? android.webkit.URLUtil.isAssetUrl(str) : a.m7798c().m7684n(str);
    }

    public static boolean isContentUrl(String str) {
        C4851u a = C4851u.m7803a();
        return (a == null || !a.m7800b()) ? android.webkit.URLUtil.isContentUrl(str) : a.m7798c().m7672w(str);
    }

    @Deprecated
    public static boolean isCookielessProxyUrl(String str) {
        C4851u a = C4851u.m7803a();
        return (a == null || !a.m7800b()) ? android.webkit.URLUtil.isCookielessProxyUrl(str) : a.m7798c().m7682o(str);
    }

    public static boolean isDataUrl(String str) {
        C4851u a = C4851u.m7803a();
        return (a == null || !a.m7800b()) ? android.webkit.URLUtil.isDataUrl(str) : a.m7798c().m7677r(str);
    }

    public static boolean isFileUrl(String str) {
        C4851u a = C4851u.m7803a();
        return (a == null || !a.m7800b()) ? android.webkit.URLUtil.isFileUrl(str) : a.m7798c().m7680p(str);
    }

    public static boolean isHttpUrl(String str) {
        C4851u a = C4851u.m7803a();
        return (a == null || !a.m7800b()) ? android.webkit.URLUtil.isHttpUrl(str) : a.m7798c().m7675t(str);
    }

    public static boolean isHttpsUrl(String str) {
        C4851u a = C4851u.m7803a();
        return (a == null || !a.m7800b()) ? android.webkit.URLUtil.isHttpsUrl(str) : a.m7798c().m7674u(str);
    }

    public static boolean isJavaScriptUrl(String str) {
        C4851u a = C4851u.m7803a();
        return (a == null || !a.m7800b()) ? android.webkit.URLUtil.isJavaScriptUrl(str) : a.m7798c().m7676s(str);
    }

    public static boolean isNetworkUrl(String str) {
        C4851u a = C4851u.m7803a();
        return (a == null || !a.m7800b()) ? android.webkit.URLUtil.isNetworkUrl(str) : a.m7798c().m7673v(str);
    }

    public static boolean isValidUrl(String str) {
        C4851u a = C4851u.m7803a();
        return (a == null || !a.m7800b()) ? android.webkit.URLUtil.isValidUrl(str) : a.m7798c().m7671x(str);
    }

    public static String stripAnchor(String str) {
        C4851u a = C4851u.m7803a();
        return (a == null || !a.m7800b()) ? android.webkit.URLUtil.stripAnchor(str) : a.m7798c().m7670y(str);
    }
}
