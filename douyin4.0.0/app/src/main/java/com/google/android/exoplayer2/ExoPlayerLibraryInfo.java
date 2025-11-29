package com.google.android.exoplayer2;

import java.util.HashSet;

/* renamed from: com.google.android.exoplayer2.l */
/* loaded from: classes.dex */
public final class ExoPlayerLibraryInfo {

    /* renamed from: a */
    public static final String f17325a = "ExoPlayer";

    /* renamed from: b */
    public static final String f17326b = "2.8.4";

    /* renamed from: c */
    public static final String f17327c = "ExoPlayerLib/2.8.4";

    /* renamed from: d */
    public static final int f17328d = 2008004;

    /* renamed from: e */
    public static final boolean f17329e = true;

    /* renamed from: f */
    public static final boolean f17330f = true;

    /* renamed from: g */
    private static final HashSet<String> f17331g = new HashSet<>();

    /* renamed from: h */
    private static String f17332h = "goog.exo.core";

    private ExoPlayerLibraryInfo() {
    }

    /* renamed from: a */
    public static synchronized String m25208a() {
        String str;
        synchronized (ExoPlayerLibraryInfo.class) {
            str = f17332h;
        }
        return str;
    }

    /* renamed from: a */
    public static synchronized void m25207a(String str) {
        synchronized (ExoPlayerLibraryInfo.class) {
            if (f17331g.add(str)) {
                f17332h += ", " + str;
            }
        }
    }
}
