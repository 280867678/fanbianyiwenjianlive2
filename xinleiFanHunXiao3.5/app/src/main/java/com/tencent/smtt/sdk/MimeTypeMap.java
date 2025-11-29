package com.tencent.smtt.sdk;

/* loaded from: classes9.dex */
public class MimeTypeMap {

    /* renamed from: a */
    private static MimeTypeMap f3366a;

    private MimeTypeMap() {
    }

    public static String getFileExtensionFromUrl(String str) {
        C8615w a = C8615w.m526a();
        return (a == null || !a.m523b()) ? android.webkit.MimeTypeMap.getFileExtensionFromUrl(str) : a.m521c().m479h(str);
    }

    public static synchronized MimeTypeMap getSingleton() {
        MimeTypeMap mimeTypeMap;
        synchronized (MimeTypeMap.class) {
            if (f3366a == null) {
                f3366a = new MimeTypeMap();
            }
            mimeTypeMap = f3366a;
        }
        return mimeTypeMap;
    }

    public String getExtensionFromMimeType(String str) {
        C8615w a = C8615w.m526a();
        return (a == null || !a.m523b()) ? android.webkit.MimeTypeMap.getSingleton().getExtensionFromMimeType(str) : a.m521c().m470l(str);
    }

    public String getMimeTypeFromExtension(String str) {
        C8615w a = C8615w.m526a();
        return (a == null || !a.m523b()) ? android.webkit.MimeTypeMap.getSingleton().getMimeTypeFromExtension(str) : a.m521c().m474j(str);
    }

    public boolean hasExtension(String str) {
        C8615w a = C8615w.m526a();
        return (a == null || !a.m523b()) ? android.webkit.MimeTypeMap.getSingleton().hasExtension(str) : a.m521c().m472k(str);
    }

    public boolean hasMimeType(String str) {
        C8615w a = C8615w.m526a();
        return (a == null || !a.m523b()) ? android.webkit.MimeTypeMap.getSingleton().hasMimeType(str) : a.m521c().m476i(str);
    }
}
