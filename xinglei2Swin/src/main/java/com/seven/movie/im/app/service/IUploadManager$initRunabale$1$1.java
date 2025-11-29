package com.seven.movie.im.app.service;

import android.text.TextUtils;
import com.common.use.util.ToastUtils;
import com.seven.movie.commonservice.im.service.WorkCodeInfoCallBack;
import com.seven.movie.commonservice.lvideo.service.DownloadCallBack;
import com.seven.movie.commonservice.lvideo.service.UploadTask;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH\u0016J\u0010\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u0005H\u0016J\u0012\u0010\u000b\u001a\u00020\u00032\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0016¨\u0006\u000e"}, d2 = {"com/seven/movie/im/app/service/IUploadManager$initRunabale$1$1", "Lcom/seven/movie/commonservice/lvideo/service/DownloadCallBack;", "onFail", "", "code", "", "onProgress", "progress", "", "success", "videoUrl", "workOrdersuccess", "uploadTask", "Lcom/seven/movie/commonservice/lvideo/service/UploadTask;", "module_im_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class IUploadManager$initRunabale$1$1 implements DownloadCallBack {
    final /* synthetic */ IUploadManager$initRunabale$1 this$0;

    public void success(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "videoUrl");
    }

    IUploadManager$initRunabale$1$1(IUploadManager$initRunabale$1 iUploadManager$initRunabale$1) {
        this.this$0 = iUploadManager$initRunabale$1;
    }

    public void onProgress(int i) {
        this.this$0.this$0.getPopupWindowService().setUploadProgress((long) i, 1);
    }

    public void workOrdersuccess(@Nullable UploadTask uploadTask) {
        this.this$0.this$0.getPopupWindowService().setUploadProgress(100, 3);
        this.this$0.this$0.getPopupWindowService().hiddenUploadLoading();
        String str = null;
        if ((uploadTask != null ? uploadTask.getLogPaths() : null) == null || uploadTask.getLogPaths().size() <= 0) {
            WorkCodeInfoCallBack access$getWorkCodeInfoCallBack$p;
            if (TextUtils.isEmpty(uploadTask != null ? uploadTask.getVideoUrl() : null)) {
                if (uploadTask != null) {
                    UploadTask<String> images = uploadTask.getImages();
                    if (images != null) {
                        for (String str2 : images) {
                            access$getWorkCodeInfoCallBack$p = IUploadManager.access$getWorkCodeInfoCallBack$p(this.this$0.this$0);
                            if (access$getWorkCodeInfoCallBack$p != null) {
                                access$getWorkCodeInfoCallBack$p.getImgInfo(str2);
                            }
                        }
                    }
                }
                return;
            }
            access$getWorkCodeInfoCallBack$p = IUploadManager.access$getWorkCodeInfoCallBack$p(this.this$0.this$0);
            if (access$getWorkCodeInfoCallBack$p != null) {
                String videoUrl = uploadTask != null ? uploadTask.getVideoUrl() : null;
                if (uploadTask != null) {
                    str2 = uploadTask.getImgUrl();
                }
                access$getWorkCodeInfoCallBack$p.getVideoInfo(videoUrl, str2);
            }
            return;
        }
        ToastUtils.showShort("上传日志成功");
        if (uploadTask != null) {
            str2 = uploadTask.getLogNames();
        }
        uploadTask = IUploadManager.access$getWorkCodeInfoCallBack$p(this.this$0.this$0);
        if (uploadTask != null) {
            uploadTask.getUploadLogName(str2);
        }
    }

    public void onFail(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "code");
        this.this$0.this$0.getPopupWindowService().hiddenUploadLoading();
        IUploadManager.access$getUploadService$p(this.this$0.this$0).cancelUploadTask();
        IUploadManager.access$getUploadService$p(this.this$0.this$0).deleteAllTask();
        ToastUtils.showShort(str);
    }
}
