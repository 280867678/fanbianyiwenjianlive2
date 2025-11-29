package com.tencent.qcloud.tim.uikit.modules.chat.layout.message.holder;

import android.view.View;
import android.widget.TextView;
import com.tencent.qcloud.tim.uikit.C4267R;
import com.tencent.qcloud.tim.uikit.modules.chat.layout.message.ImCustomMessage;
import com.tencent.qcloud.tim.uikit.modules.message.MessageInfo;

/* loaded from: classes.dex */
public class MessageCustomCallHolder extends MessageContentHolder {
    private TextView textView;

    public MessageCustomCallHolder(View view) {
        super(view);
    }

    @Override // com.tencent.qcloud.tim.uikit.modules.chat.layout.message.holder.MessageEmptyHolder
    public int getVariableLayout() {
        return C4267R.C4270layout.item_custom_call_info;
    }

    @Override // com.tencent.qcloud.tim.uikit.modules.chat.layout.message.holder.MessageEmptyHolder
    public void initVariableViews() {
        this.textView = (TextView) this.itemView.findViewById(C4267R.C4269id.custom_tv);
    }

    @Override // com.tencent.qcloud.tim.uikit.modules.chat.layout.message.holder.MessageContentHolder
    public void layoutVariableViews(MessageInfo messageInfo, int i) {
        ImCustomMessage imCustomMessage = (ImCustomMessage) messageInfo.getExtra();
        int i2 = imCustomMessage.isVideo() ? C4267R.C4268drawable.im_selector_call_video : C4267R.C4268drawable.im_selector_call_audio;
        if (messageInfo.isSelf()) {
            this.textView.setCompoundDrawablesWithIntrinsicBounds(0, 0, i2, 0);
            if (this.properties.getRightChatContentFontColor() != 0) {
                this.textView.setTextColor(this.properties.getRightChatContentFontColor());
            }
        } else {
            this.textView.setCompoundDrawablesWithIntrinsicBounds(i2, 0, 0, 0);
            if (this.properties.getLeftChatContentFontColor() != 0) {
                this.textView.setTextColor(this.properties.getLeftChatContentFontColor());
            }
        }
        this.textView.setSelected(messageInfo.isSelf());
        if (ImCustomMessage.Type_video_connect.equals(imCustomMessage.type)) {
            this.textView.setText(imCustomMessage.getVideoTime());
        } else {
            this.textView.setText("未接听");
        }
    }
}
