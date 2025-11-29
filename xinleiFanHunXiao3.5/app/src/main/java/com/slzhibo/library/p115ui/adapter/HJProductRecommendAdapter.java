package com.slzhibo.library.p115ui.adapter;

import android.graphics.drawable.ColorDrawable;
import android.text.TextUtils;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.slzhibo.library.C6134R;
import com.slzhibo.library.model.HJProductEntity;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.adapter.BaseViewHolder;

/* renamed from: com.slzhibo.library.ui.adapter.HJProductRecommendAdapter */
/* loaded from: classes6.dex */
public class HJProductRecommendAdapter extends BaseQuickAdapter<HJProductEntity, BaseViewHolder> {
    public HJProductRecommendAdapter(int i) {
        super(i);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void convert(BaseViewHolder baseViewHolder, HJProductEntity hJProductEntity) {
        int i = 0;
        baseViewHolder.setText(C6134R.C6139id.tv_position_num, hJProductEntity.sequence).setText(C6134R.C6139id.tv_product_name, hJProductEntity.formatProductNameStr()).setText(C6134R.C6139id.tv_price, AppUtils.formatDisplayPrice(hJProductEntity.getPurchasedPrice(), false)).setText(C6134R.C6139id.tv_lately_update, this.mContext.getString(C6134R.string.fq_hj_lately_update, hJProductEntity.getLatelyUpdateDateStr())).setText(C6134R.C6139id.tv_item_count, this.mContext.getString(C6134R.string.fq_hj_content_count, hJProductEntity.itemCount)).setGone(C6134R.C6139id.tv_rebate, hJProductEntity.isPromotionFlag()).setVisible(C6134R.C6139id.ll_speak_bg, hJProductEntity.isSpeaking()).setVisible(C6134R.C6139id.tv_item_count, hJProductEntity.isItemCount()).setVisible(C6134R.C6139id.iv_count_plural, hJProductEntity.isItemCount()).addOnClickListener(C6134R.C6139id.tv_action);
        TextView textView = (TextView) baseViewHolder.getView(C6134R.C6139id.tv_rebate_price);
        TextView textView2 = (TextView) baseViewHolder.getView(C6134R.C6139id.tv_tag);
        ImageView imageView = (ImageView) baseViewHolder.getView(C6134R.C6139id.iv_cover);
        LinearLayout linearLayout = (LinearLayout) baseViewHolder.getView(C6134R.C6139id.ll_item_content_view);
        textView.getPaint().setAntiAlias(true);
        textView.getPaint().setFlags(17);
        textView.setText(AppUtils.formatMoneyUnitStr(this.mContext, hJProductEntity.getOriginalPrice(), false));
        textView.setVisibility(hJProductEntity.isPromotionFlag() ? 0 : 4);
        GlideUtils.loadRoundCornersImage(this.mContext, imageView, hJProductEntity.image, 6, C6134R.C6138drawable.fq_ic_hj_cover_default);
        if (TextUtils.isEmpty(hJProductEntity.tag)) {
            i = 4;
        }
        textView2.setVisibility(i);
        textView2.setText(hJProductEntity.tag);
        if (hJProductEntity.isSpeaking()) {
            linearLayout.setBackground(ContextCompat.getDrawable(this.mContext, C6134R.C6138drawable.fq_hj_product_list_item_hot_bg));
        } else {
            linearLayout.setBackground(new ColorDrawable(ContextCompat.getColor(this.mContext, C6134R.C6137color.fq_colorWhite)));
        }
    }
}
