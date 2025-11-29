package com.seven.movie.pay.mvp.ui.fragment;

import com.seven.movie.pay.mvp.presenter.BindUsdtPresenter;
import com.seven.movie.pay.mvp.ui.widget.BindUsdtView.PayOnClickListener;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016¨\u0006\u0006"}, d2 = {"com/seven/movie/pay/mvp/ui/fragment/BindUsdtFragment$initListener$1", "Lcom/seven/movie/pay/mvp/ui/widget/BindUsdtView$PayOnClickListener;", "payOnClick", "", "money", "", "module_pay_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class BindUsdtFragment$initListener$1 implements PayOnClickListener {
    final /* synthetic */ BindUsdtFragment this$0;

    BindUsdtFragment$initListener$1(BindUsdtFragment bindUsdtFragment) {
        this.this$0 = bindUsdtFragment;
    }

    public void payOnClick(@Nullable String str) {
        BindUsdtPresenter access$getMPresenter$p = BindUsdtFragment.access$getMPresenter$p(this.this$0);
        if (access$getMPresenter$p != null) {
            access$getMPresenter$p.payment(str);
        }
    }
}
