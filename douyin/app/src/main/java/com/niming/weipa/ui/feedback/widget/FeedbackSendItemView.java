package com.niming.weipa.ui.feedback.widget;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.niming.weipa.c.a;
import com.niming.weipa.model.FeedBackModel;
import com.niming.weipa.utils.j;
import com.wechat.zeroone_twenty_five_0125.R;

/* loaded from: classes2.dex */
public class FeedbackSendItemView extends BaseFeedbackChatItemView<FeedBackModel.DataBean> {
    private TextView p0;
    private TextView q0;
    private ImageView r0;

    public FeedbackSendItemView(Context context) {
        super(context);
    }

    @Override // com.niming.framework.base.BaseView
    protected int getViewRes() {
        return R.layout.item_view_feed_back_reply_send;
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
        a.a(this.context, j.b().getAvatar(), this.r0);
    }
}
