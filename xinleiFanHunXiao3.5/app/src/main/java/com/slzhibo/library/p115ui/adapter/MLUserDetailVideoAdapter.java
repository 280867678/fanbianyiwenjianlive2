package com.slzhibo.library.p115ui.adapter;

import android.widget.ImageView;
import com.slzhibo.library.C6134R;
import com.slzhibo.library.model.MLTabDetailEntity;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.adapter.BaseViewHolder;

/* renamed from: com.slzhibo.library.ui.adapter.MLUserDetailVideoAdapter */
/* loaded from: classes6.dex */
public class MLUserDetailVideoAdapter extends BaseQuickAdapter<MLTabDetailEntity, BaseViewHolder> {
    private boolean isVideoModel;

    public MLUserDetailVideoAdapter(int i, boolean z) {
        super(i);
        this.isVideoModel = z;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void convert(BaseViewHolder baseViewHolder, MLTabDetailEntity mLTabDetailEntity) {
        baseViewHolder.setText(C6134R.C6139id.tv_count, mLTabDetailEntity.watchTimes).setVisible(C6134R.C6139id.ll_count_bg, this.isVideoModel);
        GlideUtils.loadImage(this.mContext, (ImageView) baseViewHolder.getView(C6134R.C6139id.iv_cover), mLTabDetailEntity.imgUrl, C6134R.C6138drawable.fq_ic_placeholder);
    }
}
