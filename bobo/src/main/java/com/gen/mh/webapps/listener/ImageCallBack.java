package com.gen.mh.webapps.listener;

public interface ImageCallBack<T> {
    void onFailure(Exception exc);

    void onResult(T t);
}
