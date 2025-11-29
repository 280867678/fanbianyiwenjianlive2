package com.tencent.smtt.sdk;

public class MimeTypeMap {

    /* renamed from: a */
    private static MimeTypeMap f2116a;

    private MimeTypeMap() {
    }

    public static String getFileExtensionFromUrl(String str) {
        C4714w a = C4714w.m2839a();
        return (a == null || !a.mo52500b()) ? android.webkit.MimeTypeMap.getFileExtensionFromUrl(str) : a.mo52501c().mo52542h(str);
    }

    public static synchronized MimeTypeMap getSingleton() {
        MimeTypeMap mimeTypeMap;
        synchronized (MimeTypeMap.class) {
            if (f2116a == null) {
                f2116a = new MimeTypeMap();
            }
            mimeTypeMap = f2116a;
        }
        return mimeTypeMap;
    }

    public String getExtensionFromMimeType(String str) {
        C4714w a = C4714w.m2839a();
        return (a == null || !a.mo52500b()) ? android.webkit.MimeTypeMap.getSingleton().getExtensionFromMimeType(str) : a.mo52501c().mo52551l(str);
    }

    public String getMimeTypeFromExtension(String str) {
        C4714w a = C4714w.m2839a();
        return (a == null || !a.mo52500b()) ? android.webkit.MimeTypeMap.getSingleton().getMimeTypeFromExtension(str) : a.mo52501c().mo52548j(str);
    }

    public boolean hasExtension(String str) {
        C4714w a = C4714w.m2839a();
        return (a == null || !a.mo52500b()) ? android.webkit.MimeTypeMap.getSingleton().hasExtension(str) : a.mo52501c().mo52550k(str);
    }

    public boolean hasMimeType(String str) {
        C4714w a = C4714w.m2839a();
        return (a == null || !a.mo52500b()) ? android.webkit.MimeTypeMap.getSingleton().hasMimeType(str) : a.mo52501c().mo52546i(str);
    }
}
