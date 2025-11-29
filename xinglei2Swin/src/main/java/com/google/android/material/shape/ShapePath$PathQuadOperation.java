package com.google.android.material.shape;

import android.graphics.Matrix;
import android.graphics.Path;
import androidx.annotation.NonNull;
import com.google.android.material.shape.ShapePath.PathOperation;

public class ShapePath$PathQuadOperation extends PathOperation {
    @Deprecated
    public float controlX;
    @Deprecated
    public float controlY;
    @Deprecated
    public float endX;
    @Deprecated
    public float endY;

    public void applyToPath(@NonNull Matrix matrix, @NonNull Path path) {
        Matrix matrix2 = this.matrix;
        matrix.invert(matrix2);
        path.transform(matrix2);
        path.quadTo(getControlX(), getControlY(), getEndX(), getEndY());
        path.transform(matrix);
    }

    private float getEndX() {
        return this.endX;
    }

    private void setEndX(float f) {
        this.endX = f;
    }

    private float getControlY() {
        return this.controlY;
    }

    private void setControlY(float f) {
        this.controlY = f;
    }

    private float getEndY() {
        return this.endY;
    }

    private void setEndY(float f) {
        this.endY = f;
    }

    private float getControlX() {
        return this.controlX;
    }

    private void setControlX(float f) {
        this.controlX = f;
    }
}
