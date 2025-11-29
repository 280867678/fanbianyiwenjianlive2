package com.seven.movie.pay.mvp.presenter;

import android.content.Intent;
import com.jess.arms.di.scope.ActivityScope;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.commonservice.lvideo.service.UploadService;
import com.seven.movie.commonservice.pay.bean.req.UpDepositOrderq;
import com.seven.movie.commonservice.pay.service.PayModelService;
import com.seven.movie.commonservice.user.service.AvatarServiceBizService;
import com.seven.movie.pay.mvp.contract.UploadRechargeRecordContract.Model;
import com.seven.movie.pay.mvp.contract.UploadRechargeRecordContract.View;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@ActivityScope
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0017\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0002\u0010\u0006J\u0012\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eH\u0016J\u0006\u0010\u001f\u001a\u00020 J\u0006\u0010!\u001a\u00020\u001cJ\u0016\u0010\"\u001a\u00020\u001c2\u0006\u0010#\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u000eJ\u000e\u0010$\u001a\u00020\u001c2\u0006\u0010#\u001a\u00020\u000eR\u001b\u0010\u0007\u001a\u00020\b8BX\u0002¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\t\u0010\nR\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u000f\u001a\u00020\u00108BX\u0002¢\u0006\f\n\u0004\b\u0013\u0010\f\u001a\u0004\b\u0011\u0010\u0012R\u000e\u0010\u0014\u001a\u00020\u0015X\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u0016\u001a\u00020\u00178BX\u0002¢\u0006\f\n\u0004\b\u001a\u0010\f\u001a\u0004\b\u0018\u0010\u0019¨\u0006%"}, d2 = {"Lcom/seven/movie/pay/mvp/presenter/UploadRechargeRecordPresenter;", "Lcom/seven/movie/common/base/HLWBasePresenter;", "Lcom/seven/movie/pay/mvp/contract/UploadRechargeRecordContract$Model;", "Lcom/seven/movie/pay/mvp/contract/UploadRechargeRecordContract$View;", "model", "rootView", "(Lcom/seven/movie/pay/mvp/contract/UploadRechargeRecordContract$Model;Lcom/seven/movie/pay/mvp/contract/UploadRechargeRecordContract$View;)V", "mAvatarModelService", "Lcom/seven/movie/commonservice/user/service/AvatarServiceBizService;", "getMAvatarModelService", "()Lcom/seven/movie/commonservice/user/service/AvatarServiceBizService;", "mAvatarModelService$delegate", "Lkotlin/Lazy;", "orderId", "", "payModelService", "Lcom/seven/movie/commonservice/pay/service/PayModelService;", "getPayModelService", "()Lcom/seven/movie/commonservice/pay/service/PayModelService;", "payModelService$delegate", "position", "", "uploadService", "Lcom/seven/movie/commonservice/lvideo/service/UploadService;", "getUploadService", "()Lcom/seven/movie/commonservice/lvideo/service/UploadService;", "uploadService$delegate", "init", "", "dataIntent", "Landroid/content/Intent;", "isUploadTask", "", "selectRechargeRecord", "submitPic", "path", "uploadPic", "module_pay_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class UploadRechargeRecordPresenter extends HLWBasePresenter<Model, View> {
    private final Lazy mAvatarModelService$delegate = LazyKt.lazy(UploadRechargeRecordPresenter$mAvatarModelService$2.INSTANCE);
    private String orderId;
    private final Lazy payModelService$delegate = LazyKt.lazy(UploadRechargeRecordPresenter$payModelService$2.INSTANCE);
    private int position;
    private final Lazy uploadService$delegate = LazyKt.lazy(UploadRechargeRecordPresenter$uploadService$2.INSTANCE);

    private final AvatarServiceBizService getMAvatarModelService() {
        return (AvatarServiceBizService) this.mAvatarModelService$delegate.getValue();
    }

    private final PayModelService getPayModelService() {
        return (PayModelService) this.payModelService$delegate.getValue();
    }

    private final UploadService getUploadService() {
        return (UploadService) this.uploadService$delegate.getValue();
    }

    @Inject
    public UploadRechargeRecordPresenter(@NotNull Model model, @NotNull View view) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(view, "rootView");
        super(model, view);
    }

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
        return getUploadService().isUploadTask() ^ 1;
    }

    public final void selectRechargeRecord() {
        getMAvatarModelService().selectRechargeRecord(new UploadRechargeRecordPresenter$selectRechargeRecord$1(this));
    }

    public final void uploadPic(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "path");
        ((View) this.mRootView).showNewDialog();
        getMAvatarModelService().uploadRechargePic(new UploadRechargeRecordPresenter$uploadPic$1(this), str);
    }

    public final void submitPic(@NotNull String str, @NotNull String str2) {
        Intrinsics.checkNotNullParameter(str, "path");
        Intrinsics.checkNotNullParameter(str2, "orderId");
        getPayModelService().upDepositOrderPhoto(composeNoLoading(), new UploadRechargeRecordPresenter$submitPic$1(this), new UpDepositOrderq(str2, str));
    }
}
