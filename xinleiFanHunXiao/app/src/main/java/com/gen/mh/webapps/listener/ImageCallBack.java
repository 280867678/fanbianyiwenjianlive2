package com.gen.mh.webapps.listener;

/* loaded from: classes6.dex */
public interface ImageCallBack<T> {
    void onFailure(Exception exc);

    void onResult(T t);
}
