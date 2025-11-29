package com.slzhibo.library.p115ui.adapter;

import android.widget.ImageView;
import android.widget.TextView;
import com.slzhibo.library.C6134R;
import com.slzhibo.library.model.MLAnchorEntity;
import com.slzhibo.library.p115ui.view.custom.UserGradeView;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.adapter.BaseViewHolder;

/* renamed from: com.slzhibo.library.ui.adapter.MLGrabOrderAdapter */
/* loaded from: classes6.dex */
public class MLGrabOrderAdapter extends BaseQuickAdapter<MLAnchorEntity, BaseViewHolder> {
    public MLGrabOrderAdapter(int i) {
        super(i);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void convert(BaseViewHolder baseViewHolder, MLAnchorEntity mLAnchorEntity) {
        baseViewHolder.setText(C6134R.C6139id.tv_user_name, mLAnchorEntity.nickname).addOnClickListener(C6134R.C6139id.tv_action);
        TextView textView = (TextView) baseViewHolder.getView(C6134R.C6139id.tv_action);
        GlideUtils.loadAvatar(this.mContext, (ImageView) baseViewHolder.getView(C6134R.C6139id.iv_avatar), mLAnchorEntity.avatar, C6134R.C6138drawable.fq_ic_placeholder_avatar);
        ((UserGradeView) baseViewHolder.getView(C6134R.C6139id.grade_view)).initUserGrade(mLAnchorEntity.expGrade);
        textView.setText(mLAnchorEntity.isBusyStatus() ? C6134R.string.fq_ml_invite_video_busy : C6134R.string.fq_ml_invite_video);
    }
}
