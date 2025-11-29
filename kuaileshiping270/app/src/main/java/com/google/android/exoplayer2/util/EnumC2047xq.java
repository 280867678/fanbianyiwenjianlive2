package com.google.android.exoplayer2.util;

/* renamed from: com.google.android.exoplayer2.util.xq */
/* loaded from: classes3.dex */
public enum EnumC2047xq {
    None(0, false, false, false, false, false),
    PullDownToRefresh(1, true, false, false, false, false),
    PullUpToLoad(2, true, false, false, false, false),
    PullDownCanceled(1, false, false, false, false, false),
    PullUpCanceled(2, false, false, false, false, false),
    ReleaseToRefresh(1, true, false, false, false, true),
    ReleaseToLoad(2, true, false, false, false, true),
    ReleaseToTwoLevel(1, true, false, false, true, true),
    TwoLevelReleased(1, false, false, false, true, false),
    RefreshReleased(1, false, false, false, false, false),
    LoadReleased(2, false, false, false, false, false),
    Refreshing(1, false, true, false, false, false),
    Loading(2, false, true, false, false, false),
    TwoLevel(1, false, true, false, true, false),
    RefreshFinish(1, false, false, true, false, false),
    LoadFinish(2, false, false, true, false, false),
    TwoLevelFinish(1, false, false, true, true, false);
    
    public final boolean OooO;
    public final boolean OooO0Oo;
    public final boolean OooO0o;
    public final boolean OooO0o0;
    public final boolean OooO0oO;
    public final boolean OooO0oo;
    public final boolean OooOO0;

    EnumC2047xq(int i, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        boolean z6 = false;
        this.OooO0Oo = i == 1;
        this.OooO0o0 = i == 2 ? true : z6;
        this.OooO0oO = z;
        this.OooO0oo = z2;
        this.OooO = z3;
        this.OooO0o = z4;
        this.OooOO0 = z5;
    }

    public EnumC2047xq OooO00o() {
        return (!this.OooO0Oo || this.OooO0o) ? this : values()[ordinal() + 1];
    }

    public EnumC2047xq OooO0O0() {
        return (!this.OooO0o0 || this.OooO0o) ? this : values()[ordinal() - 1];
    }
}
