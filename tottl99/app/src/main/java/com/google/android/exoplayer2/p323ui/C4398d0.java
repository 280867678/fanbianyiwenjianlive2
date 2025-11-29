package com.google.android.exoplayer2.p323ui;

import android.graphics.Color;
import p063c.p118i.p119a.p120a.p165p2.C2458p0;

/* renamed from: com.google.android.exoplayer2.ui.d0 */
/* loaded from: classes.dex */
final class C4398d0 {
    /* renamed from: a */
    public static String m19304a(String str) {
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 5 + String.valueOf(str).length());
        sb.append(".");
        sb.append(str);
        sb.append(",.");
        sb.append(str);
        sb.append(" *");
        return sb.toString();
    }

    /* renamed from: b */
    public static String m19305b(int i) {
        return C2458p0.m11898C("rgba(%d,%d,%d,%.3f)", Integer.valueOf(Color.red(i)), Integer.valueOf(Color.green(i)), Integer.valueOf(Color.blue(i)), Double.valueOf(Color.alpha(i) / 255.0d));
    }
}
