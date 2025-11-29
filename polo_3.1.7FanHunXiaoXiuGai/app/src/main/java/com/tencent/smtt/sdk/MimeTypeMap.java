package com.tencent.smtt.sdk;

/* loaded from: classes2.dex */
public class MimeTypeMap {

    /* renamed from: a */
    public static MimeTypeMap f10771a;

    public static String getFileExtensionFromUrl(String str) {
        C3777w a = C3777w.m11466a();
        return (a == null || !a.m11463b()) ? android.webkit.MimeTypeMap.getFileExtensionFromUrl(str) : a.m11461c().m11419h(str);
    }

    public static synchronized MimeTypeMap getSingleton() {
        MimeTypeMap mimeTypeMap;
        synchronized (MimeTypeMap.class) {
            if (f10771a == null) {
                f10771a = new MimeTypeMap();
            }
            mimeTypeMap = f10771a;
        }
        return mimeTypeMap;
    }

    public String getExtensionFromMimeType(String str) {
        C3777w a = C3777w.m11466a();
        return (a == null || !a.m11463b()) ? android.webkit.MimeTypeMap.getSingleton().getExtensionFromMimeType(str) : a.m11461c().m11410l(str);
    }

    public String getMimeTypeFromExtension(String str) {
        C3777w a = C3777w.m11466a();
        return (a == null || !a.m11463b()) ? android.webkit.MimeTypeMap.getSingleton().getMimeTypeFromExtension(str) : a.m11461c().m11414j(str);
    }

    public boolean hasExtension(String str) {
        C3777w a = C3777w.m11466a();
        return (a == null || !a.m11463b()) ? android.webkit.MimeTypeMap.getSingleton().hasExtension(str) : a.m11461c().m11412k(str);
    }

    public boolean hasMimeType(String str) {
        C3777w a = C3777w.m11466a();
        return (a == null || !a.m11463b()) ? android.webkit.MimeTypeMap.getSingleton().hasMimeType(str) : a.m11461c().m11416i(str);
    }
}
