package com.google.android.material.transition;

/* loaded from: classes.dex */
public class FadeModeResult {

    /* renamed from: a */
    public final int f24034a;

    /* renamed from: b */
    public final int f24035b;

    /* renamed from: c */
    public final boolean f24036c;

    public FadeModeResult(int i, int i2, boolean z) {
        this.f24034a = i;
        this.f24035b = i2;
        this.f24036c = z;
    }

    /* renamed from: a */
    public static FadeModeResult m19361a(int i, int i2) {
        return new FadeModeResult(i, i2, true);
    }

    /* renamed from: b */
    public static FadeModeResult m19360b(int i, int i2) {
        return new FadeModeResult(i, i2, false);
    }
}
