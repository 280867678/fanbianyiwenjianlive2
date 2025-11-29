package com.google.android.material.shape;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.RectF;
import androidx.annotation.NonNull;
import com.google.android.material.shadow.ShadowRenderer;
import com.google.android.material.shape.ShapePath.ShadowCompatOperation;

class ShapePath$ArcShadowOperation extends ShadowCompatOperation {
    private final ShapePath$PathArcOperation operation;

    public ShapePath$ArcShadowOperation(ShapePath$PathArcOperation shapePath$PathArcOperation) {
        this.operation = shapePath$PathArcOperation;
    }

    public void draw(Matrix matrix, @NonNull ShadowRenderer shadowRenderer, int i, @NonNull Canvas canvas) {
        float access$800 = this.operation.getStartAngle();
        float access$900 = this.operation.getSweepAngle();
        shadowRenderer.drawCornerShadow(canvas, matrix, new RectF(this.operation.getLeft(), this.operation.getTop(), this.operation.getRight(), this.operation.getBottom()), i, access$800, access$900);
    }
}
