package com.seven.movie.home.mvp.p080ui.adapter;

import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.seven.movie.commonres.adapter.multihelper.MultiTypeItem;
import com.seven.movie.commonres.recyclerview.HLWBaseViewHolder;
import com.seven.movie.home.C4541R;

@Deprecated
/* renamed from: com.seven.movie.home.mvp.ui.adapter.HotItemProvider */
/* loaded from: classes12.dex */
public class HotItemProvider extends BaseItemProvider<MultiTypeItem, HLWBaseViewHolder> {
    public void convert(HLWBaseViewHolder hLWBaseViewHolder, MultiTypeItem multiTypeItem, int i) {
    }

    @Override // com.chad.library.adapter.base.provider.BaseItemProvider
    public int viewType() {
        return 3;
    }

    @Override // com.chad.library.adapter.base.provider.BaseItemProvider
    public int layout() {
        return C4541R.C4548layout.item_home_recommend;
    }
}
