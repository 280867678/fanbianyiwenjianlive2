package com.tencent.imsdk;

import android.text.TextUtils;
import com.tencent.imsdk.conversation.Conversation;
import com.tencent.imsdk.ext.group.TIMGroupDetailInfo;
import com.tencent.imsdk.ext.message.TIMMessageDraft;
import com.tencent.imsdk.ext.message.TIMMessageLocator;
import com.tencent.imsdk.log.QLog;
import java.util.List;

/* loaded from: classes.dex */
public class TIMConversation {
    private static final String TAG = "TIMConversation";
    private Conversation mConversation;
    private String peer;
    private TIMConversationType type;

    /* JADX INFO: Access modifiers changed from: package-private */
    public TIMConversation(TIMConversationType tIMConversationType, String str) {
        this.peer = "";
        this.type = TIMConversationType.Invalid;
        this.peer = str;
        if (!(tIMConversationType == TIMConversationType.C2C || tIMConversationType == TIMConversationType.Group || tIMConversationType == TIMConversationType.System)) {
            tIMConversationType = TIMConversationType.Invalid;
        }
        this.type = tIMConversationType;
        if (tIMConversationType == TIMConversationType.Invalid) {
            String str2 = TAG;
            QLog.m5693e(str2, "conversation is null because type = " + tIMConversationType.value());
            this.mConversation = null;
        } else if (tIMConversationType == TIMConversationType.System || !TextUtils.isEmpty(str)) {
            this.mConversation = new Conversation(tIMConversationType.value(), str);
        } else {
            String str3 = TAG;
            QLog.m5693e(str3, "conversation is null because type = " + tIMConversationType.value());
            this.mConversation = null;
        }
    }

    TIMConversation(int i, String str) {
        this.peer = "";
        this.type = TIMConversationType.Invalid;
        TIMConversationType[] values = TIMConversationType.values();
        int length = values.length;
        int i2 = 0;
        while (true) {
            if (i2 >= length) {
                break;
            }
            TIMConversationType tIMConversationType = values[i2];
            if (tIMConversationType.value() == i) {
                this.type = tIMConversationType;
                break;
            }
            i2++;
        }
        this.peer = str;
        if (i == TIMConversationType.Invalid.value()) {
            String str2 = TAG;
            QLog.m5692i(str2, "conversation is null because type = " + i);
            this.mConversation = null;
        } else if (i == TIMConversationType.System.value() || !TextUtils.isEmpty(str)) {
            this.mConversation = new Conversation(i, str);
        } else {
            String str3 = TAG;
            QLog.m5693e(str3, "conversation is null because type = " + i);
            this.mConversation = null;
        }
    }

    public void sendMessage(TIMMessage tIMMessage, TIMValueCallBack<TIMMessage> tIMValueCallBack) {
        if (tIMValueCallBack == null) {
            QLog.m5693e(TAG, "sendMessage ignore, callback is null");
            return;
        }
        Conversation conversation = this.mConversation;
        if (conversation == null) {
            QLog.m5693e(TAG, "sendMessage fail because mConversation is null");
        } else {
            conversation.sendMessage(false, tIMMessage, tIMValueCallBack);
        }
    }

    public void sendOnlineMessage(TIMMessage tIMMessage, TIMValueCallBack<TIMMessage> tIMValueCallBack) {
        if (tIMValueCallBack == null) {
            QLog.m5693e(TAG, "sendOnlineMessage ignore, callback is null");
            return;
        }
        Conversation conversation = this.mConversation;
        if (conversation == null) {
            QLog.m5693e(TAG, "sendOnlineMessage fail because mConversation is null");
        } else {
            conversation.sendMessage(true, tIMMessage, tIMValueCallBack);
        }
    }

    public void getMessage(int i, TIMMessage tIMMessage, TIMValueCallBack<List<TIMMessage>> tIMValueCallBack) {
        if (tIMValueCallBack == null) {
            QLog.m5693e(TAG, "getMessage ignore, callback is null");
            return;
        }
        Conversation conversation = this.mConversation;
        if (conversation == null) {
            QLog.m5693e(TAG, "getMessage fail because mConversation is null");
        } else {
            conversation.getMessages(i, tIMMessage, true, false, tIMValueCallBack);
        }
    }

    public void getLocalMessage(int i, TIMMessage tIMMessage, TIMValueCallBack<List<TIMMessage>> tIMValueCallBack) {
        if (tIMValueCallBack == null) {
            QLog.m5693e(TAG, "getLocalMessage ignore, callback is null");
            return;
        }
        Conversation conversation = this.mConversation;
        if (conversation == null) {
            QLog.m5693e(TAG, "getLocalMessage fail because mConversation is null");
        } else {
            conversation.getMessages(i, tIMMessage, false, false, tIMValueCallBack);
        }
    }

    public TIMMessage getLastMsg() {
        Conversation conversation = this.mConversation;
        if (conversation != null) {
            return conversation.getLastMsg();
        }
        QLog.m5693e(TAG, "getLastMsg fail because mConversation is null");
        return null;
    }

    public void setReadMessage(TIMMessage tIMMessage, TIMCallBack tIMCallBack) {
        if (tIMCallBack == null) {
            QLog.m5693e(TAG, "setReadMessage ignore, callback is null");
            return;
        }
        Conversation conversation = this.mConversation;
        if (conversation == null) {
            QLog.m5693e(TAG, "setReadMessage fail because mConversation is null");
        } else {
            conversation.reportReaded(tIMMessage, tIMCallBack);
        }
    }

    public long getUnreadMessageNum() {
        Conversation conversation = this.mConversation;
        if (conversation != null) {
            return conversation.getUnreadMessageNum();
        }
        QLog.m5693e(TAG, "getUnreadMessageNum fail because mConversation is null");
        return 0L;
    }

    public void revokeMessage(TIMMessage tIMMessage, TIMCallBack tIMCallBack) {
        if (tIMCallBack == null) {
            QLog.m5693e(TAG, "revokeMessage ignore, callback is null");
            return;
        }
        Conversation conversation = this.mConversation;
        if (conversation == null) {
            QLog.m5693e(TAG, "revokeMessage fail because mConversation is null");
        } else {
            conversation.revokeMessage(tIMMessage, tIMCallBack);
        }
    }

    public void deleteLocalMessage(TIMCallBack tIMCallBack) {
        if (tIMCallBack == null) {
            QLog.m5693e(TAG, "deleteLocalMessage ignore, callback is null");
            return;
        }
        Conversation conversation = this.mConversation;
        if (conversation == null) {
            QLog.m5693e(TAG, "deleteLocalMessage fail because mConversation is null");
        } else {
            conversation.deleteLocalMessage(tIMCallBack);
        }
    }

    public TIMConversationType getType() {
        return this.type;
    }

    public String getPeer() {
        return this.peer;
    }

    public String getGroupName() {
        TIMGroupDetailInfo queryGroupInfo;
        if (this.mConversation == null) {
            QLog.m5693e(TAG, "getGroupName fail because mConversation is null");
            return null;
        } else if (this.type.value() != TIMConversationType.Group.value()) {
            return null;
        } else {
            String groupName = this.mConversation.getGroupName();
            return (TextUtils.isEmpty(groupName) && (queryGroupInfo = TIMGroupManager.getInstance().queryGroupInfo(this.peer)) != null && !TextUtils.isEmpty(queryGroupInfo.getGroupName())) ? queryGroupInfo.getGroupName() : groupName;
        }
    }

    public TIMMessageDraft getDraft() {
        Conversation conversation = this.mConversation;
        if (conversation != null) {
            return conversation.getDraft();
        }
        QLog.m5693e(TAG, "getDraft fail because mConversation is null");
        return null;
    }

    public void setDraft(TIMMessageDraft tIMMessageDraft) {
        Conversation conversation = this.mConversation;
        if (conversation == null) {
            QLog.m5693e(TAG, "setDraft fail because mConversation is null");
        } else {
            conversation.setDraft(tIMMessageDraft);
        }
    }

    public boolean hasDraft() {
        Conversation conversation = this.mConversation;
        if (conversation != null) {
            return conversation.hasDraft();
        }
        QLog.m5693e(TAG, "hasDraft fail because mConversation is null");
        return false;
    }

    public int saveMessage(TIMMessage tIMMessage, String str, boolean z) {
        Conversation conversation = this.mConversation;
        if (conversation != null) {
            return conversation.saveMessage(tIMMessage, str, z);
        }
        QLog.m5693e(TAG, "saveMessage fail because mConversation is null");
        return BaseConstants.ERR_INVALID_PARAMETERS;
    }

    public int importMsg(List<TIMMessage> list) {
        Conversation conversation = this.mConversation;
        if (conversation != null) {
            return conversation.importMsg(list);
        }
        QLog.m5693e(TAG, "importMsg fail because mConversation is null");
        return BaseConstants.ERR_INVALID_PARAMETERS;
    }

    public void findMessages(List<TIMMessageLocator> list, TIMValueCallBack<List<TIMMessage>> tIMValueCallBack) {
        if (tIMValueCallBack == null) {
            QLog.m5693e(TAG, "findMessages ignore, callback is null");
            return;
        }
        Conversation conversation = this.mConversation;
        if (conversation == null) {
            QLog.m5693e(TAG, "findMessages fail because mConversation is null");
        } else {
            conversation.findMessages(list, tIMValueCallBack);
        }
    }
}
