package com.seven.movie.dialog.view;

import android.view.View;
import android.view.View.OnClickListener;
import com.jess.arms.integration.AppManager;
import kotlin.Metadata;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 4, 0})
final class HotfixView$initWidget$1 implements OnClickListener {
    final /* synthetic */ HotfixView this$0;

    HotfixView$initWidget$1(HotfixView hotfixView) {
        this.this$0 = hotfixView;
    }

    public final void onClick(View view) {
        view = HotfixView.access$getHotfixStatus$p(this.this$0);
        if (view == 1) {
            view = HotfixView.access$getMHotfixBizService$p(this.this$0);
            if (view != null) {
                view.loadHotfix(new HotfixView$initWidget$1$1());
            }
            this.this$0.dismiss();
        } else if (view == 2) {
        } else {
            if (view == 3 || view == 12) {
                AppManager.getAppManager().appExit();
            }
        }
    }
}
