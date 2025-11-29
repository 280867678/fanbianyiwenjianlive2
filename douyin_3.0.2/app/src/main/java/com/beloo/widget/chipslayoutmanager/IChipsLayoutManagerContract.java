package com.beloo.widget.chipslayoutmanager;

import androidx.annotation.IntRange;
import com.beloo.widget.chipslayoutmanager.p117b.p118a.IRowBreaker;

/* renamed from: com.beloo.widget.chipslayoutmanager.f */
/* loaded from: classes.dex */
interface IChipsLayoutManagerContract extends IPositionsContract, IScrollingContract {
    /* renamed from: a */
    void mo28143a(@IntRange(from = 1) Integer num);

    /* renamed from: a */
    void mo28131a(boolean z);

    /* renamed from: c */
    boolean mo28129c();

    /* renamed from: f */
    Integer mo28142f();

    /* renamed from: j */
    IRowBreaker mo28141j();

    /* renamed from: k */
    int mo28140k();

    @Orientation
    /* renamed from: w */
    int mo28126w();
}
