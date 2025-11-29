package com.google.android.exoplayer2;

import java.util.HashSet;

/* renamed from: com.google.android.exoplayer2.m */
/* loaded from: classes4.dex */
public final class C6256m {

    /* renamed from: a */
    public static final String f19453a = "ExoPlayer";

    /* renamed from: b */
    public static final String f19454b = "2.8.3";

    /* renamed from: c */
    public static final String f19455c = "ExoPlayerLib/2.8.3";

    /* renamed from: d */
    public static final int f19456d = 2008003;

    /* renamed from: e */
    public static final boolean f19457e = true;

    /* renamed from: f */
    public static final boolean f19458f = true;

    /* renamed from: g */
    private static final HashSet<String> f19459g = new HashSet<>();

    /* renamed from: h */
    private static String f19460h = "goog.exo.core";

    private C6256m() {
    }

    /* renamed from: a */
    public static synchronized String m50024a() {
        String str;
        synchronized (C6256m.class) {
            str = f19460h;
        }
        return str;
    }

    /* renamed from: a */
    public static synchronized void m50023a(String str) {
        synchronized (C6256m.class) {
            if (f19459g.add(str)) {
                f19460h += ", " + str;
            }
        }
    }
}
