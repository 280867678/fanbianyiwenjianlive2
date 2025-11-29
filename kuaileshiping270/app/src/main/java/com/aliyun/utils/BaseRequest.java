package com.aliyun.utils;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import java.lang.ref.WeakReference;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* loaded from: classes3.dex */
public abstract class BaseRequest {
    public static final String DATA_KEY_EXTRA = "data_extra";
    public static final int WHAT_FAIL = 0;
    public static final int WHAT_SUCCESS = 1;
    public static ExecutorService sThreadPool = Executors.newCachedThreadPool();
    public WeakReference<Context> mContextWeak;
    public OnRequestListener outerListener;
    public boolean wantStop = false;
    public MsgDispatcher handler = null;
    public OnRequestListener innerListener = new OnRequestListener() { // from class: com.aliyun.utils.BaseRequest.1
        @Override // com.aliyun.utils.BaseRequest.OnRequestListener
        public void onFail(int i, String str, String str2) {
            if (BaseRequest.this.outerListener != null) {
                BaseRequest.this.outerListener.onFail(i, str, str2);
            }
        }

        @Override // com.aliyun.utils.BaseRequest.OnRequestListener
        public void onSuccess(Object obj, String str) {
            if (BaseRequest.this.outerListener != null) {
                BaseRequest.this.outerListener.onSuccess(obj, str);
            }
        }
    };

    /* loaded from: classes3.dex */
    public static class MsgDispatcher extends Handler {
        public BaseRequest mBaseRequest;

        public MsgDispatcher(BaseRequest baseRequest) {
            this.mBaseRequest = baseRequest;
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            super.handleMessage(message);
            BaseRequest baseRequest = this.mBaseRequest;
            if (baseRequest != null) {
                baseRequest.dealMsg(message);
            }
        }
    }

    /* loaded from: classes3.dex */
    public interface OnRequestListener<Result> {
        void onFail(int i, String str, String str2);

        void onSuccess(Result result, String str);
    }

    public BaseRequest(Context context, OnRequestListener onRequestListener) {
        this.outerListener = null;
        this.mContextWeak = new WeakReference<>(context);
        this.outerListener = onRequestListener;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void dealMsg(Message message) {
        Bundle data = message.getData();
        String str = "";
        if (data != null) {
            str = data.getString(DATA_KEY_EXTRA, str);
        }
        int i = message.what;
        if (i == 1) {
            this.innerListener.onSuccess(message.obj, str);
        } else if (i == 0) {
            this.innerListener.onFail(message.arg1, (String) message.obj, str);
        }
    }

    public void getAsync() {
        this.handler = new MsgDispatcher(this);
        sThreadPool.execute(new Runnable() { // from class: com.aliyun.utils.BaseRequest.2
            @Override // java.lang.Runnable
            public void run() {
                BaseRequest.this.runInBackground();
            }
        });
    }

    public void getSync() {
        runInBackground();
    }

    public abstract void runInBackground();

    public void sendFailResult(int i, String str, String str2) {
        if (!this.wantStop) {
            MsgDispatcher msgDispatcher = this.handler;
            if (msgDispatcher == null) {
                this.innerListener.onFail(i, str, str2);
                return;
            }
            Message obtainMessage = msgDispatcher.obtainMessage(0);
            obtainMessage.what = 0;
            obtainMessage.arg1 = i;
            obtainMessage.obj = str;
            Bundle bundle = new Bundle();
            bundle.putString(DATA_KEY_EXTRA, str2);
            obtainMessage.setData(bundle);
            this.handler.sendMessage(obtainMessage);
        }
    }

    public void sendSuccessResult(Object obj, String str) {
        if (!this.wantStop) {
            MsgDispatcher msgDispatcher = this.handler;
            if (msgDispatcher == null) {
                this.innerListener.onSuccess(obj, str);
                return;
            }
            Message obtainMessage = msgDispatcher.obtainMessage(1);
            obtainMessage.obj = obj;
            Bundle bundle = new Bundle();
            bundle.putString(DATA_KEY_EXTRA, str);
            obtainMessage.setData(bundle);
            this.handler.sendMessage(obtainMessage);
        }
    }

    public void stop() {
        this.wantStop = true;
        stopInner();
    }

    public abstract void stopInner();
}
