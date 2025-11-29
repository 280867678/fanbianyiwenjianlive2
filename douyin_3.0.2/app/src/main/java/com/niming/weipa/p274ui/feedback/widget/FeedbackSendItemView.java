package com.niming.weipa.p274ui.feedback.widget;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.lili.dwalulu.R;
import com.niming.weipa.model.FeedBackModel;
import com.niming.weipa.p270b.ImageLoaderUtils;

/* renamed from: com.niming.weipa.ui.feedback.widget.FeedbackSendItemView */
/* loaded from: classes2.dex */
public class FeedbackSendItemView extends BaseFeedbackChatItemView<FeedBackModel.DataBean> {

    /* renamed from: b */
    private TextView f27350b;

    /* renamed from: c */
    private TextView f27351c;

    /* renamed from: d */
    private ImageView f27352d;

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
        this.f27350b = (TextView) findViewById(R.id.tv_content);
        this.f27351c = (TextView) findViewById(R.id.tv_time);
        this.f27352d = (ImageView) findViewById(R.id.ivAvatar);
    }

    @Override // com.niming.framework.base.BaseView
    protected void update() {
        this.f27350b.setText(((FeedBackModel.DataBean) this.data).getContent());
        this.f27351c.setText(((FeedBackModel.DataBean) this.data).getTime());
        ImageLoaderUtils.m9144e(this.context, ((FeedBackModel.DataBean) this.data).getAvatar(), this.f27352d);
    }
}
