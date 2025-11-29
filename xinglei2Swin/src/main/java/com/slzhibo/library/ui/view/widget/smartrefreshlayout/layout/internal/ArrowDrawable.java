package com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.internal;

import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.Rect;
import androidx.annotation.NonNull;

public class ArrowDrawable extends PaintDrawable {
    private int mHeight = 0;
    private Path mPath = new Path();
    private int mWidth = 0;

    public void draw(@NonNull Canvas canvas) {
        Rect bounds = getBounds();
        int width = bounds.width();
        int height = bounds.height();
        if (!(this.mWidth == width && this.mHeight == height)) {
            int i = (width * 30) / 225;
            this.mPath.reset();
            float f = (float) i;
            float f2 = f * 0.70710677f;
            float f3 = f / 0.70710677f;
            float f4 = (float) width;
            float f5 = f4 / 2.0f;
            float f6 = (float) height;
            this.mPath.moveTo(f5, f6);
            float f7 = f6 / 2.0f;
            this.mPath.lineTo(0.0f, f7);
            float f8 = f7 - f2;
            this.mPath.lineTo(f2, f8);
            f /= 2.0f;
            float f9 = f5 - f;
            f6 = (f6 - f3) - f;
            this.mPath.lineTo(f9, f6);
            this.mPath.lineTo(f9, 0.0f);
            f5 += f;
            this.mPath.lineTo(f5, 0.0f);
            this.mPath.lineTo(f5, f6);
            this.mPath.lineTo(f4 - f2, f8);
            this.mPath.lineTo(f4, f7);
            this.mPath.close();
            this.mWidth = width;
            this.mHeight = height;
        }
        canvas.drawPath(this.mPath, this.mPaint);
    }
}
