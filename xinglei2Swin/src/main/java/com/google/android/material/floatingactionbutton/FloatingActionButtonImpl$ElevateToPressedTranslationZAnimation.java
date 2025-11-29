package com.google.android.material.floatingactionbutton;

import com.google.android.material.floatingactionbutton.FloatingActionButtonImpl.ShadowAnimatorImpl;

class FloatingActionButtonImpl$ElevateToPressedTranslationZAnimation extends ShadowAnimatorImpl {
    final /* synthetic */ FloatingActionButtonImpl this$0;

    FloatingActionButtonImpl$ElevateToPressedTranslationZAnimation(FloatingActionButtonImpl floatingActionButtonImpl) {
        this.this$0 = floatingActionButtonImpl;
        super(floatingActionButtonImpl, null);
    }

    protected float getTargetShadowSize() {
        FloatingActionButtonImpl floatingActionButtonImpl = this.this$0;
        return floatingActionButtonImpl.elevation + floatingActionButtonImpl.pressedTranslationZ;
    }
}
