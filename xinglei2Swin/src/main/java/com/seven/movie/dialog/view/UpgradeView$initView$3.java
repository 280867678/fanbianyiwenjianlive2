package com.seven.movie.dialog.view;

import android.content.Context;
import android.view.View;
import android.view.View.OnClickListener;
import com.jess.arms.integration.AppManager;
import com.seven.movie.commonres.utils.BitmapUtil;
import com.seven.movie.commonres.utils.LayoutToBitmapUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 4, 0})
final class UpgradeView$initView$3 implements OnClickListener {
    final /* synthetic */ UpgradeView this$0;

    UpgradeView$initView$3(UpgradeView upgradeView) {
        this.this$0 = upgradeView;
    }

    public final void onClick(View view) {
        view = AppManager.getAppManager();
        Intrinsics.checkNotNullExpressionValue(view, "AppManager.getAppManager()");
        view = view.getTopActivity();
        LayoutToBitmapUtils layoutToBitmapUtils = LayoutToBitmapUtils.INSTANCE;
        Context context = this.this$0.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "context");
        BitmapUtil.save2Album(view, layoutToBitmapUtils.identifyCardViewToBitmap(context));
    }
}
