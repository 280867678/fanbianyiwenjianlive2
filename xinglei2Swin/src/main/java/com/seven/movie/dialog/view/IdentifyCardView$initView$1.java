package com.seven.movie.dialog.view;

import android.view.View;
import android.view.View.OnClickListener;
import android.widget.LinearLayout;
import com.seven.movie.commonres.utils.BitmapUtil;
import com.seven.movie.commonres.utils.LayoutToBitmapUtils;
import com.seven.movie.dialog.R;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 4, 0})
final class IdentifyCardView$initView$1 implements OnClickListener {
    final /* synthetic */ IdentifyCardView this$0;

    IdentifyCardView$initView$1(IdentifyCardView identifyCardView) {
        this.this$0 = identifyCardView;
    }

    public final void onClick(View view) {
        view = this.this$0.getContext();
        LayoutToBitmapUtils layoutToBitmapUtils = LayoutToBitmapUtils.INSTANCE;
        LinearLayout linearLayout = (LinearLayout) this.this$0._$_findCachedViewById(R.id.ll_layout);
        Intrinsics.checkNotNullExpressionValue(linearLayout, "ll_layout");
        BitmapUtil.save2Album(view, layoutToBitmapUtils.getViewBitmap(linearLayout));
        this.this$0.dismiss();
    }
}
