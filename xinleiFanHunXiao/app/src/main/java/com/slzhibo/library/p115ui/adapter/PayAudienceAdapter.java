package com.slzhibo.library.p115ui.adapter;

import android.text.TextUtils;
import android.widget.ImageView;
import com.slzhibo.library.C6128R;
import com.slzhibo.library.model.UserEntity;
import com.slzhibo.library.utils.DateUtils;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.NumberUtils;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.adapter.BaseViewHolder;

/* renamed from: com.slzhibo.library.ui.adapter.PayAudienceAdapter */
/* loaded from: classes10.dex */
public class PayAudienceAdapter extends BaseQuickAdapter<UserEntity, BaseViewHolder> {
    public PayAudienceAdapter(int i) {
        super(i);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void convert(BaseViewHolder baseViewHolder, UserEntity userEntity) {
        baseViewHolder.setText(C6128R.C6133id.tv_nick_name, userEntity.name).setText(C6128R.C6133id.tv_watch_time, this.mContext.getString(C6128R.string.fq_pay_watched_time, formatTime(userEntity.getLiveStaySeconds())));
        GlideUtils.loadAvatar(this.mContext, (ImageView) baseViewHolder.getView(C6128R.C6133id.iv_avatar), userEntity.avatar);
    }

    public String formatTime(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        long string2long = ((NumberUtils.string2long(str) * 1000) % DateUtils.ONE_HOUR_MILLIONS) / 60000;
        return string2long <= 1 ? this.mContext.getString(C6128R.string.fq_live_time_minute, "≤1") : String.valueOf(string2long);
    }
}
