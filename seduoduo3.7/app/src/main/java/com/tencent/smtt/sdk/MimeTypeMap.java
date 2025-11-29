package com.tencent.smtt.sdk;

/* loaded from: classes2.dex */
public class MimeTypeMap {

    /* renamed from: a */
    public static MimeTypeMap f33186a;

    public static String getFileExtensionFromUrl(String str) {
        C4851u a = C4851u.m7803a();
        return (a == null || !a.m7800b()) ? android.webkit.MimeTypeMap.getFileExtensionFromUrl(str) : a.m7798c().m7697h(str);
    }

    public static synchronized MimeTypeMap getSingleton() {
        MimeTypeMap mimeTypeMap;
        synchronized (MimeTypeMap.class) {
            if (f33186a == null) {
                f33186a = new MimeTypeMap();
            }
            mimeTypeMap = f33186a;
        }
        return mimeTypeMap;
    }

    public String getExtensionFromMimeType(String str) {
        C4851u a = C4851u.m7803a();
        return (a == null || !a.m7800b()) ? android.webkit.MimeTypeMap.getSingleton().getExtensionFromMimeType(str) : a.m7798c().m7688l(str);
    }

    public String getMimeTypeFromExtension(String str) {
        C4851u a = C4851u.m7803a();
        return (a == null || !a.m7800b()) ? android.webkit.MimeTypeMap.getSingleton().getMimeTypeFromExtension(str) : a.m7798c().m7692j(str);
    }

    public boolean hasExtension(String str) {
        C4851u a = C4851u.m7803a();
        return (a == null || !a.m7800b()) ? android.webkit.MimeTypeMap.getSingleton().hasExtension(str) : a.m7798c().m7690k(str);
    }

    public boolean hasMimeType(String str) {
        C4851u a = C4851u.m7803a();
        return (a == null || !a.m7800b()) ? android.webkit.MimeTypeMap.getSingleton().hasMimeType(str) : a.m7798c().m7694i(str);
    }
}
