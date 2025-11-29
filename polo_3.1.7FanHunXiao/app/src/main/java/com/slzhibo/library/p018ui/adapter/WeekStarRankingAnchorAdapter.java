package com.slzhibo.library.p018ui.adapter;

import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.support.p001v4.content.ContextCompat;
import android.text.TextUtils;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.slzhibo.library.R$color;
import com.slzhibo.library.R$drawable;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$string;
import com.slzhibo.library.model.WeekStarAnchorEntity;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.UserInfoManager;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.adapter.BaseViewHolder;

/* renamed from: com.slzhibo.library.ui.adapter.WeekStarRankingAnchorAdapter */
/* loaded from: classes2.dex */
public class WeekStarRankingAnchorAdapter extends BaseQuickAdapter<WeekStarAnchorEntity, BaseViewHolder> {

    /* renamed from: a */
    public boolean f5732a;

    public WeekStarRankingAnchorAdapter(int i, boolean z) {
        super(i);
        this.f5732a = false;
        this.f5732a = z;
    }

    /* renamed from: a */
    public void convert(BaseViewHolder baseViewHolder, WeekStarAnchorEntity weekStarAnchorEntity) {
        Drawable drawable;
        int adapterPosition = baseViewHolder.getAdapterPosition();
        StringBuilder sb = new StringBuilder();
        sb.append(adapterPosition + 1);
        String sb2 = sb.toString();
        boolean z = this.f5732a && weekStarAnchorEntity.isRankHideBoolean();
        baseViewHolder.setText(R$id.tv_index, sb2).setText(R$id.tv_ranking_anchor, AppUtils.formatUserNickName(this.f5732a ? weekStarAnchorEntity.name : weekStarAnchorEntity.anchorName)).setText(R$id.tv_receive_count, m16860a(weekStarAnchorEntity)).setText(R$id.tv_contribution_count, this.mContext.getString(R$string.fq_week_star_assists, weekStarAnchorEntity.userStarGiftNum)).setImageResource(R$id.iv_brand, m16861a(adapterPosition)).setVisible(R$id.tv_ranking_anchor, !z).setVisible(R$id.iv_brand, m16858b(adapterPosition)).setVisible(R$id.tv_index, !m16858b(adapterPosition)).setVisible(R$id.ll_mystery_bg, z).setVisible(R$id.tv_me, z && TextUtils.equals(weekStarAnchorEntity.userId, UserInfoManager.getInstance().getUserId())).setGone(R$id.tv_contribution_count, true ^ this.f5732a).setVisible(R$id.iv_ranking_live, AppUtils.isLiving(weekStarAnchorEntity.liveStatus));
        TextView textView = (TextView) baseViewHolder.getView(R$id.tv_ranking_user);
        textView.setText(AppUtils.formatUserNickName(weekStarAnchorEntity.name));
        if (!this.f5732a) {
            textView.setVisibility(0);
        } else if (z) {
            textView.setVisibility(8);
        } else {
            textView.setVisibility(8);
        }
        LinearLayout linearLayout = (LinearLayout) baseViewHolder.getView(R$id.ll_content_bg);
        if (z) {
            drawable = ContextCompat.getDrawable(this.mContext, R$drawable.fq_shape_nobility_stealth_top_bg);
        } else {
            drawable = new ColorDrawable(ContextCompat.getColor(this.mContext, R$color.fq_color_transparent));
        }
        linearLayout.setBackground(drawable);
        ImageView imageView = (ImageView) baseViewHolder.getView(R$id.iv_ranking_avatar);
        if (z) {
            imageView.setImageResource(R$drawable.fq_ic_nobility_top_stealth);
        } else {
            GlideUtils.loadAvatar(this.mContext, imageView, weekStarAnchorEntity.avatar);
        }
        GlideUtils.loadLivingGif(this.mContext, (ImageView) baseViewHolder.getView(R$id.iv_ranking_live));
    }

    /* renamed from: b */
    public final boolean m16858b(int i) {
        return i == 0 || i == 1 || i == 2;
    }

    /* renamed from: a */
    public final String m16860a(WeekStarAnchorEntity weekStarAnchorEntity) {
        return this.f5732a ? this.mContext.getString(R$string.fq_week_star_send, weekStarAnchorEntity.giftNum) : this.mContext.getString(R$string.fq_week_star_receive, weekStarAnchorEntity.anchorStarGiftNum);
    }

    /* renamed from: a */
    public final int m16861a(int i) {
        if (i == 0) {
            return R$drawable.fq_ic_top_brand_no_1;
        }
        if (i == 1) {
            return R$drawable.fq_ic_top_brand_no_2;
        }
        if (i != 2) {
            return R$drawable.fq_ic_top_brand_no_3;
        }
        return R$drawable.fq_ic_top_brand_no_3;
    }
}
