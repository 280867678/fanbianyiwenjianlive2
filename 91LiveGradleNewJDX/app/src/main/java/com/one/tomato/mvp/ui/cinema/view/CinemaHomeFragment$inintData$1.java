package com.one.tomato.mvp.ui.cinema.view;

import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: CinemaHomeFragment.kt */
/* loaded from: classes3.dex */
final class CinemaHomeFragment$inintData$1 extends Lambda implements Function0<Unit> {
    final /* synthetic */ CinemaHomeFragment this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CinemaHomeFragment$inintData$1(CinemaHomeFragment cinemaHomeFragment) {
        super(0);
        this.this$0 = cinemaHomeFragment;
    }

    @Override // kotlin.jvm.functions.Function0
    /* renamed from: invoke  reason: avoid collision after fix types in other method */
    public final void invoke2() {
        CinemaHomeHeadView cinemaHomeHeadView;
        SmartRefreshLayout refreshLayout;
        cinemaHomeHeadView = this.this$0.headView;
        if (cinemaHomeHeadView != null) {
            cinemaHomeHeadView.showNoData(false);
        }
        refreshLayout = this.this$0.getRefreshLayout();
        if (refreshLayout != null) {
            refreshLayout.autoRefresh();
        }
    }
}
