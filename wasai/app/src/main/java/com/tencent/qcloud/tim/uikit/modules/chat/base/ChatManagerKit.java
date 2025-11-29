package com.tencent.qcloud.tim.uikit.modules.chat.base;

import android.text.TextUtils;
import com.huawei.hms.framework.common.ContainerUtils;
import com.tencent.imsdk.TIMCallBack;
import com.tencent.imsdk.TIMConversation;
import com.tencent.imsdk.TIMConversationType;
import com.tencent.imsdk.TIMElem;
import com.tencent.imsdk.TIMElemType;
import com.tencent.imsdk.TIMManager;
import com.tencent.imsdk.TIMMessage;
import com.tencent.imsdk.TIMMessageListener;
import com.tencent.imsdk.TIMSNSSystemElem;
import com.tencent.imsdk.TIMValueCallBack;
import com.tencent.imsdk.ext.message.TIMMessageLocator;
import com.tencent.imsdk.ext.message.TIMMessageReceipt;
import com.tencent.qcloud.tim.uikit.base.IUIKitCallBack;
import com.tencent.qcloud.tim.uikit.modules.conversation.ConversationManagerKit;
import com.tencent.qcloud.tim.uikit.modules.message.MessageInfo;
import com.tencent.qcloud.tim.uikit.modules.message.MessageInfoUtil;
import com.tencent.qcloud.tim.uikit.modules.message.MessageRevokedManager;
import com.tencent.qcloud.tim.uikit.utils.TUIKitLog;
import com.tencent.qcloud.tim.uikit.utils.ToastUtil;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
public abstract class ChatManagerKit implements TIMMessageListener, MessageRevokedManager.MessageRevokeHandler {
    protected static final int MSG_PAGE_COUNT = 20;
    protected static final int REVOKE_TIME_OUT = 6223;
    private static final String TAG = "ChatManagerKit";
    protected TIMConversation mCurrentConversation;
    protected ChatProvider mCurrentProvider;
    private boolean mIsLoading;
    protected boolean mIsMore;
    private OnOpenKF onOpenKF;

    /* loaded from: classes.dex */
    public interface OnOpenKF {
        void onOpen(boolean z);
    }

    protected void addGroupMessage(MessageInfo messageInfo) {
    }

    protected void assembleGroupMessage(MessageInfo messageInfo) {
    }

    public abstract ChatInfo getCurrentChatInfo();

    protected abstract boolean isGroup();

    /* JADX INFO: Access modifiers changed from: protected */
    public void init() {
        destroyChat();
        TIMManager.getInstance().addMessageListener(this);
        MessageRevokedManager.getInstance().addHandler(this);
    }

    public void destroyChat() {
        this.mCurrentConversation = null;
        this.mCurrentProvider = null;
    }

    public void setCurrentChatInfo(ChatInfo chatInfo) {
        if (chatInfo != null) {
            this.mCurrentConversation = TIMManager.getInstance().getConversation(chatInfo.getType(), chatInfo.getId());
            this.mCurrentProvider = new ChatProvider();
            this.mIsMore = true;
            this.mIsLoading = false;
        }
    }

    public void onReadReport(List<TIMMessageReceipt> list) {
        String str = TAG;
        TUIKitLog.m5412i(str, "onReadReport:" + list);
        if (!safetyCall()) {
            TUIKitLog.m5410w(TAG, "unSafetyCall");
        } else if (list.size() != 0) {
            TIMMessageReceipt tIMMessageReceipt = list.get(0);
            for (TIMMessageReceipt tIMMessageReceipt2 : list) {
                if (TextUtils.equals(tIMMessageReceipt2.getConversation().getPeer(), this.mCurrentConversation.getPeer()) && tIMMessageReceipt2.getConversation().getType() != TIMConversationType.Group && tIMMessageReceipt.getTimestamp() < tIMMessageReceipt2.getTimestamp()) {
                    tIMMessageReceipt = tIMMessageReceipt2;
                }
            }
            this.mCurrentProvider.updateReadMessage(tIMMessageReceipt);
        }
    }

    @Override // com.tencent.imsdk.TIMMessageListener
    public boolean onNewMessages(List<TIMMessage> list) {
        if (list == null || list.size() <= 0) {
            return false;
        }
        for (TIMMessage tIMMessage : list) {
            TIMConversation conversation = tIMMessage.getConversation();
            TIMConversationType type = conversation.getType();
            if (type == TIMConversationType.C2C) {
                if (MessageInfoUtil.isTyping(tIMMessage)) {
                    notifyTyping();
                } else {
                    onReceiveMessage(conversation, tIMMessage);
                }
                String str = TAG;
                TUIKitLog.m5412i(str, "onNewMessages() C2C msg = " + tIMMessage);
            } else if (type == TIMConversationType.Group) {
                onReceiveMessage(conversation, tIMMessage);
                String str2 = TAG;
                TUIKitLog.m5412i(str2, "onNewMessages() Group msg = " + tIMMessage);
            } else if (type == TIMConversationType.System) {
                onReceiveSystemMessage(tIMMessage);
                String str3 = TAG;
                TUIKitLog.m5412i(str3, "onReceiveSystemMessage() msg = " + tIMMessage);
            }
        }
        return false;
    }

    private void notifyTyping() {
        if (!safetyCall()) {
            TUIKitLog.m5410w(TAG, "unSafetyCall");
        } else {
            this.mCurrentProvider.notifyTyping();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void onReceiveSystemMessage(TIMMessage tIMMessage) {
        TIMElem element = tIMMessage.getElement(0);
        TIMElemType type = element.getType();
        if (type == TIMElemType.ProfileTips) {
            TUIKitLog.m5412i(TAG, "onReceiveSystemMessage eleType is ProfileTips, ignore");
        }
        if (type == TIMElemType.SNSTips) {
            TUIKitLog.m5412i(TAG, "onReceiveSystemMessage eleType is SNSTips");
            TIMSNSSystemElem tIMSNSSystemElem = (TIMSNSSystemElem) element;
            if (tIMSNSSystemElem.getRequestAddFriendUserList().size() > 0) {
                ToastUtil.toastLongMessage("好友申请通过");
            }
            if (tIMSNSSystemElem.getDelFriendAddPendencyList().size() > 0) {
                ToastUtil.toastLongMessage("好友申请被拒绝");
            }
        }
    }

    protected void onReceiveMessage(TIMConversation tIMConversation, TIMMessage tIMMessage) {
        if (!safetyCall()) {
            TUIKitLog.m5410w(TAG, "unSafetyCall");
        } else if (tIMConversation != null && tIMConversation.getPeer() != null) {
            addMessage(tIMConversation, tIMMessage);
        }
    }

    public void setOnOpenKF(OnOpenKF onOpenKF) {
        this.onOpenKF = onOpenKF;
    }

    protected void addMessage(TIMConversation tIMConversation, TIMMessage tIMMessage) {
        if (!safetyCall()) {
            TUIKitLog.m5410w(TAG, "unSafetyCall");
            return;
        }
        List<MessageInfo> TIMMessage2MessageInfo = MessageInfoUtil.TIMMessage2MessageInfo(tIMMessage, isGroup());
        if (!(TIMMessage2MessageInfo == null || TIMMessage2MessageInfo.size() == 0 || !this.mCurrentConversation.getPeer().equals(tIMConversation.getPeer()))) {
            this.mCurrentProvider.addMessageInfoList(TIMMessage2MessageInfo);
            for (MessageInfo messageInfo : TIMMessage2MessageInfo) {
                if (this.onOpenKF != null) {
                    try {
                        if (messageInfo.getExtra() instanceof String) {
                            String obj = messageInfo.getExtra().toString();
                            if (obj.contains("客服" + (Long.parseLong(messageInfo.getFromUser()) + 10000)) && this.onOpenKF != null) {
                                this.onOpenKF.onOpen(true);
                            }
                        }
                    } catch (Exception unused) {
                    }
                }
                messageInfo.setRead(true);
                addGroupMessage(messageInfo);
            }
            this.mCurrentConversation.setReadMessage(tIMMessage, new TIMCallBack() { // from class: com.tencent.qcloud.tim.uikit.modules.chat.base.ChatManagerKit.1
                @Override // com.tencent.imsdk.TIMCallBack
                public void onError(int i, String str) {
                    String str2 = ChatManagerKit.TAG;
                    TUIKitLog.m5413e(str2, "addMessage() setReadMessage failed, code = " + i + ", desc = " + str);
                }

                @Override // com.tencent.imsdk.TIMCallBack
                public void onSuccess() {
                    TUIKitLog.m5414d(ChatManagerKit.TAG, "addMessage() setReadMessage success");
                }
            });
        }
    }

    public void deleteMessage(int i, MessageInfo messageInfo) {
        if (!safetyCall()) {
            TUIKitLog.m5410w(TAG, "unSafetyCall");
        } else if (messageInfo.remove()) {
            this.mCurrentProvider.remove(i);
        }
    }

    public void revokeMessage(int i, final MessageInfo messageInfo) {
        if (!safetyCall()) {
            TUIKitLog.m5410w(TAG, "unSafetyCall");
        } else {
            this.mCurrentConversation.revokeMessage(messageInfo.getTIMMessage(), new TIMCallBack() { // from class: com.tencent.qcloud.tim.uikit.modules.chat.base.ChatManagerKit.2
                @Override // com.tencent.imsdk.TIMCallBack
                public void onError(int i2, String str) {
                    if (i2 == 6223) {
                        ToastUtil.toastLongMessage("消息发送已超过2分钟");
                        return;
                    }
                    ToastUtil.toastLongMessage("撤回失败:" + i2 + ContainerUtils.KEY_VALUE_DELIMITER + str);
                }

                @Override // com.tencent.imsdk.TIMCallBack
                public void onSuccess() {
                    if (!ChatManagerKit.this.safetyCall()) {
                        TUIKitLog.m5410w(ChatManagerKit.TAG, "unSafetyCall");
                        return;
                    }
                    ChatManagerKit.this.mCurrentProvider.updateMessageRevoked(messageInfo.getId());
                    ConversationManagerKit.getInstance().loadConversation(null);
                }
            });
        }
    }

    public void sendMessage(final MessageInfo messageInfo, boolean z, final IUIKitCallBack iUIKitCallBack) {
        if (!safetyCall()) {
            TUIKitLog.m5410w(TAG, "unSafetyCall");
        } else if (messageInfo != null && messageInfo.getStatus() != 1) {
            messageInfo.setSelf(true);
            messageInfo.setRead(true);
            assembleGroupMessage(messageInfo);
            if (messageInfo.getMsgType() < 256) {
                messageInfo.setStatus(1);
                if (z) {
                    this.mCurrentProvider.resendMessageInfo(messageInfo);
                } else {
                    this.mCurrentProvider.addMessageInfo(messageInfo);
                }
            }
            String str = TAG;
            TUIKitLog.m5412i(str, "sendMessage:" + messageInfo.getTIMMessage());
            this.mCurrentConversation.sendMessage(messageInfo.getTIMMessage(), new TIMValueCallBack<TIMMessage>() { // from class: com.tencent.qcloud.tim.uikit.modules.chat.base.ChatManagerKit.3
                @Override // com.tencent.imsdk.TIMValueCallBack
                public void onError(int i, String str2) {
                    String str3 = ChatManagerKit.TAG;
                    TUIKitLog.m5412i(str3, "sendMessage fail:" + i + ContainerUtils.KEY_VALUE_DELIMITER + str2);
                    if (!ChatManagerKit.this.safetyCall()) {
                        TUIKitLog.m5410w(ChatManagerKit.TAG, "unSafetyCall");
                        return;
                    }
                    IUIKitCallBack iUIKitCallBack2 = iUIKitCallBack;
                    if (iUIKitCallBack2 != null) {
                        iUIKitCallBack2.onError(ChatManagerKit.TAG, i, str2);
                    }
                    messageInfo.setStatus(3);
                    ChatManagerKit.this.mCurrentProvider.updateMessageInfo(messageInfo);
                }

                public void onSuccess(TIMMessage tIMMessage) {
                    TUIKitLog.m5412i(ChatManagerKit.TAG, "sendMessage onSuccess");
                    if (!ChatManagerKit.this.safetyCall()) {
                        TUIKitLog.m5410w(ChatManagerKit.TAG, "unSafetyCall");
                        return;
                    }
                    IUIKitCallBack iUIKitCallBack2 = iUIKitCallBack;
                    if (iUIKitCallBack2 != null) {
                        iUIKitCallBack2.onSuccess(ChatManagerKit.this.mCurrentProvider);
                    }
                    messageInfo.setStatus(2);
                    messageInfo.setId(tIMMessage.getMsgId());
                    ChatManagerKit.this.mCurrentProvider.updateMessageInfo(messageInfo);
                }
            });
        }
    }

    public void loadLocalChatMessages(MessageInfo messageInfo, final IUIKitCallBack iUIKitCallBack) {
        if (!safetyCall()) {
            TUIKitLog.m5410w(TAG, "unSafetyCall");
        } else if (!this.mIsLoading) {
            this.mIsLoading = true;
            TIMMessage tIMMessage = null;
            if (!this.mIsMore) {
                this.mCurrentProvider.addMessageInfo(null);
                iUIKitCallBack.onSuccess(null);
                this.mIsLoading = false;
                return;
            }
            if (messageInfo == null) {
                this.mCurrentProvider.clear();
            } else {
                tIMMessage = messageInfo.getTIMMessage();
            }
            final int unreadMessageNum = (int) this.mCurrentConversation.getUnreadMessageNum();
            TIMConversation tIMConversation = this.mCurrentConversation;
            int i = 20;
            if (unreadMessageNum > 20) {
                i = unreadMessageNum;
            }
            tIMConversation.getLocalMessage(i, tIMMessage, new TIMValueCallBack<List<TIMMessage>>() { // from class: com.tencent.qcloud.tim.uikit.modules.chat.base.ChatManagerKit.4
                @Override // com.tencent.imsdk.TIMValueCallBack
                public void onError(int i2, String str) {
                    ChatManagerKit.this.mIsLoading = false;
                    iUIKitCallBack.onError(ChatManagerKit.TAG, i2, str);
                    String str2 = ChatManagerKit.TAG;
                    TUIKitLog.m5413e(str2, "loadChatMessages() getMessage failed, code = " + i2 + ", desc = " + str);
                }

                public void onSuccess(List<TIMMessage> list) {
                    ChatManagerKit.this.mIsLoading = false;
                    if (!ChatManagerKit.this.safetyCall()) {
                        TUIKitLog.m5410w(ChatManagerKit.TAG, "unSafetyCall");
                        return;
                    }
                    if (unreadMessageNum > 0) {
                        ChatManagerKit.this.mCurrentConversation.setReadMessage(null, new TIMCallBack() { // from class: com.tencent.qcloud.tim.uikit.modules.chat.base.ChatManagerKit.4.1
                            @Override // com.tencent.imsdk.TIMCallBack
                            public void onError(int i2, String str) {
                                String str2 = ChatManagerKit.TAG;
                                TUIKitLog.m5413e(str2, "loadChatMessages() setReadMessage failed, code = " + i2 + ", desc = " + str);
                            }

                            @Override // com.tencent.imsdk.TIMCallBack
                            public void onSuccess() {
                                TUIKitLog.m5414d(ChatManagerKit.TAG, "loadChatMessages() setReadMessage success");
                            }
                        });
                    }
                    if (list.size() < 20) {
                        ChatManagerKit.this.mIsMore = false;
                    }
                    ArrayList arrayList = new ArrayList(list);
                    Collections.reverse(arrayList);
                    List<MessageInfo> TIMMessages2MessageInfos = MessageInfoUtil.TIMMessages2MessageInfos(arrayList, ChatManagerKit.this.isGroup());
                    ChatManagerKit.this.mCurrentProvider.addMessageList(TIMMessages2MessageInfos, true);
                    for (int i2 = 0; i2 < TIMMessages2MessageInfos.size(); i2++) {
                        MessageInfo messageInfo2 = TIMMessages2MessageInfos.get(i2);
                        if (messageInfo2.getStatus() == 1) {
                            ChatManagerKit.this.sendMessage(messageInfo2, true, null);
                        }
                    }
                    iUIKitCallBack.onSuccess(ChatManagerKit.this.mCurrentProvider);
                }
            });
        }
    }

    public void loadChatMessages(MessageInfo messageInfo, final IUIKitCallBack iUIKitCallBack) {
        if (!safetyCall()) {
            TUIKitLog.m5410w(TAG, "unSafetyCall");
        } else if (!this.mIsLoading) {
            this.mIsLoading = true;
            TIMMessage tIMMessage = null;
            if (!this.mIsMore) {
                this.mCurrentProvider.addMessageInfo(null);
                iUIKitCallBack.onSuccess(null);
                this.mIsLoading = false;
                return;
            }
            if (messageInfo == null) {
                this.mCurrentProvider.clear();
            } else {
                tIMMessage = messageInfo.getTIMMessage();
            }
            final int unreadMessageNum = (int) this.mCurrentConversation.getUnreadMessageNum();
            final ChatProvider chatProvider = this.mCurrentProvider;
            TIMConversation tIMConversation = this.mCurrentConversation;
            int i = 20;
            if (unreadMessageNum > 20) {
                i = unreadMessageNum;
            }
            tIMConversation.getMessage(i, tIMMessage, new TIMValueCallBack<List<TIMMessage>>() { // from class: com.tencent.qcloud.tim.uikit.modules.chat.base.ChatManagerKit.5
                @Override // com.tencent.imsdk.TIMValueCallBack
                public void onError(int i2, String str) {
                    ChatManagerKit.this.mIsLoading = false;
                    chatProvider.addMessageList(new ArrayList(), true);
                    iUIKitCallBack.onError(ChatManagerKit.TAG, i2, str);
                    String str2 = ChatManagerKit.TAG;
                    TUIKitLog.m5413e(str2, "loadChatMessages() getMessage failed, code = " + i2 + ", desc = " + str);
                }

                public void onSuccess(List<TIMMessage> list) {
                    ChatManagerKit.this.mIsLoading = false;
                    if (!ChatManagerKit.this.safetyCall()) {
                        TUIKitLog.m5410w(ChatManagerKit.TAG, "unSafetyCall");
                        return;
                    }
                    if (unreadMessageNum > 0) {
                        ChatManagerKit.this.mCurrentConversation.setReadMessage(null, new TIMCallBack() { // from class: com.tencent.qcloud.tim.uikit.modules.chat.base.ChatManagerKit.5.1
                            @Override // com.tencent.imsdk.TIMCallBack
                            public void onError(int i2, String str) {
                                String str2 = ChatManagerKit.TAG;
                                TUIKitLog.m5413e(str2, "loadChatMessages() setReadMessage failed, code = " + i2 + ", desc = " + str);
                            }

                            @Override // com.tencent.imsdk.TIMCallBack
                            public void onSuccess() {
                                TUIKitLog.m5414d(ChatManagerKit.TAG, "loadChatMessages() setReadMessage success");
                            }
                        });
                    }
                    if (list.size() < 20) {
                        ChatManagerKit.this.mIsMore = false;
                    }
                    ArrayList arrayList = new ArrayList(list);
                    Collections.reverse(arrayList);
                    List<MessageInfo> TIMMessages2MessageInfos = MessageInfoUtil.TIMMessages2MessageInfos(arrayList, ChatManagerKit.this.isGroup());
                    chatProvider.addMessageList(TIMMessages2MessageInfos, true);
                    for (int i2 = 0; i2 < TIMMessages2MessageInfos.size(); i2++) {
                        MessageInfo messageInfo2 = TIMMessages2MessageInfos.get(i2);
                        if (messageInfo2.getStatus() == 1) {
                            ChatManagerKit.this.sendMessage(messageInfo2, true, null);
                        }
                    }
                    iUIKitCallBack.onSuccess(ChatManagerKit.this.mCurrentProvider);
                }
            });
        }
    }

    @Override // com.tencent.qcloud.tim.uikit.modules.message.MessageRevokedManager.MessageRevokeHandler
    public void handleInvoke(TIMMessageLocator tIMMessageLocator) {
        if (!safetyCall()) {
            TUIKitLog.m5410w(TAG, "unSafetyCall");
        } else if (tIMMessageLocator.getConversationId().equals(getCurrentChatInfo().getId())) {
            String str = TAG;
            TUIKitLog.m5412i(str, "handleInvoke locator = " + tIMMessageLocator);
            this.mCurrentProvider.updateMessageRevoked(tIMMessageLocator);
        }
    }

    protected boolean safetyCall() {
        return (this.mCurrentConversation == null || this.mCurrentProvider == null || getCurrentChatInfo() == null) ? false : true;
    }
}
