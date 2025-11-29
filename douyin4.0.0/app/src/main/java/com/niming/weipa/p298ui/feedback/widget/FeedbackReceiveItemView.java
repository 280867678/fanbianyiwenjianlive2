package com.niming.weipa.p298ui.feedback.widget;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.niming.weipa.model.FeedBackModel;
import com.niming.weipa.p294b.ImageLoaderUtils;
import com.wechat.gogogo_0423.R;

/* renamed from: com.niming.weipa.ui.feedback.widget.FeedbackReceiveItemView */
/* loaded from: classes2.dex */
public class FeedbackReceiveItemView extends BaseFeedbackChatItemView<FeedBackModel.DataBean> {

    /* renamed from: b */
    private TextView f29746b;

    /* renamed from: c */
    private TextView f29747c;

    /* renamed from: d */
    private ImageView f29748d;

    /* renamed from: e */
    private boolean f29749e;

    @Override // com.niming.framework.base.BaseView, android.view.View.OnClickListener
    public void onClick(View view) {
    }

    public FeedbackReceiveItemView(Context context, boolean z) {
        super(context);
        this.f29749e = z;
    }

    @Override // com.niming.framework.base.BaseView
    protected void initView() {
        this.f29746b = (TextView) findViewById(R.id.tv_content);
        this.f29747c = (TextView) findViewById(R.id.tv_time);
        this.f29748d = (ImageView) findViewById(R.id.ivAvatar);
    }

    @Override // com.niming.framework.base.BaseView
    protected void update() {
        this.f29746b.setText(((FeedBackModel.DataBean) this.data).getContent());
        this.f29747c.setText(((FeedBackModel.DataBean) this.data).getTime());
        ImageLoaderUtils.m11498f(this.context, ((FeedBackModel.DataBean) this.data).getAvatar(), this.f29748d);
    }

    @Override // com.niming.framework.base.BaseView
    protected int getViewRes() {
        return this.f29749e ? R.layout.item_view_feed_back_notice_receive : R.layout.item_view_feed_back_reply_receive;
    }
}
