package com.seven.movie.uploadfilm.mvp.presenter;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import com.alipay.sdk.widget.C1065j;
import com.jess.arms.integration.AppManager;
import com.jess.arms.p047di.scope.ActivityScope;
import com.luck.picture.lib.config.PictureMimeType;
import com.luck.picture.lib.entity.LocalMedia;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.common.utils.StartActivityUtils;
import com.seven.movie.commonres.utils.FileUtil;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.commonservice.lvideo.bean.UpLevelLimit;
import com.seven.movie.commonservice.lvideo.bean.UploadInfoConfig;
import com.seven.movie.commonservice.lvideo.service.LVideoModelService;
import com.seven.movie.commonservice.lvideo.service.UploadService;
import com.seven.movie.commonservice.utils.ARouterUtils;
import com.seven.movie.uploadfilm.mvp.contract.UploadTipsContract;
import com.seven.movie.uploadfilm.mvp.model.data.PicManager;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.simple.eventbus.Subscriber;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0017\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0002\u0010\u0006J\u0006\u0010\r\u001a\u00020\u000eJ\u0012\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0016J\u0006\u0010\u0012\u001a\u00020\u0013J\b\u0010\u0014\u001a\u00020\u000eH\u0002J\u0010\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\u0013H\u0007J\u000e\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u0018\u001a\u00020\fR\u000e\u0010\u0007\u001a\u00020\bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0019"}, m104d2 = {"Lcom/seven/movie/uploadfilm/mvp/presenter/UploadTipsPresenter;", "Lcom/seven/movie/common/base/HLWBasePresenter;", "Lcom/seven/movie/uploadfilm/mvp/contract/UploadTipsContract$Model;", "Lcom/seven/movie/uploadfilm/mvp/contract/UploadTipsContract$View;", "model", "rootView", "(Lcom/seven/movie/uploadfilm/mvp/contract/UploadTipsContract$Model;Lcom/seven/movie/uploadfilm/mvp/contract/UploadTipsContract$View;)V", "mLVideoModelService", "Lcom/seven/movie/commonservice/lvideo/service/LVideoModelService;", "uploadService", "Lcom/seven/movie/commonservice/lvideo/service/UploadService;", "url", "", "getUploadConfig", "", "init", "dataIntent", "Landroid/content/Intent;", "isCanUploadVideo", "", "queryUpLevelLimit", "refreshUploadCount", C1065j.f703l, "selectVideo", "durationConfig", "module_upload_film_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
@ActivityScope
/* loaded from: classes.dex */
public final class UploadTipsPresenter extends HLWBasePresenter<UploadTipsContract.Model, UploadTipsContract.View> {
    private LVideoModelService mLVideoModelService;
    private UploadService uploadService;
    private String url = "";

    public static final /* synthetic */ UploadTipsContract.View access$getMRootView$p(UploadTipsPresenter uploadTipsPresenter) {
        return (UploadTipsContract.View) uploadTipsPresenter.mRootView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public UploadTipsPresenter(@NotNull UploadTipsContract.Model model, @NotNull UploadTipsContract.View rootView) {
        super(model, rootView);
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(rootView, "rootView");
    }

    @Override // com.seven.movie.common.base.HLWBasePresenter, com.jess.arms.mvp.BasePresenter, com.jess.arms.mvp.IPresenter
    public void init(@Nullable Intent intent) {
        super.init(intent);
        Object convertServiceForUri = ARouterUtils.convertServiceForUri(RouterHub.LittleVideoComponent.LVIDEO_MODEL_SERVICE);
        Intrinsics.checkNotNullExpressionValue(convertServiceForUri, "ARouterUtils.convertServ…ent.LVIDEO_MODEL_SERVICE)");
        this.mLVideoModelService = (LVideoModelService) convertServiceForUri;
        Object convertServiceForUri2 = ARouterUtils.convertServiceForUri(RouterHub.UploadComponent.UPLOAD_SERVICE);
        Intrinsics.checkNotNullExpressionValue(convertServiceForUri2, "ARouterUtils.convertServ…Component.UPLOAD_SERVICE)");
        this.uploadService = (UploadService) convertServiceForUri2;
        queryUpLevelLimit();
    }

    public final void getUploadConfig() {
        if (StartActivityUtils.isLogin()) {
            UploadTipsContract.View view = (UploadTipsContract.View) this.mRootView;
            if (view != null) {
                view.showLoadingView();
            }
            LVideoModelService lVideoModelService = this.mLVideoModelService;
            if (lVideoModelService == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mLVideoModelService");
            }
            lVideoModelService.getUploadConfig(composeNoLoading(), new NetModelCallback<UploadInfoConfig>() { // from class: com.seven.movie.uploadfilm.mvp.presenter.UploadTipsPresenter$getUploadConfig$2
                @Override // com.seven.movie.commonservice.common.NetModelCallback
                public /* synthetic */ void onError(Throwable th) {
                    NetModelCallback.CC.$default$onError(this, th);
                }

                @Override // com.seven.movie.commonservice.common.NetModelCallback
                public /* synthetic */ void onFail(String str, String str2) {
                    NetModelCallback.CC.$default$onFail(this, str, str2);
                }

                public void onSuccess(@NotNull UploadInfoConfig data) {
                    Intrinsics.checkNotNullParameter(data, "data");
                    UploadTipsPresenter uploadTipsPresenter = UploadTipsPresenter.this;
                    String videoTrialDuration = data.getVideoTrialDuration();
                    Intrinsics.checkNotNullExpressionValue(videoTrialDuration, "data.videoTrialDuration");
                    uploadTipsPresenter.selectVideo(videoTrialDuration);
                    UploadTipsContract.View access$getMRootView$p = UploadTipsPresenter.access$getMRootView$p(UploadTipsPresenter.this);
                    if (access$getMRootView$p != null) {
                        access$getMRootView$p.hiddenLoading();
                    }
                }

                @Override // com.seven.movie.commonservice.common.NetModelCallback
                public void onFail(@NotNull String code) {
                    Intrinsics.checkNotNullParameter(code, "code");
                    UploadTipsContract.View access$getMRootView$p = UploadTipsPresenter.access$getMRootView$p(UploadTipsPresenter.this);
                    if (access$getMRootView$p != null) {
                        access$getMRootView$p.hiddenLoading();
                    }
                }
            });
        }
    }

    private final void queryUpLevelLimit() {
        LVideoModelService lVideoModelService = this.mLVideoModelService;
        if (lVideoModelService == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mLVideoModelService");
        }
        lVideoModelService.queryUpLevelLimit(composeNoLoading(), new NetModelCallback<UpLevelLimit>() { // from class: com.seven.movie.uploadfilm.mvp.presenter.UploadTipsPresenter$queryUpLevelLimit$1
            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* synthetic */ void onError(Throwable th) {
                NetModelCallback.CC.$default$onError(this, th);
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public void onFail(@NotNull String code) {
                Intrinsics.checkNotNullParameter(code, "code");
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* synthetic */ void onFail(String str, String str2) {
                NetModelCallback.CC.$default$onFail(this, str, str2);
            }

            public void onSuccess(@NotNull UpLevelLimit data) {
                Intrinsics.checkNotNullParameter(data, "data");
                UploadTipsContract.View access$getMRootView$p = UploadTipsPresenter.access$getMRootView$p(UploadTipsPresenter.this);
                if (access$getMRootView$p != null) {
                    access$getMRootView$p.setUpLevelLimit(data);
                }
            }
        });
    }

    public final boolean isCanUploadVideo() {
        UploadService uploadService = this.uploadService;
        if (uploadService == null) {
            Intrinsics.throwUninitializedPropertyAccessException("uploadService");
        }
        if (uploadService.isUploadTask()) {
            return true;
        }
        UploadTipsContract.View view = (UploadTipsContract.View) this.mRootView;
        if (view == null) {
            return false;
        }
        view.showMessage("您目前尚有视频正在上传，建议使用电脑上传或稍后再试");
        return false;
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [T, android.app.Activity] */
    public final void selectVideo(@NotNull final String durationConfig) {
        Intrinsics.checkNotNullParameter(durationConfig, "durationConfig");
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        AppManager appManager = AppManager.getAppManager();
        Intrinsics.checkNotNullExpressionValue(appManager, "AppManager.getAppManager()");
        objectRef.element = appManager.getTopActivity();
        PicManager.getInstance().initVideoSelectInfo((Activity) objectRef.element);
        PicManager.getInstance().setPicListener(new PicManager.SelectPicListener() { // from class: com.seven.movie.uploadfilm.mvp.presenter.UploadTipsPresenter$selectVideo$1
            @Override // com.seven.movie.uploadfilm.mvp.model.data.PicManager.SelectPicListener
            public void cancel() {
            }

            @Override // com.seven.movie.uploadfilm.mvp.model.data.PicManager.SelectPicListener
            public /* synthetic */ void getSelectData(List<LocalMedia> list) {
                PicManager.SelectPicListener.CC.$default$getSelectData(this, list);
            }

            @Override // com.seven.movie.uploadfilm.mvp.model.data.PicManager.SelectPicListener
            public void getSelectData(@NotNull LocalMedia media) {
                String str;
                String str2;
                Intrinsics.checkNotNullParameter(media, "media");
                if (!media.isCut() || media.isCompressed()) {
                    if (media.isCompressed() || (media.isCut() && media.isCompressed())) {
                        str = media.getCompressPath();
                    } else {
                        str = media.getPath();
                    }
                    Intrinsics.checkNotNullExpressionValue(str, "if (media.isCompressed |…ia.path\n                }");
                } else {
                    str = media.getCutPath();
                    Intrinsics.checkNotNullExpressionValue(str, "media.cutPath");
                }
                UploadTipsPresenter uploadTipsPresenter = UploadTipsPresenter.this;
                if (PictureMimeType.isContent(str) && !media.isCut() && !media.isCompressed()) {
                    str = FileUtil.getRealPathFromURI((Activity) objectRef.element, Uri.parse(str));
                    Intrinsics.checkNotNullExpressionValue(str, "FileUtil.getRealPathFrom…ctivity, Uri.parse(path))");
                }
                uploadTipsPresenter.url = str;
                str2 = UploadTipsPresenter.this.url;
                StartActivityUtils.uploadVideo(str2, media.getDuration(), media.getSize(), durationConfig);
            }
        });
    }

    @Subscriber(tag = EventBusHub.REFRESH_UPLOAD_COUNT)
    public final void refreshUploadCount(boolean z) {
        queryUpLevelLimit();
    }
}
