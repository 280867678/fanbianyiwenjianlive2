package com.seven.movie.commonres.widget.shadow;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Bitmap.Config;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Path.Direction;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.Shader.TileMode;
import androidx.annotation.NonNull;
import com.bumptech.glide.Glide;
import com.bumptech.glide.load.Transformation;
import com.bumptech.glide.load.engine.Resource;
import com.bumptech.glide.load.engine.bitmap_recycle.BitmapPool;
import com.bumptech.glide.load.resource.bitmap.BitmapResource;
import java.security.MessageDigest;

class GlideRoundTransform implements Transformation<Bitmap> {
    private boolean isLeftBottom;
    private boolean isLeftTop;
    private boolean isRightBottom;
    private boolean isRightTop;
    private float leftBottom_radius;
    private float leftTop_radius;
    private BitmapPool mBitmapPool;
    private float rightBottom_radius;
    private float rightTop_radius;

    public void updateDiskCacheKey(@NonNull MessageDigest messageDigest) {
    }

    public GlideRoundTransform(Context context, float f, float f2, float f3, float f4) {
        this.mBitmapPool = Glide.get(context).getBitmapPool();
        this.leftTop_radius = f;
        if (f != 0.0f) {
            this.isLeftTop = true;
        }
        this.leftBottom_radius = f2;
        if (f2 != 0.0f) {
            this.isLeftBottom = true;
        }
        this.rightTop_radius = f3;
        if (f3 != 0.0f) {
            this.isRightTop = true;
        }
        this.rightBottom_radius = f4;
        if (f4 != 0.0f) {
            this.isRightBottom = true;
        }
    }

    @NonNull
    public Resource<Bitmap> transform(@NonNull Context context, @NonNull Resource<Bitmap> resource, int i, int i2) {
        int width;
        int width2;
        Bitmap bitmap = (Bitmap) resource.get();
        float f;
        if (i > i2) {
            resource = (float) i2;
            i = (float) i;
            f = resource / i;
            width = bitmap.getWidth();
            width2 = (int) (((float) bitmap.getWidth()) * f);
            if (width2 > bitmap.getHeight()) {
                i /= resource;
                width2 = bitmap.getHeight();
                width = (int) (((float) bitmap.getHeight()) * i);
            }
        } else if (i < i2) {
            resource = (float) i;
            i = (float) i2;
            f = resource / i;
            width = bitmap.getHeight();
            width2 = (int) (((float) bitmap.getHeight()) * f);
            if (width2 > bitmap.getWidth()) {
                i /= resource;
                width = bitmap.getWidth();
                width2 = (int) (((float) bitmap.getWidth()) * i);
            } else {
                int i3 = width;
                width = width2;
                width2 = i3;
            }
        } else {
            width = bitmap.getHeight();
            width2 = width;
        }
        i = ((float) width2) / ((float) i2);
        this.leftTop_radius *= i;
        this.leftBottom_radius *= i;
        this.rightTop_radius *= i;
        this.rightBottom_radius *= i;
        resource = this.mBitmapPool.get(width, width2, Config.ARGB_8888);
        if (resource == null) {
            resource = Bitmap.createBitmap(width, width2, Config.ARGB_8888);
        }
        i = new Canvas(resource);
        i2 = new Paint();
        TileMode tileMode = TileMode.CLAMP;
        Shader bitmapShader = new BitmapShader(bitmap, tileMode, tileMode);
        int width3 = (bitmap.getWidth() - width) / 2;
        context = (bitmap.getHeight() - width2) / 2;
        if (!(width3 == 0 && context == null)) {
            Matrix matrix = new Matrix();
            matrix.setTranslate((float) (-width3), (float) (-context));
            bitmapShader.setLocalMatrix(matrix);
        }
        i2.setShader(bitmapShader);
        i2.setAntiAlias(true);
        RectF rectF = new RectF(0.0f, 0.0f, (float) i.getWidth(), (float) i.getHeight());
        r2 = new float[8];
        float f2 = this.leftTop_radius;
        r2[0] = f2;
        r2[1] = f2;
        context = this.rightTop_radius;
        r2[2] = context;
        r2[3] = context;
        float f3 = this.rightBottom_radius;
        r2[4] = f3;
        r2[5] = f3;
        f3 = this.leftBottom_radius;
        r2[6] = f3;
        r2[7] = f3;
        context = new Path();
        context.addRoundRect(rectF, r2, Direction.CW);
        i.drawPath(context, i2);
        return BitmapResource.obtain(resource, this.mBitmapPool);
    }
}
