package com.tencent.qcloud.tim.uikit.modules.message;

import com.tencent.imsdk.ext.message.TIMMessageLocator;
import com.tencent.imsdk.ext.message.TIMMessageRevokedListener;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public class MessageRevokedManager implements TIMMessageRevokedListener {
    private static final MessageRevokedManager instance = new MessageRevokedManager();
    private List<MessageRevokeHandler> mHandlers = new ArrayList();

    /* loaded from: classes.dex */
    public interface MessageRevokeHandler {
        void handleInvoke(TIMMessageLocator tIMMessageLocator);
    }

    private MessageRevokedManager() {
    }

    public static MessageRevokedManager getInstance() {
        return instance;
    }

    @Override // com.tencent.imsdk.ext.message.TIMMessageRevokedListener
    public void onMessageRevoked(TIMMessageLocator tIMMessageLocator) {
        for (int i = 0; i < this.mHandlers.size(); i++) {
            this.mHandlers.get(i).handleInvoke(tIMMessageLocator);
        }
    }

    public void addHandler(MessageRevokeHandler messageRevokeHandler) {
        if (!this.mHandlers.contains(messageRevokeHandler)) {
            this.mHandlers.add(messageRevokeHandler);
        }
    }

    public void removeHandler(MessageRevokeHandler messageRevokeHandler) {
        this.mHandlers.remove(messageRevokeHandler);
    }
}
