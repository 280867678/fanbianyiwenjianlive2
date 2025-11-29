package e.j.a.a;

import java.util.HashSet;

/* compiled from: ExoPlayerLibraryInfo.java */
/* loaded from: classes.dex */
public final class n {

    /* renamed from: a  reason: collision with root package name */
    public static final HashSet<String> f9786a = new HashSet<>();

    /* renamed from: b  reason: collision with root package name */
    public static String f9787b = "goog.exo.core";

    public static synchronized String a() {
        String str;
        synchronized (n.class) {
            str = f9787b;
        }
        return str;
    }

    public static synchronized void a(String str) {
        synchronized (n.class) {
            if (f9786a.add(str)) {
                f9787b += ", " + str;
            }
        }
    }
}
