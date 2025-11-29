package com.seven.movie.commonservice.lvideo.service;

public interface DownloadCallBack {
    void onFail(String str);

    void onProgress(int i);

    void success(String str);

    void workOrdersuccess(UploadTask uploadTask);
}
