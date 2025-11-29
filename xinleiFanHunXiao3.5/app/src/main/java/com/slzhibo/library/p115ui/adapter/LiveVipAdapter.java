package com.slzhibo.library.p115ui.adapter;

import android.widget.ImageView;
import androidx.core.content.ContextCompat;
import com.slzhibo.library.C6134R;
import com.slzhibo.library.model.UserEntity;
import com.slzhibo.library.p115ui.view.custom.UserGradeView;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.adapter.BaseViewHolder;

/* renamed from: com.slzhibo.library.ui.adapter.LiveVipAdapter */
/* loaded from: classes6.dex */
public class LiveVipAdapter extends BaseQuickAdapter<UserEntity, BaseViewHolder> {
    public LiveVipAdapter(int i) {
        super(i);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void convert(BaseViewHolder baseViewHolder, UserEntity userEntity) {
        baseViewHolder.setText(C6134R.C6139id.tv_nick_name, userEntity.getName()).setImageResource(C6134R.C6139id.iv_badge, AppUtils.getNobilityBadgeDrawableRes(userEntity.getNobilityType())).setImageResource(C6134R.C6139id.iv_guard, AppUtils.isYearGuard(userEntity.getGuardType()) ? C6134R.C6138drawable.fq_ic_live_msg_year_guard_big : C6134R.C6138drawable.fq_ic_live_msg_mouth_guard_big);
        int i = 0;
        ((ImageView) baseViewHolder.getView(C6134R.C6139id.iv_badge)).setVisibility(AppUtils.isNobilityUser(userEntity.getNobilityType()) ? 0 : 8);
        ImageView imageView = (ImageView) baseViewHolder.getView(C6134R.C6139id.iv_guard);
        if (!AppUtils.isGuardUser(userEntity.getGuardType())) {
            i = 8;
        }
        imageView.setVisibility(i);
        GlideUtils.loadAvatar(this.mContext, (ImageView) baseViewHolder.getView(C6134R.C6139id.iv_avatar), userEntity.getAvatar(), 3, ContextCompat.getColor(this.mContext, C6134R.C6137color.fq_colorWhite));
        ((UserGradeView) baseViewHolder.getView(C6134R.C6139id.grade_view)).initUserGradeMsg(userEntity.getExpGrade(), true);
    }
}
