package com.slzhibo.library.p115ui.adapter;

import android.content.Context;
import android.widget.ImageView;
import com.slzhibo.library.C6134R;
import com.slzhibo.library.model.HJProductEntity;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.DateUtils;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.adapter.BaseViewHolder;

/* renamed from: com.slzhibo.library.ui.adapter.HJProductBuyAdapter */
/* loaded from: classes6.dex */
public class HJProductBuyAdapter extends BaseQuickAdapter<HJProductEntity, BaseViewHolder> {
    public HJProductBuyAdapter(int i) {
        super(i);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void convert(BaseViewHolder baseViewHolder, HJProductEntity hJProductEntity) {
        BaseViewHolder text = baseViewHolder.setText(C6134R.C6139id.tv_anchor_name, hJProductEntity.shopUserName).setText(C6134R.C6139id.tv_product_name, hJProductEntity.productName).setText(C6134R.C6139id.tv_buy_time, this.mContext.getString(C6134R.string.fq_hj_buy_time_tips, DateUtils.formatSecondToDateFormat(hJProductEntity.createTime, "yyyy-MM-dd")));
        int i = C6134R.C6139id.tv_buy_price;
        Context context = this.mContext;
        BaseViewHolder text2 = text.setText(i, context.getString(C6134R.string.fq_hj_buy_paid_price, AppUtils.formatMoneyUnitStr(context, hJProductEntity.purchasedPrice, false)));
        int i2 = C6134R.C6139id.tv_original_price;
        Context context2 = this.mContext;
        text2.setText(i2, context2.getString(C6134R.string.fq_hj_buy_original_price, AppUtils.formatMoneyUnitStr(context2, hJProductEntity.getOriginalPrice(), false))).setVisible(C6134R.C6139id.tv_product_update, hJProductEntity.isUpdateFlag()).setVisible(C6134R.C6139id.rl_disable_bg, hJProductEntity.isForbiddenFlag()).addOnClickListener(C6134R.C6139id.tv_anchor_name);
        GlideUtils.loadAvatar(this.mContext, (ImageView) baseViewHolder.getView(C6134R.C6139id.iv_anchor_avatar), hJProductEntity.shopUserAvatar, C6134R.C6138drawable.fq_ic_placeholder_avatar);
        GlideUtils.loadRoundCornersImage(this.mContext, (ImageView) baseViewHolder.getView(C6134R.C6139id.iv_cover), hJProductEntity.productImage, 6, C6134R.C6138drawable.fq_ic_hj_cover_default);
    }
}
