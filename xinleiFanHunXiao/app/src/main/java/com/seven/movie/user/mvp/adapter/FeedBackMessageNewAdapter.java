package com.seven.movie.user.mvp.adapter;

import android.widget.TextView;
import com.common.use.util.StringUtils;
import com.common.use.util.TimeUtils;
import com.seven.movie.commonres.recyclerview.HLWBaseAdapter;
import com.seven.movie.commonres.recyclerview.HLWBaseViewHolder;
import com.seven.movie.commonservice.user.bean.MessageNewp;
import com.seven.movie.user.R;

/* loaded from: classes6.dex */
public class FeedBackMessageNewAdapter extends HLWBaseAdapter<MessageNewp.MessagesBean, HLWBaseViewHolder> {
    public FeedBackMessageNewAdapter() {
        super(R.layout.item_feedback);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void convert(HLWBaseViewHolder hLWBaseViewHolder, MessageNewp.MessagesBean messagesBean) {
        if (messagesBean.getAdditions() != null) {
            ((TextView) hLWBaseViewHolder.getView(R.id.tv_user_type_info)).setText(StringUtils.listToString(messagesBean.getAdditions().getSubmitType(), "、"));
            hLWBaseViewHolder.setText(R.id.tv_user_name, StringUtils.emptyString(messagesBean.getAdditions().getVideoTitle(), "无"));
            hLWBaseViewHolder.setText(R.id.tv_user_feedback, StringUtils.emptyString(messagesBean.getAdditions().getContent()));
            hLWBaseViewHolder.setText(R.id.tv_user_feedback_time, TimeUtils.getHMSTime(messagesBean.getAdditions().getSubmitTime() * 1000));
        }
        hLWBaseViewHolder.setGone(R.id.tv_reply, messagesBean.getAdditions() != null);
        hLWBaseViewHolder.setGone(R.id.ll_user_response, true);
        hLWBaseViewHolder.setText(R.id.tv_user_content, StringUtils.emptyString(messagesBean.getContent()));
        hLWBaseViewHolder.setText(R.id.tv_user_response_time, TimeUtils.getHMSTime(messagesBean.getSendTime() * 1000));
    }
}
