package com.seven.movie.common.base;

import com.seven.movie.commonres.widget.FilterClassificationNewView.SelectTypeListener;
import com.seven.movie.commonservice.lvideo.bean.SearchTypep;

/* compiled from: lambda */
public final /* synthetic */ class -$$Lambda$BaseFilterFragment$AxNijFfX89CT24h5Xj7ubLjl0nc implements SelectTypeListener {
    private final /* synthetic */ BaseFilterFragment f$0;

    public /* synthetic */ -$$Lambda$BaseFilterFragment$AxNijFfX89CT24h5Xj7ubLjl0nc(BaseFilterFragment baseFilterFragment) {
        this.f$0 = baseFilterFragment;
    }

    public final void onChangeSearchType(SearchTypep searchTypep, int i) {
        this.f$0.lambda$initClassificationView$3$BaseFilterFragment(searchTypep, i);
    }
}
