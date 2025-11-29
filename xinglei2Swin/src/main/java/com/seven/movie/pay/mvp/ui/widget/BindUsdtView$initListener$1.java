package com.seven.movie.pay.mvp.ui.widget;

import android.view.View;
import android.view.View.OnClickListener;
import com.seven.movie.commonres.widget.WithDrawMoneyDialog;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "v", "Landroid/view/View;", "onClick"}, k = 3, mv = {1, 4, 0})
final class BindUsdtView$initListener$1 implements OnClickListener {
    final /* synthetic */ BindUsdtView this$0;

    BindUsdtView$initListener$1(BindUsdtView bindUsdtView) {
        this.this$0 = bindUsdtView;
    }

    public final void onClick(@Nullable View view) {
        view = this.this$0.getPayOnClickListener();
        if (view != null) {
            WithDrawMoneyDialog access$getMoneyDialog$p = this.this$0.moneyDialog;
            view.payOnClick(String.valueOf((access$getMoneyDialog$p != null ? access$getMoneyDialog$p.getWithMoney() : 0) / 100));
        }
        view = this.this$0.moneyDialog;
        if (view != null) {
            view.dismiss();
        }
    }
}
