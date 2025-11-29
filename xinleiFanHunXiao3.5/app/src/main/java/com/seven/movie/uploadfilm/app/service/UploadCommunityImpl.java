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
import com.seven.movie.commonservice.api.BaseRep;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.common.HBizService;
import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.commonservice.community.bean.PostContent;
import com.seven.movie.commonservice.community.service.CommunityModelService;
import com.seven.movie.commonservice.lvideo.service.DownloadCallBack;
import com.seven.movie.commonservice.lvideo.service.UploadCommunityService;
import com.seven.movie.commonservice.lvideo.service.UploadManagerService;
import com.seven.movie.commonservice.lvideo.service.UploadTask;
import com.seven.movie.commonservice.p071im.bean.LogInfo;
import com.seven.movie.commonservice.p071im.service.IMModelService;
import com.seven.movie.commonservice.uploadfile.bean.UploadMinioTokenp;
import com.seven.movie.commonservice.uploadfile.service.UploadMinioService;
import com.seven.movie.commonservice.user.bean.FeedBackNewq;
import com.seven.movie.commonservice.user.bean.UploadTokenFeedBackResponse;
import com.seven.movie.commonservice.user.service.UserModelService;
import com.seven.movie.uploadfilm.mvp.model.data.UploadDataHelper;
import io.reactivex.Observable;
import io.reactivex.ObservableTransformer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Consumer;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.simple.eventbus.EventBus;

@Route(name = "上传帖子", path = RouterHub.UploadComponent.UPLOAD_COMMUNITY_SERVICE)
@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b \b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0005¢\u0006\u0002\u0010\u0004J\b\u0010,\u001a\u00020-H\u0016J\b\u0010.\u001a\u00020-H\u0016J\b\u0010/\u001a\u00020-H\u0016J\u0006\u00100\u001a\u00020\u0003J\u000e\u00101\u001a\b\u0012\u0004\u0012\u00020(02H\u0016J\b\u00103\u001a\u00020!H\u0016J\u0006\u00104\u001a\u00020\u0011J\b\u00105\u001a\u00020\u0011H\u0016J\u0012\u00106\u001a\u00020-2\b\u00107\u001a\u0004\u0018\u000108H\u0016J\u0010\u00109\u001a\u00020-2\u0006\u0010:\u001a\u00020!H\u0016J\b\u0010;\u001a\u00020-H\u0016J\b\u0010<\u001a\u00020-H\u0002J\b\u0010=\u001a\u00020-H\u0002J\u0010\u0010>\u001a\u00020-2\u0006\u0010'\u001a\u00020(H\u0016J\u0010\u0010?\u001a\u00020-2\u0006\u0010@\u001a\u00020\u0003H\u0016J\u0010\u0010A\u001a\u00020-2\u0006\u0010'\u001a\u00020(H\u0016J\u0012\u0010B\u001a\u00020-2\b\u0010C\u001a\u0004\u0018\u000108H\u0016J\b\u0010D\u001a\u00020-H\u0002J\b\u0010E\u001a\u00020-H\u0002J\u0010\u0010F\u001a\u00020-2\u0006\u0010'\u001a\u00020(H\u0002J\u000e\u0010G\u001a\u00020-2\u0006\u0010'\u001a\u00020(J\u000e\u0010H\u001a\u00020-2\u0006\u0010'\u001a\u00020(J\u0010\u0010I\u001a\u00020-2\u0006\u0010'\u001a\u00020(H\u0002J\u0010\u0010J\u001a\u00020-2\u0006\u0010K\u001a\u00020!H\u0002J\u0012\u0010L\u001a\u00020-2\b\u0010C\u001a\u0004\u0018\u000108H\u0002J\u000e\u0010M\u001a\u00020-2\u0006\u0010'\u001a\u00020(J\u0010\u0010N\u001a\u00020-2\u0006\u0010'\u001a\u00020(H\u0002J\u0010\u0010O\u001a\u00020-2\u0006\u0010K\u001a\u00020!H\u0002J\u0012\u0010P\u001a\u00020-2\b\u0010Q\u001a\u0004\u0018\u000108H\u0002J\u0010\u0010R\u001a\u00020-2\u0006\u0010'\u001a\u00020(H\u0016J\u0010\u0010S\u001a\u00020-2\u0006\u0010'\u001a\u00020(H\u0002J\u0010\u0010T\u001a\u00020-2\u0006\u0010K\u001a\u00020!H\u0002J\u0012\u0010U\u001a\u00020-2\b\u0010C\u001a\u0004\u0018\u000108H\u0002J\u0010\u0010V\u001a\u00020-2\u0006\u0010'\u001a\u00020(H\u0002J\u0012\u0010W\u001a\u00020-2\b\u0010'\u001a\u0004\u0018\u00010(H\u0016R\u001b\u0010\u0005\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\bR\u001b\u0010\u000b\u001a\u00020\f8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u000f\u0010\n\u001a\u0004\b\r\u0010\u000eR\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00030\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\u0016\u001a\u00020\u00178BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001a\u0010\n\u001a\u0004\b\u0018\u0010\u0019R\u001b\u0010\u001b\u001a\u00020\u001c8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001f\u0010\n\u001a\u0004\b\u001d\u0010\u001eR\u000e\u0010 \u001a\u00020!X\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\"\u001a\u00020#8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b&\u0010\n\u001a\u0004\b$\u0010%R\u000e\u0010'\u001a\u00020(X\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010)\u001a\u00020\u001c8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b+\u0010\n\u001a\u0004\b*\u0010\u001e¨\u0006X"}, m104d2 = {"Lcom/seven/movie/uploadfilm/app/service/UploadCommunityImpl;", "Lcom/seven/movie/commonservice/common/HBizService;", "Lcom/seven/movie/commonservice/lvideo/service/UploadCommunityService;", "Lcom/seven/movie/commonservice/lvideo/service/DownloadCallBack;", "()V", "communityService", "Lcom/seven/movie/commonservice/community/service/CommunityModelService;", "getCommunityService", "()Lcom/seven/movie/commonservice/community/service/CommunityModelService;", "communityService$delegate", "Lkotlin/Lazy;", "imModelService", "Lcom/seven/movie/commonservice/im/service/IMModelService;", "getImModelService", "()Lcom/seven/movie/commonservice/im/service/IMModelService;", "imModelService$delegate", "isCancel", "", "mDownloadCallBackList", "Ljava/util/ArrayList;", "mHandler", "Landroid/os/Handler;", "mUploadManagerService", "Lcom/seven/movie/commonservice/lvideo/service/UploadManagerService;", "getMUploadManagerService", "()Lcom/seven/movie/commonservice/lvideo/service/UploadManagerService;", "mUploadManagerService$delegate", "mUserModelService", "Lcom/seven/movie/commonservice/user/service/UserModelService;", "getMUserModelService", "()Lcom/seven/movie/commonservice/user/service/UserModelService;", "mUserModelService$delegate", "oldPrgress", "", "uploadMinioService", "Lcom/seven/movie/commonservice/uploadfile/service/UploadMinioService;", "getUploadMinioService", "()Lcom/seven/movie/commonservice/uploadfile/service/UploadMinioService;", "uploadMinioService$delegate", "uploadTask", "Lcom/seven/movie/commonservice/lvideo/service/UploadTask;", "userModelService", "getUserModelService", "userModelService$delegate", "cancelUploadTask", "", "clearData", "deleteAllTask", "getDownloadCallBack", "getUploadTask", "", "getUploadTaskCount", "isDownloadCallBack", "isUploadTask", "onFail", "code", "", "onProgress", NotificationCompat.CATEGORY_PROGRESS, "removeCallBack", "requestCommunityVideo", "requestFeedBack", "resetUpload", "setListener", "downloadCallBack", "setUploadTask", "success", "videoUrl", "uploadApplyMovieComplete", "uploadComCommunityPostComplete", "uploadCommunityComplete", "uploadCommunityImages", "uploadCommunityVideo", "uploadFeedbackComplete", "uploadImageProgress", "mProgress", "uploadImagesSuccess", "uploadLog", "uploadLogComplete", "uploadLogProgress", "uploadLogSuccess", "logPath", "uploadVideo", "uploadVideoComplete", "uploadVideoProgress", "uploadVideoSuccess", "uploadWorkOrderComplete", "workOrdersuccess", "module_upload_film_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes5.dex */
public final class UploadCommunityImpl extends HBizService implements UploadCommunityService, DownloadCallBack {
    private final Lazy communityService$delegate;
    @NotNull
    private final Lazy imModelService$delegate;
    private boolean isCancel;
    private final Lazy mUploadManagerService$delegate;
    private final Lazy mUserModelService$delegate;
    private int oldPrgress;
    private final Lazy uploadMinioService$delegate;
    private final Lazy userModelService$delegate;
    private final ArrayList<DownloadCallBack> mDownloadCallBackList = new ArrayList<>();
    private UploadTask uploadTask = new UploadTask();
    private final Handler mHandler = new Handler();

    private final CommunityModelService getCommunityService() {
        return (CommunityModelService) this.communityService$delegate.getValue();
    }

    private final UploadManagerService getMUploadManagerService() {
        return (UploadManagerService) this.mUploadManagerService$delegate.getValue();
    }

    private final UserModelService getMUserModelService() {
        return (UserModelService) this.mUserModelService$delegate.getValue();
    }

    private final UploadMinioService getUploadMinioService() {
        return (UploadMinioService) this.uploadMinioService$delegate.getValue();
    }

    private final UserModelService getUserModelService() {
        return (UserModelService) this.userModelService$delegate.getValue();
    }

    @NotNull
    public final IMModelService getImModelService() {
        return (IMModelService) this.imModelService$delegate.getValue();
    }

    @Override // com.seven.movie.commonservice.lvideo.service.DownloadCallBack
    public void workOrdersuccess(@Nullable UploadTask uploadTask) {
    }

    public UploadCommunityImpl() {
        Lazy lazy;
        Lazy lazy2;
        Lazy lazy3;
        Lazy lazy4;
        Lazy lazy5;
        Lazy lazy6;
        lazy = LazyKt__LazyJVMKt.lazy(UploadCommunityImpl$uploadMinioService$2.INSTANCE);
        this.uploadMinioService$delegate = lazy;
        lazy2 = LazyKt__LazyJVMKt.lazy(UploadCommunityImpl$mUploadManagerService$2.INSTANCE);
        this.mUploadManagerService$delegate = lazy2;
        lazy3 = LazyKt__LazyJVMKt.lazy(UploadCommunityImpl$userModelService$2.INSTANCE);
        this.userModelService$delegate = lazy3;
        lazy4 = LazyKt__LazyJVMKt.lazy(UploadCommunityImpl$communityService$2.INSTANCE);
        this.communityService$delegate = lazy4;
        lazy5 = LazyKt__LazyJVMKt.lazy(UploadCommunityImpl$mUserModelService$2.INSTANCE);
        this.mUserModelService$delegate = lazy5;
        lazy6 = LazyKt__LazyJVMKt.lazy(UploadCommunityImpl$imModelService$2.INSTANCE);
        this.imModelService$delegate = lazy6;
    }

    @Override // com.seven.movie.commonservice.lvideo.service.UploadCommunityService
    public void setListener(@NotNull DownloadCallBack downloadCallBack) {
        Intrinsics.checkNotNullParameter(downloadCallBack, "downloadCallBack");
        removeCallBack();
        this.mDownloadCallBackList.add(downloadCallBack);
    }

    @Override // com.seven.movie.commonservice.lvideo.service.UploadCommunityService
    public void uploadVideo(@NotNull UploadTask uploadTask) {
        Intrinsics.checkNotNullParameter(uploadTask, "uploadTask");
        this.isCancel = false;
        this.uploadTask = uploadTask;
        if (uploadTask.getFromType() == 102) {
            requestCommunityVideo();
        } else {
            requestFeedBack();
        }
    }

    private final void requestCommunityVideo() {
        UploadMinioService uploadMinioService = getUploadMinioService();
        ObservableTransformer<BaseRep<UploadMinioTokenp>, BaseRep<UploadMinioTokenp>> composeNewIO = composeNewIO();
        Intrinsics.checkNotNullExpressionValue(composeNewIO, "composeNewIO<BaseRep<UploadMinioTokenp>>()");
        uploadMinioService.getPostsUploadMinioToken(composeNewIO, new NetModelCallback<UploadMinioTokenp>() { // from class: com.seven.movie.uploadfilm.app.service.UploadCommunityImpl$requestCommunityVideo$1
            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* synthetic */ void onError(Throwable th) {
                NetModelCallback.CC.$default$onError(this, th);
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* synthetic */ void onFail(String str, String str2) {
                NetModelCallback.CC.$default$onFail(this, str, str2);
            }

            public void onSuccess(@NotNull UploadMinioTokenp data) {
                UploadTask uploadTask;
                UploadTask uploadTask2;
                UploadTask uploadTask3;
                UploadTask uploadTask4;
                Intrinsics.checkNotNullParameter(data, "data");
                uploadTask = UploadCommunityImpl.this.uploadTask;
                if (uploadTask.isCommunityVideo()) {
                    UploadCommunityImpl uploadCommunityImpl = UploadCommunityImpl.this;
                    uploadTask4 = uploadCommunityImpl.uploadTask;
                    uploadCommunityImpl.uploadCommunityVideo(uploadTask4);
                    return;
                }
                uploadTask2 = UploadCommunityImpl.this.uploadTask;
                if (uploadTask2.isCommunityImages()) {
                    UploadCommunityImpl uploadCommunityImpl2 = UploadCommunityImpl.this;
                    uploadTask3 = uploadCommunityImpl2.uploadTask;
                    uploadCommunityImpl2.uploadCommunityImages(uploadTask3);
                }
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public void onFail(@NotNull String code) {
                UploadTask uploadTask;
                UploadTask uploadTask2;
                Intrinsics.checkNotNullParameter(code, "code");
                if (!UploadCommunityImpl.this.isUploadTask()) {
                    uploadTask = UploadCommunityImpl.this.uploadTask;
                    uploadTask.setStatus(3);
                    UploadCommunityImpl uploadCommunityImpl = UploadCommunityImpl.this;
                    uploadTask2 = uploadCommunityImpl.uploadTask;
                    uploadCommunityImpl.setUploadTask(uploadTask2);
                    if (UploadCommunityImpl.this.isDownloadCallBack()) {
                        UploadCommunityImpl.this.getDownloadCallBack().onFail(code);
                    }
                }
            }
        });
    }

    private final void requestFeedBack() {
        getUserModelService().getFeedbackUploadToken(composeNewIO(), new NetModelCallback<UploadTokenFeedBackResponse>() { // from class: com.seven.movie.uploadfilm.app.service.UploadCommunityImpl$requestFeedBack$1
            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* synthetic */ void onError(Throwable th) {
                NetModelCallback.CC.$default$onError(this, th);
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* synthetic */ void onFail(String str, String str2) {
                NetModelCallback.CC.$default$onFail(this, str, str2);
            }

            public void onSuccess(@Nullable UploadTokenFeedBackResponse uploadTokenFeedBackResponse) {
                UploadTask uploadTask;
                UploadTask uploadTask2;
                UploadTask uploadTask3;
                UploadTask uploadTask4;
                UploadTask uploadTask5;
                UploadTask uploadTask6;
                uploadTask = UploadCommunityImpl.this.uploadTask;
                if (uploadTask.getFromType() == 106) {
                    UploadCommunityImpl uploadCommunityImpl = UploadCommunityImpl.this;
                    uploadTask6 = uploadCommunityImpl.uploadTask;
                    uploadCommunityImpl.uploadLog(uploadTask6);
                    return;
                }
                uploadTask2 = UploadCommunityImpl.this.uploadTask;
                if (uploadTask2.isCommunityVideo()) {
                    UploadCommunityImpl uploadCommunityImpl2 = UploadCommunityImpl.this;
                    uploadTask5 = uploadCommunityImpl2.uploadTask;
                    uploadCommunityImpl2.uploadCommunityVideo(uploadTask5);
                    return;
                }
                uploadTask3 = UploadCommunityImpl.this.uploadTask;
                if (uploadTask3.isCommunityImages()) {
                    UploadCommunityImpl uploadCommunityImpl3 = UploadCommunityImpl.this;
                    uploadTask4 = uploadCommunityImpl3.uploadTask;
                    uploadCommunityImpl3.uploadCommunityImages(uploadTask4);
                }
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public void onFail(@Nullable String str) {
                UploadTask uploadTask;
                UploadTask uploadTask2;
                if (!UploadCommunityImpl.this.isUploadTask()) {
                    uploadTask = UploadCommunityImpl.this.uploadTask;
                    uploadTask.setStatus(3);
                    UploadCommunityImpl uploadCommunityImpl = UploadCommunityImpl.this;
                    uploadTask2 = uploadCommunityImpl.uploadTask;
                    uploadCommunityImpl.setUploadTask(uploadTask2);
                    if (UploadCommunityImpl.this.isDownloadCallBack()) {
                        UploadCommunityImpl.this.getDownloadCallBack().onFail(str);
                    }
                }
            }
        });
    }

    public final void uploadLog(@NotNull UploadTask uploadTask) {
        Intrinsics.checkNotNullParameter(uploadTask, "uploadTask");
        String poll = uploadTask.getLocalLogPaths().poll();
        if (!TextUtils.isEmpty(poll)) {
            getMUploadManagerService().uploadVideo(poll, uploadTask.getType(), uploadTask.getFromType(), this);
        } else {
            uploadLogComplete(uploadTask);
        }
    }

    public final void uploadCommunityVideo(@NotNull UploadTask uploadTask) {
        Intrinsics.checkNotNullParameter(uploadTask, "uploadTask");
        if (uploadTask.isUploadCompelete()) {
            uploadVideoComplete(uploadTask);
        } else if (!TextUtils.isEmpty(uploadTask.getVideoUrl())) {
            getMUploadManagerService().uploadVideo(uploadTask.getImgLocalUrl(), uploadTask.getType(), uploadTask.getFromType(), this);
        } else {
            getMUploadManagerService().uploadVideo(uploadTask.getVideoLocalUrl(), uploadTask.getType(), uploadTask.getFromType(), this);
        }
    }

    public final void uploadCommunityImages(@NotNull UploadTask uploadTask) {
        Intrinsics.checkNotNullParameter(uploadTask, "uploadTask");
        if (uploadTask.isUploadImagesComplete()) {
            uploadVideoComplete(uploadTask);
            return;
        }
        getMUploadManagerService().uploadVideo(uploadTask.uploadImageUrl(), uploadTask.getType(), uploadTask.getFromType(), this);
    }

    @Override // com.seven.movie.commonservice.lvideo.service.DownloadCallBack
    public void success(@Nullable String str) {
        if (!this.isCancel) {
            if (this.uploadTask.getFromType() == 106) {
                uploadLogSuccess(str);
            } else if (this.uploadTask.isCommunityVideo()) {
                uploadVideoSuccess(str);
            } else if (this.uploadTask.isCommunityImages()) {
                uploadImagesSuccess(str);
            }
        }
    }

    @Override // com.seven.movie.commonservice.lvideo.service.DownloadCallBack
    public void onProgress(int i) {
        if (this.uploadTask.isCommunityVideo()) {
            uploadVideoProgress(i);
        } else if (this.uploadTask.isCommunityImages()) {
            uploadImageProgress(i);
        } else if (this.uploadTask.isLogPath()) {
            uploadLogProgress(i);
        }
    }

    @Override // com.seven.movie.commonservice.lvideo.service.DownloadCallBack
    public void onFail(@Nullable final String str) {
        this.mHandler.postDelayed(new Runnable() { // from class: com.seven.movie.uploadfilm.app.service.UploadCommunityImpl$onFail$1
            @Override // java.lang.Runnable
            public final void run() {
                UploadTask uploadTask;
                UploadTask uploadTask2;
                if (!UploadCommunityImpl.this.isUploadTask()) {
                    uploadTask = UploadCommunityImpl.this.uploadTask;
                    uploadTask.setStatus(3);
                    UploadCommunityImpl uploadCommunityImpl = UploadCommunityImpl.this;
                    uploadTask2 = uploadCommunityImpl.uploadTask;
                    uploadCommunityImpl.setUploadTask(uploadTask2);
                    if (UploadCommunityImpl.this.isDownloadCallBack()) {
                        DownloadCallBack downloadCallBack = UploadCommunityImpl.this.getDownloadCallBack();
                        downloadCallBack.onFail("上传失败，请检查网络或重新上传 错误码：A" + str);
                    }
                }
            }
        }, 100L);
    }

    private final void uploadVideoSuccess(String str) {
        if (!this.uploadTask.isUploadVideoComplete()) {
            this.uploadTask.setVideoUrl(str);
            setUploadTask(this.uploadTask);
            uploadCommunityVideo(this.uploadTask);
        } else if (this.uploadTask.isUploadVideoComplete()) {
            this.uploadTask.setImgUrl(str);
            setUploadTask(this.uploadTask);
            uploadCommunityVideo(this.uploadTask);
        }
    }

    private final void uploadImagesSuccess(String str) {
        this.uploadTask.getImages().add(str);
        if (this.uploadTask.isUploadImagesComplete()) {
            setUploadTask(this.uploadTask);
            uploadVideoComplete(this.uploadTask);
            return;
        }
        setUploadTask(this.uploadTask);
        getMUploadManagerService().uploadVideo(this.uploadTask.uploadImageUrl(), this.uploadTask.getType(), this.uploadTask.getFromType(), this);
    }

    private final void uploadLogSuccess(String str) {
        this.uploadTask.getLogPaths().add(str);
        setUploadTask(this.uploadTask);
        uploadLog(this.uploadTask);
    }

    private final void uploadVideoProgress(final int i) {
        this.mHandler.post(new Runnable() { // from class: com.seven.movie.uploadfilm.app.service.UploadCommunityImpl$uploadVideoProgress$1
            @Override // java.lang.Runnable
            public final void run() {
                UploadTask uploadTask;
                UploadTask uploadTask2;
                int i2;
                int i3;
                UploadTask uploadTask3;
                int i4;
                int i5;
                UploadTask uploadTask4;
                UploadTask uploadTask5;
                if (!UploadCommunityImpl.this.isUploadTask()) {
                    uploadTask = UploadCommunityImpl.this.uploadTask;
                    if (uploadTask.getStatus() != 2) {
                        uploadTask4 = UploadCommunityImpl.this.uploadTask;
                        uploadTask4.setStatus(2);
                        UploadCommunityImpl uploadCommunityImpl = UploadCommunityImpl.this;
                        uploadTask5 = uploadCommunityImpl.uploadTask;
                        uploadCommunityImpl.setUploadTask(uploadTask5);
                    }
                    uploadTask2 = UploadCommunityImpl.this.uploadTask;
                    if (!uploadTask2.isUploadVideoComplete()) {
                        double d = i;
                        Double.isNaN(d);
                        i2 = (int) (d * 0.95d);
                    } else {
                        double d2 = i;
                        Double.isNaN(d2);
                        i2 = ((int) (d2 * 0.05d)) + 95;
                    }
                    i3 = UploadCommunityImpl.this.oldPrgress;
                    if (i2 > i3) {
                        UploadCommunityImpl.this.oldPrgress = i2;
                        SessionManager sessionManager = SessionManager.getDefault();
                        uploadTask3 = UploadCommunityImpl.this.uploadTask;
                        String emptyString = StringUtils.emptyString(uploadTask3.getVideoLocalUrl());
                        i4 = UploadCommunityImpl.this.oldPrgress;
                        sessionManager.putCommonCache(emptyString, i4);
                        if (UploadCommunityImpl.this.isDownloadCallBack()) {
                            DownloadCallBack downloadCallBack = UploadCommunityImpl.this.getDownloadCallBack();
                            i5 = UploadCommunityImpl.this.oldPrgress;
                            downloadCallBack.onProgress(i5);
                        }
                    }
                }
            }
        });
    }

    private final void uploadImageProgress(final int i) {
        this.mHandler.post(new Runnable() { // from class: com.seven.movie.uploadfilm.app.service.UploadCommunityImpl$uploadImageProgress$1
            @Override // java.lang.Runnable
            public final void run() {
                UploadTask uploadTask;
                UploadTask uploadTask2;
                UploadTask uploadTask3;
                int i2;
                UploadTask uploadTask4;
                int i3;
                int i4;
                UploadTask uploadTask5;
                UploadTask uploadTask6;
                if (!UploadCommunityImpl.this.isUploadTask()) {
                    uploadTask = UploadCommunityImpl.this.uploadTask;
                    if (uploadTask.getStatus() != 2) {
                        uploadTask5 = UploadCommunityImpl.this.uploadTask;
                        uploadTask5.setStatus(2);
                        UploadCommunityImpl uploadCommunityImpl = UploadCommunityImpl.this;
                        uploadTask6 = uploadCommunityImpl.uploadTask;
                        uploadCommunityImpl.setUploadTask(uploadTask6);
                    }
                    uploadTask2 = UploadCommunityImpl.this.uploadTask;
                    float currentDownloadProgress = uploadTask2.getCurrentDownloadProgress();
                    uploadTask3 = UploadCommunityImpl.this.uploadTask;
                    int averageProgress = (int) (currentDownloadProgress + (i * uploadTask3.getAverageProgress()));
                    i2 = UploadCommunityImpl.this.oldPrgress;
                    if (averageProgress > i2) {
                        UploadCommunityImpl.this.oldPrgress = averageProgress;
                        SessionManager sessionManager = SessionManager.getDefault();
                        uploadTask4 = UploadCommunityImpl.this.uploadTask;
                        String emptyString = StringUtils.emptyString(uploadTask4.getUploadCacheKey());
                        i3 = UploadCommunityImpl.this.oldPrgress;
                        sessionManager.putCommonCache(emptyString, i3);
                        if (UploadCommunityImpl.this.isDownloadCallBack()) {
                            DownloadCallBack downloadCallBack = UploadCommunityImpl.this.getDownloadCallBack();
                            i4 = UploadCommunityImpl.this.oldPrgress;
                            downloadCallBack.onProgress(i4);
                        }
                    }
                }
            }
        });
    }

    private final void uploadLogProgress(final int i) {
        this.mHandler.post(new Runnable() { // from class: com.seven.movie.uploadfilm.app.service.UploadCommunityImpl$uploadLogProgress$1
            @Override // java.lang.Runnable
            public final void run() {
                UploadTask uploadTask;
                int i2;
                UploadTask uploadTask2;
                int i3;
                int i4;
                UploadTask uploadTask3;
                UploadTask uploadTask4;
                int i5 = i;
                if (!UploadCommunityImpl.this.isUploadTask()) {
                    uploadTask = UploadCommunityImpl.this.uploadTask;
                    if (uploadTask.getStatus() != 2) {
                        uploadTask3 = UploadCommunityImpl.this.uploadTask;
                        uploadTask3.setStatus(2);
                        UploadCommunityImpl uploadCommunityImpl = UploadCommunityImpl.this;
                        uploadTask4 = uploadCommunityImpl.uploadTask;
                        uploadCommunityImpl.setUploadTask(uploadTask4);
                    }
                    i2 = UploadCommunityImpl.this.oldPrgress;
                    if (i5 > i2) {
                        UploadCommunityImpl.this.oldPrgress = i5;
                        SessionManager sessionManager = SessionManager.getDefault();
                        uploadTask2 = UploadCommunityImpl.this.uploadTask;
                        String emptyString = StringUtils.emptyString(uploadTask2.getUploadCacheKey());
                        i3 = UploadCommunityImpl.this.oldPrgress;
                        sessionManager.putCommonCache(emptyString, i3);
                        if (UploadCommunityImpl.this.isDownloadCallBack()) {
                            DownloadCallBack downloadCallBack = UploadCommunityImpl.this.getDownloadCallBack();
                            i4 = UploadCommunityImpl.this.oldPrgress;
                            downloadCallBack.onProgress(i4);
                        }
                    }
                }
            }
        });
    }

    private final void uploadVideoComplete(UploadTask uploadTask) {
        if (uploadTask.getFromType() == 102) {
            uploadCommunityComplete(uploadTask);
        } else if (uploadTask.getFromType() == 104) {
            uploadFeedbackComplete(uploadTask);
        } else if (uploadTask.getFromType() == 105) {
            uploadWorkOrderComplete(uploadTask);
        } else if (uploadTask.getFromType() == 106) {
            uploadLogComplete(uploadTask);
        }
    }

    private final void uploadCommunityComplete(UploadTask uploadTask) {
        if (uploadTask.getType() == 3) {
            uploadComCommunityPostComplete();
        } else if (uploadTask.getType() == 6) {
            uploadApplyMovieComplete();
        }
    }

    private final void uploadComCommunityPostComplete() {
        if (!this.isCancel) {
            PostContent postContent = new PostContent();
            postContent.setCoverImg(this.uploadTask.getImgUrl());
            postContent.setDimension(this.uploadTask.getDimension());
            postContent.setDuration(this.uploadTask.getDuration());
            postContent.setImgs(this.uploadTask.getImages());
            String title = this.uploadTask.getTitle();
            Intrinsics.checkNotNullExpressionValue(title, "uploadTask.title");
            postContent.setPostsContent(title);
            postContent.setRotate(this.uploadTask.getRotate());
            postContent.setSize(this.uploadTask.getTotalSize());
            String sn = this.uploadTask.getSn();
            Intrinsics.checkNotNullExpressionValue(sn, "uploadTask.sn");
            postContent.setSn(sn);
            List<Integer> tagIds = this.uploadTask.getTagIds();
            Intrinsics.checkNotNullExpressionValue(tagIds, "uploadTask.tagIds");
            postContent.setTagIds(tagIds);
            postContent.setVodPath(this.uploadTask.getVideoUrl());
            CommunityModelService communityService = getCommunityService();
            ObservableTransformer<BaseRep<Integer>, BaseRep<Integer>> composeNewIO = composeNewIO();
            Intrinsics.checkNotNullExpressionValue(composeNewIO, "composeNewIO()");
            communityService.postSaveOrUpdate(composeNewIO, new NetModelCallback<Integer>() { // from class: com.seven.movie.uploadfilm.app.service.UploadCommunityImpl$uploadComCommunityPostComplete$2
                @Override // com.seven.movie.commonservice.common.NetModelCallback
                public /* synthetic */ void onError(Throwable th) {
                    NetModelCallback.CC.$default$onError(this, th);
                }

                @Override // com.seven.movie.commonservice.common.NetModelCallback
                public /* synthetic */ void onFail(String str, String str2) {
                    NetModelCallback.CC.$default$onFail(this, str, str2);
                }

                public void onSuccess(@Nullable Integer num) {
                    UploadTask uploadTask;
                    if (UploadCommunityImpl.this.isDownloadCallBack()) {
                        UploadCommunityImpl.this.getDownloadCallBack().success("");
                    } else {
                        ToastUtils.showShort("上传成功");
                    }
                    SessionManager sessionManager = SessionManager.getDefault();
                    uploadTask = UploadCommunityImpl.this.uploadTask;
                    sessionManager.clearCommonKey(StringUtils.emptyString(uploadTask.getUploadCacheKey()));
                    UploadCommunityImpl.this.deleteAllTask();
                    VideoPathUtils.deleteAllVideoAndImage();
                    UploadCommunityImpl.this.oldPrgress = 0;
                }

                @Override // com.seven.movie.commonservice.common.NetModelCallback
                public void onFail(@Nullable String str) {
                    UploadTask uploadTask;
                    UploadTask uploadTask2;
                    if (!UploadCommunityImpl.this.isUploadTask()) {
                        uploadTask = UploadCommunityImpl.this.uploadTask;
                        uploadTask.setStatus(3);
                        UploadCommunityImpl uploadCommunityImpl = UploadCommunityImpl.this;
                        uploadTask2 = uploadCommunityImpl.uploadTask;
                        uploadCommunityImpl.setUploadTask(uploadTask2);
                        if (UploadCommunityImpl.this.isDownloadCallBack()) {
                            UploadCommunityImpl.this.getDownloadCallBack().onFail(str);
                        }
                    }
                }
            }, postContent);
        }
    }

    private final void uploadApplyMovieComplete() {
        if (!this.isCancel) {
            PostContent postContent = new PostContent();
            postContent.setCoverImg(this.uploadTask.getImgUrl());
            postContent.setDimension(this.uploadTask.getDimension());
            postContent.setDuration(this.uploadTask.getDuration());
            postContent.setImgs(this.uploadTask.getImages());
            String title = this.uploadTask.getTitle();
            Intrinsics.checkNotNullExpressionValue(title, "uploadTask.title");
            postContent.setAskContent(title);
            postContent.setRotate(this.uploadTask.getRotate());
            postContent.setSize(this.uploadTask.getTotalSize());
            postContent.setVodPath(this.uploadTask.getVideoUrl());
            postContent.setBounty(this.uploadTask.getBounty());
            postContent.setEndDay(this.uploadTask.getEndDay());
            CommunityModelService communityService = getCommunityService();
            ObservableTransformer<BaseRep<Integer>, BaseRep<Integer>> composeNewIO = composeNewIO();
            Intrinsics.checkNotNullExpressionValue(composeNewIO, "composeNewIO()");
            communityService.askSaveOrUpdate(composeNewIO, new NetModelCallback<Integer>() { // from class: com.seven.movie.uploadfilm.app.service.UploadCommunityImpl$uploadApplyMovieComplete$2
                @Override // com.seven.movie.commonservice.common.NetModelCallback
                public /* synthetic */ void onError(Throwable th) {
                    NetModelCallback.CC.$default$onError(this, th);
                }

                @Override // com.seven.movie.commonservice.common.NetModelCallback
                public /* synthetic */ void onFail(String str, String str2) {
                    NetModelCallback.CC.$default$onFail(this, str, str2);
                }

                public void onSuccess(@Nullable Integer num) {
                    UploadTask uploadTask;
                    if (UploadCommunityImpl.this.isDownloadCallBack()) {
                        UploadCommunityImpl.this.getDownloadCallBack().success("");
                    } else {
                        ToastUtils.showShort("上传成功");
                    }
                    SessionManager sessionManager = SessionManager.getDefault();
                    uploadTask = UploadCommunityImpl.this.uploadTask;
                    sessionManager.clearCommonKey(StringUtils.emptyString(uploadTask.getUploadCacheKey()));
                    EventBus.getDefault().post(true, EventBusHub.REFRESH_BALANCE);
                    UploadCommunityImpl.this.deleteAllTask();
                    VideoPathUtils.deleteAllVideoAndImage();
                    UploadCommunityImpl.this.oldPrgress = 0;
                }

                @Override // com.seven.movie.commonservice.common.NetModelCallback
                public void onFail(@Nullable String str) {
                    UploadTask uploadTask;
                    UploadTask uploadTask2;
                    if (!UploadCommunityImpl.this.isUploadTask()) {
                        uploadTask = UploadCommunityImpl.this.uploadTask;
                        uploadTask.setStatus(3);
                        UploadCommunityImpl uploadCommunityImpl = UploadCommunityImpl.this;
                        uploadTask2 = uploadCommunityImpl.uploadTask;
                        uploadCommunityImpl.setUploadTask(uploadTask2);
                        if (UploadCommunityImpl.this.isDownloadCallBack()) {
                            UploadCommunityImpl.this.getDownloadCallBack().onFail(str);
                        }
                    }
                }
            }, postContent);
        }
    }

    private final void uploadFeedbackComplete(final UploadTask uploadTask) {
        if (!this.isCancel) {
            FeedBackNewq feedBackNewq = new FeedBackNewq();
            feedBackNewq.setQuestionDesc(uploadTask.getFeedbackContent());
            feedBackNewq.setImgs(uploadTask.getImages());
            feedBackNewq.setRotate(uploadTask.getRotate());
            feedBackNewq.setVodPath(uploadTask.getVideoUrl());
            feedBackNewq.setDimension(uploadTask.getDimension());
            feedBackNewq.setDuration(uploadTask.getDuration());
            feedBackNewq.setSize(uploadTask.getTotalSize());
            feedBackNewq.setQaCfId(uploadTask.getQaCfId());
            feedBackNewq.setQaId(uploadTask.getQaId());
            feedBackNewq.setObjId(uploadTask.getObjId());
            feedBackNewq.setCoverPath(uploadTask.getImgUrl());
            feedBackNewq.setPlayFlag(uploadTask.getPlayFlag());
            feedBackNewq.setVodName(uploadTask.getFilmName());
            if (!TextUtils.isEmpty(uploadTask.getClientFailReason())) {
                feedBackNewq.setClientFailReason(uploadTask.getClientFailReason());
            }
            getMUserModelService().save(composeNewIO(), new NetModelCallback<String>() { // from class: com.seven.movie.uploadfilm.app.service.UploadCommunityImpl$uploadFeedbackComplete$2
                @Override // com.seven.movie.commonservice.common.NetModelCallback
                public /* synthetic */ void onError(Throwable th) {
                    NetModelCallback.CC.$default$onError(this, th);
                }

                @Override // com.seven.movie.commonservice.common.NetModelCallback
                public /* synthetic */ void onFail(String str, String str2) {
                    NetModelCallback.CC.$default$onFail(this, str, str2);
                }

                public void onSuccess(@Nullable String str) {
                    if (UploadCommunityImpl.this.isDownloadCallBack()) {
                        UploadCommunityImpl.this.getDownloadCallBack().success(str);
                    }
                    SessionManager.getDefault().clearCommonKey(StringUtils.emptyString(uploadTask.getUploadCacheKey()));
                    UploadCommunityImpl.this.deleteAllTask();
                    UploadCommunityImpl.this.oldPrgress = 0;
                }

                @Override // com.seven.movie.commonservice.common.NetModelCallback
                public void onFail(@Nullable String str) {
                    if (!UploadCommunityImpl.this.isUploadTask()) {
                        uploadTask.setStatus(3);
                        UploadCommunityImpl.this.setUploadTask(uploadTask);
                        if (UploadCommunityImpl.this.isDownloadCallBack()) {
                            UploadCommunityImpl.this.getDownloadCallBack().onFail(str);
                        }
                    }
                }
            }, feedBackNewq);
        }
    }

    private final void uploadWorkOrderComplete(final UploadTask uploadTask) {
        if (!this.isCancel) {
            Observable.just("").observeOn(AndroidSchedulers.mainThread()).subscribe(new Consumer<String>() { // from class: com.seven.movie.uploadfilm.app.service.UploadCommunityImpl$uploadWorkOrderComplete$1
                public final void accept(String str) {
                    if (UploadCommunityImpl.this.isDownloadCallBack()) {
                        UploadCommunityImpl.this.getDownloadCallBack().workOrdersuccess(uploadTask);
                    }
                    SessionManager.getDefault().clearCommonKey(StringUtils.emptyString(uploadTask.getUploadCacheKey()));
                    UploadCommunityImpl.this.deleteAllTask();
                    UploadCommunityImpl.this.oldPrgress = 0;
                }
            }, UploadCommunityImpl$uploadWorkOrderComplete$2.INSTANCE);
        }
    }

    private final void uploadLogComplete(final UploadTask uploadTask) {
        if (!this.isCancel) {
            ArrayList<LogInfo> list = uploadTask.getLogInfo();
            IMModelService imModelService = getImModelService();
            NetModelCallback<Boolean> uploadCommunityImpl$uploadLogComplete$1 = new NetModelCallback<Boolean>() { // from class: com.seven.movie.uploadfilm.app.service.UploadCommunityImpl$uploadLogComplete$1
                @Override // com.seven.movie.commonservice.common.NetModelCallback
                public /* synthetic */ void onError(Throwable th) {
                    NetModelCallback.CC.$default$onError(this, th);
                }

                @Override // com.seven.movie.commonservice.common.NetModelCallback
                public /* synthetic */ void onFail(String str, String str2) {
                    NetModelCallback.CC.$default$onFail(this, str, str2);
                }

                public void onSuccess(@Nullable Boolean bool) {
                    if (UploadCommunityImpl.this.isDownloadCallBack()) {
                        UploadCommunityImpl.this.getDownloadCallBack().workOrdersuccess(uploadTask);
                    } else {
                        ToastUtils.showShort("上传日志成功");
                    }
                    SessionManager.getDefault().clearCommonKey(StringUtils.emptyString(uploadTask.getUploadCacheKey()));
                    UploadCommunityImpl.this.deleteAllTask();
                    UploadCommunityImpl.this.oldPrgress = 0;
                }

                @Override // com.seven.movie.commonservice.common.NetModelCallback
                public void onFail(@Nullable String str) {
                    if (!UploadCommunityImpl.this.isUploadTask()) {
                        uploadTask.setStatus(3);
                        UploadCommunityImpl.this.setUploadTask(uploadTask);
                        if (UploadCommunityImpl.this.isDownloadCallBack()) {
                            UploadCommunityImpl.this.getDownloadCallBack().onFail(str);
                        }
                    }
                }
            };
            Intrinsics.checkNotNullExpressionValue(list, "list");
            imModelService.saveUserLog(uploadCommunityImpl$uploadLogComplete$1, list);
        }
    }

    @Override // com.seven.movie.commonservice.lvideo.service.UploadCommunityService
    public void resetUpload(@NotNull UploadTask uploadTask) {
        Intrinsics.checkNotNullParameter(uploadTask, "uploadTask");
        uploadVideo(uploadTask);
    }

    @Override // com.seven.movie.commonservice.lvideo.service.UploadCommunityService
    public void setUploadTask(@NotNull UploadTask uploadTask) {
        Intrinsics.checkNotNullParameter(uploadTask, "uploadTask");
        UploadDataHelper.setUploadData(uploadTask);
    }

    @Override // com.seven.movie.commonservice.lvideo.service.UploadCommunityService
    public void deleteAllTask() {
        UploadDataHelper.deleteAllData();
    }

    @Override // com.seven.movie.commonservice.lvideo.service.UploadCommunityService
    public boolean isUploadTask() {
        List<UploadTask> uploadData = UploadDataHelper.getUploadData();
        return uploadData == null || uploadData.size() == 0;
    }

    @Override // com.seven.movie.commonservice.lvideo.service.UploadCommunityService
    @NotNull
    public List<UploadTask> getUploadTask() {
        List<UploadTask> uploadData = UploadDataHelper.getUploadData();
        Intrinsics.checkNotNullExpressionValue(uploadData, "UploadDataHelper.getUploadData()");
        return uploadData;
    }

    @Override // com.seven.movie.commonservice.lvideo.service.UploadCommunityService
    public int getUploadTaskCount() {
        List<UploadTask> uploadData = UploadDataHelper.getUploadData();
        if (uploadData == null || uploadData.size() == 0) {
            return 0;
        }
        return uploadData.size();
    }

    @Override // com.seven.movie.commonservice.lvideo.service.UploadCommunityService
    public void cancelUploadTask() {
        this.isCancel = true;
        this.oldPrgress = 0;
        UploadTask uploadTask = this.uploadTask;
        if (uploadTask != null && !TextUtils.isEmpty(uploadTask.getVideoLocalUrl())) {
            SessionManager.getDefault().clearCommonKey(StringUtils.emptyString(this.uploadTask.getUploadCacheKey()));
        }
        removeCallBack();
        getMUploadManagerService().cancelUpload();
    }

    @Override // com.seven.movie.commonservice.lvideo.service.UploadCommunityService
    public void removeCallBack() {
        this.mDownloadCallBackList.clear();
    }

    @Override // com.seven.movie.commonservice.lvideo.service.UploadCommunityService
    public void clearData() {
        getMUploadManagerService().clearData();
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
