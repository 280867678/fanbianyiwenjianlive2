package com.seven.movie.dialog.view;

import com.common.use.util.ToastUtils;
import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.commonservice.common.NetModelCallback.-CC;
import com.seven.movie.commonservice.user.bean.PaymentTypep;
import com.seven.movie.pay.mvp.ui.adapter.SelectPayAdapter;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u0012\u0010\u0007\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u0002H\u0016¨\u0006\t"}, d2 = {"com/seven/movie/dialog/view/PaymentView$getVerificationPaymentInfo$1", "Lcom/seven/movie/commonservice/common/NetModelCallback;", "Lcom/seven/movie/commonservice/user/bean/PaymentTypep;", "onFail", "", "code", "", "onSuccess", "paymentTypep", "module_dialog_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class PaymentView$getVerificationPaymentInfo$1 implements NetModelCallback<PaymentTypep> {
    final /* synthetic */ int $id;
    final /* synthetic */ int $price;
    final /* synthetic */ PaymentView this$0;

    public /* synthetic */ void onError(Throwable th) {
        -CC.$default$onError(this, th);
    }

    PaymentView$getVerificationPaymentInfo$1(PaymentView paymentView, int i, int i2) {
        this.this$0 = paymentView;
        this.$price = i;
        this.$id = i2;
    }

    public void onSuccess(@Nullable PaymentTypep paymentTypep) {
        if (!(paymentTypep == null || paymentTypep.getPayTypes() == null || paymentTypep.getPayTypes().size() <= 0)) {
            for (String areEqual : paymentTypep.getPayTypes()) {
                if (Intrinsics.areEqual(SelectPayAdapter.AGENT, areEqual)) {
                    paymentTypep = true;
                    break;
                }
            }
        }
        paymentTypep = null;
        if (paymentTypep != null) {
            paymentTypep = this.this$0.getPaymentListener();
            if (paymentTypep != null) {
                paymentTypep.jcPay(this.$price, this.$id);
            }
            this.this$0.dismiss();
            return;
        }
        ToastUtils.showShort("功能未开启,请稍后尝试");
    }

    public void onFail(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "code");
        ToastUtils.showShort("功能未开启,请稍后尝试");
    }
}
