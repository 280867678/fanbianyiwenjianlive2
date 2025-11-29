package com.scwang.smartrefresh.layout.p393b;

/* renamed from: com.scwang.smartrefresh.layout.b.b */
/* loaded from: classes.dex */
public enum RefreshState {
    None(0, false, false, false),
    PullDownToRefresh(1, true, false, false),
    PullUpToLoad(2, true, false, false),
    PullDownCanceled(1, false, false, false),
    PullUpCanceled(2, false, false, false),
    ReleaseToRefresh(1, true, false, false),
    ReleaseToLoad(2, true, false, false),
    ReleaseToTwoLevel(1, true, false, false),
    TwoLevelReleased(1, false, false, false),
    RefreshReleased(1, false, false, false),
    LoadReleased(2, false, false, false),
    Refreshing(1, false, true, false),
    Loading(2, false, true, false),
    TwoLevel(1, false, true, false),
    RefreshFinish(1, false, false, true),
    LoadFinish(2, false, false, true),
    TwoLevelFinish(1, false, false, true);
    

    /* renamed from: r */
    public final boolean f17715r;

    /* renamed from: s */
    public final boolean f17716s;

    /* renamed from: t */
    public final boolean f17717t;

    /* renamed from: u */
    public final boolean f17718u;

    /* renamed from: v */
    public final boolean f17719v;

    RefreshState(int i, boolean z, boolean z2, boolean z3) {
        boolean z4 = false;
        this.f17715r = i == 1;
        this.f17716s = i == 2 ? true : z4;
        this.f17717t = z;
        this.f17718u = z2;
        this.f17719v = z3;
    }
}
