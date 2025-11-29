package com.tomatolive.library.p400ui.adapter;

import android.text.Html;
import android.text.Spanned;
import android.text.TextUtils;
import android.widget.ImageView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.tomatolive.library.C14375R;
import com.tomatolive.library.model.BannedEntity;
import com.tomatolive.library.p400ui.view.custom.UserGradeView;
import com.tomatolive.library.utils.GlideUtils;

/* renamed from: com.tomatolive.library.ui.adapter.HouseAdapter */
/* loaded from: classes5.dex */
public class HouseAdapter extends BaseQuickAdapter<BannedEntity, BaseViewHolder> {
    private boolean isSearch;

    public HouseAdapter(int i, boolean z) {
        super(i);
        this.isSearch = z;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void convert(BaseViewHolder baseViewHolder, BannedEntity bannedEntity) {
        baseViewHolder.setText(C14375R.C14378id.tv_nick_name, bannedEntity.name).setText(C14375R.C14378id.tv_banned, this.mContext.getString(bannedEntity.isHouseManager() ? C14375R.string.fq_my_live_house_manager_cancel : C14375R.string.fq_my_live_house_manager)).setText(C14375R.C14378id.tv_time, this.mContext.getString(C14375R.string.fq_appointment_time, bannedEntity.createTime)).setText(C14375R.C14378id.tv_last_time, getLastTime(bannedEntity)).setVisible(C14375R.C14378id.tv_time, !this.isSearch).setVisible(C14375R.C14378id.tv_last_time, !this.isSearch).addOnClickListener(C14375R.C14378id.tv_banned).getView(C14375R.C14378id.tv_banned).setSelected(bannedEntity.isHouseManager());
        GlideUtils.loadAvatar(this.mContext, (ImageView) baseViewHolder.getView(C14375R.C14378id.iv_avatar), bannedEntity.avatar);
        ((UserGradeView) baseViewHolder.getView(C14375R.C14378id.user_grade)).initUserGrade(bannedEntity.expGrade);
    }

    private Spanned getLastTime(BannedEntity bannedEntity) {
        return TextUtils.equals(bannedEntity.lastEnterTime, "不活跃") ? Html.fromHtml(this.mContext.getString(C14375R.string.fq_last_join_live_time_2, bannedEntity.lastEnterTime)) : Html.fromHtml(this.mContext.getString(C14375R.string.fq_last_join_live_time, bannedEntity.lastEnterTime));
    }
}
