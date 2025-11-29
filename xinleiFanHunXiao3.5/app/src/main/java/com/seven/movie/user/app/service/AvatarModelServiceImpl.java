package com.seven.movie.user.app.service;

import android.app.Activity;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.common.use.util.ToastUtils;
import com.jess.arms.integration.AppManager;
import com.seven.movie.commonres.widget.dialog.JumpDialog;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.api.BaseRep;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.common.HBizService;
import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.commonservice.lvideo.service.DownloadCallBack;
import com.seven.movie.commonservice.lvideo.service.SelectPicCallBack;
import com.seven.movie.commonservice.lvideo.service.SelectPicService;
import com.seven.movie.commonservice.lvideo.service.UploadManagerService;
import com.seven.movie.commonservice.lvideo.service.UploadTask;
import com.seven.movie.commonservice.uploadfile.bean.UploadMinioTokenp;
import com.seven.movie.commonservice.uploadfile.service.UploadMinioService;
import com.seven.movie.commonservice.user.bean.UploadTokenFeedBackResponse;
import com.seven.movie.commonservice.user.listener.AvatarListener;
import com.seven.movie.commonservice.user.service.AvatarServiceBizService;
import com.seven.movie.commonservice.user.service.UserModelService;
import io.reactivex.ObservableTransformer;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Route(name = "头像上传", path = RouterHub.USER_AVATAR_SERVICE_MODEL_SERVICEIMPL)
@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0005¢\u0006\u0002\u0010\u0003J\u0010\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001cH\u0002J \u0010\u001d\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u001fH\u0002J\u0010\u0010!\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001cH\u0016J\b\u0010\"\u001a\u00020\u001aH\u0002J\u0010\u0010#\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001cH\u0016J(\u0010$\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020(H\u0002J\u0018\u0010*\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010%\u001a\u00020&H\u0016R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u001b\u0010\n\u001a\u00020\u000b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\t\u001a\u0004\b\f\u0010\rR\u001b\u0010\u000f\u001a\u00020\u00108BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010\t\u001a\u0004\b\u0011\u0010\u0012R\u001b\u0010\u0014\u001a\u00020\u00158BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0018\u0010\t\u001a\u0004\b\u0016\u0010\u0017¨\u0006+"}, m104d2 = {"Lcom/seven/movie/user/app/service/AvatarModelServiceImpl;", "Lcom/seven/movie/commonservice/common/HBizService;", "Lcom/seven/movie/commonservice/user/service/AvatarServiceBizService;", "()V", "mUploadManagerService", "Lcom/seven/movie/commonservice/lvideo/service/UploadManagerService;", "getMUploadManagerService", "()Lcom/seven/movie/commonservice/lvideo/service/UploadManagerService;", "mUploadManagerService$delegate", "Lkotlin/Lazy;", "mUploadMinioService", "Lcom/seven/movie/commonservice/uploadfile/service/UploadMinioService;", "getMUploadMinioService", "()Lcom/seven/movie/commonservice/uploadfile/service/UploadMinioService;", "mUploadMinioService$delegate", "selectPicService", "Lcom/seven/movie/commonservice/lvideo/service/SelectPicService;", "getSelectPicService", "()Lcom/seven/movie/commonservice/lvideo/service/SelectPicService;", "selectPicService$delegate", "userModelService", "Lcom/seven/movie/commonservice/user/service/UserModelService;", "getUserModelService", "()Lcom/seven/movie/commonservice/user/service/UserModelService;", "userModelService$delegate", "getAvatarConfigInfo", "", "avatarListener", "Lcom/seven/movie/commonservice/user/listener/AvatarListener;", "selectAvatar", "isCrop", "", "showCamera", "selectRechargeRecord", "showVipDialog", "uploadAvatarIcon", "uploadPic", "path", "", "videoType", "", "fromType", "uploadRechargePic", "module_user_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes6.dex */
public final class AvatarModelServiceImpl extends HBizService implements AvatarServiceBizService {
    private final Lazy mUploadManagerService$delegate;
    private final Lazy mUploadMinioService$delegate;
    private final Lazy selectPicService$delegate;
    private final Lazy userModelService$delegate;

    private final UploadManagerService getMUploadManagerService() {
        return (UploadManagerService) this.mUploadManagerService$delegate.getValue();
    }

    private final UploadMinioService getMUploadMinioService() {
        return (UploadMinioService) this.mUploadMinioService$delegate.getValue();
    }

    private final SelectPicService getSelectPicService() {
        return (SelectPicService) this.selectPicService$delegate.getValue();
    }

    private final UserModelService getUserModelService() {
        return (UserModelService) this.userModelService$delegate.getValue();
    }

    public AvatarModelServiceImpl() {
        Lazy lazy;
        Lazy lazy2;
        Lazy lazy3;
        Lazy lazy4;
        lazy = LazyKt__LazyJVMKt.lazy(AvatarModelServiceImpl$mUploadMinioService$2.INSTANCE);
        this.mUploadMinioService$delegate = lazy;
        lazy2 = LazyKt__LazyJVMKt.lazy(AvatarModelServiceImpl$selectPicService$2.INSTANCE);
        this.selectPicService$delegate = lazy2;
        lazy3 = LazyKt__LazyJVMKt.lazy(AvatarModelServiceImpl$mUploadManagerService$2.INSTANCE);
        this.mUploadManagerService$delegate = lazy3;
        lazy4 = LazyKt__LazyJVMKt.lazy(AvatarModelServiceImpl$userModelService$2.INSTANCE);
        this.userModelService$delegate = lazy4;
    }

    @Override // com.seven.movie.commonservice.user.service.AvatarServiceBizService
    public void uploadAvatarIcon(@NotNull AvatarListener avatarListener) {
        Intrinsics.checkNotNullParameter(avatarListener, "avatarListener");
        SessionManager sessionManager = SessionManager.getDefault();
        Intrinsics.checkNotNullExpressionValue(sessionManager, "MMKVSessionManager.getDefault()");
        if (!sessionManager.isSVIPUP()) {
            showVipDialog();
        } else {
            getAvatarConfigInfo(avatarListener);
        }
    }

    @Override // com.seven.movie.commonservice.user.service.AvatarServiceBizService
    public void selectRechargeRecord(@NotNull AvatarListener avatarListener) {
        Intrinsics.checkNotNullParameter(avatarListener, "avatarListener");
        selectAvatar(avatarListener, false, true);
    }

    private final void showVipDialog() {
        AppManager appManager = AppManager.getAppManager();
        Intrinsics.checkNotNullExpressionValue(appManager, "AppManager.getAppManager()");
        Activity topActivity = appManager.getTopActivity();
        JumpDialog jumpDialog = topActivity != null ? new JumpDialog(topActivity) : null;
        if (jumpDialog != null) {
            jumpDialog.setTtitle("权限不足");
        }
        if (jumpDialog != null) {
            jumpDialog.setContent("成为【超级VIP】即可上传头像");
        }
        if (jumpDialog != null) {
            jumpDialog.setLeftText("取消");
        }
        if (jumpDialog != null) {
            jumpDialog.setRightText("去购买");
        }
        if (jumpDialog != null) {
            jumpDialog.show();
        }
        if (jumpDialog != null) {
            jumpDialog.onConfirmClickListener(AvatarModelServiceImpl$showVipDialog$1.INSTANCE);
        }
    }

    private final void getAvatarConfigInfo(AvatarListener avatarListener) {
        UploadMinioService mUploadMinioService = getMUploadMinioService();
        ObservableTransformer<BaseRep<UploadMinioTokenp>, BaseRep<UploadMinioTokenp>> composeNewIO = composeNewIO();
        Intrinsics.checkNotNullExpressionValue(composeNewIO, "composeNewIO<BaseRep<UploadMinioTokenp>>()");
        mUploadMinioService.getPostsUploadMinioToken(composeNewIO, new AvatarModelServiceImpl$getAvatarConfigInfo$1(this, avatarListener));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void selectAvatar(final AvatarListener avatarListener, boolean z, boolean z2) {
        getSelectPicService().selectPic(Boolean.valueOf(z), z2, new SelectPicCallBack() { // from class: com.seven.movie.user.app.service.AvatarModelServiceImpl$selectAvatar$1
            @Override // com.seven.movie.commonservice.lvideo.service.SelectPicCallBack
            public void cancel() {
            }

            @Override // com.seven.movie.commonservice.lvideo.service.SelectPicCallBack
            public void getPicPath(@Nullable String str) {
                AvatarListener avatarListener2 = AvatarListener.this;
                if (str == null) {
                    str = "";
                }
                avatarListener2.getAvatarPath(str);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void uploadPic(final AvatarListener avatarListener, String str, int i, int i2) {
        getMUploadManagerService().uploadVideo(str, i, i2, new DownloadCallBack() { // from class: com.seven.movie.user.app.service.AvatarModelServiceImpl$uploadPic$1
            @Override // com.seven.movie.commonservice.lvideo.service.DownloadCallBack
            public void onProgress(int i3) {
            }

            @Override // com.seven.movie.commonservice.lvideo.service.DownloadCallBack
            public void workOrdersuccess(@Nullable UploadTask uploadTask) {
            }

            @Override // com.seven.movie.commonservice.lvideo.service.DownloadCallBack
            public void success(@NotNull String videoUrl) {
                Intrinsics.checkNotNullParameter(videoUrl, "videoUrl");
                AvatarListener.this.getAvatarPath(videoUrl);
            }

            @Override // com.seven.movie.commonservice.lvideo.service.DownloadCallBack
            public void onFail(@NotNull String code) {
                Intrinsics.checkNotNullParameter(code, "code");
                AvatarListener.this.onFail(code);
                ToastUtils.showShort(code);
            }
        });
    }

    @Override // com.seven.movie.commonservice.user.service.AvatarServiceBizService
    public void uploadRechargePic(@NotNull final AvatarListener avatarListener, @NotNull final String path) {
        Intrinsics.checkNotNullParameter(avatarListener, "avatarListener");
        Intrinsics.checkNotNullParameter(path, "path");
        getUserModelService().getFeedbackUploadToken(composeNewIO(), new NetModelCallback<UploadTokenFeedBackResponse>() { // from class: com.seven.movie.user.app.service.AvatarModelServiceImpl$uploadRechargePic$1
            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* synthetic */ void onError(Throwable th) {
                NetModelCallback.CC.$default$onError(this, th);
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* synthetic */ void onFail(String str, String str2) {
                NetModelCallback.CC.$default$onFail(this, str, str2);
            }

            public void onSuccess(@Nullable UploadTokenFeedBackResponse uploadTokenFeedBackResponse) {
                AvatarModelServiceImpl.this.uploadPic(avatarListener, path, 5, 104);
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public void onFail(@Nullable String str) {
                AvatarListener avatarListener2 = avatarListener;
                if (str == null) {
                    str = "";
                }
                avatarListener2.onFail(str);
            }
        });
    }
}
