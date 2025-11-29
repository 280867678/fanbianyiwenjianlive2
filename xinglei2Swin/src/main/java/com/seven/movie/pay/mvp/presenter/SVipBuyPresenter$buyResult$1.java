package com.seven.movie.pay.mvp.presenter;

import com.common.use.util.TimerHandler.ExecTimerListener;
import kotlin.Metadata;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\u0016¨\u0006\u0007"}, d2 = {"com/seven/movie/pay/mvp/presenter/SVipBuyPresenter$buyResult$1", "Lcom/common/use/util/TimerHandler$ExecTimerListener;", "autoFinish", "", "execInterval", "intervalTime", "", "module_pay_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class SVipBuyPresenter$buyResult$1 implements ExecTimerListener {
    final /* synthetic */ String $orderId;
    final /* synthetic */ SVipBuyPresenter this$0;

    SVipBuyPresenter$buyResult$1(SVipBuyPresenter sVipBuyPresenter, String str) {
        this.this$0 = sVipBuyPresenter;
        this.$orderId = str;
    }

    public void execInterval(int i) {
        this.this$0.getResultInfo(this.$orderId);
    }

    public void autoFinish() {
        SVipBuyPresenter.access$getMRootView$p(this.this$0).payFailure();
    }
}
