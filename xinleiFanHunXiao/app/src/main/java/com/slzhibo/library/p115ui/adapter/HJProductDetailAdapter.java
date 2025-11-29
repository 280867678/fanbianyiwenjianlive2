package com.slzhibo.library.p115ui.adapter;

import android.widget.ImageView;
import com.slzhibo.library.C6128R;
import com.slzhibo.library.model.HJProductDetailEntity;
import com.slzhibo.library.utils.DateUtils;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.NumberUtils;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.adapter.BaseViewHolder;
import com.slzhibo.library.utils.transformations.RoundedCornersTransformation;

/* renamed from: com.slzhibo.library.ui.adapter.HJProductDetailAdapter */
/* loaded from: classes10.dex */
public class HJProductDetailAdapter extends BaseQuickAdapter<HJProductDetailEntity, BaseViewHolder> {
    public HJProductDetailAdapter(int i) {
        super(i);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void convert(BaseViewHolder baseViewHolder, HJProductDetailEntity hJProductDetailEntity) {
        baseViewHolder.setText(C6128R.C6133id.tv_content_name, hJProductDetailEntity.fileName).setText(C6128R.C6133id.tv_duration, DateUtils.secondToMinutesString(NumberUtils.string2long(hJProductDetailEntity.duration)));
        String str = hJProductDetailEntity.imgUrl;
        GlideUtils.loadRoundCornersImage(this.mContext, (ImageView) baseViewHolder.getView(C6128R.C6133id.iv_cover), str, 6, C6128R.C6132drawable.fq_ic_hj_video_default, RoundedCornersTransformation.CornerType.TOP, true);
    }
}
