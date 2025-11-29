package com.slzhibo.library.ui.fragment;

import androidx.recyclerview.widget.GridLayoutManager;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter.SpanSizeLookup;

/* compiled from: lambda */
public final /* synthetic */ class -$$Lambda$MLHomeHotFragment$lMwY9EZlrF7u8P1pl4qwovv_WFo implements SpanSizeLookup {
    private final /* synthetic */ MLHomeHotFragment f$0;
    private final /* synthetic */ boolean f$1;

    public /* synthetic */ -$$Lambda$MLHomeHotFragment$lMwY9EZlrF7u8P1pl4qwovv_WFo(MLHomeHotFragment mLHomeHotFragment, boolean z) {
        this.f$0 = mLHomeHotFragment;
        this.f$1 = z;
    }

    public final int getSpanSize(GridLayoutManager gridLayoutManager, int i) {
        return this.f$0.lambda$onDataListSuccess$4$MLHomeHotFragment(this.f$1, gridLayoutManager, i);
    }
}
