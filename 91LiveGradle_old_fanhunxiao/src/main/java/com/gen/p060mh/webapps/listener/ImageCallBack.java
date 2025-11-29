package com.gen.p060mh.webapps.listener;

/* renamed from: com.gen.mh.webapps.listener.ImageCallBack */
public interface ImageCallBack<T> {
    void onFailure(Exception exc);

    void onResult(T t);
}
