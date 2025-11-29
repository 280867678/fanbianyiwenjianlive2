package com.niming.weipa.ui.feedback.widget;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.niming.weipa.c.a;
import com.niming.weipa.model.FeedBackModel;
import com.wechat.zeroone_twenty_five_0125.R;

/* loaded from: classes2.dex */
public class FeedbackReceiveItemView extends BaseFeedbackChatItemView<FeedBackModel.DataBean> {
    private TextView p0;
    private TextView q0;
    private ImageView r0;
    private boolean s0;

    public FeedbackReceiveItemView(Context context, boolean z) {
        super(context);
        this.s0 = z;
    }

    @Override // com.niming.framework.base.BaseView
    protected int getViewRes() {
        return this.s0 ? R.layout.item_view_feed_back_notice_receive : R.layout.item_view_feed_back_reply_receive;
    }

    @Override // com.niming.framework.base.BaseView
    protected void initView() {
        this.p0 = (TextView) findViewById(R.id.tv_content);
        this.q0 = (TextView) findViewById(R.id.tv_time);
        this.r0 = (ImageView) findViewById(R.id.ivAvatar);
    }

    @Override // com.niming.framework.base.BaseView, android.view.View.OnClickListener
    public void onClick(View view) {
    }

    @Override // com.niming.framework.base.BaseView
    protected void update() {
        this.p0.setText(((FeedBackModel.DataBean) this.data).getContent());
        this.q0.setText(((FeedBackModel.DataBean) this.data).getTime());
        a.a(this.context, ((FeedBackModel.DataBean) this.data).getAvatar(), this.r0);
    }
}
