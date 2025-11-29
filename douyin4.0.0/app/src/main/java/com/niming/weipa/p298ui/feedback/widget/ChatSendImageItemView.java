package com.niming.weipa.p298ui.feedback.widget;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.bumptech.glide.load.resource.bitmap.FitCenter;
import com.niming.weipa.model.ChatMessageBean;
import com.niming.weipa.p294b.ImageLoaderUtils;
import com.wechat.gogogo_0423.R;

/* renamed from: com.niming.weipa.ui.feedback.widget.ChatSendImageItemView */
/* loaded from: classes2.dex */
public class ChatSendImageItemView extends BaseFeedbackChatItemView<ChatMessageBean> {

    /* renamed from: b */
    private ImageView f29719b;

    /* renamed from: c */
    private ImageView f29720c;

    /* renamed from: d */
    private TextView f29721d;

    @Override // com.niming.framework.base.BaseView
    protected int getViewRes() {
        return R.layout.item_view_feed_back_reply_send_image;
    }

    @Override // com.niming.framework.base.BaseView, android.view.View.OnClickListener
    public void onClick(View view) {
    }

    public ChatSendImageItemView(Context context) {
        super(context);
    }

    @Override // com.niming.framework.base.BaseView
    protected void initView() {
        this.f29719b = (ImageView) findViewById(R.id.iv_content);
        this.f29721d = (TextView) findViewById(R.id.tv_time);
        this.f29720c = (ImageView) findViewById(R.id.ivAvatar);
        this.f29719b.setOnClickListener(new View.OnClickListener() { // from class: com.niming.weipa.ui.feedback.widget.ChatSendImageItemView.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (ChatSendImageItemView.this.f29711a != null) {
                    FeedbackChatItemListener aVar = ChatSendImageItemView.this.f29711a;
                    ChatSendImageItemView chatSendImageItemView = ChatSendImageItemView.this;
                    aVar.mo10696a(chatSendImageItemView, ((ChatMessageBean) chatSendImageItemView.data).getMsg_content(), -1);
                }
            }
        });
    }

    @Override // com.niming.framework.base.BaseView
    protected void update() {
        ImageLoaderUtils.m11513a(this.context, ((ChatMessageBean) this.data).getMsg_content(), this.f29719b, new FitCenter(), 20);
        this.f29721d.setText(((ChatMessageBean) this.data).getTime());
        ImageLoaderUtils.m11498f(this.context, ((ChatMessageBean) this.data).getUser_avatar(), this.f29720c);
    }
}
