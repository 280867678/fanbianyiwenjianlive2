package com.google.android.material.shape;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.RectF;
import androidx.annotation.NonNull;
import com.google.android.material.shadow.ShadowRenderer;
import com.google.android.material.shape.ShapePath.ShadowCompatOperation;

class ShapePath$LineShadowOperation extends ShadowCompatOperation {
    private final ShapePath$PathLineOperation operation;
    private final float startX;
    private final float startY;

    public ShapePath$LineShadowOperation(ShapePath$PathLineOperation shapePath$PathLineOperation, float f, float f2) {
        this.operation = shapePath$PathLineOperation;
        this.startX = f;
        this.startY = f2;
    }

    public void draw(Matrix matrix, @NonNull ShadowRenderer shadowRenderer, int i, @NonNull Canvas canvas) {
        RectF rectF = new RectF(0.0f, 0.0f, (float) Math.hypot((double) (this.operation.y - this.startY), (double) (this.operation.x - this.startX)), 0.0f);
        Matrix matrix2 = new Matrix(matrix);
        matrix2.preTranslate(this.startX, this.startY);
        matrix2.preRotate(getAngle());
        shadowRenderer.drawEdgeShadow(canvas, matrix2, rectF, i);
    }

    float getAngle() {
        return (float) Math.toDegrees(Math.atan((double) ((this.operation.y - this.startY) / (this.operation.x - this.startX))));
    }
}
