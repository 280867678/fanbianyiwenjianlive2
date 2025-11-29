package com.one.tomato.p083ui.messge.adapter;

import android.content.Context;
import android.content.Intent;
import android.support.p005v7.widget.RecyclerView;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.StyleSpan;
import android.view.View;
import android.widget.TextView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.one.tomato.p083ui.messge.bean.PostReviewBean;
import com.one.tomato.p083ui.messge.p084ui.MessageFeedBackActivity;
import com.one.tomato.p083ui.messge.p084ui.MessageFeedBackDetailActivity;
import com.one.tomato.thirdpart.recyclerview.BaseRecyclerViewAdapter;
import com.one.tomato.utils.AppUtil;
import com.one.tomato.utils.ViewUtil;
import com.slzhibo.library.utils.ConstantUtils;
import com.totfq.liverr.R;

/* renamed from: com.one.tomato.ui.messge.adapter.FeedBackReplyAdapter */
public class FeedBackReplyAdapter extends BaseRecyclerViewAdapter<PostReviewBean.DataBean> {
    MessageFeedBackActivity activity;

    public FeedBackReplyAdapter(Context context, int i, RecyclerView recyclerView, MessageFeedBackActivity messageFeedBackActivity) {
        super(context, R.layout.item_feedback_reply, recyclerView);
        this.activity = messageFeedBackActivity;
    }

    /* access modifiers changed from: protected */
    public void convert(BaseViewHolder baseViewHolder, PostReviewBean.DataBean dataBean) {
        super.convert(baseViewHolder, (Object) dataBean);
        TextView textView = (TextView) baseViewHolder.getView(R.id.text_title);
        TextView textView2 = (TextView) baseViewHolder.getView(R.id.text_reason);
        TextView textView3 = (TextView) baseViewHolder.getView(R.id.text_weigui_tishi);
        ((TextView) baseViewHolder.getView(R.id.text_create_time)).setText(dataBean.getCreateTime());
        textView.setText(dataBean.getMsgTitle());
        if (!TextUtils.isEmpty(dataBean.getExt3())) {
            if ("1".equals(dataBean.getExt2())) {
                ViewUtil.initTextViewWithSpannableString(textView, new String[]{dataBean.getMsgTitle(), ConstantUtils.PLACEHOLDER_STR_ONE + AppUtil.getString(R.string.feedback_recharge_status_success)}, new String[]{String.valueOf(this.activity.getResources().getColor(R.color.text_dark)), String.valueOf(this.activity.getResources().getColor(R.color.tip_color))}, new String[]{"16", "16"});
            } else if ("2".equals(dataBean.getExt2())) {
                ViewUtil.initTextViewWithSpannableString(textView, new String[]{dataBean.getMsgTitle(), ConstantUtils.PLACEHOLDER_STR_ONE + AppUtil.getString(R.string.feedback_recharge_status_fail)}, new String[]{String.valueOf(this.activity.getResources().getColor(R.color.text_dark)), String.valueOf(this.activity.getResources().getColor(R.color.colorAccent))}, new String[]{"16", "16"});
            }
        }
        textView2.setText(dataBean.getFeedbackMsg());
        String feedbackMsgReply = dataBean.getFeedbackMsgReply();
        String string = this.mContext.getResources().getString(R.string.string_feedback_reply_me);
        int length = string.length();
        SpannableString spannableString = new SpannableString(string + feedbackMsgReply);
        spannableString.setSpan(new StyleSpan(1), 0, length, 17);
        textView3.setText(spannableString);
    }

    @Override // com.one.tomato.thirdpart.recyclerview.BaseRecyclerViewAdapter
    public void onRecyclerItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        super.onRecyclerItemClick(baseQuickAdapter, view, i);
        Intent intent = new Intent(this.mContext, MessageFeedBackDetailActivity.class);
        intent.putExtra("data", (PostReviewBean.DataBean) getData().get(i));
        this.mContext.startActivity(intent);
    }

    @Override // com.one.tomato.thirdpart.recyclerview.BaseRecyclerViewAdapter
    public void onEmptyRefresh(int i) {
        this.activity.refresh();
    }

    @Override // com.one.tomato.thirdpart.recyclerview.BaseRecyclerViewAdapter
    public void onLoadMore() {
        this.activity.loadMore();
    }
}
