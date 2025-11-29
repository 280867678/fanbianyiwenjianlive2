package com.google.android.material.transition;

import android.graphics.RectF;
import androidx.annotation.NonNull;
import com.google.android.material.shape.CornerSize;
import com.google.android.material.shape.RelativeCornerSize;
import com.google.android.material.shape.ShapeAppearanceModel.CornerSizeUnaryOperator;

class TransitionUtils$1 implements CornerSizeUnaryOperator {
    final /* synthetic */ RectF val$bounds;

    TransitionUtils$1(RectF rectF) {
        this.val$bounds = rectF;
    }

    @NonNull
    public CornerSize apply(@NonNull CornerSize cornerSize) {
        return cornerSize instanceof RelativeCornerSize ? cornerSize : new RelativeCornerSize(cornerSize.getCornerSize(this.val$bounds) / this.val$bounds.height());
    }
}
