package com.seven.movie.user.mvp.adapter;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.common.use.util.TimeUtils;
import com.seven.movie.commonservice.user.bean.MessageListp;
import com.seven.movie.user.R;

/* loaded from: classes6.dex */
public class UserMessageAdapter extends BaseQuickAdapter<MessageListp, BaseViewHolder> {
    public UserMessageAdapter(int i) {
        super(i);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void convert(BaseViewHolder baseViewHolder, MessageListp messageListp) {
        baseViewHolder.setText(R.id.tv_user_title, messageListp.getTitles());
        baseViewHolder.setText(R.id.tv_user_time, TimeUtils.getHMSTime(messageListp.getSendTime() * 1000));
        baseViewHolder.setText(R.id.tv_user_content, messageListp.getContent());
    }
}
