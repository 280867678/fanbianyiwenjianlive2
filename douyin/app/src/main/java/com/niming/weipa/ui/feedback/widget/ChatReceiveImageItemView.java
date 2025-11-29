package com.niming.weipa.ui.feedback.widget;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.bumptech.glide.load.resource.bitmap.s;
import com.niming.framework.base.BaseView;
import com.niming.weipa.model.ChatMessageBean;
import com.wechat.zeroone_twenty_five_0125.R;

/* loaded from: classes2.dex */
public class ChatReceiveImageItemView extends BaseFeedbackChatItemView<ChatMessageBean> {
    private ImageView p0;
    private TextView q0;
    private ImageView r0;

    /* loaded from: classes2.dex */
    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ChatReceiveImageItemView chatReceiveImageItemView = ChatReceiveImageItemView.this;
            com.niming.weipa.ui.feedback.widget.a aVar = chatReceiveImageItemView.o0;
            if (aVar != null) {
                aVar.a(chatReceiveImageItemView, ((ChatMessageBean) ((BaseView) chatReceiveImageItemView).data).getMsg_content(), -1);
            }
        }
    }

    public ChatReceiveImageItemView(Context context) {
        super(context);
    }

    @Override // com.niming.framework.base.BaseView
    protected int getViewRes() {
        return R.layout.item_view_feed_back_reply_receive_image;
    }

    @Override // com.niming.framework.base.BaseView
    protected void initView() {
        this.p0 = (ImageView) findViewById(R.id.iv_content);
        this.q0 = (TextView) findViewById(R.id.tv_time);
        this.r0 = (ImageView) findViewById(R.id.ivAvatar);
        this.p0.setOnClickListener(new a());
    }

    @Override // com.niming.framework.base.BaseView, android.view.View.OnClickListener
    public void onClick(View view) {
    }

    @Override // com.niming.framework.base.BaseView
    protected void update() {
        com.niming.weipa.c.a.a(this.context, ((ChatMessageBean) this.data).getMsg_content(), this.p0, new s(), 20);
        this.q0.setText(((ChatMessageBean) this.data).getTime());
        com.niming.weipa.c.a.a(this.context, ((ChatMessageBean) this.data).getUser_avatar(), this.r0);
    }
}
