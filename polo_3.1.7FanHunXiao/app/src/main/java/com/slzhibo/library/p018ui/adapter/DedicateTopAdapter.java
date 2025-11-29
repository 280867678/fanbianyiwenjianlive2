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
import com.slzhibo.library.model.AnchorEntity;
import com.slzhibo.library.p018ui.view.custom.UserNickNameGradeView;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.UserInfoManager;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.adapter.BaseViewHolder;

/* renamed from: com.slzhibo.library.ui.adapter.DedicateTopAdapter */
/* loaded from: classes2.dex */
public class DedicateTopAdapter extends BaseQuickAdapter<AnchorEntity, BaseViewHolder> {

    /* renamed from: a */
    public boolean f5668a;

    public DedicateTopAdapter(int i) {
        super(i);
        this.f5668a = false;
    }

    /* renamed from: a */
    public void convert(BaseViewHolder baseViewHolder, AnchorEntity anchorEntity) {
        Drawable drawable;
        int adapterPosition = baseViewHolder.getAdapterPosition();
        boolean isRankHideBoolean = anchorEntity.isRankHideBoolean();
        int i = 0;
        baseViewHolder.setText(R$id.tv_income, this.mContext.getString(R$string.fq_sl_money_reward, anchorEntity.expend)).setBackgroundRes(R$id.fl_avatar_bg, m17048a(adapterPosition)).setImageResource(R$id.iv_brand, m17046b(adapterPosition)).setVisible(R$id.iv_brand, m17044d(adapterPosition)).setVisible(R$id.tv_num, true ^ m17044d(adapterPosition)).setVisible(R$id.ll_mystery_bg, isRankHideBoolean).setVisible(R$id.tv_me, isRankHideBoolean && TextUtils.equals(anchorEntity.userId, UserInfoManager.getInstance().getUserId()));
        LinearLayout linearLayout = (LinearLayout) baseViewHolder.getView(R$id.ll_content_bg);
        if (isRankHideBoolean) {
            drawable = ContextCompat.getDrawable(this.mContext, this.f5668a ? R$drawable.fq_shape_nobility_stealth_top_bg_2 : R$drawable.fq_shape_nobility_stealth_top_bg);
        } else {
            drawable = new ColorDrawable(ContextCompat.getColor(this.mContext, R$color.fq_color_transparent));
        }
        linearLayout.setBackground(drawable);
        ImageView imageView = (ImageView) baseViewHolder.getView(R$id.iv_avatar);
        if (isRankHideBoolean) {
            imageView.setImageResource(R$drawable.fq_ic_nobility_top_stealth);
        } else {
            GlideUtils.loadAvatar(this.mContext, imageView, anchorEntity.avatar);
        }
        UserNickNameGradeView userNickNameGradeView = (UserNickNameGradeView) baseViewHolder.getView(R$id.user_nickname);
        if (isRankHideBoolean) {
            i = 8;
        }
        userNickNameGradeView.setVisibility(i);
        userNickNameGradeView.m16054b(anchorEntity.nickname, this.f5668a ? R$color.fq_colorWhite : R$color.fq_colorBlack, anchorEntity.sex, anchorEntity.expGrade, anchorEntity.nobilityType);
        AppUtils.formatTvNumTypeface(this.mContext, (TextView) baseViewHolder.getView(R$id.tv_num), m17045c(adapterPosition));
    }

    /* renamed from: b */
    public final int m17046b(int i) {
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

    /* renamed from: c */
    public final String m17045c(int i) {
        if (i >= 3) {
            return "" + (i + 1);
        }
        return "" + i;
    }

    /* renamed from: d */
    public final boolean m17044d(int i) {
        return i == 0 || i == 1 || i == 2;
    }

    public DedicateTopAdapter(int i, boolean z) {
        super(i);
        this.f5668a = false;
        this.f5668a = z;
    }

    /* renamed from: a */
    public final int m17048a(int i) {
        if (i == 0) {
            return R$drawable.fq_shape_top_tag_gold_circle;
        }
        if (i == 1) {
            return R$drawable.fq_shape_top_tag_silver_circle;
        }
        if (i != 2) {
            return R$drawable.fq_shape_top_tag_gray_circle;
        }
        return R$drawable.fq_shape_top_tag_copper_circle;
    }
}
