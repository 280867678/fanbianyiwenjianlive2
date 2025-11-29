package com.google.android.material.transition;

import android.graphics.Canvas;
import com.google.android.material.transition.MaterialContainerTransform.TransitionDrawable;
import com.google.android.material.transition.TransitionUtils.CanvasOperation;

class MaterialContainerTransform$TransitionDrawable$1 implements CanvasOperation {
    final /* synthetic */ TransitionDrawable this$0;

    MaterialContainerTransform$TransitionDrawable$1(TransitionDrawable transitionDrawable) {
        this.this$0 = transitionDrawable;
    }

    public void run(Canvas canvas) {
        TransitionDrawable.access$800(this.this$0).draw(canvas);
    }
}
