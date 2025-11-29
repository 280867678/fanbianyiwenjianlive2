package com.seven.movie.pay.mvp.ui.fragment;

import androidx.core.content.ContextCompat;
import androidx.core.widget.NestedScrollView;
import androidx.core.widget.NestedScrollView.OnScrollChangeListener;
import com.seven.movie.commonres.widget.StatusBar;
import com.seven.movie.pay.R;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u00032\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0006H\n¢\u0006\u0002\b\n"}, d2 = {"<anonymous>", "", "v", "Landroidx/core/widget/NestedScrollView;", "kotlin.jvm.PlatformType", "scrollX", "", "scrollY", "oldScrollX", "oldScrollY", "onScrollChange"}, k = 3, mv = {1, 4, 0})
final class VipBuyNewFragment$initWidget$1 implements OnScrollChangeListener {
    final /* synthetic */ VipBuyNewFragment this$0;

    VipBuyNewFragment$initWidget$1(VipBuyNewFragment vipBuyNewFragment) {
        this.this$0 = vipBuyNewFragment;
    }

    public final void onScrollChange(NestedScrollView nestedScrollView, int i, int i2, int i3, int i4) {
        Intrinsics.checkNotNullExpressionValue(nestedScrollView, "v");
        if (nestedScrollView.getScrollY() > null) {
            ((StatusBar) this.this$0._$_findCachedViewById(R.id.sb_title)).setBackgroundResource(R.drawable.tv_vip_new_bg);
            return;
        }
        StatusBar statusBar = (StatusBar) this.this$0._$_findCachedViewById(R.id.sb_title);
        i = this.this$0.getActivity();
        Intrinsics.checkNotNull(i);
        statusBar.setBackgroundColor(ContextCompat.getColor(i, R.color.transparent));
    }
}
