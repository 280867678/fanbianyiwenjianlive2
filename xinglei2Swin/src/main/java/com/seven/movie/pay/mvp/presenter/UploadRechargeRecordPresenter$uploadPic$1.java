package com.seven.movie.pay.mvp.presenter;

import com.seven.movie.commonservice.user.listener.AvatarListener;
import com.seven.movie.pay.mvp.contract.UploadRechargeRecordContract.View;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0005H\u0016¨\u0006\b"}, d2 = {"com/seven/movie/pay/mvp/presenter/UploadRechargeRecordPresenter$uploadPic$1", "Lcom/seven/movie/commonservice/user/listener/AvatarListener;", "getAvatarPath", "", "path", "", "onFail", "msg", "module_pay_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class UploadRechargeRecordPresenter$uploadPic$1 implements AvatarListener {
    final /* synthetic */ UploadRechargeRecordPresenter this$0;

    UploadRechargeRecordPresenter$uploadPic$1(UploadRechargeRecordPresenter uploadRechargeRecordPresenter) {
        this.this$0 = uploadRechargeRecordPresenter;
    }

    public void getAvatarPath(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "path");
        UploadRechargeRecordPresenter uploadRechargeRecordPresenter = this.this$0;
        String access$getOrderId$p = uploadRechargeRecordPresenter.orderId;
        if (access$getOrderId$p == null) {
            access$getOrderId$p = "";
        }
        uploadRechargeRecordPresenter.submitPic(str, access$getOrderId$p);
    }

    public void onFail(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "msg");
        ((View) this.this$0.mRootView).hiddenNewDialog();
    }
}
