package com.p076mh.webappStart.android_plugin_impl.callback;

/* renamed from: com.mh.webappStart.android_plugin_impl.callback.CommonCallBack */
public interface CommonCallBack<T> {
    void onFailure(Exception exc);

    void onResult(T t);
}
