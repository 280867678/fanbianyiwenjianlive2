package com.seven.movie.user.mvp.adapter;

import android.text.TextUtils;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.common.use.util.TimeUtils;
import com.seven.movie.commonservice.user.bean.MessageListp;
import com.seven.movie.user.C5753R;

/* loaded from: classes6.dex */
public class SystemMessageAdapter extends BaseQuickAdapter<MessageListp, BaseViewHolder> {
    public SystemMessageAdapter(int i) {
        super(i);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void convert(BaseViewHolder baseViewHolder, MessageListp messageListp) {
        baseViewHolder.setText(C5753R.C5758id.tv_user_title, messageListp.getTitles());
        baseViewHolder.setText(C5753R.C5758id.tv_user_time, TimeUtils.getHMSTime(messageListp.getSendTime() * 1000));
        baseViewHolder.setText(C5753R.C5758id.tv_user_content, messageListp.getContent());
        if (!TextUtils.isEmpty(messageListp.getNoticeUrl())) {
            baseViewHolder.setGone(C5753R.C5758id.tv_link, true);
            baseViewHolder.setText(C5753R.C5758id.tv_link, messageListp.getNoticeUrl());
            baseViewHolder.addOnClickListener(C5753R.C5758id.ll_user_layout);
            return;
        }
        baseViewHolder.setGone(C5753R.C5758id.tv_link, false);
    }
}
