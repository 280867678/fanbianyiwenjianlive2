package com.slzhibo.library.p115ui.adapter;

import android.text.TextUtils;
import android.widget.ImageView;
import com.slzhibo.library.C6128R;
import com.slzhibo.library.model.UserAchieveEntity;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.adapter.BaseViewHolder;

/* renamed from: com.slzhibo.library.ui.adapter.UserAchieveAdapter */
/* loaded from: classes10.dex */
public class UserAchieveAdapter extends BaseQuickAdapter<UserAchieveEntity, BaseViewHolder> {
    public UserAchieveAdapter(int i) {
        super(i);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void convert(BaseViewHolder baseViewHolder, UserAchieveEntity userAchieveEntity) {
        baseViewHolder.setText(C6128R.C6133id.tv_name, userAchieveEntity.name).setText(C6128R.C6133id.iv_desc, getCountStr(userAchieveEntity.getTimes()));
        GlideUtils.loadImage(this.mContext, (ImageView) baseViewHolder.getView(C6128R.C6133id.iv_img), userAchieveEntity.url);
    }

    private String getCountStr(String str) {
        return TextUtils.isEmpty(str) ? "" : this.mContext.getString(C6128R.string.fq_achieve_get_achieve_count, str);
    }
}
