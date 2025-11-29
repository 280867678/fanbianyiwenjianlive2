package com.slzhibo.library.websocket.nvwebsocket;

import android.os.Build.VERSION;
import android.os.Handler;
import android.os.Handler.Callback;
import android.os.HandlerThread;
import android.os.Message;
import android.text.TextUtils;
import com.slzhibo.library.model.GiftItemEntity;
import com.slzhibo.library.model.SocketMessageEvent;
import java.util.concurrent.ConcurrentLinkedQueue;

public class WsReceiver implements Callback {
    private static final int LOOP_GET_ANIM = 0;
    private static final int LOOP_GET_BIG_ANIM = 4;
    private static final int LOOP_GET_DATA = 2;
    private static final int LOOP_GET_LOCAL_BIG_ANIM = 3;
    private ConcurrentLinkedQueue<SocketMessageEvent> animQueue = new ConcurrentLinkedQueue();
    private ConcurrentLinkedQueue<GiftItemEntity> bigAnimQueue = new ConcurrentLinkedQueue();
    private ConcurrentLinkedQueue<GiftItemEntity> localBigAnimQueue = new ConcurrentLinkedQueue();
    private ConcurrentLinkedQueue<String> metaDataQueue = new ConcurrentLinkedQueue();
    private Handler receiveMsgHandler;
    private HandlerThread receiveMsgHandlerThread;
    private WsManager wsManager;

    public WsReceiver(WsManager wsManager) {
        this.wsManager = wsManager;
    }

    void startReceiveThread() {
        HandlerThread handlerThread = this.receiveMsgHandlerThread;
        if (handlerThread == null || !handlerThread.isAlive()) {
            this.receiveMsgHandlerThread = new HandlerThread("receiveMsgHandler");
            this.receiveMsgHandlerThread.setPriority(4);
            this.receiveMsgHandlerThread.start();
            this.receiveMsgHandler = new Handler(this.receiveMsgHandlerThread.getLooper(), this);
        }
    }

    void stopReceiveThread() {
        Handler handler = this.receiveMsgHandler;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
        HandlerThread handlerThread = this.receiveMsgHandlerThread;
        if (handlerThread != null) {
            try {
                if (VERSION.SDK_INT >= 18) {
                    handlerThread.quitSafely();
                } else {
                    handlerThread.quit();
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        clearAnimQueue();
    }

    public void putMsg(String str) {
        if (!TextUtils.isEmpty(str)) {
            this.metaDataQueue.offer(str);
            notifyReceiveMsg(2);
        }
    }

    private void notifyReceiveMsg(int i) {
        Handler handler = this.receiveMsgHandler;
        if (handler != null && !handler.hasMessages(i)) {
            HandlerThread handlerThread = this.receiveMsgHandlerThread;
            if (handlerThread != null && handlerThread.isAlive()) {
                this.receiveMsgHandler.sendEmptyMessage(i);
            }
        }
    }

    public void putLocalAnimMsg(GiftItemEntity giftItemEntity) {
        ConcurrentLinkedQueue concurrentLinkedQueue = this.localBigAnimQueue;
        if (concurrentLinkedQueue != null && giftItemEntity != null) {
            if (concurrentLinkedQueue.size() == 50) {
                this.localBigAnimQueue.poll();
            }
            this.localBigAnimQueue.offer(giftItemEntity);
            notifyReceiveMsg(3);
        }
    }

    public boolean handleMessage(Message message) {
        message = message.what;
        if (message == null) {
            SocketMessageEvent socketMessageEvent = (SocketMessageEvent) this.animQueue.poll();
            if (!(socketMessageEvent == null || this.wsManager.getBackgroundSocketCallBack() == null)) {
                this.wsManager.getBackgroundSocketCallBack().onBackThreadReceiveMessage(socketMessageEvent);
            }
        } else if (message == 2) {
            dealMsgOnLoop();
        } else if (message != 3) {
            if (message == 4) {
                if (this.wsManager.isBigAnimFinished() != null) {
                    message = this.localBigAnimQueue;
                    if (message == null || message.isEmpty() != null) {
                        message = (GiftItemEntity) this.bigAnimQueue.poll();
                    } else {
                        message = null;
                        notifyReceiveMsg(3);
                    }
                    if (message != null) {
                        this.wsManager.setAnimFinish(false);
                        if (this.wsManager.getBackgroundSocketCallBack() != null) {
                            this.wsManager.getBackgroundSocketCallBack().onBackThreadReceiveBigAnimMsg(message);
                        }
                    }
                }
            }
        } else if (this.wsManager.isBigAnimFinished() != null) {
            GiftItemEntity giftItemEntity = (GiftItemEntity) this.localBigAnimQueue.poll();
            if (giftItemEntity != null) {
                this.wsManager.setAnimFinish(false);
                if (this.wsManager.getBackgroundSocketCallBack() != null) {
                    this.wsManager.getBackgroundSocketCallBack().onBackThreadReceiveBigAnimMsg(giftItemEntity);
                }
            }
        }
        return true;
    }

    private void dealMsgOnLoop() {
        SocketMessageEvent parseSocketData = MessageHelper.parseSocketData((String) this.metaDataQueue.poll());
        if (parseSocketData != null) {
            String str = parseSocketData.messageType;
            int i = -1;
            int hashCode = str.hashCode();
            if (hashCode != -439892407) {
                if (hashCode != -439615364) {
                    if (hashCode == 3172656) {
                        if (str.equals(ConnectSocketParams.MESSAGE_GIFT_TYPE)) {
                            i = 0;
                        }
                    }
                } else if (str.equals(ConnectSocketParams.MESSAGE_CALL_PROP_SEND_TYPE)) {
                    i = 2;
                }
            } else if (str.equals(ConnectSocketParams.MESSAGE_CALL_GIFT_TYPE)) {
                i = 1;
            }
            if (i == 0 || i == 1 || i == 2) {
                this.animQueue.offer(parseSocketData);
                notifyReceiveMsg(0);
            } else if (this.wsManager.getBackgroundSocketCallBack() != null) {
                this.wsManager.getBackgroundSocketCallBack().onBackThreadReceiveMessage(parseSocketData);
            }
        }
        ConcurrentLinkedQueue concurrentLinkedQueue = this.metaDataQueue;
        if (concurrentLinkedQueue != null && !concurrentLinkedQueue.isEmpty()) {
            notifyReceiveMsg(2);
        }
    }

    public void notifyBigAnim() {
        notifyReceiveMsg(4);
    }

    public void notifyAnim() {
        notifyReceiveMsg(0);
    }

    public void putReceiveBigAnim(GiftItemEntity giftItemEntity) {
        ConcurrentLinkedQueue concurrentLinkedQueue = this.bigAnimQueue;
        if (concurrentLinkedQueue != null && giftItemEntity != null) {
            if (concurrentLinkedQueue.size() == 50) {
                this.bigAnimQueue.poll();
            }
            this.bigAnimQueue.offer(giftItemEntity);
            notifyReceiveMsg(4);
        }
    }

    public void clearAnimQueue() {
        this.metaDataQueue.clear();
        this.localBigAnimQueue.clear();
        this.bigAnimQueue.clear();
        this.animQueue.clear();
    }
}
