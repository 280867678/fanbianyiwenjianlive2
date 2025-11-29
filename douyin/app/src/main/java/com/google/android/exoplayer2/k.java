package com.google.android.exoplayer2;

import java.util.HashSet;

/* compiled from: ExoPlayerLibraryInfo.java */
/* loaded from: classes.dex */
public final class k {

    /* renamed from: a  reason: collision with root package name */
    public static final String f4943a = "ExoPlayer";

    /* renamed from: b  reason: collision with root package name */
    public static final String f4944b = "2.8.4";

    /* renamed from: c  reason: collision with root package name */
    public static final String f4945c = "ExoPlayerLib/2.8.4";

    /* renamed from: d  reason: collision with root package name */
    public static final int f4946d = 2008004;
    public static final boolean e = true;
    public static final boolean f = true;
    private static final HashSet<String> g = new HashSet<>();
    private static String h = "goog.exo.core";

    private k() {
    }

    public static synchronized String a() {
        String str;
        synchronized (k.class) {
            str = h;
        }
        return str;
    }

    public static synchronized void a(String str) {
        synchronized (k.class) {
            if (g.add(str)) {
                h += ", " + str;
            }
        }
    }
}
