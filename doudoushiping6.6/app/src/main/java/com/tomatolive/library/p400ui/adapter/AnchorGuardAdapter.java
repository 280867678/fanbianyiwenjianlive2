package com.tomatolive.library.p400ui.adapter;

import android.text.TextUtils;
import android.widget.ImageView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.tomatolive.library.C14375R;
import com.tomatolive.library.model.AnchorEntity;
import com.tomatolive.library.p400ui.view.custom.UserGradeView;
import com.tomatolive.library.utils.AppUtils;
import com.tomatolive.library.utils.GlideUtils;

/* renamed from: com.tomatolive.library.ui.adapter.AnchorGuardAdapter */
/* loaded from: classes5.dex */
public class AnchorGuardAdapter extends BaseQuickAdapter<AnchorEntity, BaseViewHolder> {
    public AnchorGuardAdapter(int i) {
        super(i);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void convert(BaseViewHolder baseViewHolder, AnchorEntity anchorEntity) {
        baseViewHolder.setText(C14375R.C14378id.tv_name, anchorEntity.nickname).setText(C14375R.C14378id.tv_money, this.mContext.getString(C14375R.string.fq_tomato_money_reward, anchorEntity.contribution)).setVisible(C14375R.C14378id.iv_guard_type, !TextUtils.equals(anchorEntity.guardType, "0")).setImageResource(C14375R.C14378id.iv_guard_type, TextUtils.equals(anchorEntity.guardType, "3") ? C14375R.C14377drawable.fq_ic_live_msg_year_guard : C14375R.C14377drawable.fq_ic_live_msg_mouth_guard).setImageResource(C14375R.C14378id.iv_gender, AppUtils.getGenderRes(anchorEntity.sex));
        GlideUtils.loadAvatar(this.mContext, (ImageView) baseViewHolder.getView(C14375R.C14378id.iv_avatar), anchorEntity.avatar);
        ((UserGradeView) baseViewHolder.getView(C14375R.C14378id.user_grade)).initUserGrade(anchorEntity.expGrade);
    }
}
