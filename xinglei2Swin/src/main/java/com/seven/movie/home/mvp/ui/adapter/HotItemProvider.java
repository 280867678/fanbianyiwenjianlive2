package com.seven.movie.home.mvp.ui.adapter;

import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.seven.movie.commonres.adapter.multihelper.MultiTypeItem;
import com.seven.movie.commonres.recyclerview.HLWBaseViewHolder;
import com.seven.movie.home.R;

@Deprecated
public class HotItemProvider extends BaseItemProvider<MultiTypeItem, HLWBaseViewHolder> {
    public void convert(HLWBaseViewHolder hLWBaseViewHolder, MultiTypeItem multiTypeItem, int i) {
    }

    public int viewType() {
        return 3;
    }

    public int layout() {
        return R.layout.item_home_recommend;
    }
}
