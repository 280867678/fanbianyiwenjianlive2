package com.gen.p031mh.webapps.listener;

/* renamed from: com.gen.mh.webapps.listener.ImageCallBack */
/* loaded from: classes7.dex */
public interface ImageCallBack<T> {
    void onFailure(Exception exc);

    void onResult(T t);
}
