package com.slzhibo.library.p115ui.adapter;

import android.widget.ImageView;
import com.slzhibo.library.C6128R;
import com.slzhibo.library.model.HJProductEntity;
import com.slzhibo.library.model.HJProductSectionEntity;
import com.slzhibo.library.utils.DateUtils;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.adapter.BaseSectionQuickAdapter;
import com.slzhibo.library.utils.adapter.BaseViewHolder;
import java.util.List;

/* renamed from: com.slzhibo.library.ui.adapter.HJProductDynamicAdapter */
/* loaded from: classes10.dex */
public class HJProductDynamicAdapter extends BaseSectionQuickAdapter<HJProductSectionEntity, BaseViewHolder> {
    public HJProductDynamicAdapter(int i, int i2, List<HJProductSectionEntity> list) {
        super(i, i2, list);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void convert(BaseViewHolder baseViewHolder, HJProductSectionEntity hJProductSectionEntity) {
        HJProductEntity hJProductEntity = (HJProductEntity) hJProductSectionEntity.f3213t;
        baseViewHolder.setText(C6128R.C6133id.tv_product_name, getProductNameStr(hJProductEntity));
        GlideUtils.loadRoundCornersImage(this.mContext, (ImageView) baseViewHolder.getView(C6128R.C6133id.iv_cover), hJProductEntity.image, 6, C6128R.C6132drawable.fq_ic_hj_cover_default);
    }

    private String getProductNameStr(HJProductEntity hJProductEntity) {
        if (!hJProductEntity.isSubscribeFlag() && hJProductEntity.isFollowAnchorFlag()) {
            return this.mContext.getString(C6128R.string.fq_hj_dynamic_follow_tips, hJProductEntity.anchorName, hJProductEntity.productName);
        }
        return this.mContext.getString(C6128R.string.fq_hj_dynamic_subscribe_tips, hJProductEntity.productName);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void convertHead(BaseViewHolder baseViewHolder, HJProductSectionEntity hJProductSectionEntity) {
        long j = hJProductSectionEntity.sectionCreateTime;
        String str = hJProductSectionEntity.header;
        if (j > 0) {
            str = DateUtils.getFriendlyTimeSpanByNow_2(this.mContext, j);
        }
        baseViewHolder.setText(C6128R.C6133id.tv_time, str);
    }
}
