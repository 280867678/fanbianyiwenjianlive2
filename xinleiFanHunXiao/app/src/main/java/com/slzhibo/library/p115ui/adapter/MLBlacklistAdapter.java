package com.slzhibo.library.p115ui.adapter;

import com.slzhibo.library.C6128R;
import com.slzhibo.library.model.MLBlacklistEntity;
import com.slzhibo.library.utils.DateUtils;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.adapter.BaseViewHolder;

/* renamed from: com.slzhibo.library.ui.adapter.MLBlacklistAdapter */
/* loaded from: classes10.dex */
public class MLBlacklistAdapter extends BaseQuickAdapter<MLBlacklistEntity, BaseViewHolder> {
    public MLBlacklistAdapter(int i) {
        super(i);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void convert(BaseViewHolder baseViewHolder, MLBlacklistEntity mLBlacklistEntity) {
        baseViewHolder.setText(C6128R.C6133id.tv_user_name, mLBlacklistEntity.blacklistUserName).setText(C6128R.C6133id.tv_time, DateUtils.formatSecondToDateFormat(mLBlacklistEntity.createTime, DateUtils.C_TIME_PATTON_DEFAULT_2)).addOnClickListener(C6128R.C6133id.tv_remove_blacklist);
    }
}
