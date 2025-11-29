package com.seven.movie.dialog.view;

import android.view.View;
import android.view.View.OnClickListener;
import kotlin.Metadata;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 4, 0})
final class HotfixView2$initWidget$2 implements OnClickListener {
    final /* synthetic */ HotfixView2 this$0;

    HotfixView2$initWidget$2(HotfixView2 hotfixView2) {
        this.this$0 = hotfixView2;
    }

    public final void onClick(View view) {
        if (HotfixView2.access$isSelectStatus$p(this.this$0) != null) {
            HotfixView2.access$showUncheckView(this.this$0);
        } else {
            HotfixView2.access$showCheckView(this.this$0);
        }
        view = this.this$0;
        HotfixView2.access$setSelectStatus$p(view, HotfixView2.access$isSelectStatus$p(view) ^ 1);
    }
}
