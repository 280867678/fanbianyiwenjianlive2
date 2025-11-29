package com.slzhibo.library.p115ui.adapter;

import com.slzhibo.library.C6128R;
import com.slzhibo.library.model.MLCityEntity;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.adapter.BaseViewHolder;

/* renamed from: com.slzhibo.library.ui.adapter.MLHotCityAdapter */
/* loaded from: classes10.dex */
public class MLHotCityAdapter extends BaseQuickAdapter<MLCityEntity, BaseViewHolder> {
    public MLHotCityAdapter(int i) {
        super(i);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void convert(BaseViewHolder baseViewHolder, MLCityEntity mLCityEntity) {
        baseViewHolder.setText(C6128R.C6133id.tv_title, mLCityEntity.getShort_name());
    }
}
