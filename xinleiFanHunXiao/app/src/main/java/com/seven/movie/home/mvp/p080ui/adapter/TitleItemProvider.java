package com.seven.movie.home.mvp.p080ui.adapter;

import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.seven.movie.commonres.adapter.multihelper.MultiTypeItem;
import com.seven.movie.commonres.recyclerview.HLWBaseViewHolder;
import com.seven.movie.home.C4540R;
import com.seven.movie.home.mvp.p080ui.adapter.oldmulti.MultiTypeItemHelper;

/* renamed from: com.seven.movie.home.mvp.ui.adapter.TitleItemProvider */
/* loaded from: classes12.dex */
public class TitleItemProvider extends BaseItemProvider<MultiTypeItem, HLWBaseViewHolder> {
    @Override // com.chad.library.adapter.base.provider.BaseItemProvider
    public int viewType() {
        return MultiTypeItemHelper.ITEM_TYPE_BASE_TITLE;
    }

    @Override // com.chad.library.adapter.base.provider.BaseItemProvider
    public int layout() {
        return C4540R.C4547layout.item_home_title;
    }

    public void convert(HLWBaseViewHolder hLWBaseViewHolder, MultiTypeItem multiTypeItem, int i) {
        hLWBaseViewHolder.setText(C4540R.C4545id.tv_home_tab_channel, multiTypeItem.getData() == null ? "" : (String) multiTypeItem.getData());
    }
}
