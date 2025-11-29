package com.seven.movie.user.mvp.adapter;

import android.widget.TextView;
import com.common.use.util.StringUtils;
import com.common.use.util.TimeUtils;
import com.seven.movie.commonres.recyclerview.HLWBaseAdapter;
import com.seven.movie.commonres.recyclerview.HLWBaseViewHolder;
import com.seven.movie.commonservice.user.bean.MessageNewp;
import com.seven.movie.user.C5753R;

/* loaded from: classes6.dex */
public class FeedBackMessageNewAdapter extends HLWBaseAdapter<MessageNewp.MessagesBean, HLWBaseViewHolder> {
    public FeedBackMessageNewAdapter() {
        super(C5753R.C5760layout.item_feedback);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void convert(HLWBaseViewHolder hLWBaseViewHolder, MessageNewp.MessagesBean messagesBean) {
        if (messagesBean.getAdditions() != null) {
            ((TextView) hLWBaseViewHolder.getView(C5753R.C5758id.tv_user_type_info)).setText(StringUtils.listToString(messagesBean.getAdditions().getSubmitType(), "、"));
            hLWBaseViewHolder.setText(C5753R.C5758id.tv_user_name, StringUtils.emptyString(messagesBean.getAdditions().getVideoTitle(), "无"));
            hLWBaseViewHolder.setText(C5753R.C5758id.tv_user_feedback, StringUtils.emptyString(messagesBean.getAdditions().getContent()));
            hLWBaseViewHolder.setText(C5753R.C5758id.tv_user_feedback_time, TimeUtils.getHMSTime(messagesBean.getAdditions().getSubmitTime() * 1000));
        }
        hLWBaseViewHolder.setGone(C5753R.C5758id.tv_reply, messagesBean.getAdditions() != null);
        hLWBaseViewHolder.setGone(C5753R.C5758id.ll_user_response, true);
        hLWBaseViewHolder.setText(C5753R.C5758id.tv_user_content, StringUtils.emptyString(messagesBean.getContent()));
        hLWBaseViewHolder.setText(C5753R.C5758id.tv_user_response_time, TimeUtils.getHMSTime(messagesBean.getSendTime() * 1000));
    }
}
