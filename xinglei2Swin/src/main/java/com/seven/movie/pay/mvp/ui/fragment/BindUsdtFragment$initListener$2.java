package com.seven.movie.pay.mvp.ui.fragment;

import android.view.View;
import android.view.View.OnClickListener;
import com.seven.movie.pay.R;
import com.seven.movie.pay.mvp.ui.widget.UnBindUsdtView;
import kotlin.Metadata;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 4, 0})
final class BindUsdtFragment$initListener$2 implements OnClickListener {
    final /* synthetic */ BindUsdtFragment this$0;

    BindUsdtFragment$initListener$2(BindUsdtFragment bindUsdtFragment) {
        this.this$0 = bindUsdtFragment;
    }

    public final void onClick(View view) {
        view = BindUsdtFragment.access$getMPresenter$p(this.this$0);
        if (view != null) {
            view.bindErc20(((UnBindUsdtView) this.this$0._$_findCachedViewById(R.id.ubu_usdt)).getUsdtText());
        }
    }
}
