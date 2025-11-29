package com.tencent.imsdk;

import com.tencent.imsdk.conversation.Msg;
import com.tencent.imsdk.ext.message.TIMMessageLocator;
import com.tencent.imsdk.log.QLog;
import com.tencent.imsdk.utils.IMFunc;

/* loaded from: classes.dex */
public class TIMMessage {
    private static final String TAG = "TIMMessage";
    private static final TIMElem defaultElem = new TIMElem() { // from class: com.tencent.imsdk.TIMMessage.1
        @Override // com.tencent.imsdk.TIMElem
        public TIMElemType getType() {
            return super.getType();
        }
    };
    private TIMConversation conversation;
    private Msg msg;

    public TIMMessage() {
        try {
            this.msg = new Msg();
        } catch (Throwable th) {
            QLog.writeException(TAG, "new message failed\n", th);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public TIMMessage(Msg msg) {
        if (msg != null) {
            this.msg = msg;
            this.conversation = msg.getConversation();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Msg getMsg() {
        return this.msg;
    }

    public int addElement(TIMElem tIMElem) {
        Msg msg = this.msg;
        return (msg == null || tIMElem == null || msg.addElem(tIMElem) < 0) ? 1 : 0;
    }

    public TIMElem getElement(int i) {
        Msg msg = this.msg;
        if (msg == null || i < 0) {
            return defaultElem;
        }
        try {
            return msg.getElement(i);
        } catch (Throwable th) {
            QLog.m5693e(TAG, IMFunc.getExceptionInfo(th));
            return defaultElem;
        }
    }

    public int getElementCount() {
        Msg msg = this.msg;
        if (msg == null) {
            return 0;
        }
        return msg.elemSize();
    }

    public TIMMessageStatus status() {
        TIMMessageStatus[] values;
        if (this.msg != null) {
            for (TIMMessageStatus tIMMessageStatus : TIMMessageStatus.values()) {
                if (tIMMessageStatus.getStatus() == this.msg.status()) {
                    return tIMMessageStatus;
                }
            }
        }
        return TIMMessageStatus.SendSucc;
    }

    public boolean isSelf() {
        Msg msg = this.msg;
        if (msg != null) {
            return msg.isSelf();
        }
        return true;
    }

    public String getSender() {
        Msg msg = this.msg;
        if (msg != null) {
            return msg.getSender();
        }
        QLog.m5692i(TAG, "getSender() msg is null");
        return null;
    }

    public String getSenderNickname() {
        Msg msg = this.msg;
        if (msg != null) {
            return msg.getSenderNickname();
        }
        return null;
    }

    public String getMsgId() {
        Msg msg = this.msg;
        if (msg != null) {
            return String.valueOf(msg.rand());
        }
        QLog.m5692i(TAG, "getMsgId() msg is null");
        return "";
    }

    public long getMsgUniqueId() {
        Msg msg = this.msg;
        if (msg != null) {
            return msg.uniqueid();
        }
        return 0L;
    }

    public long timestamp() {
        Msg msg = this.msg;
        if (msg != null) {
            return msg.time();
        }
        return 0L;
    }

    public boolean isRead() {
        Msg msg = this.msg;
        if (msg != null) {
            return msg.isRead();
        }
        return true;
    }

    public boolean isPeerReaded() {
        Msg msg = this.msg;
        if (msg == null) {
            return false;
        }
        return msg.isPeerReaded();
    }

    public TIMMessageLocator getMessageLocator() {
        return this.msg.getMessageLocator();
    }

    public boolean checkEquals(TIMMessageLocator tIMMessageLocator) {
        if (tIMMessageLocator == null) {
            QLog.m5693e(TAG, "checkEquals, locator is null");
            return false;
        } else if (this.msg.getConversation() != null) {
            return (!tIMMessageLocator.isRevokedMsg() || tIMMessageLocator.getConversationType() != TIMConversationType.Group) ? tIMMessageLocator.getConversationType() == this.msg.getConversation().getType() && tIMMessageLocator.getConversationId().equals(this.msg.getConversation().getPeer()) && tIMMessageLocator.getSeq() == this.msg.seq() && tIMMessageLocator.getRand() == this.msg.rand() && tIMMessageLocator.getTimestamp() == this.msg.time() : (this.msg.status() == TIMMessageStatus.SendSucc.getStatus() || this.msg.status() == TIMMessageStatus.HasRevoked.getStatus()) && tIMMessageLocator.getSeq() == this.msg.seq() && tIMMessageLocator.getConversationId().equals(this.msg.getConversation().getPeer());
        } else {
            QLog.m5693e(TAG, "checkEquals, conversation is null");
            return false;
        }
    }

    public boolean remove() {
        Msg msg = this.msg;
        if (msg == null) {
            return false;
        }
        return msg.remove();
    }

    public TIMConversation getConversation() {
        return this.msg.getConversation();
    }

    void setConversation(TIMConversation tIMConversation) {
        this.conversation = tIMConversation;
    }

    public void getSenderProfile(TIMValueCallBack<TIMUserProfile> tIMValueCallBack) {
        QLog.m5692i(TAG, "getSenderProfile called");
        Msg msg = this.msg;
        if (msg == null) {
            QLog.m5693e(TAG, "getSenderProfile fail, msg is null");
        } else {
            msg.getSenderProfile(tIMValueCallBack);
        }
    }

    public TIMGroupMemberInfo getSenderGroupMemberProfile() {
        if (this.msg == null || getConversation().getType() != TIMConversationType.Group) {
            return null;
        }
        return this.msg.getSenderGroupMemberProfile();
    }

    public TIMMessagePriority getPriority() {
        TIMMessagePriority[] values;
        if (this.msg == null) {
            return TIMMessagePriority.Normal;
        }
        for (TIMMessagePriority tIMMessagePriority : TIMMessagePriority.values()) {
            if (tIMMessagePriority.getValue() == this.msg.priority()) {
                return tIMMessagePriority;
            }
        }
        return TIMMessagePriority.Normal;
    }

    public void setPriority(TIMMessagePriority tIMMessagePriority) {
        Msg msg = this.msg;
        if (msg != null) {
            msg.setPriority(tIMMessagePriority.getValue());
        }
    }

    public TIMMessageOfflinePushSettings getOfflinePushSettings() {
        Msg msg = this.msg;
        if (msg == null) {
            return null;
        }
        return msg.getOfflinePushInfo();
    }

    public void setOfflinePushSettings(TIMMessageOfflinePushSettings tIMMessageOfflinePushSettings) {
        if (this.msg != null && tIMMessageOfflinePushSettings != null && tIMMessageOfflinePushSettings.isValid()) {
            this.msg.setOfflinePushInfo(tIMMessageOfflinePushSettings);
        }
    }

    public int getCustomInt() {
        Msg msg = this.msg;
        if (msg == null) {
            return 0;
        }
        return msg.getCustomInt();
    }

    public void setCustomInt(int i) {
        Msg msg = this.msg;
        if (msg != null) {
            msg.setCustomInt(i);
        }
    }

    public String getCustomStr() {
        Msg msg = this.msg;
        return msg == null ? "" : msg.getCustomStr();
    }

    public void setCustomStr(String str) {
        Msg msg = this.msg;
        if (msg != null) {
            if (str == null) {
                str = "";
            }
            msg.setCustomStr(str);
        }
    }

    public boolean copyFrom(TIMMessage tIMMessage) {
        Msg msg = this.msg;
        if (msg == null || tIMMessage == null) {
            return false;
        }
        return msg.copyFrom(tIMMessage.getMsg());
    }

    public boolean convertToImportedMsg() {
        Msg msg = this.msg;
        if (msg == null) {
            return false;
        }
        return msg.convertToImportedMsg();
    }

    public boolean setTimestamp(long j) {
        Msg msg = this.msg;
        if (msg == null) {
            return false;
        }
        return msg.setTimestamp(j);
    }

    public boolean setSender(String str) {
        Msg msg = this.msg;
        if (msg == null) {
            return false;
        }
        if (str == null) {
            str = "";
        }
        return msg.setSender(str);
    }

    @Deprecated
    public TIMGroupReceiveMessageOpt getRecvFlag() {
        if (this.msg != null) {
            return TIMGroupReceiveMessageOpt.values()[this.msg.getRecvFlag()];
        }
        return null;
    }

    public long getRand() {
        Msg msg = this.msg;
        if (msg == null) {
            return 0L;
        }
        return msg.rand();
    }

    public long getSeq() {
        Msg msg = this.msg;
        if (msg == null) {
            return 0L;
        }
        return msg.seq();
    }

    public String toString() {
        TIMConversation conversation = getConversation();
        TIMConversationType tIMConversationType = TIMConversationType.Invalid;
        String str = "";
        if (conversation != null) {
            tIMConversationType = conversation.getType();
            str = conversation.getPeer();
        }
        StringBuilder sb = new StringBuilder();
        sb.append("TIMMessage{");
        sb.append("\n\tConverstaionType:");
        sb.append(tIMConversationType);
        sb.append("\n\tConversationId:");
        sb.append(str);
        sb.append("\n\tMsgId:");
        sb.append(getMsgId());
        sb.append("\n\tMsgSeq:");
        sb.append(getSeq());
        sb.append("\n\tRand:");
        sb.append(getRand());
        sb.append("\n\ttime:");
        sb.append(timestamp());
        sb.append("\n\tisSelf:");
        sb.append(isSelf());
        sb.append("\n\tStatus:");
        sb.append(status());
        sb.append("\n\tSender:");
        sb.append(getSender());
        sb.append("\n\telements:[");
        int elementCount = getElementCount();
        for (int i = 0; i < elementCount; i++) {
            TIMElem element = getElement(i);
            if (element != null) {
                sb.append("\n\t\t{");
                sb.append("Type:");
                sb.append(element.getType());
                if (element.getType() == TIMElemType.Text) {
                    sb.append(", Content:");
                    sb.append(((TIMTextElem) element).getText());
                } else if (element.getType() == TIMElemType.Custom) {
                    TIMCustomElem tIMCustomElem = (TIMCustomElem) element;
                    sb.append("\n\t\tdesc: ");
                    sb.append(tIMCustomElem.getDesc());
                    sb.append("\n\t\tdata: ");
                    sb.append(new String(tIMCustomElem.getData()));
                    sb.append("\n\t\text: ");
                    sb.append(new String(tIMCustomElem.getExt()));
                }
                sb.append("}");
            }
        }
        sb.append("\n\t]");
        sb.append("\n}\n");
        return sb.toString();
    }
}
