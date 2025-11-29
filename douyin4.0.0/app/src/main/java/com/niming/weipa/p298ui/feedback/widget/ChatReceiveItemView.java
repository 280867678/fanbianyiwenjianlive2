package com.niming.weipa.p298ui.feedback.widget;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.niming.weipa.model.ChatMessageBean;
import com.niming.weipa.p294b.ImageLoaderUtils;
import com.wechat.gogogo_0423.R;

/* renamed from: com.niming.weipa.ui.feedback.widget.ChatReceiveItemView */
/* loaded from: classes2.dex */
public class ChatReceiveItemView extends BaseFeedbackChatItemView<ChatMessageBean> {

    /* renamed from: b */
    private TextView f29716b;

    /* renamed from: c */
    private TextView f29717c;

    /* renamed from: d */
    private ImageView f29718d;

    @Override // com.niming.framework.base.BaseView
    protected int getViewRes() {
        return R.layout.item_view_feed_back_reply_receive;
    }

    @Override // com.niming.framework.base.BaseView, android.view.View.OnClickListener
    public void onClick(View view) {
    }

    public ChatReceiveItemView(Context context) {
        super(context);
    }

    @Override // com.niming.framework.base.BaseView
    protected void initView() {
        this.f29716b = (TextView) findViewById(R.id.tv_content);
        this.f29717c = (TextView) findViewById(R.id.tv_time);
        this.f29718d = (ImageView) findViewById(R.id.ivAvatar);
    }

    @Override // com.niming.framework.base.BaseView
    protected void update() {
        this.f29716b.setText(((ChatMessageBean) this.data).getMsg_content());
        this.f29717c.setText(((ChatMessageBean) this.data).getTime());
        ImageLoaderUtils.m11498f(this.context, ((ChatMessageBean) this.data).getUser_avatar(), this.f29718d);
    }
}
