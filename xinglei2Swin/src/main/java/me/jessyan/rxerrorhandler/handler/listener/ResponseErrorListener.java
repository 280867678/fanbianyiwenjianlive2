package me.jessyan.rxerrorhandler.handler.listener;

import android.content.Context;

public interface ResponseErrorListener {
    public static final ResponseErrorListener EMPTY = new ResponseErrorListener() {
        public void handleResponseError(Context context, Throwable th) {
        }
    };

    void handleResponseError(Context context, Throwable th);
}
