package com.google.android.exoplayer2.text.ttml;

/* renamed from: com.google.android.exoplayer2.text.ttml.c */
/* loaded from: classes.dex */
final class TtmlRegion {

    /* renamed from: a */
    public final String f19497a;

    /* renamed from: b */
    public final float f19498b;

    /* renamed from: c */
    public final float f19499c;

    /* renamed from: d */
    public final int f19500d;

    /* renamed from: e */
    public final int f19501e;

    /* renamed from: f */
    public final float f19502f;

    /* renamed from: g */
    public final int f19503g;

    /* renamed from: h */
    public final float f19504h;

    public TtmlRegion(String str) {
        this(str, Float.MIN_VALUE, Float.MIN_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE, Float.MIN_VALUE, Integer.MIN_VALUE, Float.MIN_VALUE);
    }

    public TtmlRegion(String str, float f, float f2, int i, int i2, float f3, int i3, float f4) {
        this.f19497a = str;
        this.f19498b = f;
        this.f19499c = f2;
        this.f19500d = i;
        this.f19501e = i2;
        this.f19502f = f3;
        this.f19503g = i3;
        this.f19504h = f4;
    }
}
