package com.seven.movie.community.mvp.ui.widget;

import android.view.ViewGroup.LayoutParams;
import android.widget.LinearLayout;
import com.jess.arms.utils.ArmsUtils;
import kotlin.Metadata;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 4, 0})
final class OneYuanProgressView$drawProgress$1 implements Runnable {
    final /* synthetic */ int $progress;
    final /* synthetic */ OneYuanProgressView this$0;

    OneYuanProgressView$drawProgress$1(OneYuanProgressView oneYuanProgressView, int i) {
        this.this$0 = oneYuanProgressView;
        this.$progress = i;
    }

    public final void run() {
        if (OneYuanProgressView.access$getProgressBar$p(this.this$0) != null) {
            int width = OneYuanProgressView.access$getProgressBar$p(this.this$0).getWidth();
            int dip2px = ArmsUtils.dip2px(this.this$0.getContext(), 28.0f);
            OneYuanProgressView.access$getProgressRight$p(this.this$0).measure(this.this$0.getWidth(), this.this$0.getHeight());
            int measuredWidth = OneYuanProgressView.access$getProgressRight$p(this.this$0).getMeasuredWidth();
            float f = (float) ((width - dip2px) - measuredWidth);
            float f2 = f / 100.0f;
            LayoutParams layoutParams = OneYuanProgressView.access$getProgressMiddle$p(this.this$0).getLayoutParams();
            String str = "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams";
            if (layoutParams != null) {
                LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
                int i = this.$progress;
                float f3 = ((float) (100 - i)) * f2;
                if (f3 > f2) {
                    OneYuanProgressView.access$getProgressRight$p(this.this$0).setVisibility(0);
                    OneYuanProgressView.access$getProgressLeft$p(this.this$0).setVisibility(0);
                    f2 = f3;
                } else if (i >= 100) {
                    OneYuanProgressView.access$getProgressRight$p(this.this$0).setVisibility(8);
                    OneYuanProgressView.access$getProgressLeft$p(this.this$0).setVisibility(8);
                    f2 = 0.0f;
                } else {
                    OneYuanProgressView.access$getProgressRight$p(this.this$0).setVisibility(0);
                    OneYuanProgressView.access$getProgressLeft$p(this.this$0).setVisibility(0);
                }
                layoutParams2.width = (int) f2;
                OneYuanProgressView.access$getProgressMiddle$p(this.this$0).setLayoutParams(layoutParams2);
                f -= f2;
                if (f2 == 0.0f) {
                    f += (float) measuredWidth;
                }
                LayoutParams layoutParams3 = OneYuanProgressView.access$getProgressUpContainer$p(this.this$0).getLayoutParams();
                if (layoutParams3 != null) {
                    LinearLayout.LayoutParams layoutParams4 = (LinearLayout.LayoutParams) layoutParams3;
                    layoutParams4.leftMargin = (int) f;
                    OneYuanProgressView.access$getProgressUpContainer$p(this.this$0).setLayoutParams(layoutParams4);
                    return;
                }
                throw new NullPointerException(str);
            }
            throw new NullPointerException(str);
        }
    }
}
