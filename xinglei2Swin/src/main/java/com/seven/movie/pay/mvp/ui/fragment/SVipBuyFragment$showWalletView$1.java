package com.seven.movie.pay.mvp.ui.fragment;

import com.common.use.util.StringUtils;
import com.seven.movie.pay.mvp.contract.SVipBuyContract.View;
import com.seven.movie.pay.mvp.contract.SVipBuyContract.View.DefaultImpls;
import com.seven.movie.pay.mvp.model.entity.rep.WalletPayNewp;
import com.seven.movie.pay.mvp.presenter.SVipBuyPresenter;
import com.seven.movie.pay.mvp.ui.widget.WalletModelView.OnWalletListener;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"com/seven/movie/pay/mvp/ui/fragment/SVipBuyFragment$showWalletView$1", "Lcom/seven/movie/pay/mvp/ui/widget/WalletModelView$OnWalletListener;", "onWalletSelectData", "", "walletPayNewp", "Lcom/seven/movie/pay/mvp/model/entity/rep/WalletPayNewp;", "module_pay_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class SVipBuyFragment$showWalletView$1 implements OnWalletListener {
    final /* synthetic */ SVipBuyFragment this$0;

    SVipBuyFragment$showWalletView$1(SVipBuyFragment sVipBuyFragment) {
        this.this$0 = sVipBuyFragment;
    }

    public void onWalletSelectData(@NotNull WalletPayNewp walletPayNewp) {
        Intrinsics.checkNotNullParameter(walletPayNewp, "walletPayNewp");
        SVipBuyFragment.access$setPayId$p(this.this$0, walletPayNewp.getGoodsId());
        SVipBuyFragment sVipBuyFragment = this.this$0;
        Integer prices = walletPayNewp.getPrices();
        SVipBuyFragment.access$setMoney$p(sVipBuyFragment, prices != null ? prices.intValue() : 0);
        sVipBuyFragment = this.this$0;
        String emptyString = StringUtils.emptyString(walletPayNewp.getGoodsName());
        Intrinsics.checkNotNullExpressionValue(emptyString, "StringUtils.emptyString(walletPayNewp.goodsName)");
        SVipBuyFragment.access$setBuyName$p(sVipBuyFragment, emptyString);
        SVipBuyPresenter access$getMPresenter$p = SVipBuyFragment.access$getMPresenter$p(this.this$0);
        if (access$getMPresenter$p != null) {
            access$getMPresenter$p.setWalletPrice(SVipBuyFragment.access$getMoney$p(this.this$0));
        }
        access$getMPresenter$p = SVipBuyFragment.access$getMPresenter$p(this.this$0);
        if (access$getMPresenter$p != null) {
            access$getMPresenter$p.setEnableBtn(SVipBuyFragment.access$getMoney$p(this.this$0));
        }
        View view = this.this$0;
        DefaultImpls.setDefualtPrice$default(view, SVipBuyFragment.access$getMoney$p(view), walletPayNewp.getGiftCounts(), walletPayNewp.isHasFirstPay(), false, 8, null);
    }
}
