package com.niming.weipa.p274ui.feedback.widget;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.bumptech.glide.load.resource.bitmap.FitCenter;
import com.lili.dwalulu.R;
import com.niming.weipa.model.FeedBackModel;
import com.niming.weipa.p270b.ImageLoaderUtils;

/* renamed from: com.niming.weipa.ui.feedback.widget.FeedbackSendImageItemView */
/* loaded from: classes2.dex */
public class FeedbackSendImageItemView extends BaseFeedbackChatItemView<FeedBackModel.DataBean> {

    /* renamed from: b */
    private ImageView f27346b;

    /* renamed from: c */
    private ImageView f27347c;

    /* renamed from: d */
    private TextView f27348d;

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
        this.f27346b = (ImageView) findViewById(R.id.iv_content);
        this.f27348d = (TextView) findViewById(R.id.tv_time);
        this.f27347c = (ImageView) findViewById(R.id.ivAvatar);
        this.f27346b.setOnClickListener(new View.OnClickListener() { // from class: com.niming.weipa.ui.feedback.widget.FeedbackSendImageItemView.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (FeedbackSendImageItemView.this.f27328a != null) {
                    FeedbackChatItemListener aVar = FeedbackSendImageItemView.this.f27328a;
                    FeedbackSendImageItemView feedbackSendImageItemView = FeedbackSendImageItemView.this;
                    aVar.mo8546a(feedbackSendImageItemView, ((FeedBackModel.DataBean) feedbackSendImageItemView.data).getContent(), -1);
                }
            }
        });
    }

    @Override // com.niming.framework.base.BaseView
    protected void update() {
        ImageLoaderUtils.m9156a(this.context, ((FeedBackModel.DataBean) this.data).getContent(), this.f27346b, new FitCenter(), 20);
        this.f27348d.setText(((FeedBackModel.DataBean) this.data).getTime());
        ImageLoaderUtils.m9144e(this.context, ((FeedBackModel.DataBean) this.data).getAvatar(), this.f27347c);
    }
}
