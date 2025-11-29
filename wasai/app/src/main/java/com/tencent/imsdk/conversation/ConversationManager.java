package com.tencent.imsdk.conversation;

import com.tencent.imsdk.IMBridge;
import com.tencent.imsdk.TIMConversation;
import com.tencent.imsdk.TIMConversationType;
import com.tencent.imsdk.TIMElem;
import com.tencent.imsdk.TIMElemType;
import com.tencent.imsdk.TIMFileElem;
import com.tencent.imsdk.TIMImageElem;
import com.tencent.imsdk.TIMMessage;
import com.tencent.imsdk.TIMMessageListener;
import com.tencent.imsdk.TIMMessageUpdateListener;
import com.tencent.imsdk.TIMOfflinePushListener;
import com.tencent.imsdk.TIMRefreshListener;
import com.tencent.imsdk.TIMSoundElem;
import com.tencent.imsdk.TIMUploadProgressListener;
import com.tencent.imsdk.TIMVideoElem;
import com.tencent.imsdk.common.ICallback;
import com.tencent.imsdk.common.IMContext;
import com.tencent.imsdk.ext.message.TIMMessageLocator;
import com.tencent.imsdk.ext.message.TIMMessageReceipt;
import com.tencent.imsdk.ext.message.TIMMessageReceiptListener;
import com.tencent.imsdk.ext.message.TIMMessageRevokedListener;
import com.tencent.imsdk.log.QLog;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes.dex */
public class ConversationManager {
    private static final String TAG = "imsdk." + ConversationManager.class.getSimpleName();
    private CopyOnWriteArrayList<TIMMessageListener> msgListeners;
    private CopyOnWriteArrayList<TIMMessageUpdateListener> msgUpdateListeners;
    private TIMOfflinePushListener offlinePushListener;
    private TIMMessageReceiptListener receiptListener;
    private TIMRefreshListener refreshListener;
    private TIMMessageRevokedListener revokedListener;
    private TIMUploadProgressListener uploadProgressListener;

    private native void nativeDeleteConversation(int i, String str, ICallback iCallback);

    private native void nativeDeleteConversationAndLocalMsgs(int i, String str, ICallback iCallback);

    private native void nativeGetConversations(List<TIMConversation> list);

    private native void nativeParseMsg(String str, byte[] bArr, ICallback<Msg> iCallback);

    private native void nativeSetConversationListener(ConversationListener conversationListener);

    private native void nativeSetMessageListener(MessageListener messageListener);

    private ConversationManager() {
        this.msgListeners = new CopyOnWriteArrayList<>();
        this.msgUpdateListeners = new CopyOnWriteArrayList<>();
    }

    public static ConversationManager getInstance() {
        return Holder.instant;
    }

    public void init() {
        setConversationListener();
        setMessageListener();
    }

    public synchronized void addMessageListener(TIMMessageListener tIMMessageListener) {
        String str = TAG;
        QLog.m5692i(str, "addMessageListener: " + tIMMessageListener);
        if (this.msgListeners.contains(tIMMessageListener)) {
            QLog.m5692i(TAG, "addMessageListener: added this listener object before, ignore");
        } else {
            this.msgListeners.add(tIMMessageListener);
        }
    }

    public synchronized void removeMessageListener(TIMMessageListener tIMMessageListener) {
        String str = TAG;
        QLog.m5692i(str, "removeMessageListener: " + tIMMessageListener);
        this.msgListeners.remove(tIMMessageListener);
    }

    public synchronized List<TIMMessageListener> getMessageListeners() {
        return this.msgListeners;
    }

    public synchronized void addMessageUpdateListener(TIMMessageUpdateListener tIMMessageUpdateListener) {
        String str = TAG;
        QLog.m5692i(str, "addMessageUpdateListener: " + tIMMessageUpdateListener);
        if (this.msgUpdateListeners.contains(tIMMessageUpdateListener)) {
            QLog.m5692i(TAG, "addMessageUpdateListener: added this listener object before, ignore");
        } else {
            this.msgUpdateListeners.add(tIMMessageUpdateListener);
        }
    }

    public synchronized void removeMessageUpdateListener(TIMMessageUpdateListener tIMMessageUpdateListener) {
        String str = TAG;
        QLog.m5692i(str, "removeMessageUpdateListener: " + tIMMessageUpdateListener);
        this.msgUpdateListeners.remove(tIMMessageUpdateListener);
    }

    public synchronized CopyOnWriteArrayList<TIMMessageUpdateListener> getMsgUpdateListeners() {
        return this.msgUpdateListeners;
    }

    public TIMMessageRevokedListener getRevokedListener() {
        return this.revokedListener;
    }

    public TIMMessageReceiptListener getReceiptListener() {
        return this.receiptListener;
    }

    public TIMOfflinePushListener getOfflinePushListener() {
        return this.offlinePushListener;
    }

    public void setOfflinePushListener(TIMOfflinePushListener tIMOfflinePushListener) {
        String str = TAG;
        QLog.m5692i(str, "setOfflinePushListener: " + tIMOfflinePushListener);
        this.offlinePushListener = tIMOfflinePushListener;
    }

    protected TIMRefreshListener getRefreshListener() {
        return this.refreshListener;
    }

    public void setRefreshListener(TIMRefreshListener tIMRefreshListener) {
        this.refreshListener = tIMRefreshListener;
    }

    public TIMUploadProgressListener getUploadProgressListener() {
        return this.uploadProgressListener;
    }

    public void setUploadProgressListener(TIMUploadProgressListener tIMUploadProgressListener) {
        this.uploadProgressListener = tIMUploadProgressListener;
    }

    List<TIMMessageUpdateListener> getMessageUpdateListeners() {
        return this.msgUpdateListeners;
    }

    private void setConversationListener() {
        nativeSetConversationListener(new ConversationListener() { // from class: com.tencent.imsdk.conversation.ConversationManager.1
            @Override // com.tencent.imsdk.conversation.ConversationListener
            public void onAddConversation(List<TIMConversation> list) {
                if (ConversationManager.this.refreshListener == null) {
                    QLog.m5693e(ConversationManager.TAG, "onAddConversation, no refresh listener found");
                    return;
                }
                final CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList(list);
                IMContext.getInstance().runOnMainThread(new Runnable() { // from class: com.tencent.imsdk.conversation.ConversationManager.1.1
                    @Override // java.lang.Runnable
                    public void run() {
                        ConversationManager.this.refreshListener.onRefreshConversation(copyOnWriteArrayList);
                    }
                });
            }

            @Override // com.tencent.imsdk.conversation.ConversationListener
            public void onDelConversation(List<TIMConversation> list) {
                if (ConversationManager.this.refreshListener == null) {
                    QLog.m5693e(ConversationManager.TAG, "onDelConversation, no refresh listener found");
                    return;
                }
                final CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList(list);
                IMContext.getInstance().runOnMainThread(new Runnable() { // from class: com.tencent.imsdk.conversation.ConversationManager.1.2
                    @Override // java.lang.Runnable
                    public void run() {
                        ConversationManager.this.refreshListener.onRefreshConversation(copyOnWriteArrayList);
                    }
                });
            }

            @Override // com.tencent.imsdk.conversation.ConversationListener
            public void onUpdateConversation(List<TIMConversation> list) {
                if (ConversationManager.this.refreshListener == null) {
                    QLog.m5693e(ConversationManager.TAG, "onUpdateConversation, no refresh listener found");
                    return;
                }
                final CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList(list);
                IMContext.getInstance().runOnMainThread(new Runnable() { // from class: com.tencent.imsdk.conversation.ConversationManager.1.3
                    @Override // java.lang.Runnable
                    public void run() {
                        ConversationManager.this.refreshListener.onRefresh();
                        ConversationManager.this.refreshListener.onRefreshConversation(copyOnWriteArrayList);
                    }
                });
            }
        });
    }

    private void setMessageListener() {
        nativeSetMessageListener(new MessageListener() { // from class: com.tencent.imsdk.conversation.ConversationManager.2
            @Override // com.tencent.imsdk.conversation.MessageListener
            public void onRecvMessage(List<Msg> list) {
                String str = ConversationManager.TAG;
                StringBuilder sb = new StringBuilder();
                sb.append("RecvMsg|msg size: ");
                sb.append(list.size());
                sb.append("|listeners: ");
                sb.append(ConversationManager.this.msgListeners == null ? 0 : ConversationManager.this.msgListeners.size());
                QLog.m5692i(str, sb.toString());
                final CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
                for (Msg msg : list) {
                    copyOnWriteArrayList.add(IMBridge.convertMsgToTIMMessage(msg));
                }
                if (ConversationManager.this.msgListeners == null || ConversationManager.this.msgListeners.isEmpty()) {
                    QLog.m5693e(ConversationManager.TAG, "msg listener not found");
                } else {
                    IMContext.getInstance().runOnMainThread(new Runnable() { // from class: com.tencent.imsdk.conversation.ConversationManager.2.1
                        @Override // java.lang.Runnable
                        public void run() {
                            synchronized (this) {
                                Iterator it2 = ConversationManager.this.msgListeners.iterator();
                                while (it2.hasNext() && !((TIMMessageListener) it2.next()).onNewMessages(copyOnWriteArrayList)) {
                                }
                            }
                        }
                    });
                }
            }

            @Override // com.tencent.imsdk.conversation.MessageListener
            public void onUpdateMessage(List<Msg> list) {
                if (ConversationManager.this.msgUpdateListeners == null || ConversationManager.this.msgUpdateListeners.isEmpty()) {
                    QLog.m5693e(ConversationManager.TAG, "msg update listener not found");
                    return;
                }
                final CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
                for (Msg msg : list) {
                    copyOnWriteArrayList.add(IMBridge.convertMsgToTIMMessage(msg));
                }
                IMContext.getInstance().runOnMainThread(new Runnable() { // from class: com.tencent.imsdk.conversation.ConversationManager.2.2
                    @Override // java.lang.Runnable
                    public void run() {
                        synchronized (this) {
                            Iterator it2 = ConversationManager.this.msgUpdateListeners.iterator();
                            while (it2.hasNext()) {
                                ((TIMMessageUpdateListener) it2.next()).onMessagesUpdate(copyOnWriteArrayList);
                            }
                        }
                    }
                });
            }

            @Override // com.tencent.imsdk.conversation.MessageListener
            public void onRecvMessageReceipts(final List<TIMMessageReceipt> list) {
                if (ConversationManager.this.receiptListener == null) {
                    QLog.m5693e(ConversationManager.TAG, "msg receipt listener not found");
                } else {
                    IMContext.getInstance().runOnMainThread(new Runnable() { // from class: com.tencent.imsdk.conversation.ConversationManager.2.3
                        @Override // java.lang.Runnable
                        public void run() {
                            ConversationManager.this.receiptListener.onRecvReceipt(list);
                        }
                    });
                }
            }

            @Override // com.tencent.imsdk.conversation.MessageListener
            public void onRevokeMessage(final List<TIMMessageLocator> list) {
                if (ConversationManager.this.revokedListener == null) {
                    QLog.m5693e(ConversationManager.TAG, "msg revoke listener not found");
                } else {
                    IMContext.getInstance().runOnMainThread(new Runnable() { // from class: com.tencent.imsdk.conversation.ConversationManager.2.4
                        @Override // java.lang.Runnable
                        public void run() {
                            for (TIMMessageLocator tIMMessageLocator : list) {
                                ConversationManager.this.revokedListener.onMessageRevoked(tIMMessageLocator);
                            }
                        }
                    });
                }
            }

            @Override // com.tencent.imsdk.conversation.MessageListener
            public void onUploadProgress(Msg msg, final int i, final long j, final long j2) {
                final int i2;
                if (ConversationManager.this.uploadProgressListener != null) {
                    TIMElem element = msg.getElement(i);
                    switch (C40995.$SwitchMap$com$tencent$imsdk$TIMElemType[element.getType().ordinal()]) {
                        case 1:
                            i2 = ((TIMFileElem) element).getTaskId();
                            break;
                        case 2:
                            i2 = ((TIMSoundElem) element).getTaskId();
                            break;
                        case 3:
                            i2 = ((TIMImageElem) element).getTaskId();
                            break;
                        case 4:
                            i2 = (int) ((TIMVideoElem) element).getTaskId();
                            break;
                        default:
                            i2 = 0;
                            break;
                    }
                    final TIMMessage convertMsgToTIMMessage = IMBridge.convertMsgToTIMMessage(msg);
                    IMContext.getInstance().runOnMainThread(new Runnable() { // from class: com.tencent.imsdk.conversation.ConversationManager.2.5
                        @Override // java.lang.Runnable
                        public void run() {
                            ConversationManager.this.uploadProgressListener.onMessagesUpdate(convertMsgToTIMMessage, i, i2, (int) ((j * 100) / j2));
                        }
                    });
                }
            }
        });
    }

    /* renamed from: com.tencent.imsdk.conversation.ConversationManager$5 */
    /* loaded from: classes.dex */
    static /* synthetic */ class C40995 {
        static final /* synthetic */ int[] $SwitchMap$com$tencent$imsdk$TIMElemType = new int[TIMElemType.values().length];

        static {
            try {
                $SwitchMap$com$tencent$imsdk$TIMElemType[TIMElemType.File.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$tencent$imsdk$TIMElemType[TIMElemType.Sound.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$tencent$imsdk$TIMElemType[TIMElemType.Image.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$tencent$imsdk$TIMElemType[TIMElemType.Video.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public void setMessageReceiptListener(TIMMessageReceiptListener tIMMessageReceiptListener) {
        this.receiptListener = tIMMessageReceiptListener;
    }

    public void setMessageRevokedListener(TIMMessageRevokedListener tIMMessageRevokedListener) {
        this.revokedListener = tIMMessageRevokedListener;
    }

    public TIMConversation getConversation(TIMConversationType tIMConversationType, String str) {
        return IMBridge.newTIMConversation(tIMConversationType, str);
    }

    public List<TIMConversation> getConversationList() {
        ArrayList arrayList = new ArrayList();
        nativeGetConversations(arrayList);
        return arrayList;
    }

    public void deleteConversation(TIMConversationType tIMConversationType, String str) {
        nativeDeleteConversation(tIMConversationType.value(), str, new ICallback(null) { // from class: com.tencent.imsdk.conversation.ConversationManager.3
            @Override // com.tencent.imsdk.common.ICallback
            public void done(Object obj) {
                if (this.f18788cb != null) {
                    IMContext.getInstance().runOnMainThread(new Runnable() { // from class: com.tencent.imsdk.conversation.ConversationManager.3.1
                        @Override // java.lang.Runnable
                        public void run() {
                            C40933.this.f18788cb.onSuccess();
                        }
                    });
                }
            }

            @Override // com.tencent.imsdk.common.ICallback
            public void fail(final int i, final String str2) {
                if (this.f18788cb != null) {
                    IMContext.getInstance().runOnMainThread(new Runnable() { // from class: com.tencent.imsdk.conversation.ConversationManager.3.2
                        @Override // java.lang.Runnable
                        public void run() {
                            C40933.this.f18788cb.onError(i, str2);
                        }
                    });
                }
            }
        });
    }

    public void deleteConversationAndLocalMsgs(TIMConversationType tIMConversationType, String str) {
        nativeDeleteConversationAndLocalMsgs(tIMConversationType.value(), str, new ICallback(null) { // from class: com.tencent.imsdk.conversation.ConversationManager.4
            @Override // com.tencent.imsdk.common.ICallback
            public void done(Object obj) {
                if (this.f18788cb != null) {
                    IMContext.getInstance().runOnMainThread(new Runnable() { // from class: com.tencent.imsdk.conversation.ConversationManager.4.1
                        @Override // java.lang.Runnable
                        public void run() {
                            C40964.this.f18788cb.onSuccess();
                        }
                    });
                }
            }

            @Override // com.tencent.imsdk.common.ICallback
            public void fail(final int i, final String str2) {
                if (this.f18788cb != null) {
                    IMContext.getInstance().runOnMainThread(new Runnable() { // from class: com.tencent.imsdk.conversation.ConversationManager.4.2
                        @Override // java.lang.Runnable
                        public void run() {
                            C40964.this.f18788cb.onError(i, str2);
                        }
                    });
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class Holder {
        public static ConversationManager instant = new ConversationManager();

        private Holder() {
        }
    }
}
