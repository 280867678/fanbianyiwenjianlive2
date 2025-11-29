package com.seven.movie.user.mvp.adapter;

import android.content.Context;
import android.text.Html;
import android.widget.TextView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.common.use.util.StringUtils;
import com.common.use.util.TimeUtils;
import com.seven.movie.commonres.utils.TextStyleUtils;
import com.seven.movie.commonservice.user.bean.FeedBackMessageInfo;
import com.seven.movie.user.R;

/* loaded from: classes6.dex */
public class FeedBackAdapter extends BaseQuickAdapter<FeedBackMessageInfo, BaseViewHolder> {
    private Context mContext;

    public FeedBackAdapter(int i, Context context) {
        super(i);
        this.mContext = context;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void convert(BaseViewHolder baseViewHolder, FeedBackMessageInfo feedBackMessageInfo) {
        if (feedBackMessageInfo.getAdditions() != null) {
            ((TextView) baseViewHolder.getView(R.id.tv_user_type_info)).setText(TextStyleUtils.setVipStyleText(this.mContext, "反馈类型：" + StringUtils.listToString(feedBackMessageInfo.getAdditions().getSubmitType(), "、") + "(已回复)", "(已回复)", R.color.theme));
            baseViewHolder.setText(R.id.tv_user_name, Html.fromHtml("影片名称：<font color='#2A2A2A'>" + StringUtils.emptyString(feedBackMessageInfo.getAdditions().getVideoTitle(), "无") + "</font>"));
            baseViewHolder.setText(R.id.tv_user_feedback, Html.fromHtml("反馈问题：<font color='#2A2A2A'>" + StringUtils.emptyString(feedBackMessageInfo.getAdditions().getContent()) + "</font>"));
            baseViewHolder.setText(R.id.tv_user_feedback_time, TimeUtils.getHMSTime(feedBackMessageInfo.getAdditions().getSubmitTime() * 1000));
        }
        baseViewHolder.setGone(R.id.ll_user_response, true);
        baseViewHolder.setText(R.id.tv_user_content, StringUtils.emptyString(feedBackMessageInfo.getContent()));
        baseViewHolder.setText(R.id.tv_user_response_time, TimeUtils.getHMSTime(feedBackMessageInfo.getSendTime() * 1000));
    }
}
