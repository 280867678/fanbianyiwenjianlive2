package com.seven.movie.dialog.view;

import android.text.TextUtils;
import android.widget.TextView;
import com.common.use.util.StringUtils;
import com.seven.movie.commonservice.api.ResultCode;
import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.commonservice.common.NetModelCallback.-CC;
import com.seven.movie.commonservice.pay.bean.rep.PayResultp;
import com.seven.movie.commonservice.pay.bean.rep.Payp;
import com.seven.movie.commonservice.pay.listener.PaymentListListener;
import com.seven.movie.dialog.R;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0012\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0016J\u0012\u0010\u0007\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u0002H\u0016¨\u0006\t"}, d2 = {"com/seven/movie/dialog/view/PaymentView$getPayNoQuotaResultInfo$1", "Lcom/seven/movie/commonservice/common/NetModelCallback;", "Lcom/seven/movie/commonservice/pay/bean/rep/PayResultp;", "onFail", "", "code", "", "onSuccess", "paymentTypep", "module_dialog_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class PaymentView$getPayNoQuotaResultInfo$1 implements NetModelCallback<PayResultp> {
    final /* synthetic */ int $paymenType;
    final /* synthetic */ int $position;
    final /* synthetic */ int $price;
    final /* synthetic */ PaymentView this$0;

    public /* synthetic */ void onError(Throwable th) {
        -CC.$default$onError(this, th);
    }

    PaymentView$getPayNoQuotaResultInfo$1(PaymentView paymentView, int i, int i2, int i3) {
        this.this$0 = paymentView;
        this.$price = i;
        this.$paymenType = i2;
        this.$position = i3;
    }

    public void onSuccess(@Nullable PayResultp payResultp) {
        this.this$0.getMPopupWindowService().disimissCountDownView();
        this.this$0.dismiss();
        if (payResultp != null) {
            payResultp.setPrice(this.$price);
            payResultp.setType(this.$paymenType);
            PaymentListListener paymentListener;
            if (Intrinsics.areEqual(StringUtils.emptyString(payResultp.getSdkType()), "alipay")) {
                paymentListener = this.this$0.getPaymentListener();
                if (paymentListener != null) {
                    payResultp = payResultp.getSdkOrderInfo();
                    Intrinsics.checkNotNullExpressionValue(payResultp, "paymentTypep.sdkOrderInfo");
                    paymentListener.alipay(payResultp);
                }
            } else if (4 == this.$paymenType) {
                paymentListener = this.this$0.getPaymentListener();
                if (paymentListener != null) {
                    paymentListener.balancePay(TextUtils.isEmpty(payResultp.getBusinessOrderId()) ^ 1);
                }
            } else {
                paymentListener = this.this$0.getPaymentListener();
                if (paymentListener != null) {
                    paymentListener.otherPay(payResultp);
                }
            }
        }
    }

    public void onFail(@Nullable String str) {
        str = StringUtils.emptyString(str);
        Intrinsics.checkNotNullExpressionValue(str, "StringUtils.emptyString(code)");
        if (StringsKt.contains$default(str, ResultCode.VIP_CHANGE_PAYMENT, false, 2, null) != null) {
            str = this.this$0.getPaymentAdapter();
            if (str != null) {
                str = str.getData();
                if (str != null) {
                    Payp payp = (Payp) str.get(this.$position);
                    if (payp != null) {
                        payp.setEnable(false);
                    }
                }
            }
            str = this.this$0.getPaymentAdapter();
            if (str != null) {
                str.notifyItemChanged(this.$position);
            }
            TextView textView = (TextView) this.this$0._$_findCachedViewById(R.id.tv_title);
            Intrinsics.checkNotNullExpressionValue(textView, "tv_title");
            textView.setText("当前选择充值方式无合适通道请更换充值方式");
        }
        this.this$0.getMPopupWindowService().disimissCountDownView();
    }
}
