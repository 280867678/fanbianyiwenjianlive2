package com.google.android.material.floatingactionbutton;

import android.graphics.Matrix;
import androidx.annotation.NonNull;
import com.google.android.material.animation.MatrixEvaluator;

class FloatingActionButtonImpl$3 extends MatrixEvaluator {
    final /* synthetic */ FloatingActionButtonImpl this$0;

    FloatingActionButtonImpl$3(FloatingActionButtonImpl floatingActionButtonImpl) {
        this.this$0 = floatingActionButtonImpl;
    }

    public Matrix evaluate(float f, @NonNull Matrix matrix, @NonNull Matrix matrix2) {
        FloatingActionButtonImpl.access$202(this.this$0, f);
        return super.evaluate(f, matrix, matrix2);
    }
}
