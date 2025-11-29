package com.slzhibo.library.p018ui.adapter;

import android.text.Html;
import android.text.Spanned;
import android.text.TextUtils;
import android.widget.ImageView;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$string;
import com.slzhibo.library.model.BannedEntity;
import com.slzhibo.library.p018ui.view.custom.UserGradeView;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.adapter.BaseViewHolder;

/* renamed from: com.slzhibo.library.ui.adapter.HouseAdapter */
/* loaded from: classes2.dex */
public class HouseAdapter extends BaseQuickAdapter<BannedEntity, BaseViewHolder> {

    /* renamed from: a */
    public boolean f5682a;

    public HouseAdapter(int i, boolean z) {
        super(i);
        this.f5682a = z;
    }

    /* renamed from: a */
    public void convert(BaseViewHolder baseViewHolder, BannedEntity bannedEntity) {
        baseViewHolder.setText(R$id.tv_nick_name, bannedEntity.name).setText(R$id.tv_banned, this.mContext.getString(bannedEntity.isHouseManager() ? R$string.fq_my_live_house_manager_cancel : R$string.fq_my_live_house_manager)).setText(R$id.tv_time, this.mContext.getString(R$string.fq_appointment_time, bannedEntity.createTime)).setText(R$id.tv_last_time, m16998a(bannedEntity)).setVisible(R$id.tv_time, !this.f5682a).setVisible(R$id.tv_last_time, !this.f5682a).addOnClickListener(R$id.tv_banned).getView(R$id.tv_banned).setSelected(bannedEntity.isHouseManager());
        GlideUtils.loadAvatar(this.mContext, (ImageView) baseViewHolder.getView(R$id.iv_avatar), bannedEntity.avatar);
        ((UserGradeView) baseViewHolder.getView(R$id.user_grade)).m16061a(bannedEntity.expGrade);
    }

    /* renamed from: a */
    public final Spanned m16998a(BannedEntity bannedEntity) {
        return TextUtils.equals(bannedEntity.lastEnterTime, "不活跃") ? Html.fromHtml(this.mContext.getString(R$string.fq_last_join_live_time_2, bannedEntity.lastEnterTime)) : Html.fromHtml(this.mContext.getString(R$string.fq_last_join_live_time, bannedEntity.lastEnterTime));
    }
}
