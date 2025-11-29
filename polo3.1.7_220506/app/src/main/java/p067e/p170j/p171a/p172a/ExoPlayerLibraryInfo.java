package p067e.p170j.p171a.p172a;

import java.util.HashSet;

/* renamed from: e.j.a.a.n */
/* loaded from: classes.dex */
public final class ExoPlayerLibraryInfo {

    /* renamed from: a */
    public static final HashSet<String> f14806a = new HashSet<>();

    /* renamed from: b */
    public static String f14807b = "goog.exo.core";

    /* renamed from: a */
    public static synchronized String m7789a() {
        String str;
        synchronized (ExoPlayerLibraryInfo.class) {
            str = f14807b;
        }
        return str;
    }

    /* renamed from: a */
    public static synchronized void m7788a(String str) {
        synchronized (ExoPlayerLibraryInfo.class) {
            if (f14806a.add(str)) {
                f14807b += ", " + str;
            }
        }
    }
}
