package com.seven.movie.agent.mvp.adapter.provider;

import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.seven.movie.agent.C3715R;
import com.seven.movie.agent.mvp.model.req.MultiTypeData;
import com.seven.movie.commonres.recyclerview.HLWBaseViewHolder;

/* loaded from: classes9.dex */
public class UniversalPromotionNoDataProvider extends BaseItemProvider<MultiTypeData, HLWBaseViewHolder> {
    public void convert(HLWBaseViewHolder hLWBaseViewHolder, MultiTypeData multiTypeData, int i) {
    }

    @Override // com.chad.library.adapter.base.provider.BaseItemProvider
    public int viewType() {
        return 2;
    }

    @Override // com.chad.library.adapter.base.provider.BaseItemProvider
    public int layout() {
        return C3715R.C3722layout.item_promotion_nodata_provider;
    }
}
