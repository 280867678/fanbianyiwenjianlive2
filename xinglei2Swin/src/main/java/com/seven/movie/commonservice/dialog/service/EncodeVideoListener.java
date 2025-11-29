package com.seven.movie.commonservice.dialog.service;

public interface EncodeVideoListener {
    void onError(String str);

    void onProgress(int i);

    void onSuccess(String str);
}
