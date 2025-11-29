package com.slzhibo.library.p115ui.adapter;

import android.text.TextUtils;
import android.widget.ImageView;
import com.slzhibo.library.C6134R;
import com.slzhibo.library.model.AnchorEntity;
import com.slzhibo.library.p115ui.view.custom.UserGradeView;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.adapter.BaseViewHolder;

/* renamed from: com.slzhibo.library.ui.adapter.AnchorGuardAdapter */
/* loaded from: classes6.dex */
public class AnchorGuardAdapter extends BaseQuickAdapter<AnchorEntity, BaseViewHolder> {
    public AnchorGuardAdapter(int i) {
        super(i);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void convert(BaseViewHolder baseViewHolder, AnchorEntity anchorEntity) {
        baseViewHolder.setText(C6134R.C6139id.tv_name, anchorEntity.nickname).setText(C6134R.C6139id.tv_money, this.mContext.getString(C6134R.string.fq_sl_money_reward, anchorEntity.contribution)).setVisible(C6134R.C6139id.iv_guard_type, !TextUtils.equals(anchorEntity.guardType, "0")).setImageResource(C6134R.C6139id.iv_guard_type, TextUtils.equals(anchorEntity.guardType, "3") ? C6134R.C6138drawable.fq_ic_live_msg_year_guard : C6134R.C6138drawable.fq_ic_live_msg_mouth_guard).setImageResource(C6134R.C6139id.iv_gender, AppUtils.getGenderRes(anchorEntity.sex));
        GlideUtils.loadAvatar(this.mContext, (ImageView) baseViewHolder.getView(C6134R.C6139id.iv_avatar), anchorEntity.avatar);
        ((UserGradeView) baseViewHolder.getView(C6134R.C6139id.user_grade)).initUserGrade(anchorEntity.expGrade);
    }
}
