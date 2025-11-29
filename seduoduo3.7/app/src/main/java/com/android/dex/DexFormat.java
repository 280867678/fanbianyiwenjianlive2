package com.android.dex;

/* loaded from: classes.dex */
public final class DexFormat {
    /* renamed from: a */
    public static String m35173a(int i) {
        String str = "039";
        if (i < 28 && i < 28) {
            str = i >= 26 ? "038" : i >= 24 ? "037" : "035";
        }
        return "dex\n" + str + "\u0000";
    }
}
