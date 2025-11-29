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
import com.tomatolive.library.model.AnchorEntity;
import com.tomatolive.library.p400ui.view.custom.UserNickNameGradeView;
import com.tomatolive.library.utils.AppUtils;
import com.tomatolive.library.utils.GlideUtils;
import com.tomatolive.library.utils.UserInfoManager;

/* renamed from: com.tomatolive.library.ui.adapter.DedicateTopAdapter */
/* loaded from: classes5.dex */
public class DedicateTopAdapter extends BaseQuickAdapter<AnchorEntity, BaseViewHolder> {
    private boolean isDialog;

    private boolean isShowBrand(int i) {
        return i == 0 || i == 1 || i == 2;
    }

    public DedicateTopAdapter(int i) {
        super(i);
        this.isDialog = false;
    }

    public DedicateTopAdapter(int i, boolean z) {
        super(i);
        this.isDialog = false;
        this.isDialog = z;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void convert(BaseViewHolder baseViewHolder, AnchorEntity anchorEntity) {
        Drawable drawable;
        int adapterPosition = baseViewHolder.getAdapterPosition();
        boolean isRankHideBoolean = anchorEntity.isRankHideBoolean();
        int i = 0;
        baseViewHolder.setText(C14375R.C14378id.tv_income, this.mContext.getString(C14375R.string.fq_tomato_money_reward, anchorEntity.expend)).setBackgroundRes(C14375R.C14378id.fl_avatar_bg, getAvatarBgResId(adapterPosition)).setImageResource(C14375R.C14378id.iv_brand, getBrandResId(adapterPosition)).setVisible(C14375R.C14378id.iv_brand, isShowBrand(adapterPosition)).setVisible(C14375R.C14378id.tv_num, true ^ isShowBrand(adapterPosition)).setVisible(C14375R.C14378id.ll_mystery_bg, isRankHideBoolean).setVisible(C14375R.C14378id.tv_me, isRankHideBoolean && TextUtils.equals(anchorEntity.userId, UserInfoManager.getInstance().getUserId()));
        LinearLayout linearLayout = (LinearLayout) baseViewHolder.getView(C14375R.C14378id.ll_content_bg);
        if (isRankHideBoolean) {
            drawable = ContextCompat.getDrawable(this.mContext, this.isDialog ? C14375R.C14377drawable.fq_shape_nobility_stealth_top_bg_2 : C14375R.C14377drawable.fq_shape_nobility_stealth_top_bg);
        } else {
            drawable = new ColorDrawable(ContextCompat.getColor(this.mContext, C14375R.color.fq_color_transparent));
        }
        linearLayout.setBackground(drawable);
        ImageView imageView = (ImageView) baseViewHolder.getView(C14375R.C14378id.iv_avatar);
        if (isRankHideBoolean) {
            imageView.setImageResource(C14375R.C14377drawable.fq_ic_nobility_top_stealth);
        } else {
            GlideUtils.loadAvatar(this.mContext, imageView, anchorEntity.avatar);
        }
        UserNickNameGradeView userNickNameGradeView = (UserNickNameGradeView) baseViewHolder.getView(C14375R.C14378id.user_nickname);
        if (isRankHideBoolean) {
            i = 8;
        }
        userNickNameGradeView.setVisibility(i);
        userNickNameGradeView.initData(anchorEntity.nickname, this.isDialog ? C14375R.color.fq_colorWhite : C14375R.color.fq_colorBlack, anchorEntity.sex, anchorEntity.expGrade, anchorEntity.nobilityType);
        AppUtils.formatTvNumTypeface(this.mContext, (TextView) baseViewHolder.getView(C14375R.C14378id.tv_num), getNumStr(adapterPosition));
    }

    private String getNumStr(int i) {
        if (i >= 3) {
            return "" + (i + 1);
        }
        return "" + i;
    }

    private int getAvatarBgResId(int i) {
        if (i == 0) {
            return C14375R.C14377drawable.fq_shape_top_tag_gold_circle;
        }
        if (i == 1) {
            return C14375R.C14377drawable.fq_shape_top_tag_silver_circle;
        }
        if (i != 2) {
            return C14375R.C14377drawable.fq_shape_top_tag_gray_circle;
        }
        return C14375R.C14377drawable.fq_shape_top_tag_copper_circle;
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
