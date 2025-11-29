package com.tomatolive.library.p400ui.adapter;

import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.support.p019v4.content.ContextCompat;
import android.text.TextUtils;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.tomatolive.library.C14375R;
import com.tomatolive.library.model.WeekStarAnchorEntity;
import com.tomatolive.library.utils.AppUtils;
import com.tomatolive.library.utils.GlideUtils;
import com.tomatolive.library.utils.UserInfoManager;

/* renamed from: com.tomatolive.library.ui.adapter.WeekStarRankingAnchorAdapter */
/* loaded from: classes5.dex */
public class WeekStarRankingAnchorAdapter extends BaseQuickAdapter<WeekStarAnchorEntity, BaseViewHolder> {
    private boolean isUserRanking;

    private boolean isShowBrand(int i) {
        return i == 0 || i == 1 || i == 2;
    }

    public WeekStarRankingAnchorAdapter(int i) {
        super(i);
        this.isUserRanking = false;
    }

    public WeekStarRankingAnchorAdapter(int i, boolean z) {
        super(i);
        this.isUserRanking = false;
        this.isUserRanking = z;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void convert(BaseViewHolder baseViewHolder, WeekStarAnchorEntity weekStarAnchorEntity) {
        Drawable drawable;
        int adapterPosition = baseViewHolder.getAdapterPosition();
        StringBuilder sb = new StringBuilder();
        sb.append(adapterPosition + 1);
        String sb2 = sb.toString();
        boolean z = this.isUserRanking && weekStarAnchorEntity.isRankHideBoolean();
        baseViewHolder.setText(C14375R.C14378id.tv_index, sb2).setText(C14375R.C14378id.tv_ranking_anchor, AppUtils.formatUserNickName(this.isUserRanking ? weekStarAnchorEntity.name : weekStarAnchorEntity.anchorName)).setText(C14375R.C14378id.tv_receive_count, getReceiveStr(weekStarAnchorEntity)).setText(C14375R.C14378id.tv_contribution_count, this.mContext.getString(C14375R.string.fq_week_star_assists, weekStarAnchorEntity.userStarGiftNum)).setImageResource(C14375R.C14378id.iv_brand, getBrandResId(adapterPosition)).setVisible(C14375R.C14378id.tv_ranking_anchor, !z).setVisible(C14375R.C14378id.iv_brand, isShowBrand(adapterPosition)).setVisible(C14375R.C14378id.tv_index, !isShowBrand(adapterPosition)).setVisible(C14375R.C14378id.ll_mystery_bg, z).setVisible(C14375R.C14378id.tv_me, z && TextUtils.equals(weekStarAnchorEntity.userId, UserInfoManager.getInstance().getUserId())).setGone(C14375R.C14378id.tv_contribution_count, true ^ this.isUserRanking).setVisible(C14375R.C14378id.iv_ranking_live, AppUtils.isLiving(weekStarAnchorEntity.liveStatus));
        TextView textView = (TextView) baseViewHolder.getView(C14375R.C14378id.tv_ranking_user);
        textView.setText(AppUtils.formatUserNickName(weekStarAnchorEntity.name));
        if (!this.isUserRanking) {
            textView.setVisibility(0);
        } else if (z) {
            textView.setVisibility(8);
        } else {
            textView.setVisibility(8);
        }
        LinearLayout linearLayout = (LinearLayout) baseViewHolder.getView(C14375R.C14378id.ll_content_bg);
        if (z) {
            drawable = ContextCompat.getDrawable(this.mContext, C14375R.C14377drawable.fq_shape_nobility_stealth_top_bg);
        } else {
            drawable = new ColorDrawable(ContextCompat.getColor(this.mContext, C14375R.color.fq_color_transparent));
        }
        linearLayout.setBackground(drawable);
        ImageView imageView = (ImageView) baseViewHolder.getView(C14375R.C14378id.iv_ranking_avatar);
        if (z) {
            imageView.setImageResource(C14375R.C14377drawable.fq_ic_nobility_top_stealth);
        } else {
            GlideUtils.loadAvatar(this.mContext, imageView, weekStarAnchorEntity.avatar);
        }
        GlideUtils.loadLivingGif(this.mContext, (ImageView) baseViewHolder.getView(C14375R.C14378id.iv_ranking_live));
    }

    private String getReceiveStr(WeekStarAnchorEntity weekStarAnchorEntity) {
        return this.isUserRanking ? this.mContext.getString(C14375R.string.fq_week_star_send, weekStarAnchorEntity.giftNum) : this.mContext.getString(C14375R.string.fq_week_star_receive, weekStarAnchorEntity.anchorStarGiftNum);
    }

    private int getBrandResId(int i) {
        if (i == 0) {
            return C14375R.C14377drawable.fq_ic_top_brand_no_1;
        }
        if (i == 1) {
            return C14375R.C14377drawable.fq_ic_top_brand_no_2;
        }
        if (i != 2) {
            return C14375R.C14377drawable.fq_ic_top_brand_no_3;
        }
        return C14375R.C14377drawable.fq_ic_top_brand_no_3;
    }
}
