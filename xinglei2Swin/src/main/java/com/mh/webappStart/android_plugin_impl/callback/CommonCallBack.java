package com.mh.webappStart.android_plugin_impl.callback;

public interface CommonCallBack<T> {
    void onFailure(Exception exception);

    void onResult(T t);
}
