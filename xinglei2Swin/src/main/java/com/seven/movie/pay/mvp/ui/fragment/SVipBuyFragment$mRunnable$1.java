package com.seven.movie.pay.mvp.ui.fragment;

import android.widget.LinearLayout;
import androidx.core.widget.NestedScrollView;
import com.seven.movie.pay.R;
import com.seven.movie.pay.mvp.presenter.SVipBuyPresenter;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 4, 0})
final class SVipBuyFragment$mRunnable$1 implements Runnable {
    final /* synthetic */ SVipBuyFragment this$0;

    SVipBuyFragment$mRunnable$1(SVipBuyFragment sVipBuyFragment) {
        this.this$0 = sVipBuyFragment;
    }

    public final void run() {
        NestedScrollView nestedScrollView = (NestedScrollView) this.this$0._$_findCachedViewById(R.id.nv_scroll);
        Intrinsics.checkNotNullExpressionValue(nestedScrollView, "nv_scroll");
        nestedScrollView.setVisibility(0);
        LinearLayout linearLayout = (LinearLayout) this.this$0._$_findCachedViewById(R.id.ll_payment);
        Intrinsics.checkNotNullExpressionValue(linearLayout, "ll_payment");
        linearLayout.setVisibility(0);
        SVipBuyPresenter access$getMPresenter$p = SVipBuyFragment.access$getMPresenter$p(this.this$0);
        if (access$getMPresenter$p != null) {
            access$getMPresenter$p.init(this.this$0.getArguments());
        }
    }
}
