package com.tencent.imsdk.conversation;

import com.tencent.imsdk.BaseConstants;
import com.tencent.imsdk.IMBridge;
import com.tencent.imsdk.TIMCallBack;
import com.tencent.imsdk.TIMMessage;
import com.tencent.imsdk.TIMValueCallBack;
import com.tencent.imsdk.common.ICallback;
import com.tencent.imsdk.common.IMContext;
import com.tencent.imsdk.ext.message.TIMBatchOprDetailInfo;
import com.tencent.imsdk.ext.message.TIMMessageDraft;
import com.tencent.imsdk.ext.message.TIMMessageLocator;
import com.tencent.imsdk.ext.message.TIMSendMsgToMultiUserCallback;
import com.tencent.imsdk.log.QLog;
import com.tencent.imsdk.utils.IMErrInfo;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes.dex */
public class Conversation {
    private static final String TAG = "Conversation";
    private transient long cptr;

    private static native void nativeDeleteConversation(long j);

    private native void nativeDeleteLocalMessage(long j, ICallback iCallback);

    private native void nativeFindMessage(long j, List<TIMMessageLocator> list, ICallback<List<Msg>> iCallback);

    private static native long nativeGetConversation(int i, String str);

    private static native TIMMessageDraft nativeGetDraft(long j);

    private static native String nativeGetGroupName(long j);

    private static native Msg nativeGetLastMsg(long j);

    private native void nativeGetMessage(long j, long j2, int i, boolean z, boolean z2, ICallback<List<Msg>> iCallback);

    private static native int nativeGetUnreadNum(long j);

    private static native boolean nativeHasDraft(long j);

    private native int nativeImportMessage(long j, List<Long> list);

    private native void nativeReportReaded(long j, long j2, ICallback iCallback);

    private native void nativeRevokeMessage(long j, long j2, ICallback iCallback);

    private native int nativeSaveMessage(long j, long j2, String str, boolean z);

    private native void nativeSendMessage(long j, long j2, ICallback iCallback);

    private static native void nativeSendMessageToMultiUsers(long j, List<String> list, ICallback<TIMBatchOprDetailInfo> iCallback);

    private static native void nativeSetDraft(long j, TIMMessageDraft tIMMessageDraft);

    protected Conversation(long j) {
        this.cptr = j;
    }

    public Conversation(int i, String str) {
        this(nativeGetConversation(i, str));
    }

    public static void sendMessageToMultiUsers(List<String> list, TIMMessage tIMMessage, final TIMSendMsgToMultiUserCallback tIMSendMsgToMultiUserCallback) {
        if (tIMSendMsgToMultiUserCallback != null) {
            if (list == null || list.isEmpty()) {
                tIMSendMsgToMultiUserCallback.onError(BaseConstants.ERR_INVALID_PARAMETERS, "users can't be null or empty", null);
            } else if (tIMMessage == null || IMBridge.getMsgFromTIMMessage(tIMMessage) == null) {
                tIMSendMsgToMultiUserCallback.onError(BaseConstants.ERR_INVALID_PARAMETERS, "invalid msg", null);
            } else {
                nativeSendMessageToMultiUsers(IMBridge.getMsgFromTIMMessage(tIMMessage).getCptr(), list, new ICallback<TIMBatchOprDetailInfo>(new TIMValueCallBack<TIMBatchOprDetailInfo>() { // from class: com.tencent.imsdk.conversation.Conversation.1
                    @Override // com.tencent.imsdk.TIMValueCallBack
                    public void onError(final int i, final String str) {
                        IMContext.getInstance().runOnMainThread(new Runnable() { // from class: com.tencent.imsdk.conversation.Conversation.1.1
                            @Override // java.lang.Runnable
                            public void run() {
                                TIMSendMsgToMultiUserCallback.this.onError(i, str, null);
                            }
                        });
                    }

                    public void onSuccess(final TIMBatchOprDetailInfo tIMBatchOprDetailInfo) {
                        IMContext.getInstance().runOnMainThread(new Runnable() { // from class: com.tencent.imsdk.conversation.Conversation.1.2
                            @Override // java.lang.Runnable
                            public void run() {
                                if (tIMBatchOprDetailInfo == null) {
                                    TIMSendMsgToMultiUserCallback.this.onSuccess();
                                } else {
                                    TIMSendMsgToMultiUserCallback.this.onError(BaseConstants.ERR_NO_SUCC_RESULT, "please check detail info", tIMBatchOprDetailInfo);
                                }
                            }
                        });
                    }
                }) { // from class: com.tencent.imsdk.conversation.Conversation.2
                    public void done(TIMBatchOprDetailInfo tIMBatchOprDetailInfo) {
                        this.valueCallback.onSuccess(tIMBatchOprDetailInfo);
                    }

                    @Override // com.tencent.imsdk.common.ICallback
                    public void fail(int i, String str) {
                        this.valueCallback.onError(i, str);
                    }
                });
            }
        }
    }

    protected void finalize() {
        delete();
    }

    public synchronized void delete() {
        if (this.cptr != 0) {
            nativeDeleteConversation(this.cptr);
            this.cptr = 0L;
        }
    }

    public int getUnreadMessageNum() {
        return nativeGetUnreadNum(this.cptr);
    }

    public TIMMessage getLastMsg() {
        return IMBridge.convertMsgToTIMMessage(nativeGetLastMsg(this.cptr));
    }

    public boolean hasDraft() {
        return nativeHasDraft(this.cptr);
    }

    public TIMMessageDraft getDraft() {
        return nativeGetDraft(this.cptr);
    }

    public void setDraft(TIMMessageDraft tIMMessageDraft) {
        nativeSetDraft(this.cptr, tIMMessageDraft);
    }

    public void reportReaded(TIMMessage tIMMessage, TIMCallBack tIMCallBack) {
        nativeReportReaded(this.cptr, (tIMMessage == null || IMBridge.getMsgFromTIMMessage(tIMMessage) == null) ? 0L : IMBridge.getMsgFromTIMMessage(tIMMessage).getCptr(), new ICallback(tIMCallBack) { // from class: com.tencent.imsdk.conversation.Conversation.3
            @Override // com.tencent.imsdk.common.ICallback
            public void done(Object obj) {
                IMContext.getInstance().runOnMainThread(new Runnable() { // from class: com.tencent.imsdk.conversation.Conversation.3.1
                    @Override // java.lang.Runnable
                    public void run() {
                        C40643.this.f18788cb.onSuccess();
                    }
                });
            }

            @Override // com.tencent.imsdk.common.ICallback
            public void fail(final int i, final String str) {
                IMContext.getInstance().runOnMainThread(new Runnable() { // from class: com.tencent.imsdk.conversation.Conversation.3.2
                    @Override // java.lang.Runnable
                    public void run() {
                        C40643.this.f18788cb.onError(i, str);
                    }
                });
            }
        });
    }

    public void deleteLocalMessage(TIMCallBack tIMCallBack) {
        nativeDeleteLocalMessage(this.cptr, new ICallback(tIMCallBack) { // from class: com.tencent.imsdk.conversation.Conversation.4
            @Override // com.tencent.imsdk.common.ICallback
            public void done(Object obj) {
                IMContext.getInstance().runOnMainThread(new Runnable() { // from class: com.tencent.imsdk.conversation.Conversation.4.1
                    @Override // java.lang.Runnable
                    public void run() {
                        C40674.this.f18788cb.onSuccess();
                    }
                });
            }

            @Override // com.tencent.imsdk.common.ICallback
            public void fail(final int i, final String str) {
                IMContext.getInstance().runOnMainThread(new Runnable() { // from class: com.tencent.imsdk.conversation.Conversation.4.2
                    @Override // java.lang.Runnable
                    public void run() {
                        C40674.this.f18788cb.onError(i, str);
                    }
                });
            }
        });
    }

    public void revokeMessage(TIMMessage tIMMessage, TIMCallBack tIMCallBack) {
        if (tIMMessage == null || IMBridge.getMsgFromTIMMessage(tIMMessage) == null) {
            tIMCallBack.onError(BaseConstants.ERR_INVALID_PARAMETERS, "invalid msg");
        } else {
            nativeRevokeMessage(this.cptr, IMBridge.getMsgFromTIMMessage(tIMMessage).getCptr(), new ICallback(tIMCallBack) { // from class: com.tencent.imsdk.conversation.Conversation.5
                @Override // com.tencent.imsdk.common.ICallback
                public void done(Object obj) {
                    IMContext.getInstance().runOnMainThread(new Runnable() { // from class: com.tencent.imsdk.conversation.Conversation.5.1
                        @Override // java.lang.Runnable
                        public void run() {
                            C40705.this.f18788cb.onSuccess();
                        }
                    });
                }

                @Override // com.tencent.imsdk.common.ICallback
                public void fail(final int i, final String str) {
                    IMContext.getInstance().runOnMainThread(new Runnable() { // from class: com.tencent.imsdk.conversation.Conversation.5.2
                        @Override // java.lang.Runnable
                        public void run() {
                            C40705.this.f18788cb.onError(i, str);
                        }
                    });
                }
            });
        }
    }

    public int saveMessage(TIMMessage tIMMessage, String str, boolean z) {
        if (this.cptr == 0) {
            return BaseConstants.ERR_INVALID_CONVERSATION;
        }
        Msg msgFromTIMMessage = IMBridge.getMsgFromTIMMessage(tIMMessage);
        if (msgFromTIMMessage != null && msgFromTIMMessage.getCptr() != 0) {
            return nativeSaveMessage(this.cptr, msgFromTIMMessage.getCptr(), str, z);
        }
        QLog.m5693e(TAG, "saveMessage failed, invalid msg");
        return BaseConstants.ERR_INVALID_PARAMETERS;
    }

    public int importMsg(List<TIMMessage> list) {
        if (this.cptr == 0) {
            return BaseConstants.ERR_INVALID_CONVERSATION;
        }
        if (list == null || list.isEmpty()) {
            return BaseConstants.ERR_INVALID_PARAMETERS;
        }
        ArrayList arrayList = new ArrayList();
        for (TIMMessage tIMMessage : list) {
            Msg msgFromTIMMessage = IMBridge.getMsgFromTIMMessage(tIMMessage);
            if (msgFromTIMMessage == null || msgFromTIMMessage.getCptr() == 0) {
                QLog.m5693e(TAG, "importMsg, invalid msg");
            } else {
                arrayList.add(Long.valueOf(msgFromTIMMessage.getCptr()));
            }
        }
        if (arrayList.isEmpty()) {
            return 0;
        }
        return nativeImportMessage(this.cptr, arrayList);
    }

    public void sendMessage(boolean z, TIMMessage tIMMessage, TIMValueCallBack<TIMMessage> tIMValueCallBack) {
        IMErrInfo readyCheck = IMContext.getInstance().readyCheck();
        if (readyCheck.getCode() != 0) {
            tIMValueCallBack.onError(readyCheck.getCode(), readyCheck.getMsg());
            return;
        }
        Msg msgFromTIMMessage = IMBridge.getMsgFromTIMMessage(tIMMessage);
        if (msgFromTIMMessage == null || msgFromTIMMessage.getCptr() == 0) {
            tIMValueCallBack.onError(BaseConstants.ERR_INVALID_SDK_OBJECT, "invalid msg");
            return;
        }
        if (z) {
            msgFromTIMMessage.setLifetime(0);
        }
        nativeSendMessage(this.cptr, msgFromTIMMessage.getCptr(), new SendMsgCallback(tIMMessage, tIMValueCallBack));
    }

    public void getMessages(int i, TIMMessage tIMMessage, boolean z, boolean z2, final TIMValueCallBack<List<TIMMessage>> tIMValueCallBack) {
        IMErrInfo readyCheck = IMContext.getInstance().readyCheck();
        if (z && readyCheck.getCode() != 0) {
            tIMValueCallBack.onError(readyCheck.getCode(), readyCheck.getMsg());
        } else if (!z2 || tIMMessage != null) {
            Msg msgFromTIMMessage = IMBridge.getMsgFromTIMMessage(tIMMessage);
            long j = 0;
            if (msgFromTIMMessage != null) {
                j = msgFromTIMMessage.getCptr();
            }
            nativeGetMessage(this.cptr, j, i, z, z2, new GetMsgsListener(new TIMValueCallBack<List<Msg>>() { // from class: com.tencent.imsdk.conversation.Conversation.6
                @Override // com.tencent.imsdk.TIMValueCallBack
                public void onError(final int i2, final String str) {
                    IMContext.getInstance().runOnMainThread(new Runnable() { // from class: com.tencent.imsdk.conversation.Conversation.6.1
                        @Override // java.lang.Runnable
                        public void run() {
                            String str2 = Conversation.TAG;
                            QLog.m5693e(str2, "getMessage failed， code: " + i2 + "|descr: " + str);
                            tIMValueCallBack.onError(i2, str);
                        }
                    });
                }

                public void onSuccess(List<Msg> list) {
                    final CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
                    for (Msg msg : list) {
                        if (msg != null) {
                            copyOnWriteArrayList.add(IMBridge.convertMsgToTIMMessage(msg));
                        }
                    }
                    IMContext.getInstance().runOnMainThread(new Runnable() { // from class: com.tencent.imsdk.conversation.Conversation.6.2
                        @Override // java.lang.Runnable
                        public void run() {
                            tIMValueCallBack.onSuccess(copyOnWriteArrayList);
                        }
                    });
                }
            }) { // from class: com.tencent.imsdk.conversation.Conversation.7
            });
        } else {
            tIMValueCallBack.onError(BaseConstants.ERR_INVALID_PARAMETERS, "lastMsg can't be null");
        }
    }

    public void findMessages(List<TIMMessageLocator> list, final TIMValueCallBack<List<TIMMessage>> tIMValueCallBack) {
        if (this.cptr == 0) {
            tIMValueCallBack.onError(BaseConstants.ERR_INVALID_CONVERSATION, "invalid converstion");
        } else if (list == null || list.isEmpty()) {
            tIMValueCallBack.onError(BaseConstants.ERR_INVALID_PARAMETERS, "locators can't be null");
        } else {
            nativeFindMessage(this.cptr, new ArrayList(list), new GetMsgsListener(new TIMValueCallBack<List<Msg>>() { // from class: com.tencent.imsdk.conversation.Conversation.8
                @Override // com.tencent.imsdk.TIMValueCallBack
                public void onError(final int i, final String str) {
                    IMContext.getInstance().runOnMainThread(new Runnable() { // from class: com.tencent.imsdk.conversation.Conversation.8.1
                        @Override // java.lang.Runnable
                        public void run() {
                            String str2 = Conversation.TAG;
                            QLog.m5693e(str2, "getMessage failed， code: " + i + "|descr: " + str);
                            tIMValueCallBack.onError(i, str);
                        }
                    });
                }

                public void onSuccess(List<Msg> list2) {
                    final CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
                    for (Msg msg : list2) {
                        if (msg != null) {
                            copyOnWriteArrayList.add(IMBridge.convertMsgToTIMMessage(msg));
                        }
                    }
                    IMContext.getInstance().runOnMainThread(new Runnable() { // from class: com.tencent.imsdk.conversation.Conversation.8.2
                        @Override // java.lang.Runnable
                        public void run() {
                            tIMValueCallBack.onSuccess(copyOnWriteArrayList);
                        }
                    });
                }
            }) { // from class: com.tencent.imsdk.conversation.Conversation.9
            });
        }
    }

    public String getGroupName() {
        return nativeGetGroupName(this.cptr);
    }

    /* loaded from: classes.dex */
    private static abstract class GetMsgsListener extends ICallback<List<Msg>> {
        public GetMsgsListener(TIMValueCallBack<List<Msg>> tIMValueCallBack) {
            super(tIMValueCallBack);
        }

        public final void done(List<Msg> list) {
            this.valueCallback.onSuccess(list);
        }

        @Override // com.tencent.imsdk.common.ICallback
        public final void fail(int i, String str) {
            this.valueCallback.onError(i, str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public class SendMsgCallback extends ICallback<TIMMessage> {
        private TIMMessage msg;

        public SendMsgCallback(TIMMessage tIMMessage, TIMValueCallBack<TIMMessage> tIMValueCallBack) {
            super(tIMValueCallBack);
            this.msg = tIMMessage;
        }

        public void done(TIMMessage tIMMessage) {
            IMContext.getInstance().runOnMainThread(new Runnable() { // from class: com.tencent.imsdk.conversation.Conversation.SendMsgCallback.1
                @Override // java.lang.Runnable
                public void run() {
                    QLog.m5692i(Conversation.TAG, "SendMsg|5-Callback|Succ|");
                    SendMsgCallback.this.valueCallback.onSuccess(SendMsgCallback.this.msg);
                }
            });
        }

        @Override // com.tencent.imsdk.common.ICallback
        public void fail(final int i, final String str) {
            IMContext.getInstance().runOnMainThread(new Runnable() { // from class: com.tencent.imsdk.conversation.Conversation.SendMsgCallback.2
                @Override // java.lang.Runnable
                public void run() {
                    String str2 = Conversation.TAG;
                    QLog.m5692i(str2, "SendMsg|5-Callback|Succ|code=" + i + ", msg=" + str);
                    SendMsgCallback.this.valueCallback.onError(i, str);
                }
            });
        }
    }
}
