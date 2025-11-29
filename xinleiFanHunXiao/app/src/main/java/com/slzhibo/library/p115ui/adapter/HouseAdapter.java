package com.slzhibo.library.p115ui.adapter;

import android.text.Html;
import android.text.Spanned;
import android.text.TextUtils;
import android.widget.ImageView;
import com.slzhibo.library.C6128R;
import com.slzhibo.library.model.BannedEntity;
import com.slzhibo.library.p115ui.view.custom.UserGradeView;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.adapter.BaseViewHolder;

/* renamed from: com.slzhibo.library.ui.adapter.HouseAdapter */
/* loaded from: classes10.dex */
public class HouseAdapter extends BaseQuickAdapter<BannedEntity, BaseViewHolder> {
    private boolean isSearch;

    public HouseAdapter(int i, boolean z) {
        super(i);
        this.isSearch = z;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void convert(BaseViewHolder baseViewHolder, BannedEntity bannedEntity) {
        baseViewHolder.setText(C6128R.C6133id.tv_nick_name, bannedEntity.name).setText(C6128R.C6133id.tv_banned, this.mContext.getString(bannedEntity.isHouseManager() ? C6128R.string.fq_my_live_house_manager_cancel : C6128R.string.fq_my_live_house_manager)).setText(C6128R.C6133id.tv_time, this.mContext.getString(C6128R.string.fq_appointment_time, bannedEntity.createTime)).setText(C6128R.C6133id.tv_last_time, getLastTime(bannedEntity)).setVisible(C6128R.C6133id.tv_time, !this.isSearch).setVisible(C6128R.C6133id.tv_last_time, !this.isSearch).addOnClickListener(C6128R.C6133id.tv_banned).getView(C6128R.C6133id.tv_banned).setSelected(bannedEntity.isHouseManager());
        GlideUtils.loadAvatar(this.mContext, (ImageView) baseViewHolder.getView(C6128R.C6133id.iv_avatar), bannedEntity.avatar);
        ((UserGradeView) baseViewHolder.getView(C6128R.C6133id.user_grade)).initUserGrade(bannedEntity.expGrade);
    }

    private Spanned getLastTime(BannedEntity bannedEntity) {
        return TextUtils.equals(bannedEntity.lastEnterTime, "不活跃") ? Html.fromHtml(this.mContext.getString(C6128R.string.fq_last_join_live_time_2, bannedEntity.lastEnterTime)) : Html.fromHtml(this.mContext.getString(C6128R.string.fq_last_join_live_time, bannedEntity.lastEnterTime));
    }
}
