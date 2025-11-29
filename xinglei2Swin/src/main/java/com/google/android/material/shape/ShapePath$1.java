package com.google.android.material.shape;

import android.graphics.Canvas;
import android.graphics.Matrix;
import com.google.android.material.shadow.ShadowRenderer;
import com.google.android.material.shape.ShapePath.ShadowCompatOperation;
import java.util.List;

class ShapePath$1 extends ShadowCompatOperation {
    final /* synthetic */ ShapePath this$0;
    final /* synthetic */ List val$operations;
    final /* synthetic */ Matrix val$transform;

    ShapePath$1(ShapePath shapePath, List list, Matrix matrix) {
        this.this$0 = shapePath;
        this.val$operations = list;
        this.val$transform = matrix;
    }

    public void draw(Matrix matrix, ShadowRenderer shadowRenderer, int i, Canvas canvas) {
        for (ShadowCompatOperation draw : this.val$operations) {
            draw.draw(this.val$transform, shadowRenderer, i, canvas);
        }
    }
}
