package com.slzhibo.library.p115ui.adapter;

import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.core.content.ContextCompat;
import com.slzhibo.library.C6134R;
import com.slzhibo.library.model.AnchorEntity;
import com.slzhibo.library.p115ui.view.custom.UserNickNameGradeView;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.NumberUtils;
import com.slzhibo.library.utils.UserInfoManager;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.adapter.BaseViewHolder;

/* renamed from: com.slzhibo.library.ui.adapter.PKRankingAdapter */
/* loaded from: classes6.dex */
public class PKRankingAdapter extends BaseQuickAdapter<AnchorEntity, BaseViewHolder> {
    public PKRankingAdapter(int i) {
        super(i);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void convert(BaseViewHolder baseViewHolder, AnchorEntity anchorEntity) {
        Drawable drawable;
        if (anchorEntity == null) {
            baseViewHolder.itemView.setVisibility(4);
            return;
        }
        int adapterPosition = baseViewHolder.getAdapterPosition();
        StringBuilder sb = new StringBuilder();
        sb.append(adapterPosition + 3);
        String sb2 = sb.toString();
        boolean isRankHideBoolean = anchorEntity.isRankHideBoolean();
        int i = 0;
        boolean z = isRankHideBoolean && TextUtils.equals(anchorEntity.userId, UserInfoManager.getInstance().getUserId());
        baseViewHolder.itemView.setVisibility(0);
        baseViewHolder.setText(C6134R.C6139id.tv_diamond, getDiamondStr(anchorEntity)).setText(C6134R.C6139id.tv_num, sb2).setVisible(C6134R.C6139id.ll_mystery_bg, isRankHideBoolean).setVisible(C6134R.C6139id.tv_me, z);
        LinearLayout linearLayout = (LinearLayout) baseViewHolder.getView(C6134R.C6139id.ll_content_bg);
        if (isRankHideBoolean) {
            drawable = ContextCompat.getDrawable(this.mContext, C6134R.C6138drawable.fq_shape_nobility_stealth_top_bg);
        } else {
            drawable = new ColorDrawable(ContextCompat.getColor(this.mContext, C6134R.C6137color.fq_color_transparent));
        }
        linearLayout.setBackground(drawable);
        LinearLayout linearLayout2 = (LinearLayout) baseViewHolder.getView(C6134R.C6139id.ll_user_nickname_bg);
        UserNickNameGradeView userNickNameGradeView = (UserNickNameGradeView) baseViewHolder.getView(C6134R.C6139id.user_nickname);
        ImageView imageView = (ImageView) baseViewHolder.getView(C6134R.C6139id.iv_avatar);
        ImageView imageView2 = (ImageView) baseViewHolder.getView(C6134R.C6139id.iv_guard);
        if (isRankHideBoolean) {
            imageView.setImageResource(C6134R.C6138drawable.fq_ic_nobility_top_stealth);
        } else {
            GlideUtils.loadAvatar(this.mContext, imageView, anchorEntity.avatar);
        }
        linearLayout2.setVisibility(!isRankHideBoolean ? 0 : 8);
        if (!AppUtils.isGuardUser(NumberUtils.string2int(anchorEntity.guardType))) {
            i = 8;
        }
        imageView2.setVisibility(i);
        imageView2.setImageResource(AppUtils.isYearGuard(anchorEntity.guardType) ? C6134R.C6138drawable.fq_ic_live_msg_year_guard_big : C6134R.C6138drawable.fq_ic_live_msg_mouth_guard_big);
        userNickNameGradeView.initData(anchorEntity.name, C6134R.C6137color.fq_colorBlack, anchorEntity.sex, anchorEntity.expGrade, anchorEntity.nobilityType);
    }

    private String getDiamondStr(AnchorEntity anchorEntity) {
        if (anchorEntity == null) {
            return "";
        }
        return this.mContext.getString(C6134R.string.fq_sl_money_reward, anchorEntity.f3080fp);
    }
}
