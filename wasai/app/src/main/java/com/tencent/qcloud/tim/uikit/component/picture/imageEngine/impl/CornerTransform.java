package com.tencent.qcloud.tim.uikit.component.picture.imageEngine.impl;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import com.bumptech.glide.Glide;
import com.bumptech.glide.load.Transformation;
import com.bumptech.glide.load.p245b.Resource;
import com.bumptech.glide.load.p245b.p246a.BitmapPool;
import com.bumptech.glide.load.p252d.p253a.BitmapResource;
import java.security.MessageDigest;

/* loaded from: classes.dex */
public class CornerTransform implements Transformation<Bitmap> {
    private boolean exceptLeftBottom;
    private boolean exceptLeftTop;
    private boolean exceptRightBottom;
    private boolean exceptRightTop;
    private BitmapPool mBitmapPool;
    private float radius;

    @Override // com.bumptech.glide.load.Key
    public void updateDiskCacheKey(MessageDigest messageDigest) {
    }

    public CornerTransform(Context context, float f) {
        this.mBitmapPool = Glide.m11479a(context).m11482a();
        this.radius = f;
    }

    public void setExceptCorner(boolean z, boolean z2, boolean z3, boolean z4) {
        this.exceptLeftTop = z;
        this.exceptRightTop = z2;
        this.exceptLeftBottom = z3;
        this.exceptRightBottom = z4;
    }

    @Override // com.bumptech.glide.load.Transformation
    public Resource<Bitmap> transform(Context context, Resource<Bitmap> vVar, int i, int i2) {
        int i3;
        int i4;
        Bitmap d = vVar.mo10575d();
        if (i > i2) {
            float f = i2;
            float f2 = i;
            i3 = d.getWidth();
            i4 = (int) (d.getWidth() * (f / f2));
            if (i4 > d.getHeight()) {
                i4 = d.getHeight();
                i3 = (int) (d.getHeight() * (f2 / f));
            }
        } else if (i < i2) {
            float f3 = i;
            float f4 = i2;
            int height = d.getHeight();
            int height2 = (int) (d.getHeight() * (f3 / f4));
            if (height2 > d.getWidth()) {
                i3 = d.getWidth();
                i4 = (int) (d.getWidth() * (f4 / f3));
            } else {
                i3 = height2;
                i4 = height;
            }
        } else {
            i3 = d.getHeight();
            i4 = i3;
        }
        this.radius *= i4 / i2;
        Bitmap a = this.mBitmapPool.mo11019a(i3, i4, Bitmap.Config.ARGB_8888);
        if (a == null) {
            a = Bitmap.createBitmap(i3, i4, Bitmap.Config.ARGB_8888);
        }
        Canvas canvas = new Canvas(a);
        Paint paint = new Paint();
        BitmapShader bitmapShader = new BitmapShader(d, Shader.TileMode.CLAMP, Shader.TileMode.CLAMP);
        int width = (d.getWidth() - i3) / 2;
        int height3 = (d.getHeight() - i4) / 2;
        if (!(width == 0 && height3 == 0)) {
            Matrix matrix = new Matrix();
            matrix.setTranslate(-width, -height3);
            bitmapShader.setLocalMatrix(matrix);
        }
        paint.setShader(bitmapShader);
        paint.setAntiAlias(true);
        RectF rectF = new RectF(0.0f, 0.0f, canvas.getWidth(), canvas.getHeight());
        float f5 = this.radius;
        canvas.drawRoundRect(rectF, f5, f5, paint);
        if (this.exceptLeftTop) {
            float f6 = this.radius;
            canvas.drawRect(0.0f, 0.0f, f6, f6, paint);
        }
        if (this.exceptRightTop) {
            float f7 = this.radius;
            canvas.drawRect(canvas.getWidth() - f7, 0.0f, f7, f7, paint);
        }
        if (this.exceptLeftBottom) {
            float f8 = this.radius;
            canvas.drawRect(0.0f, canvas.getHeight() - f8, f8, canvas.getHeight(), paint);
        }
        if (this.exceptRightBottom) {
            canvas.drawRect(canvas.getWidth() - this.radius, canvas.getHeight() - this.radius, canvas.getWidth(), canvas.getHeight(), paint);
        }
        return BitmapResource.m10688a(a, this.mBitmapPool);
    }
}
