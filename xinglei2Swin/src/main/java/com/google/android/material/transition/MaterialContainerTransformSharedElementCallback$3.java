package com.google.android.material.transition;

import android.transition.Transition;
import android.view.Window;

class MaterialContainerTransformSharedElementCallback$3 extends TransitionListenerAdapter {
    final /* synthetic */ MaterialContainerTransformSharedElementCallback this$0;
    final /* synthetic */ Window val$window;

    MaterialContainerTransformSharedElementCallback$3(MaterialContainerTransformSharedElementCallback materialContainerTransformSharedElementCallback, Window window) {
        this.this$0 = materialContainerTransformSharedElementCallback;
        this.val$window = window;
    }

    public void onTransitionStart(Transition transition) {
        MaterialContainerTransformSharedElementCallback.access$000(this.val$window);
    }
}
