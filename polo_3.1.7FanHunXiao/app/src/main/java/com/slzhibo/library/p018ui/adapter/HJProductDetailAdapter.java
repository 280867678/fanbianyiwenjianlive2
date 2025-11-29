package com.slzhibo.library.p018ui.adapter;

import android.widget.ImageView;
import com.slzhibo.library.R$drawable;
import com.slzhibo.library.R$id;
import com.slzhibo.library.model.HJProductDetailEntity;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.NumberUtils;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.adapter.BaseViewHolder;
import com.slzhibo.library.utils.transformations.RoundedCornersTransformation;
import p067e.p304t.p305a.p432i.C5991i;

/* renamed from: com.slzhibo.library.ui.adapter.HJProductDetailAdapter */
/* loaded from: classes2.dex */
public class HJProductDetailAdapter extends BaseQuickAdapter<HJProductDetailEntity, BaseViewHolder> {
    public HJProductDetailAdapter(int i) {
        super(i);
    }

    /* renamed from: a */
    public void convert(BaseViewHolder baseViewHolder, HJProductDetailEntity hJProductDetailEntity) {
        baseViewHolder.setText(R$id.tv_content_name, hJProductDetailEntity.fileName).setText(R$id.tv_duration, C5991i.m1478d(NumberUtils.string2long(hJProductDetailEntity.duration)));
        String str = hJProductDetailEntity.imgUrl;
        GlideUtils.loadRoundCornersImage(this.mContext, (ImageView) baseViewHolder.getView(R$id.iv_cover), str, 6, R$drawable.fq_ic_hj_video_default, RoundedCornersTransformation.CornerType.TOP, true);
    }
}
