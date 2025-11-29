package com.slzhibo.library.ui.adapter;

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.support.v4.content.ContextCompat;
import android.text.TextUtils;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.slzhibo.library.R;
import com.slzhibo.library.model.MLAnchorEntity;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.StringUtils;
import com.slzhibo.library.utils.UserInfoManager;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.adapter.BaseViewHolder;

public class MLRankingAdapter extends BaseQuickAdapter<MLAnchorEntity, BaseViewHolder> {
    private int type;

    public MLRankingAdapter(int i, int i2) {
        super(i);
        this.type = i2;
    }

    /* access modifiers changed from: protected */
    public void convert(BaseViewHolder baseViewHolder, MLAnchorEntity mLAnchorEntity) {
        Drawable drawable;
        String nickNameStr = getNickNameStr(mLAnchorEntity);
        boolean z = true;
        int i = 0;
        baseViewHolder.addOnClickListener(R.id.iv_avatar);
        ImageView imageView = (ImageView) baseViewHolder.getView(R.id.iv_avatar);
        int adapterPosition = baseViewHolder.getAdapterPosition();
        StringBuilder sb = new StringBuilder();
        sb.append(adapterPosition + 1);
        ((TextView) baseViewHolder.getView(R.id.tv_num)).setText(sb.toString());
        ((TextView) baseViewHolder.getView(R.id.tv_nick_name)).setText(StringUtils.formatStrLen(nickNameStr, 7));
        ((TextView) baseViewHolder.getView(R.id.tv_contribution)).setText(getDiamondStr(mLAnchorEntity));
        GlideUtils.loadAvatar(this.mContext, imageView, getAvatarStr(mLAnchorEntity));
        TextView textView = (TextView) baseViewHolder.getView(R.id.tv_status);
        if (this.type == 5) {
            textView.setVisibility(4);
        } else {
            textView.setVisibility(0);
            AppUtils.initMLStatusView(this.mContext, textView, mLAnchorEntity.status);
        }
        if (this.type == 5) {
            boolean isRankHideBoolean = mLAnchorEntity.isRankHideBoolean();
            if (!isRankHideBoolean || !TextUtils.equals(mLAnchorEntity.userId, UserInfoManager.getInstance().getUserId())) {
                z = false;
            }
            baseViewHolder.setVisible(R.id.ll_mystery_bg, isRankHideBoolean).setVisible(R.id.tv_me, z);
            LinearLayout linearLayout = (LinearLayout) baseViewHolder.getView(R.id.ll_content_bg);
            LinearLayout linearLayout2 = (LinearLayout) baseViewHolder.getView(R.id.ll_user_nickname_bg);
            if (isRankHideBoolean) {
                drawable = ContextCompat.getDrawable(this.mContext, R.drawable.fq_shape_nobility_stealth_top_bg);
            } else {
                drawable = new ColorDrawable(ContextCompat.getColor(this.mContext, R.color.fq_color_transparent));
            }
            linearLayout.setBackground(drawable);
            if (isRankHideBoolean) {
                i = 8;
            }
            linearLayout2.setVisibility(i);
            if (isRankHideBoolean) {
                GlideUtils.loadAvatar(this.mContext, imageView, R.drawable.fq_ic_nobility_top_stealth);
            }
        }
    }

    private String getDiamondStr(MLAnchorEntity mLAnchorEntity) {
        Object[] objArr;
        int i;
        Context context;
        if (mLAnchorEntity == null) {
            return "";
        }
        int i2 = this.type;
        if (i2 == 6) {
            return this.mContext.getString(R.string.fq_ml_rank_second, AppUtils.formatTenThousandUnit(String.valueOf(mLAnchorEntity.liveTime)));
        }
        String str = i2 == 4 ? mLAnchorEntity.income : mLAnchorEntity.expend;
        if (this.type == 4) {
            context = this.mContext;
            i = R.string.fq_sl_money_gain;
            objArr = new Object[]{str};
        } else {
            context = this.mContext;
            i = R.string.fq_sl_money_reward;
            objArr = new Object[]{str};
        }
        return context.getString(i, objArr);
    }

    private String getNickNameStr(MLAnchorEntity mLAnchorEntity) {
        return mLAnchorEntity.nickname;
    }

    private String getAvatarStr(MLAnchorEntity mLAnchorEntity) {
        return mLAnchorEntity.avatar;
    }
}
