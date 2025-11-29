package com.tomatolive.library.p400ui.view.gift.giftpanel;

import android.support.annotation.AbstractC0209ag;
import android.support.annotation.AbstractC0242p;
import android.support.p019v4.content.ContextCompat;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.tomatolive.library.C14375R;
import com.tomatolive.library.model.GiftDownloadItemEntity;
import com.tomatolive.library.utils.AppUtils;
import com.tomatolive.library.utils.GlideUtils;
import java.util.List;

/* renamed from: com.tomatolive.library.ui.view.gift.giftpanel.GiftAdapter */
/* loaded from: classes5.dex */
public class GiftAdapter extends BaseQuickAdapter<GiftDownloadItemEntity, BaseViewHolder> {
    private int selectedPosition = -1;

    public GiftAdapter(@AbstractC0209ag List<GiftDownloadItemEntity> list) {
        super(C14375R.C14379layout.fq_item_grid_gift, list);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void convert(BaseViewHolder baseViewHolder, GiftDownloadItemEntity giftDownloadItemEntity) {
        baseViewHolder.setText(C14375R.C14378id.tv_item_title, giftDownloadItemEntity.name).setTextColor(C14375R.C14378id.tv_item_title, ContextCompat.getColor(this.mContext, giftDownloadItemEntity.isStayTuned ? C14375R.color.fq_colorGray66 : C14375R.color.fq_colorWhite)).setVisible(C14375R.C14378id.iv_label, isShowLabel(giftDownloadItemEntity)).setImageResource(C14375R.C14378id.iv_label, getLabelDrawableRes(giftDownloadItemEntity)).setVisible(C14375R.C14378id.iv_last_week_anchor_head, giftDownloadItemEntity.isLastWeekStarGift()).setVisible(C14375R.C14378id.tv_cur_week_star, giftDownloadItemEntity.isCurWeekStarGift()).getView(C14375R.C14378id.ll_item_layout).setSelected(this.selectedPosition == baseViewHolder.getAdapterPosition());
        ImageView imageView = (ImageView) baseViewHolder.getView(C14375R.C14378id.iv_item_logo);
        if (!TextUtils.isEmpty(giftDownloadItemEntity.imgurl)) {
            GlideUtils.loadImage(this.mContext, imageView, giftDownloadItemEntity.imgurl, C14375R.C14377drawable.fq_ic_gift_default);
        } else {
            GlideUtils.loadImage(this.mContext, imageView, C14375R.C14377drawable.fq_live_giftlist_comingsoon);
        }
        TextView textView = (TextView) baseViewHolder.getView(C14375R.C14378id.tv_item_desc);
        if (giftDownloadItemEntity.isStayTuned) {
            textView.setVisibility(4);
        } else {
            textView.setVisibility(0);
            textView.setText(giftDownloadItemEntity.isScoreGift() ? this.mContext.getString(C14375R.string.fq_gift_score, giftDownloadItemEntity.price) : AppUtils.formatDisplayPrice(giftDownloadItemEntity.price, false));
            if (giftDownloadItemEntity.isScoreGift()) {
                textView.setCompoundDrawables(null, null, null, null);
            } else {
                AppUtils.setTextViewLeftDrawable(this.mContext, textView, C14375R.C14377drawable.fq_ic_placeholder_gold, 13, 13);
            }
        }
        if (giftDownloadItemEntity.isLastWeekStarGift()) {
            GlideUtils.loadAvatar(this.mContext, (ImageView) baseViewHolder.getView(C14375R.C14378id.iv_last_week_anchor_head), giftDownloadItemEntity.avatar, 1, ContextCompat.getColor(this.mContext, C14375R.color.fq_colorWhite));
        }
    }

    public void setSelectedPosition(int i) {
        this.selectedPosition = i;
        notifyDataSetChanged();
    }

    public void clearSelectedPosition() {
        View viewByPosition;
        if (isPosition(this.selectedPosition) && (viewByPosition = getViewByPosition(this.selectedPosition, C14375R.C14378id.ll_item_layout)) != null) {
            viewByPosition.setSelected(false);
        }
    }

    public int getSelectedPosition() {
        return this.selectedPosition;
    }

    private boolean isPosition(int i) {
        return i >= 0 && i < getData().size();
    }

    private boolean isShowLabel(GiftDownloadItemEntity giftDownloadItemEntity) {
        if (giftDownloadItemEntity.isStayTuned || giftDownloadItemEntity.isCurWeekStarGift()) {
            return false;
        }
        if (giftDownloadItemEntity.isLuckyGift()) {
            return true;
        }
        return giftDownloadItemEntity.isBroadcastFlag();
    }

    @AbstractC0242p
    private int getLabelDrawableRes(GiftDownloadItemEntity giftDownloadItemEntity) {
        if (giftDownloadItemEntity.isLuckyGift()) {
            return C14375R.C14377drawable.fq_ic_gift_lucky_turntable;
        }
        return C14375R.C14377drawable.fq_ic_gift_broadcast;
    }
}
