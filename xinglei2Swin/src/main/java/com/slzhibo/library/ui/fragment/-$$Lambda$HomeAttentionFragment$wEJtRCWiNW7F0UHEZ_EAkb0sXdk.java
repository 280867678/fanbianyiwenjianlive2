package com.slzhibo.library.ui.fragment;

import androidx.recyclerview.widget.GridLayoutManager;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter.SpanSizeLookup;

/* compiled from: lambda */
public final /* synthetic */ class -$$Lambda$HomeAttentionFragment$wEJtRCWiNW7F0UHEZ_EAkb0sXdk implements SpanSizeLookup {
    private final /* synthetic */ boolean f$0;
    private final /* synthetic */ int f$1;

    public /* synthetic */ -$$Lambda$HomeAttentionFragment$wEJtRCWiNW7F0UHEZ_EAkb0sXdk(boolean z, int i) {
        this.f$0 = z;
        this.f$1 = i;
    }

    public final int getSpanSize(GridLayoutManager gridLayoutManager, int i) {
        return HomeAttentionFragment.lambda$onAttentionListSuccess$4(this.f$0, this.f$1, gridLayoutManager, i);
    }
}
