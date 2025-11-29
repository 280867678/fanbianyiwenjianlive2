package com.seven.movie.commonservice.lvideo.service;

import com.seven.movie.commonservice.common.BizService;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&J\b\u0010\u0005\u001a\u00020\u0003H&J\u000e\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H&J\b\u0010\t\u001a\u00020\nH&J\b\u0010\u000b\u001a\u00020\fH&J\b\u0010\r\u001a\u00020\u0003H&J\u0010\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\bH&J\u0010\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u0012H&J\u0010\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\bH&J\u0010\u0010\u0014\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\bH&¨\u0006\u0015"}, m104d2 = {"Lcom/seven/movie/commonservice/lvideo/service/UploadCommunityService;", "Lcom/seven/movie/commonservice/common/BizService;", "cancelUploadTask", "", "clearData", "deleteAllTask", "getUploadTask", "", "Lcom/seven/movie/commonservice/lvideo/service/UploadTask;", "getUploadTaskCount", "", "isUploadTask", "", "removeCallBack", "resetUpload", "uploadTask", "setListener", "downloadCallBack", "Lcom/seven/movie/commonservice/lvideo/service/DownloadCallBack;", "setUploadTask", "uploadVideo", "CommonService_release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes10.dex */
public interface UploadCommunityService extends BizService {
    void cancelUploadTask();

    void clearData();

    void deleteAllTask();

    @NotNull
    List<UploadTask> getUploadTask();

    int getUploadTaskCount();

    boolean isUploadTask();

    void removeCallBack();

    void resetUpload(@NotNull UploadTask uploadTask);

    void setListener(@NotNull DownloadCallBack downloadCallBack);

    void setUploadTask(@NotNull UploadTask uploadTask);

    void uploadVideo(@NotNull UploadTask uploadTask);
}
