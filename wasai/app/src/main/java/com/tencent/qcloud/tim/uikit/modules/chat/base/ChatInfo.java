package com.tencent.qcloud.tim.uikit.modules.chat.base;

import com.tencent.imsdk.TIMConversationType;
import java.io.Serializable;

/* loaded from: classes.dex */
public class ChatInfo implements Serializable {
    private String chatName;

    /* renamed from: id */
    private String f19040id;
    private boolean isTopChat;
    private TIMConversationType type = TIMConversationType.C2C;

    public String getChatName() {
        return this.chatName;
    }

    public void setChatName(String str) {
        this.chatName = str;
    }

    public TIMConversationType getType() {
        return this.type;
    }

    public void setType(TIMConversationType tIMConversationType) {
        this.type = tIMConversationType;
    }

    public String getId() {
        return this.f19040id;
    }

    public void setId(String str) {
        this.f19040id = str;
    }

    public boolean isTopChat() {
        return this.isTopChat;
    }

    public void setTopChat(boolean z) {
        this.isTopChat = z;
    }
}
