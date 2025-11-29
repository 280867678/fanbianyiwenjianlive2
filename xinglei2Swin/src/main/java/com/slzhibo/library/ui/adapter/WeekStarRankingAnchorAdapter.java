package com.slzhibo.library.ui.adapter;

import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.slzhibo.library.R;
import com.slzhibo.library.model.WeekStarAnchorEntity;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.UserInfoManager;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.adapter.BaseViewHolder;

public class WeekStarRankingAnchorAdapter extends BaseQuickAdapter<WeekStarAnchorEntity, BaseViewHolder> {
    private boolean isUserRanking = false;

    private boolean isShowBrand(int i) {
        return (i == 0 || i == 1) ? true : i == 2;
    }

    public WeekStarRankingAnchorAdapter(int i) {
        super(i);
    }

    public WeekStarRankingAnchorAdapter(int i, boolean z) {
        super(i);
        this.isUserRanking = z;
    }

    protected void convert(BaseViewHolder baseViewHolder, WeekStarAnchorEntity weekStarAnchorEntity) {
        Drawable drawable;
        int adapterPosition = baseViewHolder.getAdapterPosition();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(adapterPosition + 1);
        CharSequence stringBuilder2 = stringBuilder.toString();
        boolean z = this.isUserRanking && weekStarAnchorEntity.isRankHideBoolean();
        boolean z2 = z && TextUtils.equals(weekStarAnchorEntity.userId, UserInfoManager.getInstance().getUserId());
        baseViewHolder.setText(R.id.tv_index, stringBuilder2).setText(R.id.tv_ranking_anchor, AppUtils.formatUserNickName(this.isUserRanking ? weekStarAnchorEntity.name : weekStarAnchorEntity.anchorName)).setText(R.id.tv_receive_count, getReceiveStr(weekStarAnchorEntity)).setText(R.id.tv_contribution_count, this.mContext.getString(R.string.fq_week_star_assists, new Object[]{weekStarAnchorEntity.userStarGiftNum})).setImageResource(R.id.iv_brand, getBrandResId(adapterPosition)).setVisible(R.id.tv_ranking_anchor, z ^ 1).setVisible(R.id.iv_brand, isShowBrand(adapterPosition)).setVisible(R.id.tv_index, isShowBrand(adapterPosition) ^ true).setVisible(R.id.ll_mystery_bg, z).setVisible(R.id.tv_me, z2).setGone(R.id.tv_contribution_count, true ^ this.isUserRanking).setVisible(R.id.iv_ranking_live, AppUtils.isLiving(weekStarAnchorEntity.liveStatus));
        TextView textView = (TextView) baseViewHolder.getView(R.id.tv_ranking_user);
        textView.setText(AppUtils.formatUserNickName(weekStarAnchorEntity.name));
        if (!this.isUserRanking) {
            textView.setVisibility(0);
        } else if (z) {
            textView.setVisibility(8);
        } else {
            textView.setVisibility(8);
        }
        LinearLayout linearLayout = (LinearLayout) baseViewHolder.getView(R.id.ll_content_bg);
        if (z) {
            drawable = ContextCompat.getDrawable(this.mContext, R.drawable.fq_shape_nobility_stealth_top_bg);
        } else {
            drawable = new ColorDrawable(ContextCompat.getColor(this.mContext, R.color.fq_color_transparent));
        }
        linearLayout.setBackground(drawable);
        ImageView imageView = (ImageView) baseViewHolder.getView(R.id.iv_ranking_avatar);
        if (z) {
            imageView.setImageResource(R.drawable.fq_ic_nobility_top_stealth);
        } else {
            GlideUtils.loadAvatar(this.mContext, imageView, weekStarAnchorEntity.avatar);
        }
        GlideUtils.loadLivingGif(this.mContext, (ImageView) baseViewHolder.getView(R.id.iv_ranking_live));
    }

    private String getReceiveStr(WeekStarAnchorEntity weekStarAnchorEntity) {
        if (this.isUserRanking) {
            return this.mContext.getString(R.string.fq_week_star_send, new Object[]{weekStarAnchorEntity.giftNum});
        }
        return this.mContext.getString(R.string.fq_week_star_receive, new Object[]{weekStarAnchorEntity.anchorStarGiftNum});
    }

    private int getBrandResId(int i) {
        if (i == 0) {
            return R.drawable.fq_ic_top_brand_no_1;
        }
        if (i == 1) {
            return R.drawable.fq_ic_top_brand_no_2;
        }
        if (i != 2) {
            return R.drawable.fq_ic_top_brand_no_3;
        }
        return R.drawable.fq_ic_top_brand_no_3;
    }
}
