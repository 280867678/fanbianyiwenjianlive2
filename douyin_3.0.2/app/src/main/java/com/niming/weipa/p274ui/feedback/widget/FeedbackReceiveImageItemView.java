package com.niming.weipa.p274ui.feedback.widget;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.bumptech.glide.load.resource.bitmap.FitCenter;
import com.lili.dwalulu.R;
import com.niming.weipa.model.FeedBackModel;
import com.niming.weipa.p270b.ImageLoaderUtils;

/* renamed from: com.niming.weipa.ui.feedback.widget.FeedbackReceiveImageItemView */
/* loaded from: classes2.dex */
public class FeedbackReceiveImageItemView extends BaseFeedbackChatItemView<FeedBackModel.DataBean> {

    /* renamed from: b */
    private ImageView f27339b;

    /* renamed from: c */
    private TextView f27340c;

    /* renamed from: d */
    private ImageView f27341d;

    @Override // com.niming.framework.base.BaseView
    protected int getViewRes() {
        return R.layout.item_view_feed_back_reply_receive_image;
    }

    @Override // com.niming.framework.base.BaseView, android.view.View.OnClickListener
    public void onClick(View view) {
    }

    public FeedbackReceiveImageItemView(Context context) {
        super(context);
    }

    @Override // com.niming.framework.base.BaseView
    protected void initView() {
        this.f27339b = (ImageView) findViewById(R.id.iv_content);
        this.f27340c = (TextView) findViewById(R.id.tv_time);
        this.f27341d = (ImageView) findViewById(R.id.ivAvatar);
        this.f27339b.setOnClickListener(new View.OnClickListener() { // from class: com.niming.weipa.ui.feedback.widget.FeedbackReceiveImageItemView.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (FeedbackReceiveImageItemView.this.f27328a != null) {
                    FeedbackChatItemListener aVar = FeedbackReceiveImageItemView.this.f27328a;
                    FeedbackReceiveImageItemView feedbackReceiveImageItemView = FeedbackReceiveImageItemView.this;
                    aVar.mo8546a(feedbackReceiveImageItemView, ((FeedBackModel.DataBean) feedbackReceiveImageItemView.data).getContent(), -1);
                }
            }
        });
    }

    @Override // com.niming.framework.base.BaseView
    protected void update() {
        ImageLoaderUtils.m9156a(this.context, ((FeedBackModel.DataBean) this.data).getContent(), this.f27339b, new FitCenter(), 20);
        this.f27340c.setText(((FeedBackModel.DataBean) this.data).getTime());
        ImageLoaderUtils.m9149c(this.context, (int) R.drawable.icon_avatar_65, this.f27341d);
    }
}
