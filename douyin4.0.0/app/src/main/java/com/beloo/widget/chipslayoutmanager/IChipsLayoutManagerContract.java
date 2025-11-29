package com.beloo.widget.chipslayoutmanager;

import androidx.annotation.IntRange;
import com.beloo.widget.chipslayoutmanager.p124b.p125a.IRowBreaker;

/* renamed from: com.beloo.widget.chipslayoutmanager.f */
/* loaded from: classes.dex */
interface IChipsLayoutManagerContract extends IPositionsContract, IScrollingContract {
    /* renamed from: a */
    void mo31992a(@IntRange(from = 1) Integer num);

    /* renamed from: a */
    void mo31980a(boolean z);

    /* renamed from: b */
    boolean mo31979b();

    /* renamed from: c */
    Integer mo31991c();

    /* renamed from: d */
    IRowBreaker mo31990d();

    /* renamed from: e */
    int mo31989e();

    @Orientation
    /* renamed from: p */
    int mo31975p();
}
