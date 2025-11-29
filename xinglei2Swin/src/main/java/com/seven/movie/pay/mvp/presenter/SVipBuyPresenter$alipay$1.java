package com.seven.movie.pay.mvp.presenter;

import com.seven.movie.commonsdk.core.EventBusHub.RED;
import com.seven.movie.pay.mvp.utils.AlipayUtils.PayResultListener;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\b\u0010\u0006\u001a\u00020\u0003H\u0016¨\u0006\u0007"}, d2 = {"com/seven/movie/pay/mvp/presenter/SVipBuyPresenter$alipay$1", "Lcom/seven/movie/pay/mvp/utils/AlipayUtils$PayResultListener;", "payFiled", "", "message", "", "paySuccess", "module_pay_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class SVipBuyPresenter$alipay$1 implements PayResultListener {
    final /* synthetic */ SVipBuyPresenter this$0;

    SVipBuyPresenter$alipay$1(SVipBuyPresenter sVipBuyPresenter) {
        this.this$0 = sVipBuyPresenter;
    }

    public void paySuccess() {
        SVipBuyPresenter.access$getMRootView$p(this.this$0).paySuccess();
    }

    public void payFiled(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, RED.MESSAGE);
        SVipBuyPresenter.access$getMRootView$p(this.this$0).showMessage(str);
    }
}
