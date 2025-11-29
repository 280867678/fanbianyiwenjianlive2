package com.google.android.material.floatingactionbutton;

import com.google.android.material.floatingactionbutton.FloatingActionButtonImpl.ShadowAnimatorImpl;

class FloatingActionButtonImpl$ResetElevationAnimation extends ShadowAnimatorImpl {
    final /* synthetic */ FloatingActionButtonImpl this$0;

    FloatingActionButtonImpl$ResetElevationAnimation(FloatingActionButtonImpl floatingActionButtonImpl) {
        this.this$0 = floatingActionButtonImpl;
        super(floatingActionButtonImpl, null);
    }

    protected float getTargetShadowSize() {
        return this.this$0.elevation;
    }
}
