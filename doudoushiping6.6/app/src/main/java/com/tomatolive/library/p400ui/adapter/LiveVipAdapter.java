package com.tomatolive.library.p400ui.adapter;

import android.support.p019v4.content.ContextCompat;
import android.widget.ImageView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.tomatolive.library.C14375R;
import com.tomatolive.library.model.UserEntity;
import com.tomatolive.library.p400ui.view.custom.UserGradeView;
import com.tomatolive.library.utils.AppUtils;
import com.tomatolive.library.utils.GlideUtils;

/* renamed from: com.tomatolive.library.ui.adapter.LiveVipAdapter */
/* loaded from: classes5.dex */
public class LiveVipAdapter extends BaseQuickAdapter<UserEntity, BaseViewHolder> {
    public LiveVipAdapter(int i) {
        super(i);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void convert(BaseViewHolder baseViewHolder, UserEntity userEntity) {
        baseViewHolder.setText(C14375R.C14378id.tv_nick_name, userEntity.getName()).setImageResource(C14375R.C14378id.iv_badge, AppUtils.getNobilityBadgeDrawableRes(userEntity.getNobilityType())).setImageResource(C14375R.C14378id.iv_guard, AppUtils.isYearGuard(userEntity.getGuardType()) ? C14375R.C14377drawable.fq_ic_live_msg_year_guard_big : C14375R.C14377drawable.fq_ic_live_msg_mouth_guard_big);
        int i = 0;
        ((ImageView) baseViewHolder.getView(C14375R.C14378id.iv_badge)).setVisibility(AppUtils.isNobilityUser(userEntity.getNobilityType()) ? 0 : 8);
        ImageView imageView = (ImageView) baseViewHolder.getView(C14375R.C14378id.iv_guard);
        if (!AppUtils.isGuardUser(userEntity.getGuardType())) {
            i = 8;
        }
        imageView.setVisibility(i);
        GlideUtils.loadAvatar(this.mContext, (ImageView) baseViewHolder.getView(C14375R.C14378id.iv_avatar), userEntity.getAvatar(), 3, ContextCompat.getColor(this.mContext, C14375R.color.fq_colorWhite));
        ((UserGradeView) baseViewHolder.getView(C14375R.C14378id.grade_view)).initUserGradeMsg(userEntity.getExpGrade(), true);
    }
}
