package com.seven.movie.commonservice.dialog.service;

public interface ShortVideoListener {
    void onError(String str);

    void onProgress(int i);

    void onSuccess(String str);
}
