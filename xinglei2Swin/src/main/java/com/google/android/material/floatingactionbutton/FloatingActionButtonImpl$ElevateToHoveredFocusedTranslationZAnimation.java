package com.google.android.material.floatingactionbutton;

import com.google.android.material.floatingactionbutton.FloatingActionButtonImpl.ShadowAnimatorImpl;

class FloatingActionButtonImpl$ElevateToHoveredFocusedTranslationZAnimation extends ShadowAnimatorImpl {
    final /* synthetic */ FloatingActionButtonImpl this$0;

    FloatingActionButtonImpl$ElevateToHoveredFocusedTranslationZAnimation(FloatingActionButtonImpl floatingActionButtonImpl) {
        this.this$0 = floatingActionButtonImpl;
        super(floatingActionButtonImpl, null);
    }

    protected float getTargetShadowSize() {
        FloatingActionButtonImpl floatingActionButtonImpl = this.this$0;
        return floatingActionButtonImpl.elevation + floatingActionButtonImpl.hoveredFocusedTranslationZ;
    }
}
