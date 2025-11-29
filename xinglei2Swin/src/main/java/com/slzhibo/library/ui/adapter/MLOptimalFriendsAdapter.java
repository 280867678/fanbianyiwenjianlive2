package com.slzhibo.library.ui.adapter;

import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.slzhibo.library.R;
import com.slzhibo.library.model.AnchorEntity;
import com.slzhibo.library.ui.view.custom.UserGradeView;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.NumberUtils;
import com.slzhibo.library.utils.StringUtils;
import com.slzhibo.library.utils.UserInfoManager;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.adapter.BaseViewHolder;

public class MLOptimalFriendsAdapter extends BaseQuickAdapter<AnchorEntity, BaseViewHolder> {
    public MLOptimalFriendsAdapter(int i) {
        super(i);
    }

    protected void convert(BaseViewHolder baseViewHolder, AnchorEntity anchorEntity) {
        if (anchorEntity != null) {
            if (!TextUtils.isEmpty(anchorEntity.nickname)) {
                Drawable drawable;
                int adapterPosition = baseViewHolder.getAdapterPosition();
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(adapterPosition + 1);
                CharSequence stringBuilder2 = stringBuilder.toString();
                boolean isRankHideBoolean = anchorEntity.isRankHideBoolean();
                boolean z = isRankHideBoolean && TextUtils.equals(anchorEntity.userId, UserInfoManager.getInstance().getUserId());
                baseViewHolder.setVisible(R.id.ll_mystery_bg, isRankHideBoolean).setVisible(R.id.tv_me, z);
                LinearLayout linearLayout = (LinearLayout) baseViewHolder.getView(R.id.ll_content_bg);
                LinearLayout linearLayout2 = (LinearLayout) baseViewHolder.getView(R.id.ll_user_nickname_bg);
                if (isRankHideBoolean) {
                    drawable = ContextCompat.getDrawable(this.mContext, R.drawable.fq_shape_nobility_stealth_top_bg);
                } else {
                    drawable = new ColorDrawable(ContextCompat.getColor(this.mContext, R.color.fq_color_transparent));
                }
                linearLayout.setBackground(drawable);
                int i = 8;
                linearLayout2.setVisibility(!isRankHideBoolean ? 0 : 8);
                TextView textView = (TextView) baseViewHolder.getView(R.id.tv_num);
                TextView textView2 = (TextView) baseViewHolder.getView(R.id.tv_nick_name);
                TextView textView3 = (TextView) baseViewHolder.getView(R.id.tv_contribution);
                ImageView imageView = (ImageView) baseViewHolder.getView(R.id.iv_badge_1);
                ImageView imageView2 = (ImageView) baseViewHolder.getView(R.id.iv_guard_1);
                ImageView imageView3 = (ImageView) baseViewHolder.getView(R.id.iv_avatar);
                UserGradeView userGradeView = (UserGradeView) baseViewHolder.getView(R.id.grade_view_1);
                textView.setText(stringBuilder2);
                textView2.setText(StringUtils.formatStrLen(anchorEntity.nickname, 7));
                if (isRankHideBoolean) {
                    imageView3.setImageResource(R.drawable.fq_ic_nobility_top_stealth);
                } else {
                    GlideUtils.loadAvatar(this.mContext, imageView3, anchorEntity.avatar);
                }
                userGradeView.initUserGrade(anchorEntity.expGrade);
                imageView.setVisibility(AppUtils.isNobilityUser(anchorEntity.nobilityType) != null ? null : 8);
                imageView.setImageResource(AppUtils.getNobilityBadgeMsgDrawableRes(anchorEntity.nobilityType));
                if (AppUtils.isGuardUser(NumberUtils.string2int(anchorEntity.guardType)) != null) {
                    i = 0;
                }
                imageView2.setVisibility(i);
                imageView2.setImageResource(AppUtils.isYearGuard(anchorEntity.guardType) != null ? R.drawable.fq_ic_live_msg_year_guard_big : R.drawable.fq_ic_live_msg_mouth_guard_big);
                textView3.setText(this.mContext.getString(R.string.fq_sl_money_reward, new Object[]{anchorEntity.expend}));
                return;
            }
        }
        baseViewHolder.itemView.setVisibility(4);
    }
}
