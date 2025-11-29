package com.niming.weipa.p298ui.feedback.widget;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.bumptech.glide.load.resource.bitmap.FitCenter;
import com.niming.weipa.model.ChatMessageBean;
import com.niming.weipa.p294b.ImageLoaderUtils;
import com.wechat.gogogo_0423.R;

/* renamed from: com.niming.weipa.ui.feedback.widget.ChatReceiveImageItemView */
/* loaded from: classes2.dex */
public class ChatReceiveImageItemView extends BaseFeedbackChatItemView<ChatMessageBean> {

    /* renamed from: b */
    private ImageView f29712b;

    /* renamed from: c */
    private TextView f29713c;

    /* renamed from: d */
    private ImageView f29714d;

    @Override // com.niming.framework.base.BaseView
    protected int getViewRes() {
        return R.layout.item_view_feed_back_reply_receive_image;
    }

    @Override // com.niming.framework.base.BaseView, android.view.View.OnClickListener
    public void onClick(View view) {
    }

    public ChatReceiveImageItemView(Context context) {
        super(context);
    }

    @Override // com.niming.framework.base.BaseView
    protected void initView() {
        this.f29712b = (ImageView) findViewById(R.id.iv_content);
        this.f29713c = (TextView) findViewById(R.id.tv_time);
        this.f29714d = (ImageView) findViewById(R.id.ivAvatar);
        this.f29712b.setOnClickListener(new View.OnClickListener() { // from class: com.niming.weipa.ui.feedback.widget.ChatReceiveImageItemView.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (ChatReceiveImageItemView.this.f29711a != null) {
                    FeedbackChatItemListener aVar = ChatReceiveImageItemView.this.f29711a;
                    ChatReceiveImageItemView chatReceiveImageItemView = ChatReceiveImageItemView.this;
                    aVar.mo10696a(chatReceiveImageItemView, ((ChatMessageBean) chatReceiveImageItemView.data).getMsg_content(), -1);
                }
            }
        });
    }

    @Override // com.niming.framework.base.BaseView
    protected void update() {
        ImageLoaderUtils.m11513a(this.context, ((ChatMessageBean) this.data).getMsg_content(), this.f29712b, new FitCenter(), 20);
        this.f29713c.setText(((ChatMessageBean) this.data).getTime());
        ImageLoaderUtils.m11498f(this.context, ((ChatMessageBean) this.data).getUser_avatar(), this.f29714d);
    }
}
