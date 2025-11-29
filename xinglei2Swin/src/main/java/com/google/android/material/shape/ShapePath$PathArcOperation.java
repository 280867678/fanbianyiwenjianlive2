package com.google.android.material.shape;

import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.RectF;
import androidx.annotation.NonNull;
import com.google.android.material.shape.ShapePath.PathOperation;

public class ShapePath$PathArcOperation extends PathOperation {
    private static final RectF rectF = new RectF();
    @Deprecated
    public float bottom;
    @Deprecated
    public float left;
    @Deprecated
    public float right;
    @Deprecated
    public float startAngle;
    @Deprecated
    public float sweepAngle;
    @Deprecated
    public float top;

    public ShapePath$PathArcOperation(float f, float f2, float f3, float f4) {
        setLeft(f);
        setTop(f2);
        setRight(f3);
        setBottom(f4);
    }

    public void applyToPath(@NonNull Matrix matrix, @NonNull Path path) {
        Matrix matrix2 = this.matrix;
        matrix.invert(matrix2);
        path.transform(matrix2);
        rectF.set(getLeft(), getTop(), getRight(), getBottom());
        path.arcTo(rectF, getStartAngle(), getSweepAngle(), false);
        path.transform(matrix);
    }

    private float getLeft() {
        return this.left;
    }

    private float getTop() {
        return this.top;
    }

    private float getRight() {
        return this.right;
    }

    private float getBottom() {
        return this.bottom;
    }

    private void setLeft(float f) {
        this.left = f;
    }

    private void setTop(float f) {
        this.top = f;
    }

    private void setRight(float f) {
        this.right = f;
    }

    private void setBottom(float f) {
        this.bottom = f;
    }

    private float getStartAngle() {
        return this.startAngle;
    }

    private float getSweepAngle() {
        return this.sweepAngle;
    }

    private void setStartAngle(float f) {
        this.startAngle = f;
    }

    private void setSweepAngle(float f) {
        this.sweepAngle = f;
    }
}
