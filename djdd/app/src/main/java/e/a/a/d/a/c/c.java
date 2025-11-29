package e.a.a.d.a.c;

import e.a.a.d.a.a;

/* compiled from: DanmakuLoaderFactory.java */
/* loaded from: classes.dex */
public class c {
    public static String TAG_ACFUN = "acfun";
    public static String TAG_BILI = "bili";

    public static a a(String str) {
        if (TAG_BILI.equalsIgnoreCase(str)) {
            return b.a();
        }
        if (TAG_ACFUN.equalsIgnoreCase(str)) {
            return a.a();
        }
        return null;
    }
}
