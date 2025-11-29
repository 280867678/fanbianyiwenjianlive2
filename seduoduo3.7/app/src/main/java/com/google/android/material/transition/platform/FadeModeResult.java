package com.google.android.material.transition.platform;

/* loaded from: classes.dex */
public class FadeModeResult {

    /* renamed from: a */
    public final int f24182a;

    /* renamed from: b */
    public final int f24183b;

    /* renamed from: c */
    public final boolean f24184c;

    public FadeModeResult(int i, int i2, boolean z) {
        this.f24182a = i;
        this.f24183b = i2;
        this.f24184c = z;
    }

    /* renamed from: a */
    public static FadeModeResult m19257a(int i, int i2) {
        return new FadeModeResult(i, i2, true);
    }

    /* renamed from: b */
    public static FadeModeResult m19256b(int i, int i2) {
        return new FadeModeResult(i, i2, false);
    }
}
