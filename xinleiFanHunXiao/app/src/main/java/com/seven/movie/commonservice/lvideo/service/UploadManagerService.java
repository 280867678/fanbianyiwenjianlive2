package com.seven.movie.commonservice.lvideo.service;

import com.seven.movie.commonservice.common.BizService;

/* loaded from: classes10.dex */
public interface UploadManagerService extends BizService {
    void cancelUpload();

    void clearData();

    void uploadVideo(String str, int i, int i2, DownloadCallBack downloadCallBack);

    void uploadVideo(String str, String str2, int i, DownloadCallBack downloadCallBack);
}
