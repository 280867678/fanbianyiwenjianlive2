package com.niming.weipa.p298ui.feedback.widget;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.niming.weipa.model.FeedBackModel;
import com.niming.weipa.p294b.ImageLoaderUtils;
import com.wechat.gogogo_0423.R;

/* renamed from: com.niming.weipa.ui.feedback.widget.FeedbackSendItemView */
/* loaded from: classes2.dex */
public class FeedbackSendItemView extends BaseFeedbackChatItemView<FeedBackModel.DataBean> {

    /* renamed from: b */
    private TextView f29754b;

    /* renamed from: c */
    private TextView f29755c;

    /* renamed from: d */
    private ImageView f29756d;

    @Override // com.niming.framework.base.BaseView
    protected int getViewRes() {
        return R.layout.item_view_feed_back_reply_send;
    }

    @Override // com.niming.framework.base.BaseView, android.view.View.OnClickListener
    public void onClick(View view) {
    }

    public FeedbackSendItemView(Context context) {
        super(context);
    }

    @Override // com.niming.framework.base.BaseView
    protected void initView() {
        this.f29754b = (TextView) findViewById(R.id.tv_content);
        this.f29755c = (TextView) findViewById(R.id.tv_time);
        this.f29756d = (ImageView) findViewById(R.id.ivAvatar);
    }

    @Override // com.niming.framework.base.BaseView
    protected void update() {
        this.f29754b.setText(((FeedBackModel.DataBean) this.data).getContent());
        this.f29755c.setText(((FeedBackModel.DataBean) this.data).getTime());
        ImageLoaderUtils.m11498f(this.context, ((FeedBackModel.DataBean) this.data).getAvatar(), this.f29756d);
    }
}
