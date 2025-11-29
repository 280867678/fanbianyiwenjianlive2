package com.niming.weipa.p298ui.feedback.widget;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.bumptech.glide.load.resource.bitmap.FitCenter;
import com.niming.weipa.model.FeedBackModel;
import com.niming.weipa.p294b.ImageLoaderUtils;
import com.wechat.gogogo_0423.R;

/* renamed from: com.niming.weipa.ui.feedback.widget.FeedbackReceiveImageItemView */
/* loaded from: classes2.dex */
public class FeedbackReceiveImageItemView extends BaseFeedbackChatItemView<FeedBackModel.DataBean> {

    /* renamed from: b */
    private ImageView f29742b;

    /* renamed from: c */
    private TextView f29743c;

    /* renamed from: d */
    private ImageView f29744d;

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
        this.f29742b = (ImageView) findViewById(R.id.iv_content);
        this.f29743c = (TextView) findViewById(R.id.tv_time);
        this.f29744d = (ImageView) findViewById(R.id.ivAvatar);
        this.f29742b.setOnClickListener(new View.OnClickListener() { // from class: com.niming.weipa.ui.feedback.widget.FeedbackReceiveImageItemView.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (FeedbackReceiveImageItemView.this.f29711a != null) {
                    FeedbackChatItemListener aVar = FeedbackReceiveImageItemView.this.f29711a;
                    FeedbackReceiveImageItemView feedbackReceiveImageItemView = FeedbackReceiveImageItemView.this;
                    aVar.mo10696a(feedbackReceiveImageItemView, ((FeedBackModel.DataBean) feedbackReceiveImageItemView.data).getContent(), -1);
                }
            }
        });
    }

    @Override // com.niming.framework.base.BaseView
    protected void update() {
        ImageLoaderUtils.m11513a(this.context, ((FeedBackModel.DataBean) this.data).getContent(), this.f29742b, new FitCenter(), 20);
        this.f29743c.setText(((FeedBackModel.DataBean) this.data).getTime());
        ImageLoaderUtils.m11505c(this.context, (int) R.drawable.icon_avatar_65, this.f29744d);
    }
}
