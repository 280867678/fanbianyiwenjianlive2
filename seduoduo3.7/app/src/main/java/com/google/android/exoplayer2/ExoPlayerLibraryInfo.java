package com.google.android.exoplayer2;

import android.os.Build;
import java.util.HashSet;

/* loaded from: classes.dex */
public final class ExoPlayerLibraryInfo {
    @Deprecated

    /* renamed from: a */
    public static final String f13911a;

    /* renamed from: b */
    public static final HashSet<String> f13912b = new HashSet<>();

    /* renamed from: c */
    public static String f13913c = "goog.exo.core";

    static {
        String str = Build.VERSION.RELEASE;
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 57);
        sb.append("ExoPlayerLib/2.14.2 (Linux; Android ");
        sb.append(str);
        sb.append(") ");
        sb.append("ExoPlayerLib/2.14.2");
        f13911a = sb.toString();
    }

    /* renamed from: a */
    public static synchronized String m30544a() {
        String str;
        synchronized (ExoPlayerLibraryInfo.class) {
            str = f13913c;
        }
        return str;
    }

    /* renamed from: a */
    public static synchronized void m30543a(String str) {
        synchronized (ExoPlayerLibraryInfo.class) {
            if (f13912b.add(str)) {
                String str2 = f13913c;
                StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 2 + String.valueOf(str).length());
                sb.append(str2);
                sb.append(", ");
                sb.append(str);
                f13913c = sb.toString();
            }
        }
    }
}
