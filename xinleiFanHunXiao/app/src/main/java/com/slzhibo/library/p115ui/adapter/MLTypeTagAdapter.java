package com.slzhibo.library.p115ui.adapter;

import android.widget.ImageView;
import com.slzhibo.library.C6128R;
import com.slzhibo.library.model.LabelEntity;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.adapter.BaseViewHolder;

/* renamed from: com.slzhibo.library.ui.adapter.MLTypeTagAdapter */
/* loaded from: classes10.dex */
public class MLTypeTagAdapter extends BaseQuickAdapter<LabelEntity, BaseViewHolder> {
    public MLTypeTagAdapter(int i) {
        super(i);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void convert(BaseViewHolder baseViewHolder, LabelEntity labelEntity) {
        baseViewHolder.setText(C6128R.C6133id.tv_title, labelEntity.name);
        ImageView imageView = (ImageView) baseViewHolder.getView(C6128R.C6133id.iv_img);
        if (!labelEntity.isMoreTypeTag()) {
            GlideUtils.loadImageForAllFormat(this.mContext, imageView, labelEntity.style, C6128R.C6132drawable.fq_ic_ml_recommend_default);
        } else if (labelEntity.isSelected) {
            GlideUtils.loadImage(this.mContext, imageView, C6128R.C6132drawable.fq_ic_ml_recommend_more_pull_up);
        } else {
            GlideUtils.loadImage(this.mContext, imageView, C6128R.C6132drawable.fq_ic_ml_recommend_more_pull_down);
        }
    }
}
