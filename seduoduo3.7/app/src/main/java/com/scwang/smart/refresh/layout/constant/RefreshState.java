package com.scwang.smart.refresh.layout.constant;

/* loaded from: classes2.dex */
public enum RefreshState {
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
    

    /* renamed from: s */
    public final boolean f32863s;

    /* renamed from: t */
    public final boolean f32864t;

    /* renamed from: u */
    public final boolean f32865u;

    /* renamed from: v */
    public final boolean f32866v;

    /* renamed from: w */
    public final boolean f32867w;

    /* renamed from: x */
    public final boolean f32868x;

    /* renamed from: y */
    public final boolean f32869y;

    RefreshState(int i, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        boolean z6 = false;
        this.f32863s = i == 1;
        this.f32864t = i == 2 ? true : z6;
        this.f32866v = z;
        this.f32867w = z2;
        this.f32868x = z3;
        this.f32865u = z4;
        this.f32869y = z5;
    }

    /* renamed from: c */
    public RefreshState m8508c() {
        return (!this.f32863s || this.f32865u) ? this : values()[ordinal() + 1];
    }

    /* renamed from: d */
    public RefreshState m8507d() {
        return (!this.f32864t || this.f32865u) ? this : values()[ordinal() - 1];
    }
}
