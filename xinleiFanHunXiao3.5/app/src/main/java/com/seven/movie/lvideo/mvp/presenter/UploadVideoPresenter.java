package com.seven.movie.lvideo.mvp.presenter;

import android.app.Activity;
import android.os.Bundle;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.jess.arms.integration.AppManager;
import com.jess.arms.p047di.scope.FragmentScope;
import com.seven.movie.common.base.HLWBasePagePresenter;
import com.seven.movie.common.helper.HEditHelper;
import com.seven.movie.common.mvp.model.entity.HEditBean;
import com.seven.movie.common.utils.StartActivityUtils;
import com.seven.movie.commonres.widget.dialog.LoadingDialog;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.dialog.service.PopupWindowService;
import com.seven.movie.commonservice.lvideo.service.LVideoModelService;
import com.seven.movie.commonservice.lvideo.service.UploadService;
import com.seven.movie.commonservice.lvideo.service.UploadTask;
import com.seven.movie.commonservice.utils.ARouterUtils;
import com.seven.movie.lvideo.mvp.contract.UploadVideoContract;
import com.seven.movie.lvideo.mvp.p093ui.adapter.UploadVideoAdapter;
import io.reactivex.Observable;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.simple.eventbus.EventBus;
import org.simple.eventbus.Subscriber;

@FragmentScope
@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u001a\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0001B\u0017\b\u0007\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0002\u0010\bJ$\u0010\u0015\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00160\u00042\u000e\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004H\u0014J\u0014\u0010\u0018\u001a\u00020\u00192\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00140\u0004J\u000e\u0010\u001b\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u001cH\u0014J\u0012\u0010\u001d\u001a\u00020\u00192\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fH\u0016J\b\u0010 \u001a\u00020\u0019H\u0002J\b\u0010!\u001a\u00020\"H\u0014J\u0010\u0010#\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030$H\u0014J\u0010\u0010%\u001a\u00020\u00192\u0006\u0010&\u001a\u00020\u0014H\u0007J\u0006\u0010'\u001a\u00020\u0019R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\nX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006("}, m104d2 = {"Lcom/seven/movie/lvideo/mvp/presenter/UploadVideoPresenter;", "Lcom/seven/movie/common/base/HLWBasePagePresenter;", "Lcom/seven/movie/lvideo/mvp/contract/UploadVideoContract$Model;", "Lcom/seven/movie/lvideo/mvp/contract/UploadVideoContract$View;", "", "Lcom/seven/movie/commonservice/lvideo/service/UploadTask;", "model", "rootView", "(Lcom/seven/movie/lvideo/mvp/contract/UploadVideoContract$Model;Lcom/seven/movie/lvideo/mvp/contract/UploadVideoContract$View;)V", "hEditHelper", "Lcom/seven/movie/common/helper/HEditHelper;", "lVideoModelService", "Lcom/seven/movie/commonservice/lvideo/service/LVideoModelService;", "mLoadingDialog", "Lcom/seven/movie/commonres/widget/dialog/LoadingDialog;", "mPopupWindowService", "Lcom/seven/movie/commonservice/dialog/service/PopupWindowService;", "uploadService", "Lcom/seven/movie/commonservice/lvideo/service/UploadService;", "videoType", "", "convertPageData", "Lcom/seven/movie/common/mvp/model/entity/HEditBean;", "l", "deleteVideo", "", "positions", "exePageRequest", "Lio/reactivex/Observable;", "init", "dataBundle", "Landroid/os/Bundle;", "initEditHelper", "loadPageBefore", "", "providerAdapter", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "refreshData", "type", "uploadConfig", "module_little_video_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes.dex */
public final class UploadVideoPresenter extends HLWBasePagePresenter<UploadVideoContract.Model, UploadVideoContract.View, List<? extends UploadTask>> {
    private HEditHelper<UploadTask> hEditHelper;
    private LVideoModelService lVideoModelService;
    private LoadingDialog mLoadingDialog;
    private PopupWindowService mPopupWindowService;
    private UploadService uploadService;
    private int videoType = 2;

    @Override // com.seven.movie.common.base.HLWBasePagePresenter
    @Nullable
    protected Observable<?> exePageRequest() {
        return null;
    }

    public static final /* synthetic */ PopupWindowService access$getMPopupWindowService$p(UploadVideoPresenter uploadVideoPresenter) {
        PopupWindowService popupWindowService = uploadVideoPresenter.mPopupWindowService;
        if (popupWindowService == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPopupWindowService");
        }
        return popupWindowService;
    }

    public static final /* synthetic */ UploadVideoContract.View access$getMRootView$p(UploadVideoPresenter uploadVideoPresenter) {
        return (UploadVideoContract.View) uploadVideoPresenter.mRootView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public UploadVideoPresenter(@NotNull UploadVideoContract.Model model, @NotNull UploadVideoContract.View rootView) {
        super(model, rootView);
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(rootView, "rootView");
    }

    @Override // com.seven.movie.common.base.HLWBasePagePresenter
    @NotNull
    protected BaseQuickAdapter<?, ?> providerAdapter() {
        Object convertServiceForUri = ARouterUtils.convertServiceForUri(RouterHub.UploadComponent.UPLOAD_SERVICE);
        Intrinsics.checkNotNullExpressionValue(convertServiceForUri, "ARouterUtils.convertServ…Component.UPLOAD_SERVICE)");
        this.uploadService = (UploadService) convertServiceForUri;
        Object convertServiceForUri2 = ARouterUtils.convertServiceForUri(RouterHub.LittleVideoComponent.LVIDEO_MODEL_SERVICE);
        Intrinsics.checkNotNullExpressionValue(convertServiceForUri2, "ARouterUtils.convertServ…ent.LVIDEO_MODEL_SERVICE)");
        this.lVideoModelService = (LVideoModelService) convertServiceForUri2;
        AppManager appManager = AppManager.getAppManager();
        Intrinsics.checkNotNullExpressionValue(appManager, "AppManager.getAppManager()");
        Activity topActivity = appManager.getTopActivity();
        Intrinsics.checkNotNull(topActivity);
        this.mLoadingDialog = new LoadingDialog(topActivity, 3);
        Object convertServiceForUri3 = ARouterUtils.convertServiceForUri(RouterHub.DialogComponent.POPUP_WINDOW_SERVICE);
        Intrinsics.checkNotNullExpressionValue(convertServiceForUri3, "ARouterUtils.convertServ…ent.POPUP_WINDOW_SERVICE)");
        this.mPopupWindowService = (PopupWindowService) convertServiceForUri3;
        return new UploadVideoAdapter();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @NotNull
    public List<HEditBean<UploadTask>> convertPageData(@Nullable List<? extends UploadTask> list) {
        int i = this.requestDataType;
        if (i == 1 || i == 2) {
            EventBus.getDefault().post(2, EventBusHub.TITLE_EDIT_CHANGE);
            HEditHelper<UploadTask> hEditHelper = this.hEditHelper;
            if (hEditHelper == null) {
                Intrinsics.throwUninitializedPropertyAccessException("hEditHelper");
            }
            UploadService uploadService = this.uploadService;
            if (uploadService == null) {
                Intrinsics.throwUninitializedPropertyAccessException("uploadService");
            }
            List<HEditBean<UploadTask>> convertData = hEditHelper.convertData(uploadService.getUploadTask());
            Intrinsics.checkNotNullExpressionValue(convertData, "hEditHelper.convertData(…dService.getUploadTask())");
            return convertData;
        }
        HEditHelper<UploadTask> hEditHelper2 = this.hEditHelper;
        if (hEditHelper2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("hEditHelper");
        }
        List<HEditBean<UploadTask>> list2 = hEditHelper2.addConvertData(list);
        ((UploadVideoContract.View) this.mRootView).showItemSelectState();
        Intrinsics.checkNotNullExpressionValue(list2, "list");
        return list2;
    }

    @Override // com.seven.movie.common.base.HLWBasePagePresenter
    protected boolean loadPageBefore() {
        initEditHelper();
        return true;
    }

    private final void initEditHelper() {
        this.hEditHelper = new HEditHelper<>();
        UploadVideoContract.View view = (UploadVideoContract.View) this.mRootView;
        HEditHelper<UploadTask> hEditHelper = this.hEditHelper;
        if (hEditHelper == null) {
            Intrinsics.throwUninitializedPropertyAccessException("hEditHelper");
        }
        view.setEditOperation(hEditHelper);
        HEditHelper<UploadTask> hEditHelper2 = this.hEditHelper;
        if (hEditHelper2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("hEditHelper");
        }
        hEditHelper2.setEditListener(new UploadVideoPresenter$initEditHelper$1(this));
        HEditHelper<UploadTask> hEditHelper3 = this.hEditHelper;
        if (hEditHelper3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("hEditHelper");
        }
        hEditHelper3.setOnItemClick(new HEditHelper.IOnItemClick() { // from class: com.seven.movie.lvideo.mvp.presenter.UploadVideoPresenter$initEditHelper$2
            @Override // com.seven.movie.common.helper.HEditHelper.IOnItemClick
            public final void onItemClick() {
                UploadVideoPresenter.access$getMRootView$p(UploadVideoPresenter.this).showItemSelectState();
            }
        });
        BaseQuickAdapter baseQuickAdapter = this.mAdapter;
        if (baseQuickAdapter != null) {
            UploadVideoAdapter uploadVideoAdapter = (UploadVideoAdapter) baseQuickAdapter;
            HEditHelper<UploadTask> hEditHelper4 = this.hEditHelper;
            if (hEditHelper4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("hEditHelper");
            }
            uploadVideoAdapter.sethEditHelper(hEditHelper4);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.seven.movie.lvideo.mvp.ui.adapter.UploadVideoAdapter");
    }

    public final void deleteVideo(@NotNull List<Integer> positions) {
        Intrinsics.checkNotNullParameter(positions, "positions");
        UploadService uploadService = this.uploadService;
        if (uploadService == null) {
            Intrinsics.throwUninitializedPropertyAccessException("uploadService");
        }
        uploadService.cancelUploadTask();
        UploadService uploadService2 = this.uploadService;
        if (uploadService2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("uploadService");
        }
        uploadService2.deleteAllTask();
        ((UploadVideoContract.View) this.mRootView).showMessage("删除成功");
        loadFirstData();
        ((UploadVideoContract.View) this.mRootView).showDeleteSuccess();
        EventBus.getDefault().post(-1, EventBusHub.REFRESH_TITLE_NUM);
    }

    public final void uploadConfig() {
        StartActivityUtils.upload();
    }

    @Override // com.seven.movie.common.base.HLWBasePresenter, com.jess.arms.mvp.BasePresenter, com.jess.arms.mvp.IPresenter
    public void init(@Nullable Bundle bundle) {
        super.init(bundle);
        Integer valueOf = bundle != null ? Integer.valueOf(bundle.getInt("video_type")) : null;
        Intrinsics.checkNotNull(valueOf);
        this.videoType = valueOf.intValue();
        loadFirstData();
    }

    @Subscriber(tag = EventBusHub.UPLOAD.UPLOAD_SUCCESS)
    public final void refreshData(int i) {
        if (i == this.videoType) {
            onRefresh();
            EventBus.getDefault().post(-1, EventBusHub.REFRESH_TITLE_NUM);
        }
    }
}
