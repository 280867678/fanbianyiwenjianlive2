package com.seven.movie.dialog.view;

import android.view.ViewGroup.LayoutParams;
import android.widget.TextView;
import androidx.core.widget.NestedScrollView;
import com.seven.movie.commonres.utils.DisplayUtil;
import com.seven.movie.dialog.R;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 4, 0})
final class HotfixView2$showHotfixContent$1 implements Runnable {
    final /* synthetic */ HotfixView2 this$0;

    HotfixView2$showHotfixContent$1(HotfixView2 hotfixView2) {
        this.this$0 = hotfixView2;
    }

    public final void run() {
        TextView textView = (TextView) this.this$0._$_findCachedViewById(R.id.tvHotfixContent);
        Intrinsics.checkNotNullExpressionValue(textView, "tvHotfixContent");
        int height = textView.getHeight();
        float dp2px = DisplayUtil.dp2px(66);
        DisplayUtil.dp2px(132);
        float dp2px2 = DisplayUtil.dp2px(256);
        NestedScrollView nestedScrollView = (NestedScrollView) this.this$0._$_findCachedViewById(R.id.nsvHotfixContentContainer);
        String str = "nsvHotfixContentContainer";
        Intrinsics.checkNotNullExpressionValue(nestedScrollView, str);
        LayoutParams layoutParams = nestedScrollView.getLayoutParams();
        float f = (float) height;
        if (f <= dp2px) {
            layoutParams.height = (int) dp2px;
        } else if (f >= dp2px2) {
            layoutParams.height = (int) dp2px2;
        } else {
            layoutParams.height = -2;
        }
        NestedScrollView nestedScrollView2 = (NestedScrollView) this.this$0._$_findCachedViewById(R.id.nsvHotfixContentContainer);
        Intrinsics.checkNotNullExpressionValue(nestedScrollView2, str);
        nestedScrollView2.setLayoutParams(layoutParams);
    }
}
