package com.google.android.exoplayer2;

import java.util.HashSet;

/* compiled from: ExoPlayerLibraryInfo.java */
/* loaded from: classes.dex */
public final class l {
    private static final HashSet<String> a = new HashSet<>();
    private static String b = "goog.exo.core";

    public static synchronized String a() {
        String str;
        synchronized (l.class) {
            str = b;
        }
        return str;
    }

    public static synchronized void a(String str) {
        synchronized (l.class) {
            if (a.add(str)) {
                b += ", " + str;
            }
        }
    }
}
