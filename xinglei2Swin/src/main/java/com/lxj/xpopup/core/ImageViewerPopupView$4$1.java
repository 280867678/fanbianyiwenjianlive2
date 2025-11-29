package com.lxj.xpopup.core;

import androidx.annotation.NonNull;
import androidx.transition.Transition;
import androidx.transition.TransitionListenerAdapter;

class ImageViewerPopupView$4$1 extends TransitionListenerAdapter {
    final /* synthetic */ ImageViewerPopupView$4 this$1;

    ImageViewerPopupView$4$1(ImageViewerPopupView$4 imageViewerPopupView$4) {
        this.this$1 = imageViewerPopupView$4;
    }

    public void onTransitionEnd(@NonNull Transition transition) {
        this.this$1.this$0.doAfterDismiss();
        this.this$1.this$0.pager.setVisibility(4);
        this.this$1.this$0.snapshotView.setVisibility(0);
        this.this$1.this$0.pager.setScaleX(1.0f);
        this.this$1.this$0.pager.setScaleY(1.0f);
        this.this$1.this$0.snapshotView.setScaleX(1.0f);
        this.this$1.this$0.snapshotView.setScaleY(1.0f);
        this.this$1.this$0.placeholderView.setVisibility(4);
    }
}
