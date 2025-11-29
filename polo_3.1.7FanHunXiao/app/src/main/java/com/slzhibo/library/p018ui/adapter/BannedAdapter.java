package com.slzhibo.library.p018ui.adapter;

import android.widget.ImageView;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$string;
import com.slzhibo.library.model.BannedEntity;
import com.slzhibo.library.p018ui.view.custom.UserGradeView;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.adapter.BaseViewHolder;
import p067e.p304t.p305a.p432i.C5991i;

/* renamed from: com.slzhibo.library.ui.adapter.BannedAdapter */
/* loaded from: classes2.dex */
public class BannedAdapter extends BaseQuickAdapter<BannedEntity, BaseViewHolder> {
    public BannedAdapter(int i) {
        super(i);
    }

    /* renamed from: a */
    public void convert(BaseViewHolder baseViewHolder, BannedEntity bannedEntity) {
        baseViewHolder.setText(R$id.tv_nick_name, bannedEntity.name).setText(R$id.tv_time, this.mContext.getString(R$string.fq_banned_time_to, C5991i.m1484b(bannedEntity.duration))).setText(R$id.tv_banned, this.mContext.getString(bannedEntity.isBanned() ? R$string.btn_cancel_banned : R$string.btn_banned)).setVisible(R$id.tv_time, bannedEntity.isBanned()).addOnClickListener(R$id.tv_banned).getView(R$id.tv_banned).setSelected(bannedEntity.isBanned());
        GlideUtils.loadAvatar(this.mContext, (ImageView) baseViewHolder.getView(R$id.iv_avatar), bannedEntity.avatar);
        ((UserGradeView) baseViewHolder.getView(R$id.user_grade)).m16061a(bannedEntity.expGrade);
    }
}
