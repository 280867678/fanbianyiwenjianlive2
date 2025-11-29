package com.slzhibo.library.p115ui.adapter;

import android.text.TextUtils;
import android.widget.ImageView;
import com.slzhibo.library.C6128R;
import com.slzhibo.library.model.LabelEntity;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.adapter.BaseViewHolder;

/* renamed from: com.slzhibo.library.ui.adapter.MLReportImgUploadAdapter */
/* loaded from: classes10.dex */
public class MLReportImgUploadAdapter extends BaseQuickAdapter<LabelEntity, BaseViewHolder> {
    public MLReportImgUploadAdapter(int i) {
        super(i);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void convert(BaseViewHolder baseViewHolder, LabelEntity labelEntity) {
        ImageView imageView = (ImageView) baseViewHolder.getView(C6128R.C6133id.iv_img);
        ImageView imageView2 = (ImageView) baseViewHolder.getView(C6128R.C6133id.iv_delete);
        baseViewHolder.addOnClickListener(C6128R.C6133id.iv_delete);
        if (!TextUtils.isEmpty(labelEntity.f3099id)) {
            imageView2.setVisibility(4);
            GlideUtils.loadImage(this.mContext, imageView, C6128R.C6132drawable.fq_ic_ml_img_upload_add);
            return;
        }
        imageView2.setVisibility(0);
        GlideUtils.loadRoundCornersImage(this.mContext, imageView, labelEntity.img, 10, C6128R.C6132drawable.fq_ic_hj_cover_default);
    }
}
