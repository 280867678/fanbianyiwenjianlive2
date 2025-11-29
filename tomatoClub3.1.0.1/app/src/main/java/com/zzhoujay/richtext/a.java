package com.zzhoujay.richtext;

import android.graphics.Color;
import android.support.annotation.ColorInt;

/* compiled from: LinkHolder.java */
/* loaded from: classes2.dex */
public class a {
    private static final int d = Color.parseColor("#4078C0");
    private final String a;
    @ColorInt
    private int b = d;
    private boolean c = true;

    public a(String str) {
        this.a = str;
    }

    @ColorInt
    public int a() {
        return this.b;
    }

    public String b() {
        return this.a;
    }

    public boolean c() {
        return this.c;
    }
}
