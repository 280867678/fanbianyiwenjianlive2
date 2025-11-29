package com.gen.p172mh.webapps.listener;

/* renamed from: com.gen.mh.webapps.listener.ImageCallBack */
/* loaded from: classes4.dex */
public interface ImageCallBack<T> {
    void onFailure(Exception exc);

    void onResult(T t);
}
