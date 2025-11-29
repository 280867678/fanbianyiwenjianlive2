package com.seven.movie.commonservice.common;

public interface NetModelCallback<T> {

    public final /* synthetic */ class -CC {
        public static void $default$onError(NetModelCallback netModelCallback, Throwable th) {
        }
    }

    void onError(Throwable th);

    void onFail(String str);

    void onSuccess(T t);
}
