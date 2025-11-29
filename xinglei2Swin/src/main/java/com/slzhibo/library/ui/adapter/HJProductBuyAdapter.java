package com.slzhibo.library.ui.adapter;

import android.widget.ImageView;
import com.slzhibo.library.R;
import com.slzhibo.library.model.HJProductEntity;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.DateUtils;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.adapter.BaseViewHolder;

public class HJProductBuyAdapter extends BaseQuickAdapter<HJProductEntity, BaseViewHolder> {
    public HJProductBuyAdapter(int i) {
        super(i);
    }

    protected void convert(BaseViewHolder baseViewHolder, HJProductEntity hJProductEntity) {
        baseViewHolder.setText(R.id.tv_anchor_name, hJProductEntity.shopUserName).setText(R.id.tv_product_name, hJProductEntity.productName).setText(R.id.tv_buy_time, this.mContext.getString(R.string.fq_hj_buy_time_tips, new Object[]{DateUtils.formatSecondToDateFormat(hJProductEntity.createTime, "yyyy-MM-dd")})).setText(R.id.tv_buy_price, this.mContext.getString(R.string.fq_hj_buy_paid_price, new Object[]{AppUtils.formatMoneyUnitStr(r2, hJProductEntity.purchasedPrice, false)})).setText(R.id.tv_original_price, this.mContext.getString(R.string.fq_hj_buy_original_price, new Object[]{AppUtils.formatMoneyUnitStr(r2, hJProductEntity.getOriginalPrice(), false)})).setVisible(R.id.tv_product_update, hJProductEntity.isUpdateFlag()).setVisible(R.id.rl_disable_bg, hJProductEntity.isForbiddenFlag()).addOnClickListener(new int[]{R.id.tv_anchor_name});
        ImageView imageView = (ImageView) baseViewHolder.getView(R.id.iv_cover);
        GlideUtils.loadAvatar(this.mContext, (ImageView) baseViewHolder.getView(R.id.iv_anchor_avatar), hJProductEntity.shopUserAvatar, R.drawable.fq_ic_placeholder_avatar);
        GlideUtils.loadRoundCornersImage(this.mContext, imageView, hJProductEntity.productImage, 6, R.drawable.fq_ic_hj_cover_default);
    }
}
