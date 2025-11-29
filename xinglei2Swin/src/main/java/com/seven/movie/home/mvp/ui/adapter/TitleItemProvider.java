package com.seven.movie.home.mvp.ui.adapter;

import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.seven.movie.commonres.adapter.multihelper.MultiTypeItem;
import com.seven.movie.commonres.recyclerview.HLWBaseViewHolder;
import com.seven.movie.home.R;
import com.seven.movie.home.mvp.ui.adapter.oldmulti.MultiTypeItemHelper;

public class TitleItemProvider extends BaseItemProvider<MultiTypeItem, HLWBaseViewHolder> {
    public int viewType() {
        return MultiTypeItemHelper.ITEM_TYPE_BASE_TITLE;
    }

    public int layout() {
        return R.layout.item_home_title;
    }

    public void convert(HLWBaseViewHolder hLWBaseViewHolder, MultiTypeItem multiTypeItem, int i) {
        hLWBaseViewHolder.setText(R.id.tv_home_tab_channel, multiTypeItem.getData() == 0 ? "" : (String) multiTypeItem.getData());
    }
}
