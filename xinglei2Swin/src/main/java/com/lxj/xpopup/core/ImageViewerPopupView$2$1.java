package com.lxj.xpopup.core;

import androidx.annotation.NonNull;
import androidx.transition.Transition;
import androidx.transition.TransitionListenerAdapter;

class ImageViewerPopupView$2$1 extends TransitionListenerAdapter {
    final /* synthetic */ ImageViewerPopupView$2 this$1;

    ImageViewerPopupView$2$1(ImageViewerPopupView$2 imageViewerPopupView$2) {
        this.this$1 = imageViewerPopupView$2;
    }

    public void onTransitionEnd(@NonNull Transition transition) {
        this.this$1.this$0.pager.setVisibility(0);
        this.this$1.this$0.snapshotView.setVisibility(4);
        this.this$1.this$0.showPagerIndicator();
        transition = this.this$1.this$0;
        transition.photoViewContainer.isReleasing = false;
        super.doAfterShow();
    }
}
