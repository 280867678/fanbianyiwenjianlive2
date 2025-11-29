package com.tomatolive.library.p400ui.adapter;

import android.text.TextUtils;
import android.widget.ImageView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.tomatolive.library.C14375R;
import com.tomatolive.library.model.UserEntity;
import com.tomatolive.library.utils.DateUtils;
import com.tomatolive.library.utils.GlideUtils;
import com.tomatolive.library.utils.NumberUtils;

/* renamed from: com.tomatolive.library.ui.adapter.PayAudienceAdapter */
/* loaded from: classes5.dex */
public class PayAudienceAdapter extends BaseQuickAdapter<UserEntity, BaseViewHolder> {
    public PayAudienceAdapter(int i) {
        super(i);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void convert(BaseViewHolder baseViewHolder, UserEntity userEntity) {
        baseViewHolder.setText(C14375R.C14378id.tv_nick_name, userEntity.name).setText(C14375R.C14378id.tv_watch_time, this.mContext.getString(C14375R.string.fq_pay_watched_time, formatTime(userEntity.getLiveStaySeconds())));
        GlideUtils.loadAvatar(this.mContext, (ImageView) baseViewHolder.getView(C14375R.C14378id.iv_avatar), userEntity.avatar);
    }

    public String formatTime(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        long string2long = ((NumberUtils.string2long(str) * 1000) % DateUtils.ONE_HOUR_MILLIONS) / 60000;
        return string2long <= 1 ? this.mContext.getString(C14375R.string.fq_live_time_minute, "≤1") : String.valueOf(string2long);
    }
}
