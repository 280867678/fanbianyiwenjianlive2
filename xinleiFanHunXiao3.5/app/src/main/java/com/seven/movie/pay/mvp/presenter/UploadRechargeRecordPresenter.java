package com.seven.movie.pay.mvp.presenter;

import android.content.Intent;
import com.jess.arms.p047di.scope.ActivityScope;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.commonservice.lvideo.service.UploadService;
import com.seven.movie.commonservice.pay.bean.req.UpDepositOrderq;
import com.seven.movie.commonservice.pay.bean.req.UploadPreviewBean;
import com.seven.movie.commonservice.pay.service.PayModelService;
import com.seven.movie.commonservice.user.listener.AvatarListener;
import com.seven.movie.commonservice.user.service.AvatarServiceBizService;
import com.seven.movie.pay.mvp.contract.UploadRechargeRecordContract;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.simple.eventbus.EventBus;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0017\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0002\u0010\u0006J\u0012\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eH\u0016J\u0006\u0010\u001f\u001a\u00020 J\u0006\u0010!\u001a\u00020\u001cJ\u0016\u0010\"\u001a\u00020\u001c2\u0006\u0010#\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u000eJ\u000e\u0010$\u001a\u00020\u001c2\u0006\u0010#\u001a\u00020\u000eR\u001b\u0010\u0007\u001a\u00020\b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\t\u0010\nR\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u000f\u001a\u00020\u00108BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010\f\u001a\u0004\b\u0011\u0010\u0012R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u0016\u001a\u00020\u00178BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001a\u0010\f\u001a\u0004\b\u0018\u0010\u0019¨\u0006%"}, m104d2 = {"Lcom/seven/movie/pay/mvp/presenter/UploadRechargeRecordPresenter;", "Lcom/seven/movie/common/base/HLWBasePresenter;", "Lcom/seven/movie/pay/mvp/contract/UploadRechargeRecordContract$Model;", "Lcom/seven/movie/pay/mvp/contract/UploadRechargeRecordContract$View;", "model", "rootView", "(Lcom/seven/movie/pay/mvp/contract/UploadRechargeRecordContract$Model;Lcom/seven/movie/pay/mvp/contract/UploadRechargeRecordContract$View;)V", "mAvatarModelService", "Lcom/seven/movie/commonservice/user/service/AvatarServiceBizService;", "getMAvatarModelService", "()Lcom/seven/movie/commonservice/user/service/AvatarServiceBizService;", "mAvatarModelService$delegate", "Lkotlin/Lazy;", "orderId", "", "payModelService", "Lcom/seven/movie/commonservice/pay/service/PayModelService;", "getPayModelService", "()Lcom/seven/movie/commonservice/pay/service/PayModelService;", "payModelService$delegate", "position", "", "uploadService", "Lcom/seven/movie/commonservice/lvideo/service/UploadService;", "getUploadService", "()Lcom/seven/movie/commonservice/lvideo/service/UploadService;", "uploadService$delegate", "init", "", "dataIntent", "Landroid/content/Intent;", "isUploadTask", "", "selectRechargeRecord", "submitPic", "path", "uploadPic", "module_pay_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
@ActivityScope
/* loaded from: classes2.dex */
public final class UploadRechargeRecordPresenter extends HLWBasePresenter<UploadRechargeRecordContract.Model, UploadRechargeRecordContract.View> {
    private final Lazy mAvatarModelService$delegate;
    private String orderId;
    private final Lazy payModelService$delegate;
    private int position;
    private final Lazy uploadService$delegate;

    private final AvatarServiceBizService getMAvatarModelService() {
        return (AvatarServiceBizService) this.mAvatarModelService$delegate.getValue();
    }

    private final PayModelService getPayModelService() {
        return (PayModelService) this.payModelService$delegate.getValue();
    }

    private final UploadService getUploadService() {
        return (UploadService) this.uploadService$delegate.getValue();
    }

    public static final /* synthetic */ UploadRechargeRecordContract.View access$getMRootView$p(UploadRechargeRecordPresenter uploadRechargeRecordPresenter) {
        return (UploadRechargeRecordContract.View) uploadRechargeRecordPresenter.mRootView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public UploadRechargeRecordPresenter(@NotNull UploadRechargeRecordContract.Model model, @NotNull UploadRechargeRecordContract.View rootView) {
        super(model, rootView);
        Lazy lazy;
        Lazy lazy2;
        Lazy lazy3;
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        lazy = LazyKt__LazyJVMKt.lazy(UploadRechargeRecordPresenter$mAvatarModelService$2.INSTANCE);
        this.mAvatarModelService$delegate = lazy;
        lazy2 = LazyKt__LazyJVMKt.lazy(UploadRechargeRecordPresenter$payModelService$2.INSTANCE);
        this.payModelService$delegate = lazy2;
        lazy3 = LazyKt__LazyJVMKt.lazy(UploadRechargeRecordPresenter$uploadService$2.INSTANCE);
        this.uploadService$delegate = lazy3;
    }

    @Override // com.seven.movie.common.base.HLWBasePresenter, com.jess.arms.mvp.BasePresenter, com.jess.arms.mvp.IPresenter
    public void init(@Nullable Intent intent) {
        super.init(intent);
        this.orderId = intent != null ? intent.getStringExtra(ApiConstant.DATA) : null;
        int i = 0;
        if (intent != null) {
            i = intent.getIntExtra("position", 0);
        }
        this.position = i;
    }

    public final boolean isUploadTask() {
        return !getUploadService().isUploadTask();
    }

    public final void selectRechargeRecord() {
        getMAvatarModelService().selectRechargeRecord(new AvatarListener() { // from class: com.seven.movie.pay.mvp.presenter.UploadRechargeRecordPresenter$selectRechargeRecord$1
            @Override // com.seven.movie.commonservice.user.listener.AvatarListener
            public void onFail(@NotNull String msg) {
                Intrinsics.checkNotNullParameter(msg, "msg");
            }

            @Override // com.seven.movie.commonservice.user.listener.AvatarListener
            public void getAvatarPath(@NotNull String path) {
                Intrinsics.checkNotNullParameter(path, "path");
                UploadRechargeRecordPresenter.access$getMRootView$p(UploadRechargeRecordPresenter.this).showPic(path);
            }
        });
    }

    public final void uploadPic(@NotNull String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        ((UploadRechargeRecordContract.View) this.mRootView).showNewDialog();
        getMAvatarModelService().uploadRechargePic(new AvatarListener() { // from class: com.seven.movie.pay.mvp.presenter.UploadRechargeRecordPresenter$uploadPic$1
            @Override // com.seven.movie.commonservice.user.listener.AvatarListener
            public void getAvatarPath(@NotNull String path2) {
                String str;
                Intrinsics.checkNotNullParameter(path2, "path");
                UploadRechargeRecordPresenter uploadRechargeRecordPresenter = UploadRechargeRecordPresenter.this;
                str = uploadRechargeRecordPresenter.orderId;
                if (str == null) {
                    str = "";
                }
                uploadRechargeRecordPresenter.submitPic(path2, str);
            }

            @Override // com.seven.movie.commonservice.user.listener.AvatarListener
            public void onFail(@NotNull String msg) {
                Intrinsics.checkNotNullParameter(msg, "msg");
                UploadRechargeRecordPresenter.access$getMRootView$p(UploadRechargeRecordPresenter.this).hiddenNewDialog();
            }
        }, path);
    }

    public final void submitPic(@NotNull String path, @NotNull String orderId) {
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(orderId, "orderId");
        getPayModelService().upDepositOrderPhoto(composeNoLoading(), new NetModelCallback<String>() { // from class: com.seven.movie.pay.mvp.presenter.UploadRechargeRecordPresenter$submitPic$1
            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* synthetic */ void onError(Throwable th) {
                NetModelCallback.CC.$default$onError(this, th);
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* synthetic */ void onFail(String str, String str2) {
                NetModelCallback.CC.$default$onFail(this, str, str2);
            }

            public void onSuccess(@Nullable String str) {
                int i;
                UploadRechargeRecordPresenter.access$getMRootView$p(UploadRechargeRecordPresenter.this).hiddenNewDialog();
                UploadRechargeRecordPresenter.access$getMRootView$p(UploadRechargeRecordPresenter.this).showMessage("上传凭证成功");
                UploadPreviewBean uploadPreviewBean = new UploadPreviewBean();
                i = UploadRechargeRecordPresenter.this.position;
                uploadPreviewBean.setPosition(i);
                uploadPreviewBean.setPath(str);
                EventBus.getDefault().post(uploadPreviewBean, EventBusHub.REFRESH_UPLAOD_REVIEW_DATA);
                UploadRechargeRecordPresenter.access$getMRootView$p(UploadRechargeRecordPresenter.this).killMyself();
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public void onFail(@Nullable String str) {
                UploadRechargeRecordPresenter.access$getMRootView$p(UploadRechargeRecordPresenter.this).hiddenNewDialog();
            }
        }, new UpDepositOrderq(orderId, path));
    }
}
