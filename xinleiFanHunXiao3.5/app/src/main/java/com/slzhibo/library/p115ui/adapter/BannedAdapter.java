package com.slzhibo.library.p115ui.adapter;

import android.widget.ImageView;
import com.slzhibo.library.C6134R;
import com.slzhibo.library.model.BannedEntity;
import com.slzhibo.library.p115ui.view.custom.UserGradeView;
import com.slzhibo.library.utils.DateUtils;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.adapter.BaseViewHolder;

/* renamed from: com.slzhibo.library.ui.adapter.BannedAdapter */
/* loaded from: classes6.dex */
public class BannedAdapter extends BaseQuickAdapter<BannedEntity, BaseViewHolder> {
    public BannedAdapter(int i) {
        super(i);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void convert(BaseViewHolder baseViewHolder, BannedEntity bannedEntity) {
        baseViewHolder.setText(C6134R.C6139id.tv_nick_name, bannedEntity.name).setText(C6134R.C6139id.tv_time, this.mContext.getString(C6134R.string.fq_banned_time_to, DateUtils.getClearTime(bannedEntity.duration))).setText(C6134R.C6139id.tv_banned, this.mContext.getString(bannedEntity.isBanned() ? C6134R.string.btn_cancel_banned : C6134R.string.btn_banned)).setVisible(C6134R.C6139id.tv_time, bannedEntity.isBanned()).addOnClickListener(C6134R.C6139id.tv_banned).getView(C6134R.C6139id.tv_banned).setSelected(bannedEntity.isBanned());
        GlideUtils.loadAvatar(this.mContext, (ImageView) baseViewHolder.getView(C6134R.C6139id.iv_avatar), bannedEntity.avatar);
        ((UserGradeView) baseViewHolder.getView(C6134R.C6139id.user_grade)).initUserGrade(bannedEntity.expGrade);
    }
}
