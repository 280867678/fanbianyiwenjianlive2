package com.niming.weipa.ui.feedback.widget;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.bumptech.glide.load.resource.bitmap.s;
import com.niming.framework.base.BaseView;
import com.niming.weipa.model.FeedBackModel;
import com.niming.weipa.utils.j;
import com.wechat.zeroone_twenty_five_0125.R;

/* loaded from: classes2.dex */
public class FeedbackSendImageItemView extends BaseFeedbackChatItemView<FeedBackModel.DataBean> {
    private ImageView p0;
    private ImageView q0;
    private TextView r0;

    /* loaded from: classes2.dex */
    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            FeedbackSendImageItemView feedbackSendImageItemView = FeedbackSendImageItemView.this;
            com.niming.weipa.ui.feedback.widget.a aVar = feedbackSendImageItemView.o0;
            if (aVar != null) {
                aVar.a(feedbackSendImageItemView, ((FeedBackModel.DataBean) ((BaseView) feedbackSendImageItemView).data).getContent(), -1);
            }
        }
    }

    public FeedbackSendImageItemView(Context context) {
        super(context);
    }

    @Override // com.niming.framework.base.BaseView
    protected int getViewRes() {
        return R.layout.item_view_feed_back_reply_send_image;
    }

    @Override // com.niming.framework.base.BaseView
    protected void initView() {
        this.p0 = (ImageView) findViewById(R.id.iv_content);
        this.r0 = (TextView) findViewById(R.id.tv_time);
        this.q0 = (ImageView) findViewById(R.id.ivAvatar);
        this.p0.setOnClickListener(new a());
    }

    @Override // com.niming.framework.base.BaseView, android.view.View.OnClickListener
    public void onClick(View view) {
    }

    @Override // com.niming.framework.base.BaseView
    protected void update() {
        com.niming.weipa.c.a.a(this.context, ((FeedBackModel.DataBean) this.data).getContent(), this.p0, new s(), 20);
        this.r0.setText(((FeedBackModel.DataBean) this.data).getTime());
        com.niming.weipa.c.a.a(this.context, j.b().getAvatar(), this.q0);
    }
}
