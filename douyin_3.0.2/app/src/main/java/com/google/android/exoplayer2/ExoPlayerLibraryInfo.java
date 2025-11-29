package com.google.android.exoplayer2;

import java.util.HashSet;

/* renamed from: com.google.android.exoplayer2.l */
/* loaded from: classes.dex */
public final class ExoPlayerLibraryInfo {

    /* renamed from: a */
    public static final String f15299a = "ExoPlayer";

    /* renamed from: b */
    public static final String f15300b = "2.8.4";

    /* renamed from: c */
    public static final String f15301c = "ExoPlayerLib/2.8.4";

    /* renamed from: d */
    public static final int f15302d = 2008004;

    /* renamed from: e */
    public static final boolean f15303e = true;

    /* renamed from: f */
    public static final boolean f15304f = true;

    /* renamed from: g */
    private static final HashSet<String> f15305g = new HashSet<>();

    /* renamed from: h */
    private static String f15306h = "goog.exo.core";

    private ExoPlayerLibraryInfo() {
    }

    /* renamed from: a */
    public static synchronized String m22623a() {
        String str;
        synchronized (ExoPlayerLibraryInfo.class) {
            str = f15306h;
        }
        return str;
    }

    /* renamed from: a */
    public static synchronized void m22622a(String str) {
        synchronized (ExoPlayerLibraryInfo.class) {
            if (f15305g.add(str)) {
                f15306h += ", " + str;
            }
        }
    }
}
