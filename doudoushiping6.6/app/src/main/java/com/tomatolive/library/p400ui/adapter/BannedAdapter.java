package com.tomatolive.library.p400ui.adapter;

import android.widget.ImageView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.tomatolive.library.C14375R;
import com.tomatolive.library.model.BannedEntity;
import com.tomatolive.library.p400ui.view.custom.UserGradeView;
import com.tomatolive.library.utils.DateUtils;
import com.tomatolive.library.utils.GlideUtils;

/* renamed from: com.tomatolive.library.ui.adapter.BannedAdapter */
/* loaded from: classes5.dex */
public class BannedAdapter extends BaseQuickAdapter<BannedEntity, BaseViewHolder> {
    public BannedAdapter(int i) {
        super(i);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void convert(BaseViewHolder baseViewHolder, BannedEntity bannedEntity) {
        baseViewHolder.setText(C14375R.C14378id.tv_nick_name, bannedEntity.name).setText(C14375R.C14378id.tv_time, this.mContext.getString(C14375R.string.fq_banned_time_to, DateUtils.getClearTime(bannedEntity.duration))).setText(C14375R.C14378id.tv_banned, this.mContext.getString(bannedEntity.isBanned() ? C14375R.string.btn_cancel_banned : C14375R.string.btn_banned)).setVisible(C14375R.C14378id.tv_time, bannedEntity.isBanned()).addOnClickListener(C14375R.C14378id.tv_banned).getView(C14375R.C14378id.tv_banned).setSelected(bannedEntity.isBanned());
        GlideUtils.loadAvatar(this.mContext, (ImageView) baseViewHolder.getView(C14375R.C14378id.iv_avatar), bannedEntity.avatar);
        ((UserGradeView) baseViewHolder.getView(C14375R.C14378id.user_grade)).initUserGrade(bannedEntity.expGrade);
    }
}
