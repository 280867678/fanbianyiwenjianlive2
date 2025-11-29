package com.tencent.qcloud.tim.uikit.modules.conversation.holder;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.qcloud.tim.uikit.C4267R;
import com.tencent.qcloud.tim.uikit.modules.conversation.base.ConversationIconView;
import com.tencent.qcloud.tim.uikit.modules.conversation.base.ConversationInfo;

/* loaded from: classes.dex */
public class ConversationCustomHolder extends ConversationBaseHolder {
    protected LinearLayout leftItemLayout = (LinearLayout) this.rootView.findViewById(C4267R.C4269id.item_left);
    protected ConversationIconView conversationIconView = (ConversationIconView) this.rootView.findViewById(C4267R.C4269id.conversation_icon);
    protected TextView titleText = (TextView) this.rootView.findViewById(C4267R.C4269id.conversation_title);
    protected TextView messageText = (TextView) this.rootView.findViewById(C4267R.C4269id.conversation_last_msg);
    protected TextView timelineText = (TextView) this.rootView.findViewById(C4267R.C4269id.conversation_time);
    protected TextView unreadText = (TextView) this.rootView.findViewById(C4267R.C4269id.conversation_unread);

    public ConversationCustomHolder(View view) {
        super(view);
    }

    @Override // com.tencent.qcloud.tim.uikit.modules.conversation.holder.ConversationBaseHolder
    public void layoutViews(ConversationInfo conversationInfo, int i) {
        if (conversationInfo.isTop()) {
            this.leftItemLayout.setBackgroundColor(this.rootView.getResources().getColor(C4267R.color.conversation_top_color));
        } else {
            this.leftItemLayout.setBackgroundColor(-1);
        }
        this.conversationIconView.setConversation(conversationInfo);
        this.titleText.setText(conversationInfo.getTitle());
        this.messageText.setText("");
        this.timelineText.setText("");
        if (conversationInfo.getUnRead() > 0) {
            this.unreadText.setVisibility(0);
            if (conversationInfo.getUnRead() > 99) {
                this.unreadText.setText("99+");
            } else {
                TextView textView = this.unreadText;
                textView.setText("" + conversationInfo.getUnRead());
            }
        } else {
            this.unreadText.setVisibility(8);
        }
        if (this.mAdapter.getItemDateTextSize() != 0) {
            this.timelineText.setTextSize(this.mAdapter.getItemDateTextSize());
        }
        if (this.mAdapter.getItemBottomTextSize() != 0) {
            this.messageText.setTextSize(this.mAdapter.getItemBottomTextSize());
        }
        if (this.mAdapter.getItemTopTextSize() != 0) {
            this.titleText.setTextSize(this.mAdapter.getItemTopTextSize());
        }
    }
}
