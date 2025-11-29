package com.lxj.xpopup.widget;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.core.view.ViewCompat;
import androidx.customview.widget.ViewDragHelper.Callback;

class LargeImageViewerContainer$1 extends Callback {
    final /* synthetic */ LargeImageViewerContainer this$0;

    public int getViewVerticalDragRange(@NonNull View view) {
        return 1;
    }

    LargeImageViewerContainer$1(LargeImageViewerContainer largeImageViewerContainer) {
        this.this$0 = largeImageViewerContainer;
    }

    public boolean tryCaptureView(@NonNull View view, int i) {
        return this.this$0.isReleasing ^ 1;
    }

    public int clampViewPositionVertical(@NonNull View view, int i, int i2) {
        view = this.this$0.viewPager.getTop() + (i2 / 2);
        if (view >= null) {
            return Math.min(view, LargeImageViewerContainer.access$000(this.this$0));
        }
        return -Math.min(-view, LargeImageViewerContainer.access$000(this.this$0));
    }

    public void onViewPositionChanged(@NonNull View view, int i, int i2, int i3, int i4) {
        super.onViewPositionChanged(view, i, i2, i3, i4);
        i = this.this$0.viewPager;
        if (view != i) {
            i.offsetTopAndBottom(i4);
        }
        i = (((float) Math.abs(i2)) * 1065353216) / ((float) LargeImageViewerContainer.access$000(this.this$0));
        i2 = 1065353216 - (1045220557 * i);
        this.this$0.viewPager.setScaleX(i2);
        this.this$0.viewPager.setScaleY(i2);
        view.setScaleX(i2);
        view.setScaleY(i2);
        if (LargeImageViewerContainer.access$100(this.this$0) != null) {
            LargeImageViewerContainer.access$100(this.this$0).onDragChange(i4, i2, i);
        }
    }

    public void onViewReleased(@NonNull View view, float f, float f2) {
        super.onViewReleased(view, f, f2);
        if (Math.abs(view.getTop()) <= LargeImageViewerContainer.access$200(this.this$0)) {
            LargeImageViewerContainer.access$300(this.this$0).smoothSlideViewTo(this.this$0.viewPager, 0, 0);
            LargeImageViewerContainer.access$300(this.this$0).smoothSlideViewTo(view, 0, 0);
            ViewCompat.postInvalidateOnAnimation(this.this$0);
        } else if (LargeImageViewerContainer.access$100(this.this$0) != null) {
            LargeImageViewerContainer.access$100(this.this$0).onRelease();
        }
    }
}
