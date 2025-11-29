package com.seven.movie.uploadfilm.app.service;

import android.os.Handler;
import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.common.use.util.StringUtils;
import com.common.use.util.ToastUtils;
import com.seven.movie.commonres.utils.VideoPathUtils;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.common.HBizService;
import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.commonservice.lvideo.bean.UploadAppServiceRequest;
import com.seven.movie.commonservice.lvideo.bean.UploadTokenConfigResponse;
import com.seven.movie.commonservice.lvideo.service.DownloadCallBack;
import com.seven.movie.commonservice.lvideo.service.LVideoModelService;
import com.seven.movie.commonservice.lvideo.service.UploadManagerService;
import com.seven.movie.commonservice.lvideo.service.UploadTask;
import com.seven.movie.commonservice.lvideo.service.UploadVideoNewService;
import com.seven.movie.uploadfilm.mvp.model.data.UploadDataHelper;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.simple.eventbus.EventBus;

@Route(name = "视频上传逻辑", path = RouterHub.UploadComponent.UPLOAD_VIDEO_SERVICE)
@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\r\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0005¢\u0006\u0002\u0010\u0004J\b\u0010\u0019\u001a\u00020\u001aH\u0016J\b\u0010\u001b\u001a\u00020\u001aH\u0016J\b\u0010\u001c\u001a\u00020\u001aH\u0016J\u0006\u0010\u001d\u001a\u00020\u0003J\u000e\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00180\u001fH\u0016J\b\u0010 \u001a\u00020\u0015H\u0016J\u0006\u0010!\u001a\u00020\"J\b\u0010#\u001a\u00020\"H\u0016J\u0012\u0010$\u001a\u00020\u001a2\b\u0010%\u001a\u0004\u0018\u00010&H\u0016J\u0010\u0010'\u001a\u00020\u001a2\u0006\u0010(\u001a\u00020\u0015H\u0016J\b\u0010)\u001a\u00020\u001aH\u0016J\u0010\u0010*\u001a\u00020\u001a2\u0006\u0010\u0017\u001a\u00020\u0018H\u0016J\u0010\u0010+\u001a\u00020\u001a2\u0006\u0010,\u001a\u00020\u0003H\u0016J\u0010\u0010-\u001a\u00020\u001a2\u0006\u0010\u0017\u001a\u00020\u0018H\u0016J\u0012\u0010.\u001a\u00020\u001a2\b\u0010/\u001a\u0004\u0018\u00010&H\u0016J\u0010\u00100\u001a\u00020\u001a2\u0006\u0010\u0017\u001a\u00020\u0018H\u0016J\u000e\u00101\u001a\u00020\u001a2\u0006\u0010\u0017\u001a\u00020\u0018J\u0012\u00102\u001a\u00020\u001a2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0016R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\t\u001a\u00020\n8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000b\u0010\fR\u001b\u0010\u000f\u001a\u00020\u00108FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010\u000e\u001a\u0004\b\u0011\u0010\u0012R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u000e¢\u0006\u0002\n\u0000¨\u00063"}, m104d2 = {"Lcom/seven/movie/uploadfilm/app/service/UploadVideoServiceImpl;", "Lcom/seven/movie/commonservice/common/HBizService;", "Lcom/seven/movie/commonservice/lvideo/service/UploadVideoNewService;", "Lcom/seven/movie/commonservice/lvideo/service/DownloadCallBack;", "()V", "mDownloadCallBackList", "Ljava/util/ArrayList;", "mHandler", "Landroid/os/Handler;", "mLVideoModelService", "Lcom/seven/movie/commonservice/lvideo/service/LVideoModelService;", "getMLVideoModelService", "()Lcom/seven/movie/commonservice/lvideo/service/LVideoModelService;", "mLVideoModelService$delegate", "Lkotlin/Lazy;", "mUploadManagerService", "Lcom/seven/movie/commonservice/lvideo/service/UploadManagerService;", "getMUploadManagerService", "()Lcom/seven/movie/commonservice/lvideo/service/UploadManagerService;", "mUploadManagerService$delegate", "oldPrgress", "", "status", "uploadTask", "Lcom/seven/movie/commonservice/lvideo/service/UploadTask;", "cancelUploadTask", "", "clearData", "deleteAllTask", "getDownloadCallBack", "getUploadTask", "", "getUploadTaskCount", "isDownloadCallBack", "", "isUploadTask", "onFail", "code", "", "onProgress", NotificationCompat.CATEGORY_PROGRESS, "removeCallBack", "resetUpload", "setListener", "downloadCallBack", "setUploadTask", "success", "videoUrl", "uploadVideo", "uploadVideoComplete", "workOrdersuccess", "module_upload_film_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes5.dex */
public final class UploadVideoServiceImpl extends HBizService implements UploadVideoNewService, DownloadCallBack {
    @NotNull
    private final Lazy mLVideoModelService$delegate;
    @NotNull
    private final Lazy mUploadManagerService$delegate;
    private int oldPrgress;
    private int status;
    private UploadTask uploadTask = new UploadTask();
    private final Handler mHandler = new Handler();
    private final ArrayList<DownloadCallBack> mDownloadCallBackList = new ArrayList<>();

    @NotNull
    public final LVideoModelService getMLVideoModelService() {
        return (LVideoModelService) this.mLVideoModelService$delegate.getValue();
    }

    @NotNull
    public final UploadManagerService getMUploadManagerService() {
        return (UploadManagerService) this.mUploadManagerService$delegate.getValue();
    }

    @Override // com.seven.movie.commonservice.lvideo.service.DownloadCallBack
    public void workOrdersuccess(@Nullable UploadTask uploadTask) {
    }

    public UploadVideoServiceImpl() {
        Lazy lazy;
        Lazy lazy2;
        lazy = LazyKt__LazyJVMKt.lazy(UploadVideoServiceImpl$mUploadManagerService$2.INSTANCE);
        this.mUploadManagerService$delegate = lazy;
        lazy2 = LazyKt__LazyJVMKt.lazy(UploadVideoServiceImpl$mLVideoModelService$2.INSTANCE);
        this.mLVideoModelService$delegate = lazy2;
    }

    @Override // com.seven.movie.commonservice.lvideo.service.UploadVideoNewService
    public void setListener(@NotNull DownloadCallBack downloadCallBack) {
        Intrinsics.checkNotNullParameter(downloadCallBack, "downloadCallBack");
        removeCallBack();
        this.mDownloadCallBackList.add(downloadCallBack);
    }

    @Override // com.seven.movie.commonservice.lvideo.service.UploadVideoNewService
    public void uploadVideo(@NotNull final UploadTask uploadTask) {
        Intrinsics.checkNotNullParameter(uploadTask, "uploadTask");
        this.uploadTask = uploadTask;
        getMLVideoModelService().getUploadToken(composeNewIO(), new NetModelCallback<UploadTokenConfigResponse>() { // from class: com.seven.movie.uploadfilm.app.service.UploadVideoServiceImpl$uploadVideo$1
            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* synthetic */ void onError(Throwable th) {
                NetModelCallback.CC.$default$onError(this, th);
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* synthetic */ void onFail(String str, String str2) {
                NetModelCallback.CC.$default$onFail(this, str, str2);
            }

            public void onSuccess(@NotNull UploadTokenConfigResponse data) {
                Intrinsics.checkNotNullParameter(data, "data");
                if (!TextUtils.isEmpty(uploadTask.getVideoUrl()) && !TextUtils.isEmpty(uploadTask.getImgUrl())) {
                    UploadVideoServiceImpl.this.uploadVideoComplete(uploadTask);
                } else if (!TextUtils.isEmpty(uploadTask.getVideoUrl())) {
                    UploadVideoServiceImpl.this.status = 2;
                    UploadVideoServiceImpl.this.getMUploadManagerService().uploadVideo(uploadTask.getImgLocalUrl(), uploadTask.getType(), 101, UploadVideoServiceImpl.this);
                } else {
                    UploadVideoServiceImpl.this.status = 1;
                    UploadVideoServiceImpl.this.getMUploadManagerService().uploadVideo(uploadTask.getVideoLocalUrl(), uploadTask.getType(), 101, UploadVideoServiceImpl.this);
                }
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public void onFail(@NotNull String code) {
                Intrinsics.checkNotNullParameter(code, "code");
                if (!UploadVideoServiceImpl.this.isUploadTask()) {
                    uploadTask.setStatus(3);
                    UploadVideoServiceImpl.this.setUploadTask(uploadTask);
                    if (UploadVideoServiceImpl.this.isDownloadCallBack()) {
                        UploadVideoServiceImpl.this.getDownloadCallBack().onFail(code);
                    }
                }
            }
        });
    }

    @Override // com.seven.movie.commonservice.lvideo.service.UploadVideoNewService
    public void resetUpload(@NotNull UploadTask uploadTask) {
        Intrinsics.checkNotNullParameter(uploadTask, "uploadTask");
        uploadVideo(uploadTask);
    }

    @Override // com.seven.movie.commonservice.lvideo.service.UploadVideoNewService
    public void setUploadTask(@NotNull UploadTask uploadTask) {
        Intrinsics.checkNotNullParameter(uploadTask, "uploadTask");
        UploadDataHelper.setUploadData(uploadTask);
    }

    @Override // com.seven.movie.commonservice.lvideo.service.UploadVideoNewService
    public void deleteAllTask() {
        UploadDataHelper.deleteAllData();
    }

    @Override // com.seven.movie.commonservice.lvideo.service.UploadVideoNewService
    public boolean isUploadTask() {
        List<UploadTask> uploadData = UploadDataHelper.getUploadData();
        return uploadData == null || uploadData.size() == 0;
    }

    @Override // com.seven.movie.commonservice.lvideo.service.UploadVideoNewService
    @NotNull
    public List<UploadTask> getUploadTask() {
        List<UploadTask> uploadData = UploadDataHelper.getUploadData();
        Intrinsics.checkNotNullExpressionValue(uploadData, "UploadDataHelper.getUploadData()");
        return uploadData;
    }

    @Override // com.seven.movie.commonservice.lvideo.service.UploadVideoNewService
    public int getUploadTaskCount() {
        List<UploadTask> uploadData = UploadDataHelper.getUploadData();
        if (uploadData == null || uploadData.size() == 0) {
            return 0;
        }
        return uploadData.size();
    }

    @Override // com.seven.movie.commonservice.lvideo.service.UploadVideoNewService
    public void cancelUploadTask() {
        this.oldPrgress = 0;
        UploadTask uploadTask = this.uploadTask;
        if (uploadTask != null && !TextUtils.isEmpty(uploadTask.getVideoLocalUrl())) {
            SessionManager.getDefault().clearCommonKey(StringUtils.emptyString(this.uploadTask.getUploadCacheKey()));
        }
        removeCallBack();
        getMUploadManagerService().cancelUpload();
    }

    @Override // com.seven.movie.commonservice.lvideo.service.UploadVideoNewService
    public void removeCallBack() {
        this.mDownloadCallBackList.clear();
    }

    @Override // com.seven.movie.commonservice.lvideo.service.UploadVideoNewService
    public void clearData() {
        getMUploadManagerService().clearData();
    }

    @Override // com.seven.movie.commonservice.lvideo.service.DownloadCallBack
    public void success(@Nullable String str) {
        int i = this.status;
        if (i == 1) {
            this.uploadTask.setVideoUrl(str);
            setUploadTask(this.uploadTask);
            this.status = 2;
            getMUploadManagerService().uploadVideo(this.uploadTask.getImgLocalUrl(), this.uploadTask.getType(), this.uploadTask.getFromType(), this);
        } else if (i == 2) {
            this.uploadTask.setImgUrl(str);
            setUploadTask(this.uploadTask);
            uploadVideoComplete(this.uploadTask);
        }
    }

    @Override // com.seven.movie.commonservice.lvideo.service.DownloadCallBack
    public void onProgress(final int i) {
        this.mHandler.post(new Runnable() { // from class: com.seven.movie.uploadfilm.app.service.UploadVideoServiceImpl$onProgress$1
            @Override // java.lang.Runnable
            public final void run() {
                UploadTask uploadTask;
                int i2;
                int i3;
                UploadTask uploadTask2;
                int i4;
                int i5;
                int i6;
                UploadTask uploadTask3;
                UploadTask uploadTask4;
                int i7 = i;
                if (!UploadVideoServiceImpl.this.isUploadTask()) {
                    uploadTask = UploadVideoServiceImpl.this.uploadTask;
                    if (uploadTask.getStatus() != 2) {
                        uploadTask3 = UploadVideoServiceImpl.this.uploadTask;
                        uploadTask3.setStatus(2);
                        UploadVideoServiceImpl uploadVideoServiceImpl = UploadVideoServiceImpl.this;
                        uploadTask4 = uploadVideoServiceImpl.uploadTask;
                        uploadVideoServiceImpl.setUploadTask(uploadTask4);
                    }
                    i2 = UploadVideoServiceImpl.this.status;
                    if (i2 == 1) {
                        double d = i;
                        Double.isNaN(d);
                        i7 = (int) (d * 0.95d);
                    } else {
                        i6 = UploadVideoServiceImpl.this.status;
                        if (i6 == 2) {
                            double d2 = i;
                            Double.isNaN(d2);
                            i7 = ((int) (d2 * 0.05d)) + 95;
                        }
                    }
                    i3 = UploadVideoServiceImpl.this.oldPrgress;
                    if (i7 > i3) {
                        UploadVideoServiceImpl.this.oldPrgress = i7;
                        SessionManager sessionManager = SessionManager.getDefault();
                        uploadTask2 = UploadVideoServiceImpl.this.uploadTask;
                        String emptyString = StringUtils.emptyString(uploadTask2.getUploadCacheKey());
                        i4 = UploadVideoServiceImpl.this.oldPrgress;
                        sessionManager.putCommonCache(emptyString, i4);
                        if (UploadVideoServiceImpl.this.isDownloadCallBack()) {
                            DownloadCallBack downloadCallBack = UploadVideoServiceImpl.this.getDownloadCallBack();
                            i5 = UploadVideoServiceImpl.this.oldPrgress;
                            downloadCallBack.onProgress(i5);
                        }
                    }
                }
            }
        });
    }

    @Override // com.seven.movie.commonservice.lvideo.service.DownloadCallBack
    public void onFail(@Nullable final String str) {
        this.mHandler.postDelayed(new Runnable() { // from class: com.seven.movie.uploadfilm.app.service.UploadVideoServiceImpl$onFail$1
            @Override // java.lang.Runnable
            public final void run() {
                UploadTask uploadTask;
                UploadTask uploadTask2;
                if (!UploadVideoServiceImpl.this.isUploadTask()) {
                    uploadTask = UploadVideoServiceImpl.this.uploadTask;
                    uploadTask.setStatus(3);
                    UploadVideoServiceImpl uploadVideoServiceImpl = UploadVideoServiceImpl.this;
                    uploadTask2 = uploadVideoServiceImpl.uploadTask;
                    uploadVideoServiceImpl.setUploadTask(uploadTask2);
                    if (UploadVideoServiceImpl.this.isDownloadCallBack()) {
                        DownloadCallBack downloadCallBack = UploadVideoServiceImpl.this.getDownloadCallBack();
                        downloadCallBack.onFail("上传失败，请检查网络或重新上传 错误码：A" + str);
                    }
                }
            }
        }, 100L);
    }

    public final void uploadVideoComplete(@NotNull final UploadTask uploadTask) {
        Intrinsics.checkNotNullParameter(uploadTask, "uploadTask");
        UploadAppServiceRequest uploadAppServiceRequest = new UploadAppServiceRequest();
        uploadAppServiceRequest.setCanDownload(uploadTask.isCanDownload());
        uploadAppServiceRequest.setCoverAddr(uploadTask.getImgUrl());
        uploadAppServiceRequest.setDimension(uploadTask.getDimension());
        uploadAppServiceRequest.setPlayAddr(uploadTask.getVideoUrl());
        uploadAppServiceRequest.setSize((int) uploadTask.getTotalSize());
        uploadAppServiceRequest.setTitle(uploadTask.getTitle());
        uploadAppServiceRequest.setTranscode(uploadTask.getTranscode());
        if (uploadTask.isLongVideo()) {
            uploadAppServiceRequest.setVodTypeList(uploadTask.getVodTypeLongList());
        } else {
            uploadAppServiceRequest.setVodTagNames(uploadTask.getTags());
        }
        uploadAppServiceRequest.setPrice(uploadTask.getPrice());
        uploadAppServiceRequest.setRotate(uploadTask.getRotate());
        uploadAppServiceRequest.setDuration(uploadTask.getDuration());
        uploadAppServiceRequest.setVodTable(uploadTask.getVodTable());
        uploadAppServiceRequest.setFreeTime(uploadTask.getFreeTime());
        getMLVideoModelService().uploadVideo(composeNewIO(), new NetModelCallback<Object>() { // from class: com.seven.movie.uploadfilm.app.service.UploadVideoServiceImpl$uploadVideoComplete$1
            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* synthetic */ void onError(Throwable th) {
                NetModelCallback.CC.$default$onError(this, th);
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* synthetic */ void onFail(String str, String str2) {
                NetModelCallback.CC.$default$onFail(this, str, str2);
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public void onSuccess(@Nullable Object obj) {
                if (UploadVideoServiceImpl.this.isDownloadCallBack()) {
                    UploadVideoServiceImpl.this.getDownloadCallBack().success("");
                } else {
                    ToastUtils.showShort("上传成功");
                }
                SessionManager.getDefault().clearCommonKey(StringUtils.emptyString(uploadTask.getUploadCacheKey()));
                UploadVideoServiceImpl.this.deleteAllTask();
                VideoPathUtils.deleteAllVideoAndImage();
                UploadVideoServiceImpl.this.oldPrgress = 0;
                EventBus.getDefault().post(true, EventBusHub.REFRESH_UPLOAD_COUNT);
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public void onFail(@NotNull String code) {
                Intrinsics.checkNotNullParameter(code, "code");
                if (!UploadVideoServiceImpl.this.isUploadTask()) {
                    uploadTask.setStatus(3);
                    UploadVideoServiceImpl.this.setUploadTask(uploadTask);
                    if (UploadVideoServiceImpl.this.isDownloadCallBack()) {
                        UploadVideoServiceImpl.this.getDownloadCallBack().onFail(code);
                    }
                }
            }
        }, uploadAppServiceRequest);
    }

    public final boolean isDownloadCallBack() {
        return this.mDownloadCallBackList.size() > 0;
    }

    @NotNull
    public final DownloadCallBack getDownloadCallBack() {
        DownloadCallBack downloadCallBack = this.mDownloadCallBackList.get(0);
        Intrinsics.checkNotNullExpressionValue(downloadCallBack, "mDownloadCallBackList[0]");
        return downloadCallBack;
    }
}
