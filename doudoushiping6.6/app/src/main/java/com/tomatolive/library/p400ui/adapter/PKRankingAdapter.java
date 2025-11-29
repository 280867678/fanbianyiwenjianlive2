package com.tomatolive.library.p400ui.adapter;

import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.support.p019v4.content.ContextCompat;
import android.text.TextUtils;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.tomatolive.library.C14375R;
import com.tomatolive.library.model.AnchorEntity;
import com.tomatolive.library.p400ui.view.custom.UserNickNameGradeView;
import com.tomatolive.library.utils.AppUtils;
import com.tomatolive.library.utils.GlideUtils;
import com.tomatolive.library.utils.NumberUtils;
import com.tomatolive.library.utils.UserInfoManager;

/* renamed from: com.tomatolive.library.ui.adapter.PKRankingAdapter */
/* loaded from: classes5.dex */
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
        baseViewHolder.setText(C14375R.C14378id.tv_diamond, getDiamondStr(anchorEntity)).setText(C14375R.C14378id.tv_num, sb2).setVisible(C14375R.C14378id.ll_mystery_bg, isRankHideBoolean).setVisible(C14375R.C14378id.tv_me, z);
        LinearLayout linearLayout = (LinearLayout) baseViewHolder.getView(C14375R.C14378id.ll_content_bg);
        if (isRankHideBoolean) {
            drawable = ContextCompat.getDrawable(this.mContext, C14375R.C14377drawable.fq_shape_nobility_stealth_top_bg);
        } else {
            drawable = new ColorDrawable(ContextCompat.getColor(this.mContext, C14375R.color.fq_color_transparent));
        }
        linearLayout.setBackground(drawable);
        LinearLayout linearLayout2 = (LinearLayout) baseViewHolder.getView(C14375R.C14378id.ll_user_nickname_bg);
        UserNickNameGradeView userNickNameGradeView = (UserNickNameGradeView) baseViewHolder.getView(C14375R.C14378id.user_nickname);
        ImageView imageView = (ImageView) baseViewHolder.getView(C14375R.C14378id.iv_avatar);
        ImageView imageView2 = (ImageView) baseViewHolder.getView(C14375R.C14378id.iv_guard);
        if (isRankHideBoolean) {
            imageView.setImageResource(C14375R.C14377drawable.fq_ic_nobility_top_stealth);
        } else {
            GlideUtils.loadAvatar(this.mContext, imageView, anchorEntity.avatar);
        }
        linearLayout2.setVisibility(!isRankHideBoolean ? 0 : 8);
        if (!AppUtils.isGuardUser(NumberUtils.string2int(anchorEntity.guardType))) {
            i = 8;
        }
        imageView2.setVisibility(i);
        imageView2.setImageResource(AppUtils.isYearGuard(anchorEntity.guardType) ? C14375R.C14377drawable.fq_ic_live_msg_year_guard_big : C14375R.C14377drawable.fq_ic_live_msg_mouth_guard_big);
        userNickNameGradeView.initData(anchorEntity.name, C14375R.color.fq_colorBlack, anchorEntity.sex, anchorEntity.expGrade, anchorEntity.nobilityType);
    }

    private String getDiamondStr(AnchorEntity anchorEntity) {
        if (anchorEntity == null) {
            return "";
        }
        return this.mContext.getString(C14375R.string.fq_tomato_money_reward, anchorEntity.f48980fp);
    }
}
