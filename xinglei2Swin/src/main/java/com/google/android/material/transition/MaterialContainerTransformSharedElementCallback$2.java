package com.google.android.material.transition;

import android.app.Activity;
import android.transition.Transition;
import android.view.View;

class MaterialContainerTransformSharedElementCallback$2 extends TransitionListenerAdapter {
    final /* synthetic */ MaterialContainerTransformSharedElementCallback this$0;
    final /* synthetic */ Activity val$activity;

    MaterialContainerTransformSharedElementCallback$2(MaterialContainerTransformSharedElementCallback materialContainerTransformSharedElementCallback, Activity activity) {
        this.this$0 = materialContainerTransformSharedElementCallback;
        this.val$activity = activity;
    }

    public void onTransitionEnd(Transition transition) {
        if (!(MaterialContainerTransformSharedElementCallback.access$200() == null || MaterialContainerTransformSharedElementCallback.access$200().get() == null)) {
            ((View) MaterialContainerTransformSharedElementCallback.access$200().get()).setAlpha(1.0f);
            MaterialContainerTransformSharedElementCallback.access$202(null);
        }
        this.val$activity.finish();
        this.val$activity.overridePendingTransition(0, 0);
    }
}
