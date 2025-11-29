package com.seven.movie.uploadfilm.mvp.presenter;

import android.app.Activity;
import android.content.Intent;
import com.jess.arms.di.scope.ActivityScope;
import com.jess.arms.integration.AppManager;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.common.utils.StartActivityUtils;
import com.seven.movie.commonsdk.core.RouterHub.LittleVideoComponent;
import com.seven.movie.commonsdk.core.RouterHub.UploadComponent;
import com.seven.movie.commonservice.lvideo.service.LVideoModelService;
import com.seven.movie.commonservice.lvideo.service.UploadService;
import com.seven.movie.commonservice.utils.ARouterUtils;
import com.seven.movie.uploadfilm.mvp.contract.UploadTipsContract$Model;
import com.seven.movie.uploadfilm.mvp.contract.UploadTipsContract$View;
import com.seven.movie.uploadfilm.mvp.model.data.PicManager;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref.ObjectRef;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.simple.eventbus.Subscriber;

@ActivityScope
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0017\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0002\u0010\u0006J\u0006\u0010\r\u001a\u00020\u000eJ\u0012\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0016J\u0006\u0010\u0012\u001a\u00020\u0013J\b\u0010\u0014\u001a\u00020\u000eH\u0002J\u0010\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\u0013H\u0007J\u000e\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u0018\u001a\u00020\fR\u000e\u0010\u0007\u001a\u00020\bX.¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX.¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u000e¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/seven/movie/uploadfilm/mvp/presenter/UploadTipsPresenter;", "Lcom/seven/movie/common/base/HLWBasePresenter;", "Lcom/seven/movie/uploadfilm/mvp/contract/UploadTipsContract$Model;", "Lcom/seven/movie/uploadfilm/mvp/contract/UploadTipsContract$View;", "model", "rootView", "(Lcom/seven/movie/uploadfilm/mvp/contract/UploadTipsContract$Model;Lcom/seven/movie/uploadfilm/mvp/contract/UploadTipsContract$View;)V", "mLVideoModelService", "Lcom/seven/movie/commonservice/lvideo/service/LVideoModelService;", "uploadService", "Lcom/seven/movie/commonservice/lvideo/service/UploadService;", "url", "", "getUploadConfig", "", "init", "dataIntent", "Landroid/content/Intent;", "isCanUploadVideo", "", "queryUpLevelLimit", "refreshUploadCount", "refresh", "selectVideo", "durationConfig", "module_upload_film_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class UploadTipsPresenter extends HLWBasePresenter<UploadTipsContract$Model, UploadTipsContract$View> {
    private LVideoModelService mLVideoModelService;
    private UploadService uploadService;
    private String url = "";

    @Inject
    public UploadTipsPresenter(@NotNull UploadTipsContract$Model uploadTipsContract$Model, @NotNull UploadTipsContract$View uploadTipsContract$View) {
        Intrinsics.checkNotNullParameter(uploadTipsContract$Model, "model");
        Intrinsics.checkNotNullParameter(uploadTipsContract$View, "rootView");
        super(uploadTipsContract$Model, uploadTipsContract$View);
    }

    public void init(@Nullable Intent intent) {
        super.init(intent);
        intent = ARouterUtils.convertServiceForUri(LittleVideoComponent.LVIDEO_MODEL_SERVICE);
        Intrinsics.checkNotNullExpressionValue(intent, "ARouterUtils.convertServ…ent.LVIDEO_MODEL_SERVICE)");
        this.mLVideoModelService = (LVideoModelService) intent;
        intent = ARouterUtils.convertServiceForUri(UploadComponent.UPLOAD_SERVICE);
        Intrinsics.checkNotNullExpressionValue(intent, "ARouterUtils.convertServ…Component.UPLOAD_SERVICE)");
        this.uploadService = (UploadService) intent;
        queryUpLevelLimit();
    }

    public final void getUploadConfig() {
        if (StartActivityUtils.isLogin()) {
            UploadTipsContract$View uploadTipsContract$View = (UploadTipsContract$View) this.mRootView;
            if (uploadTipsContract$View != null) {
                uploadTipsContract$View.showLoadingView();
            }
            LVideoModelService lVideoModelService = this.mLVideoModelService;
            if (lVideoModelService == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mLVideoModelService");
            }
            lVideoModelService.getUploadConfig(composeNoLoading(), new UploadTipsPresenter$getUploadConfig$2(this));
        }
    }

    private final void queryUpLevelLimit() {
        LVideoModelService lVideoModelService = this.mLVideoModelService;
        if (lVideoModelService == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mLVideoModelService");
        }
        lVideoModelService.queryUpLevelLimit(composeNoLoading(), new UploadTipsPresenter$queryUpLevelLimit$1(this));
    }

    public final boolean isCanUploadVideo() {
        UploadService uploadService = this.uploadService;
        if (uploadService == null) {
            Intrinsics.throwUninitializedPropertyAccessException("uploadService");
        }
        if (uploadService.isUploadTask()) {
            return true;
        }
        UploadTipsContract$View uploadTipsContract$View = (UploadTipsContract$View) this.mRootView;
        if (uploadTipsContract$View != null) {
            uploadTipsContract$View.showMessage("您目前尚有视频正在上传，建议使用电脑上传或稍后再试");
        }
        return false;
    }

    public final void selectVideo(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "durationConfig");
        ObjectRef objectRef = new ObjectRef();
        AppManager appManager = AppManager.getAppManager();
        Intrinsics.checkNotNullExpressionValue(appManager, "AppManager.getAppManager()");
        objectRef.element = appManager.getTopActivity();
        PicManager.getInstance().initVideoSelectInfo((Activity) objectRef.element);
        PicManager.getInstance().setPicListener(new UploadTipsPresenter$selectVideo$1(this, objectRef, str));
    }

    @Subscriber(tag = "refresh_upload_count")
    public final void refreshUploadCount(boolean z) {
        queryUpLevelLimit();
    }
}
