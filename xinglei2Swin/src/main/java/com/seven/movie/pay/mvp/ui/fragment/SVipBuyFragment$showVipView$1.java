package com.seven.movie.pay.mvp.ui.fragment;

import com.seven.movie.commonservice.pay.bean.rep.VIPInfop;
import com.seven.movie.pay.mvp.presenter.SVipBuyPresenter;
import com.seven.movie.pay.mvp.ui.widget.VipModelNewView.OnVipListener;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"com/seven/movie/pay/mvp/ui/fragment/SVipBuyFragment$showVipView$1", "Lcom/seven/movie/pay/mvp/ui/widget/VipModelNewView$OnVipListener;", "onVipSelectData", "", "vipInfop", "Lcom/seven/movie/commonservice/pay/bean/rep/VIPInfop;", "module_pay_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class SVipBuyFragment$showVipView$1 implements OnVipListener {
    final /* synthetic */ SVipBuyFragment this$0;

    SVipBuyFragment$showVipView$1(SVipBuyFragment sVipBuyFragment) {
        this.this$0 = sVipBuyFragment;
    }

    public void onVipSelectData(@NotNull VIPInfop vIPInfop) {
        Intrinsics.checkNotNullParameter(vIPInfop, "vipInfop");
        SVipBuyPresenter access$getMPresenter$p = SVipBuyFragment.access$getMPresenter$p(this.this$0);
        if (access$getMPresenter$p != null) {
            access$getMPresenter$p.setMVipInfop(vIPInfop);
        }
        SVipBuyFragment.access$setPayId$p(this.this$0, vIPInfop.getId());
        SVipBuyFragment.access$setMoney$p(this.this$0, vIPInfop.getBuyPrice());
        SVipBuyFragment sVipBuyFragment = this.this$0;
        String name = vIPInfop.getName();
        Intrinsics.checkNotNullExpressionValue(name, "vipInfop.name");
        SVipBuyFragment.access$setBuyName$p(sVipBuyFragment, name);
        access$getMPresenter$p = SVipBuyFragment.access$getMPresenter$p(this.this$0);
        if (access$getMPresenter$p != null) {
            access$getMPresenter$p.setVipGiveAwayDays(vIPInfop.getVipGiveAwayDays());
        }
        access$getMPresenter$p = SVipBuyFragment.access$getMPresenter$p(this.this$0);
        if (access$getMPresenter$p != null) {
            access$getMPresenter$p.setEnableBtn(vIPInfop.getBuyPrice());
        }
        this.this$0.setDefualtPrice(vIPInfop.getBuyPrice(), vIPInfop.getGiveAwayQuantity(), vIPInfop.isHasFirstPay(), vIPInfop.isVipAndHalfYearSvip());
    }
}
