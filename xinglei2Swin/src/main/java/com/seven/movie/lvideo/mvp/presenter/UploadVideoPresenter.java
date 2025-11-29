package com.seven.movie.lvideo.mvp.presenter;

import android.content.Context;
import android.os.Bundle;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.jess.arms.di.scope.FragmentScope;
import com.jess.arms.integration.AppManager;
import com.seven.movie.common.base.HLWBasePagePresenter;
import com.seven.movie.common.helper.HEditHelper;
import com.seven.movie.common.mvp.model.entity.HEditBean;
import com.seven.movie.common.utils.StartActivityUtils;
import com.seven.movie.common.view.HEditListView.IEditOperation;
import com.seven.movie.commonres.widget.dialog.LoadingDialog;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonsdk.core.RouterHub.DialogComponent;
import com.seven.movie.commonsdk.core.RouterHub.LittleVideoComponent;
import com.seven.movie.commonsdk.core.RouterHub.UploadComponent;
import com.seven.movie.commonservice.dialog.service.PopupWindowService;
import com.seven.movie.commonservice.lvideo.service.LVideoModelService;
import com.seven.movie.commonservice.lvideo.service.UploadService;
import com.seven.movie.commonservice.lvideo.service.UploadTask;
import com.seven.movie.commonservice.utils.ARouterUtils;
import com.seven.movie.lvideo.mvp.contract.UploadVideoContract$Model;
import com.seven.movie.lvideo.mvp.contract.UploadVideoContract$View;
import com.seven.movie.lvideo.mvp.ui.adapter.UploadVideoAdapter;
import io.reactivex.Observable;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.simple.eventbus.EventBus;
import org.simple.eventbus.Subscriber;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u001a\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0001B\u0017\b\u0007\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0002\u0010\bJ$\u0010\u0015\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00160\u00042\u000e\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004H\u0014J\u0014\u0010\u0018\u001a\u00020\u00192\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00140\u0004J\u000e\u0010\u001b\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u001cH\u0014J\u0012\u0010\u001d\u001a\u00020\u00192\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fH\u0016J\b\u0010 \u001a\u00020\u0019H\u0002J\b\u0010!\u001a\u00020\"H\u0014J\u0010\u0010#\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030$H\u0014J\u0010\u0010%\u001a\u00020\u00192\u0006\u0010&\u001a\u00020\u0014H\u0007J\u0006\u0010'\u001a\u00020\u0019R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\nX.¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX.¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX.¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X.¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X.¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u000e¢\u0006\u0002\n\u0000¨\u0006("}, d2 = {"Lcom/seven/movie/lvideo/mvp/presenter/UploadVideoPresenter;", "Lcom/seven/movie/common/base/HLWBasePagePresenter;", "Lcom/seven/movie/lvideo/mvp/contract/UploadVideoContract$Model;", "Lcom/seven/movie/lvideo/mvp/contract/UploadVideoContract$View;", "", "Lcom/seven/movie/commonservice/lvideo/service/UploadTask;", "model", "rootView", "(Lcom/seven/movie/lvideo/mvp/contract/UploadVideoContract$Model;Lcom/seven/movie/lvideo/mvp/contract/UploadVideoContract$View;)V", "hEditHelper", "Lcom/seven/movie/common/helper/HEditHelper;", "lVideoModelService", "Lcom/seven/movie/commonservice/lvideo/service/LVideoModelService;", "mLoadingDialog", "Lcom/seven/movie/commonres/widget/dialog/LoadingDialog;", "mPopupWindowService", "Lcom/seven/movie/commonservice/dialog/service/PopupWindowService;", "uploadService", "Lcom/seven/movie/commonservice/lvideo/service/UploadService;", "videoType", "", "convertPageData", "Lcom/seven/movie/common/mvp/model/entity/HEditBean;", "l", "deleteVideo", "", "positions", "exePageRequest", "Lio/reactivex/Observable;", "init", "dataBundle", "Landroid/os/Bundle;", "initEditHelper", "loadPageBefore", "", "providerAdapter", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "refreshData", "type", "uploadConfig", "module_little_video_hlwRelease"}, k = 1, mv = {1, 4, 0})
@FragmentScope
public final class UploadVideoPresenter extends HLWBasePagePresenter<UploadVideoContract$Model, UploadVideoContract$View, List<? extends UploadTask>> {
    private HEditHelper<UploadTask> hEditHelper;
    private LVideoModelService lVideoModelService;
    private LoadingDialog mLoadingDialog;
    private PopupWindowService mPopupWindowService;
    private UploadService uploadService;
    private int videoType = 2;

    @Nullable
    protected Observable<?> exePageRequest() {
        return null;
    }

    public static final /* synthetic */ PopupWindowService access$getMPopupWindowService$p(UploadVideoPresenter uploadVideoPresenter) {
        uploadVideoPresenter = uploadVideoPresenter.mPopupWindowService;
        if (uploadVideoPresenter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPopupWindowService");
        }
        return uploadVideoPresenter;
    }

    @Inject
    public UploadVideoPresenter(@NotNull UploadVideoContract$Model uploadVideoContract$Model, @NotNull UploadVideoContract$View uploadVideoContract$View) {
        Intrinsics.checkNotNullParameter(uploadVideoContract$Model, "model");
        Intrinsics.checkNotNullParameter(uploadVideoContract$View, "rootView");
        super(uploadVideoContract$Model, uploadVideoContract$View);
    }

    @NotNull
    protected BaseQuickAdapter<?, ?> providerAdapter() {
        Object convertServiceForUri = ARouterUtils.convertServiceForUri(UploadComponent.UPLOAD_SERVICE);
        Intrinsics.checkNotNullExpressionValue(convertServiceForUri, "ARouterUtils.convertServ…Component.UPLOAD_SERVICE)");
        this.uploadService = (UploadService) convertServiceForUri;
        convertServiceForUri = ARouterUtils.convertServiceForUri(LittleVideoComponent.LVIDEO_MODEL_SERVICE);
        Intrinsics.checkNotNullExpressionValue(convertServiceForUri, "ARouterUtils.convertServ…ent.LVIDEO_MODEL_SERVICE)");
        this.lVideoModelService = (LVideoModelService) convertServiceForUri;
        AppManager appManager = AppManager.getAppManager();
        Intrinsics.checkNotNullExpressionValue(appManager, "AppManager.getAppManager()");
        Context topActivity = appManager.getTopActivity();
        Intrinsics.checkNotNull(topActivity);
        this.mLoadingDialog = new LoadingDialog(topActivity, 3);
        convertServiceForUri = ARouterUtils.convertServiceForUri(DialogComponent.POPUP_WINDOW_SERVICE);
        Intrinsics.checkNotNullExpressionValue(convertServiceForUri, "ARouterUtils.convertServ…ent.POPUP_WINDOW_SERVICE)");
        this.mPopupWindowService = (PopupWindowService) convertServiceForUri;
        return new UploadVideoAdapter();
    }

    @NotNull
    protected List<HEditBean<UploadTask>> convertPageData(@Nullable List<? extends UploadTask> list) {
        int i = this.requestDataType;
        String str = "hEditHelper";
        if (i != 1) {
            if (i != 2) {
                HEditHelper hEditHelper = this.hEditHelper;
                if (hEditHelper == null) {
                    Intrinsics.throwUninitializedPropertyAccessException(str);
                }
                list = hEditHelper.addConvertData(list);
                ((UploadVideoContract$View) this.mRootView).showItemSelectState();
                Intrinsics.checkNotNullExpressionValue(list, "list");
                return list;
            }
        }
        EventBus.getDefault().post(Integer.valueOf(2), EventBusHub.TITLE_EDIT_CHANGE);
        list = this.hEditHelper;
        if (list == null) {
            Intrinsics.throwUninitializedPropertyAccessException(str);
        }
        UploadService uploadService = this.uploadService;
        if (uploadService == null) {
            Intrinsics.throwUninitializedPropertyAccessException("uploadService");
        }
        list = list.convertData(uploadService.getUploadTask());
        Intrinsics.checkNotNullExpressionValue(list, "hEditHelper.convertData(…dService.getUploadTask())");
        return list;
    }

    protected boolean loadPageBefore() {
        initEditHelper();
        return true;
    }

    private final void initEditHelper() {
        this.hEditHelper = new HEditHelper();
        UploadVideoContract$View uploadVideoContract$View = (UploadVideoContract$View) this.mRootView;
        IEditOperation iEditOperation = this.hEditHelper;
        String str = "hEditHelper";
        if (iEditOperation == null) {
            Intrinsics.throwUninitializedPropertyAccessException(str);
        }
        uploadVideoContract$View.setEditOperation(iEditOperation);
        HEditHelper hEditHelper = this.hEditHelper;
        if (hEditHelper == null) {
            Intrinsics.throwUninitializedPropertyAccessException(str);
        }
        hEditHelper.setEditListener(new UploadVideoPresenter$initEditHelper$1(this));
        hEditHelper = this.hEditHelper;
        if (hEditHelper == null) {
            Intrinsics.throwUninitializedPropertyAccessException(str);
        }
        hEditHelper.setOnItemClick(new UploadVideoPresenter$initEditHelper$2(this));
        BaseQuickAdapter baseQuickAdapter = this.mAdapter;
        if (baseQuickAdapter != null) {
            UploadVideoAdapter uploadVideoAdapter = (UploadVideoAdapter) baseQuickAdapter;
            HEditHelper hEditHelper2 = this.hEditHelper;
            if (hEditHelper2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(str);
            }
            uploadVideoAdapter.sethEditHelper(hEditHelper2);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.seven.movie.lvideo.mvp.ui.adapter.UploadVideoAdapter");
    }

    public final void deleteVideo(@NotNull List<Integer> list) {
        Intrinsics.checkNotNullParameter(list, "positions");
        list = this.uploadService;
        String str = "uploadService";
        if (list == null) {
            Intrinsics.throwUninitializedPropertyAccessException(str);
        }
        list.cancelUploadTask();
        list = this.uploadService;
        if (list == null) {
            Intrinsics.throwUninitializedPropertyAccessException(str);
        }
        list.deleteAllTask();
        ((UploadVideoContract$View) this.mRootView).showMessage("删除成功");
        loadFirstData();
        ((UploadVideoContract$View) this.mRootView).showDeleteSuccess();
        EventBus.getDefault().post(Integer.valueOf(-1), EventBusHub.REFRESH_TITLE_NUM);
    }

    public final void uploadConfig() {
        StartActivityUtils.upload();
    }

    public void init(@Nullable Bundle bundle) {
        super.init(bundle);
        bundle = bundle != null ? Integer.valueOf(bundle.getInt("video_type")) : null;
        Intrinsics.checkNotNull(bundle);
        this.videoType = bundle.intValue();
        loadFirstData();
    }

    @Subscriber(tag = "upload_success")
    public final void refreshData(int i) {
        if (i == this.videoType) {
            onRefresh();
            EventBus.getDefault().post(Integer.valueOf(-1), EventBusHub.REFRESH_TITLE_NUM);
        }
    }
}
