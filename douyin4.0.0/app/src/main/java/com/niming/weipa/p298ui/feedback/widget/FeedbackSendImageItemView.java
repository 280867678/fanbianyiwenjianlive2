package com.niming.weipa.p298ui.feedback.widget;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.bumptech.glide.load.resource.bitmap.FitCenter;
import com.niming.weipa.model.FeedBackModel;
import com.niming.weipa.p294b.ImageLoaderUtils;
import com.wechat.gogogo_0423.R;

/* renamed from: com.niming.weipa.ui.feedback.widget.FeedbackSendImageItemView */
/* loaded from: classes2.dex */
public class FeedbackSendImageItemView extends BaseFeedbackChatItemView<FeedBackModel.DataBean> {

    /* renamed from: b */
    private ImageView f29750b;

    /* renamed from: c */
    private ImageView f29751c;

    /* renamed from: d */
    private TextView f29752d;

    @Override // com.niming.framework.base.BaseView
    protected int getViewRes() {
        return R.layout.item_view_feed_back_reply_send_image;
    }

    @Override // com.niming.framework.base.BaseView, android.view.View.OnClickListener
    public void onClick(View view) {
    }

    public FeedbackSendImageItemView(Context context) {
        super(context);
    }

    @Override // com.niming.framework.base.BaseView
    protected void initView() {
        this.f29750b = (ImageView) findViewById(R.id.iv_content);
        this.f29752d = (TextView) findViewById(R.id.tv_time);
        this.f29751c = (ImageView) findViewById(R.id.ivAvatar);
        this.f29750b.setOnClickListener(new View.OnClickListener() { // from class: com.niming.weipa.ui.feedback.widget.FeedbackSendImageItemView.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (FeedbackSendImageItemView.this.f29711a != null) {
                    FeedbackChatItemListener aVar = FeedbackSendImageItemView.this.f29711a;
                    FeedbackSendImageItemView feedbackSendImageItemView = FeedbackSendImageItemView.this;
                    aVar.mo10696a(feedbackSendImageItemView, ((FeedBackModel.DataBean) feedbackSendImageItemView.data).getContent(), -1);
                }
            }
        });
    }

    @Override // com.niming.framework.base.BaseView
    protected void update() {
        ImageLoaderUtils.m11513a(this.context, ((FeedBackModel.DataBean) this.data).getContent(), this.f29750b, new FitCenter(), 20);
        this.f29752d.setText(((FeedBackModel.DataBean) this.data).getTime());
        ImageLoaderUtils.m11498f(this.context, ((FeedBackModel.DataBean) this.data).getAvatar(), this.f29751c);
    }
}
