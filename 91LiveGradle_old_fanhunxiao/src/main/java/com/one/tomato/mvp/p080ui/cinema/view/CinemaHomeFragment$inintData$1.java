package com.one.tomato.mvp.p080ui.cinema.view;

import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import kotlin.Unit;
import kotlin.jvm.functions.Functions;
import kotlin.jvm.internal.Lambda;

/* renamed from: com.one.tomato.mvp.ui.cinema.view.CinemaHomeFragment$inintData$1 */
/* compiled from: CinemaHomeFragment.kt */
final class CinemaHomeFragment$inintData$1 extends Lambda implements Functions<Unit> {
    final /* synthetic */ CinemaHomeFragment this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    CinemaHomeFragment$inintData$1(CinemaHomeFragment cinemaHomeFragment) {
        super(0);
        this.this$0 = cinemaHomeFragment;
    }

    @Override // kotlin.jvm.functions.Functions
    public final void invoke() {
        CinemaHomeHeadView access$getHeadView$p = CinemaHomeFragment.access$getHeadView$p(this.this$0);
        if (access$getHeadView$p != null) {
            access$getHeadView$p.showNoData(false);
        }
        SmartRefreshLayout access$getRefreshLayout$p = CinemaHomeFragment.access$getRefreshLayout$p(this.this$0);
        if (access$getRefreshLayout$p != null) {
            access$getRefreshLayout$p.autoRefresh();
        }
    }
}
