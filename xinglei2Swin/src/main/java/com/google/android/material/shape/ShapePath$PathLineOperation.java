package com.google.android.material.shape;

import android.graphics.Matrix;
import android.graphics.Path;
import androidx.annotation.NonNull;
import com.google.android.material.shape.ShapePath.PathOperation;

public class ShapePath$PathLineOperation extends PathOperation {
    private float x;
    private float y;

    public void applyToPath(@NonNull Matrix matrix, @NonNull Path path) {
        Matrix matrix2 = this.matrix;
        matrix.invert(matrix2);
        path.transform(matrix2);
        path.lineTo(this.x, this.y);
        path.transform(matrix);
    }
}
