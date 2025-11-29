package com.seven.movie.commonservice.lvideo.service;

import com.seven.movie.commonservice.common.BizService;
import java.util.List;

/* loaded from: classes10.dex */
public interface UploadService extends BizService {
    void cancelUploadTask();

    void clearData();

    void deleteAllTask();

    List<UploadTask> getUploadTask();

    int getUploadTaskCount();

    boolean isUploadTask();

    void removeCallBack();

    void resetUpload(UploadTask uploadTask);

    void setListener(DownloadCallBack downloadCallBack);

    void setUploadTask(UploadTask uploadTask);

    void startUploadVideo(UploadTask uploadTask);
}
