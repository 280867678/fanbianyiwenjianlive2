package com.tencent.smtt.sdk;

/* loaded from: classes5.dex */
public class MimeTypeMap {

    /* renamed from: a */
    private static MimeTypeMap f45823a;

    private MimeTypeMap() {
    }

    public static String getFileExtensionFromUrl(String str) {
        C13253w a = C13253w.m26727a();
        return (a == null || !a.m26724b()) ? android.webkit.MimeTypeMap.getFileExtensionFromUrl(str) : a.m26722c().m26680h(str);
    }

    public static synchronized MimeTypeMap getSingleton() {
        MimeTypeMap mimeTypeMap;
        synchronized (MimeTypeMap.class) {
            if (f45823a == null) {
                f45823a = new MimeTypeMap();
            }
            mimeTypeMap = f45823a;
        }
        return mimeTypeMap;
    }

    public String getExtensionFromMimeType(String str) {
        C13253w a = C13253w.m26727a();
        return (a == null || !a.m26724b()) ? android.webkit.MimeTypeMap.getSingleton().getExtensionFromMimeType(str) : a.m26722c().m26671l(str);
    }

    public String getMimeTypeFromExtension(String str) {
        C13253w a = C13253w.m26727a();
        return (a == null || !a.m26724b()) ? android.webkit.MimeTypeMap.getSingleton().getMimeTypeFromExtension(str) : a.m26722c().m26675j(str);
    }

    public boolean hasExtension(String str) {
        C13253w a = C13253w.m26727a();
        return (a == null || !a.m26724b()) ? android.webkit.MimeTypeMap.getSingleton().hasExtension(str) : a.m26722c().m26673k(str);
    }

    public boolean hasMimeType(String str) {
        C13253w a = C13253w.m26727a();
        return (a == null || !a.m26724b()) ? android.webkit.MimeTypeMap.getSingleton().hasMimeType(str) : a.m26722c().m26677i(str);
    }
}
