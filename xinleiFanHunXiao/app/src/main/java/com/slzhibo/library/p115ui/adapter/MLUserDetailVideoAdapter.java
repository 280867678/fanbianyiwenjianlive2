package com.slzhibo.library.p115ui.adapter;

import android.widget.ImageView;
import com.slzhibo.library.C6128R;
import com.slzhibo.library.model.MLTabDetailEntity;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.adapter.BaseViewHolder;

/* renamed from: com.slzhibo.library.ui.adapter.MLUserDetailVideoAdapter */
/* loaded from: classes10.dex */
public class MLUserDetailVideoAdapter extends BaseQuickAdapter<MLTabDetailEntity, BaseViewHolder> {
    private boolean isVideoModel;

    public MLUserDetailVideoAdapter(int i, boolean z) {
        super(i);
        this.isVideoModel = z;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void convert(BaseViewHolder baseViewHolder, MLTabDetailEntity mLTabDetailEntity) {
        baseViewHolder.setText(C6128R.C6133id.tv_count, mLTabDetailEntity.watchTimes).setVisible(C6128R.C6133id.ll_count_bg, this.isVideoModel);
        GlideUtils.loadImage(this.mContext, (ImageView) baseViewHolder.getView(C6128R.C6133id.iv_cover), mLTabDetailEntity.imgUrl, C6128R.C6132drawable.fq_ic_placeholder);
    }
}
