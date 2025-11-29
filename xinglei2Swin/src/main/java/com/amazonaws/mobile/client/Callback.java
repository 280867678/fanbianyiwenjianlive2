package com.amazonaws.mobile.client;

public interface Callback<R> {
    void onError(Exception exception);

    void onResult(R r);
}
