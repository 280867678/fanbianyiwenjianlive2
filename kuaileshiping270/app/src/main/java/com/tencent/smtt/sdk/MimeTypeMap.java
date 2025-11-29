package com.tencent.smtt.sdk;

/* loaded from: classes4.dex */
public class MimeTypeMap {

    /* renamed from: a */
    public static MimeTypeMap f1321a;

    public static String getFileExtensionFromUrl(String str) {
        C2661x a = C2661x.m354a();
        return (a == null || !a.m351b()) ? android.webkit.MimeTypeMap.getFileExtensionFromUrl(str) : a.m349c().m307h(str);
    }

    public static synchronized MimeTypeMap getSingleton() {
        MimeTypeMap mimeTypeMap;
        synchronized (MimeTypeMap.class) {
            if (f1321a == null) {
                f1321a = new MimeTypeMap();
            }
            mimeTypeMap = f1321a;
        }
        return mimeTypeMap;
    }

    public String getExtensionFromMimeType(String str) {
        C2661x a = C2661x.m354a();
        return (a == null || !a.m351b()) ? android.webkit.MimeTypeMap.getSingleton().getExtensionFromMimeType(str) : a.m349c().m298l(str);
    }

    public String getMimeTypeFromExtension(String str) {
        C2661x a = C2661x.m354a();
        return (a == null || !a.m351b()) ? android.webkit.MimeTypeMap.getSingleton().getMimeTypeFromExtension(str) : a.m349c().m302j(str);
    }

    public boolean hasExtension(String str) {
        C2661x a = C2661x.m354a();
        return (a == null || !a.m351b()) ? android.webkit.MimeTypeMap.getSingleton().hasExtension(str) : a.m349c().m300k(str);
    }

    public boolean hasMimeType(String str) {
        C2661x a = C2661x.m354a();
        return (a == null || !a.m351b()) ? android.webkit.MimeTypeMap.getSingleton().hasMimeType(str) : a.m349c().m304i(str);
    }
}
