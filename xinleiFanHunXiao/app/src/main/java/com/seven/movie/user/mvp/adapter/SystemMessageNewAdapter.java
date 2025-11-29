package com.seven.movie.user.mvp.adapter;

import com.common.use.util.StringUtils;
import com.seven.movie.commonres.recyclerview.HLWBaseAdapter;
import com.seven.movie.commonres.recyclerview.HLWBaseViewHolder;
import com.seven.movie.commonservice.user.bean.MessageNewp;
import com.seven.movie.user.R;

/* loaded from: classes6.dex */
public class SystemMessageNewAdapter extends HLWBaseAdapter<MessageNewp.MessagesBean, HLWBaseViewHolder> {
    public SystemMessageNewAdapter() {
        super(R.layout.item_user_message);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void convert(HLWBaseViewHolder hLWBaseViewHolder, MessageNewp.MessagesBean messagesBean) {
        hLWBaseViewHolder.setText(R.id.tv_user_title, StringUtils.emptyString(messagesBean.getTitle()));
        hLWBaseViewHolder.setText(R.id.tv_user_time, messagesBean.getTime());
        hLWBaseViewHolder.setText(R.id.tv_user_content, StringUtils.emptyString(messagesBean.getContent()));
    }
}
