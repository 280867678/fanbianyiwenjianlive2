package com.seven.movie.pay.mvp.ui.fragment;

import android.view.View;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.seven.movie.commonres.widget.marquee.MarqueeProvider;
import com.seven.movie.commonres.widget.marquee.MarqueeProvider.-CC;
import com.seven.movie.pay.R;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u00032\u000e\u0010\u0005\u001a\n \u0004*\u0004\u0018\u00010\u00060\u00062\u0006\u0010\u0007\u001a\u00020\bH\n¢\u0006\u0002\b\t"}, d2 = {"<anonymous>", "", "model", "", "kotlin.jvm.PlatformType", "itemView", "Landroid/view/View;", "position", "", "setUpItem"}, k = 3, mv = {1, 4, 0})
final class SVipBuyFragment$showVipMarquee$1<T> implements MarqueeProvider<String> {
    final /* synthetic */ SVipBuyFragment this$0;

    SVipBuyFragment$showVipMarquee$1(SVipBuyFragment sVipBuyFragment) {
        this.this$0 = sVipBuyFragment;
    }

    public /* synthetic */ View providerItemView() {
        return -CC.$default$providerItemView(this);
    }

    public final void setUpItem(String str, View view, int i) {
        if (view != null) {
            TextView textView = (TextView) view;
            i = this.this$0.getActivity();
            Intrinsics.checkNotNull(i);
            textView.setTextColor(ContextCompat.getColor(i, R.color.public_white));
            textView.setText(str);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type android.widget.TextView");
    }
}
