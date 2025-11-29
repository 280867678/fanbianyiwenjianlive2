package com.slzhibo.library.ui.fragment;

import androidx.recyclerview.widget.GridLayoutManager;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter.SpanSizeLookup;

/* compiled from: lambda */
public final /* synthetic */ class -$$Lambda$HomeAllFragment$8tohl6ysIhtPbfPh_Zjt11hiP1Y implements SpanSizeLookup {
    private final /* synthetic */ HomeAllFragment f$0;
    private final /* synthetic */ boolean f$1;

    public /* synthetic */ -$$Lambda$HomeAllFragment$8tohl6ysIhtPbfPh_Zjt11hiP1Y(HomeAllFragment homeAllFragment, boolean z) {
        this.f$0 = homeAllFragment;
        this.f$1 = z;
    }

    public final int getSpanSize(GridLayoutManager gridLayoutManager, int i) {
        return this.f$0.lambda$onDataListSuccess$3$HomeAllFragment(this.f$1, gridLayoutManager, i);
    }
}
