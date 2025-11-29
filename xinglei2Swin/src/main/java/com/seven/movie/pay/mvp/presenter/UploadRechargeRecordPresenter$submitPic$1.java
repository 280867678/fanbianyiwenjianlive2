package com.seven.movie.pay.mvp.presenter;

import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.commonservice.common.NetModelCallback.-CC;
import com.seven.movie.commonservice.pay.bean.req.UploadPreviewBean;
import com.seven.movie.pay.mvp.contract.UploadRechargeRecordContract.View;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;
import org.simple.eventbus.EventBus;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0012\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002H\u0016J\u0012\u0010\u0006\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002H\u0016¨\u0006\b"}, d2 = {"com/seven/movie/pay/mvp/presenter/UploadRechargeRecordPresenter$submitPic$1", "Lcom/seven/movie/commonservice/common/NetModelCallback;", "", "onFail", "", "code", "onSuccess", "data", "module_pay_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class UploadRechargeRecordPresenter$submitPic$1 implements NetModelCallback<String> {
    final /* synthetic */ UploadRechargeRecordPresenter this$0;

    public /* synthetic */ void onError(Throwable th) {
        -CC.$default$onError(this, th);
    }

    UploadRechargeRecordPresenter$submitPic$1(UploadRechargeRecordPresenter uploadRechargeRecordPresenter) {
        this.this$0 = uploadRechargeRecordPresenter;
    }

    public void onSuccess(@Nullable String str) {
        ((View) this.this$0.mRootView).hiddenNewDialog();
        ((View) this.this$0.mRootView).showMessage("上传凭证成功");
        UploadPreviewBean uploadPreviewBean = new UploadPreviewBean();
        uploadPreviewBean.setPosition(this.this$0.position);
        uploadPreviewBean.setPath(str);
        EventBus.getDefault().post(uploadPreviewBean, EventBusHub.REFRESH_UPLAOD_REVIEW_DATA);
        ((View) this.this$0.mRootView).killMyself();
    }

    public void onFail(@Nullable String str) {
        ((View) this.this$0.mRootView).hiddenNewDialog();
    }
}
