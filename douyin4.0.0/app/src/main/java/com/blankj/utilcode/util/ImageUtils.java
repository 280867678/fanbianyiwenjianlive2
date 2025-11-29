package com.blankj.utilcode.util;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.media.ExifInterface;
import android.os.Build;
import android.renderscript.Allocation;
import android.renderscript.Element;
import android.renderscript.RenderScript;
import android.renderscript.ScriptIntrinsicBlur;
import android.util.Log;
import android.view.View;
import androidx.annotation.ColorInt;
import androidx.annotation.DrawableRes;
import androidx.annotation.FloatRange;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.core.content.ContextCompat;
import androidx.core.view.MotionEventCompat;
import androidx.core.view.ViewCompat;
import java.io.BufferedOutputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileDescriptor;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Array;

/* loaded from: classes.dex */
public final class ImageUtils {
    private ImageUtils() {
        throw new UnsupportedOperationException("u can't instantiate me...");
    }

    /* renamed from: a */
    public static byte[] m31544a(Bitmap bitmap) {
        return m31520a(bitmap, Bitmap.CompressFormat.PNG, 100);
    }

    /* renamed from: a */
    public static byte[] m31520a(Bitmap bitmap, Bitmap.CompressFormat compressFormat, int i) {
        if (bitmap == null) {
            return null;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        bitmap.compress(compressFormat, i, byteArrayOutputStream);
        return byteArrayOutputStream.toByteArray();
    }

    /* renamed from: a */
    public static Bitmap m31491a(byte[] bArr) {
        if (bArr == null || bArr.length == 0) {
            return null;
        }
        return BitmapFactory.decodeByteArray(bArr, 0, bArr.length);
    }

    /* renamed from: a */
    public static Bitmap m31502a(Drawable drawable) {
        Bitmap bitmap;
        if (drawable instanceof BitmapDrawable) {
            BitmapDrawable bitmapDrawable = (BitmapDrawable) drawable;
            if (bitmapDrawable.getBitmap() != null) {
                return bitmapDrawable.getBitmap();
            }
        }
        if (drawable.getIntrinsicWidth() <= 0 || drawable.getIntrinsicHeight() <= 0) {
            bitmap = Bitmap.createBitmap(1, 1, drawable.getOpacity() != -1 ? Bitmap.Config.ARGB_8888 : Bitmap.Config.RGB_565);
        } else {
            bitmap = Bitmap.createBitmap(drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight(), drawable.getOpacity() != -1 ? Bitmap.Config.ARGB_8888 : Bitmap.Config.RGB_565);
        }
        Canvas canvas = new Canvas(bitmap);
        drawable.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
        drawable.draw(canvas);
        return bitmap;
    }

    /* renamed from: b */
    public static Drawable m31488b(Bitmap bitmap) {
        if (bitmap == null) {
            return null;
        }
        return new BitmapDrawable(C1973bg.m29992a().getResources(), bitmap);
    }

    /* renamed from: b */
    public static byte[] m31477b(Drawable drawable) {
        if (drawable == null) {
            return null;
        }
        return m31544a(m31502a(drawable));
    }

    /* renamed from: a */
    public static byte[] m31501a(Drawable drawable, Bitmap.CompressFormat compressFormat, int i) {
        if (drawable == null) {
            return null;
        }
        return m31520a(m31502a(drawable), compressFormat, i);
    }

    /* renamed from: b */
    public static Drawable m31473b(byte[] bArr) {
        return m31488b(m31491a(bArr));
    }

    /* renamed from: a */
    public static Bitmap m31500a(View view) {
        Bitmap bitmap;
        if (view == null) {
            return null;
        }
        boolean isDrawingCacheEnabled = view.isDrawingCacheEnabled();
        boolean willNotCacheDrawing = view.willNotCacheDrawing();
        view.setDrawingCacheEnabled(true);
        view.setWillNotCacheDrawing(false);
        Bitmap drawingCache = view.getDrawingCache();
        if (drawingCache == null) {
            view.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
            view.layout(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight());
            view.buildDrawingCache();
            Bitmap drawingCache2 = view.getDrawingCache();
            if (drawingCache2 != null) {
                bitmap = Bitmap.createBitmap(drawingCache2);
            } else {
                bitmap = Bitmap.createBitmap(view.getMeasuredWidth(), view.getMeasuredHeight(), Bitmap.Config.ARGB_8888);
                view.draw(new Canvas(bitmap));
            }
        } else {
            bitmap = Bitmap.createBitmap(drawingCache);
        }
        view.destroyDrawingCache();
        view.setWillNotCacheDrawing(willNotCacheDrawing);
        view.setDrawingCacheEnabled(isDrawingCacheEnabled);
        return bitmap;
    }

    /* renamed from: a */
    public static Bitmap m31499a(File file) {
        if (file == null) {
            return null;
        }
        return BitmapFactory.decodeFile(file.getAbsolutePath());
    }

    /* renamed from: a */
    public static Bitmap m31498a(File file, int i, int i2) {
        if (file == null) {
            return null;
        }
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeFile(file.getAbsolutePath(), options);
        options.inSampleSize = m31503a(options, i, i2);
        options.inJustDecodeBounds = false;
        return BitmapFactory.decodeFile(file.getAbsolutePath(), options);
    }

    /* renamed from: a */
    public static Bitmap m31493a(String str) {
        if (UtilsBridge.m29853o(str)) {
            return null;
        }
        return BitmapFactory.decodeFile(str);
    }

    /* renamed from: a */
    public static Bitmap m31492a(String str, int i, int i2) {
        if (UtilsBridge.m29853o(str)) {
            return null;
        }
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeFile(str, options);
        options.inSampleSize = m31503a(options, i, i2);
        options.inJustDecodeBounds = false;
        return BitmapFactory.decodeFile(str, options);
    }

    /* renamed from: a */
    public static Bitmap m31495a(InputStream inputStream) {
        if (inputStream == null) {
            return null;
        }
        return BitmapFactory.decodeStream(inputStream);
    }

    /* renamed from: a */
    public static Bitmap m31494a(InputStream inputStream, int i, int i2) {
        if (inputStream == null) {
            return null;
        }
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeStream(inputStream, null, options);
        options.inSampleSize = m31503a(options, i, i2);
        options.inJustDecodeBounds = false;
        return BitmapFactory.decodeStream(inputStream, null, options);
    }

    /* renamed from: a */
    public static Bitmap m31490a(byte[] bArr, int i) {
        if (bArr.length == 0) {
            return null;
        }
        return BitmapFactory.decodeByteArray(bArr, i, bArr.length);
    }

    /* renamed from: a */
    public static Bitmap m31489a(byte[] bArr, int i, int i2, int i3) {
        if (bArr.length == 0) {
            return null;
        }
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeByteArray(bArr, i, bArr.length, options);
        options.inSampleSize = m31503a(options, i2, i3);
        options.inJustDecodeBounds = false;
        return BitmapFactory.decodeByteArray(bArr, i, bArr.length, options);
    }

    /* renamed from: a */
    public static Bitmap m31546a(@DrawableRes int i) {
        Drawable a = ContextCompat.m39737a(C1973bg.m29992a(), i);
        Canvas canvas = new Canvas();
        Bitmap createBitmap = Bitmap.createBitmap(a.getIntrinsicWidth(), a.getIntrinsicHeight(), Bitmap.Config.ARGB_8888);
        canvas.setBitmap(createBitmap);
        a.setBounds(0, 0, a.getIntrinsicWidth(), a.getIntrinsicHeight());
        a.draw(canvas);
        return createBitmap;
    }

    /* renamed from: a */
    public static Bitmap m31545a(@DrawableRes int i, int i2, int i3) {
        BitmapFactory.Options options = new BitmapFactory.Options();
        Resources resources = C1973bg.m29992a().getResources();
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeResource(resources, i, options);
        options.inSampleSize = m31503a(options, i2, i3);
        options.inJustDecodeBounds = false;
        return BitmapFactory.decodeResource(resources, i, options);
    }

    /* renamed from: a */
    public static Bitmap m31497a(FileDescriptor fileDescriptor) {
        if (fileDescriptor == null) {
            return null;
        }
        return BitmapFactory.decodeFileDescriptor(fileDescriptor);
    }

    /* renamed from: a */
    public static Bitmap m31496a(FileDescriptor fileDescriptor, int i, int i2) {
        if (fileDescriptor == null) {
            return null;
        }
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeFileDescriptor(fileDescriptor, null, options);
        options.inSampleSize = m31503a(options, i, i2);
        options.inJustDecodeBounds = false;
        return BitmapFactory.decodeFileDescriptor(fileDescriptor, null, options);
    }

    /* renamed from: a */
    public static Bitmap m31534a(@NonNull Bitmap bitmap, @ColorInt int i) {
        if (bitmap != null) {
            return m31524a(bitmap, i, false);
        }
        throw new NullPointerException("Argument 'src' of type Bitmap (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public static Bitmap m31524a(@NonNull Bitmap bitmap, @ColorInt int i, boolean z) {
        if (bitmap == null) {
            throw new NullPointerException("Argument 'src' of type Bitmap (#0 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (m31445f(bitmap)) {
            return null;
        } else {
            if (!z) {
                bitmap = bitmap.copy(bitmap.getConfig(), true);
            }
            new Canvas(bitmap).drawColor(i, PorterDuff.Mode.DARKEN);
            return bitmap;
        }
    }

    /* renamed from: a */
    public static Bitmap m31531a(Bitmap bitmap, int i, int i2) {
        return m31526a(bitmap, i, i2, false);
    }

    /* renamed from: a */
    public static Bitmap m31526a(Bitmap bitmap, int i, int i2, boolean z) {
        if (m31445f(bitmap)) {
            return null;
        }
        Bitmap createScaledBitmap = Bitmap.createScaledBitmap(bitmap, i, i2, true);
        if (z && !bitmap.isRecycled() && createScaledBitmap != bitmap) {
            bitmap.recycle();
        }
        return createScaledBitmap;
    }

    /* renamed from: a */
    public static Bitmap m31542a(Bitmap bitmap, float f, float f2) {
        return m31539a(bitmap, f, f2, false);
    }

    /* renamed from: a */
    public static Bitmap m31539a(Bitmap bitmap, float f, float f2, boolean z) {
        if (m31445f(bitmap)) {
            return null;
        }
        Matrix matrix = new Matrix();
        matrix.setScale(f, f2);
        Bitmap createBitmap = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
        if (z && !bitmap.isRecycled() && createBitmap != bitmap) {
            bitmap.recycle();
        }
        return createBitmap;
    }

    /* renamed from: a */
    public static Bitmap m31528a(Bitmap bitmap, int i, int i2, int i3, int i4) {
        return m31527a(bitmap, i, i2, i3, i4, false);
    }

    /* renamed from: a */
    public static Bitmap m31527a(Bitmap bitmap, int i, int i2, int i3, int i4, boolean z) {
        if (m31445f(bitmap)) {
            return null;
        }
        Bitmap createBitmap = Bitmap.createBitmap(bitmap, i, i2, i3, i4);
        if (z && !bitmap.isRecycled() && createBitmap != bitmap) {
            bitmap.recycle();
        }
        return createBitmap;
    }

    /* renamed from: b */
    public static Bitmap m31486b(Bitmap bitmap, float f, float f2) {
        return m31540a(bitmap, f, f2, 0.0f, 0.0f, false);
    }

    /* renamed from: b */
    public static Bitmap m31485b(Bitmap bitmap, float f, float f2, boolean z) {
        return m31540a(bitmap, f, f2, 0.0f, 0.0f, z);
    }

    /* renamed from: a */
    public static Bitmap m31541a(Bitmap bitmap, float f, float f2, float f3, float f4) {
        return m31540a(bitmap, f, f2, f3, f4, false);
    }

    /* renamed from: a */
    public static Bitmap m31540a(Bitmap bitmap, float f, float f2, float f3, float f4, boolean z) {
        if (m31445f(bitmap)) {
            return null;
        }
        Matrix matrix = new Matrix();
        matrix.setSkew(f, f2, f3, f4);
        Bitmap createBitmap = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
        if (z && !bitmap.isRecycled() && createBitmap != bitmap) {
            bitmap.recycle();
        }
        return createBitmap;
    }

    /* renamed from: a */
    public static Bitmap m31533a(Bitmap bitmap, int i, float f, float f2) {
        return m31532a(bitmap, i, f, f2, false);
    }

    /* renamed from: a */
    public static Bitmap m31532a(Bitmap bitmap, int i, float f, float f2, boolean z) {
        if (m31445f(bitmap)) {
            return null;
        }
        if (i == 0) {
            return bitmap;
        }
        Matrix matrix = new Matrix();
        matrix.setRotate(i, f, f2);
        Bitmap createBitmap = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
        if (z && !bitmap.isRecycled() && createBitmap != bitmap) {
            bitmap.recycle();
        }
        return createBitmap;
    }

    /* renamed from: b */
    public static int m31474b(String str) {
        try {
            int attributeInt = new ExifInterface(str).getAttributeInt(androidx.exifinterface.media.ExifInterface.f6167f, 1);
            if (attributeInt == 3) {
                return 180;
            }
            if (attributeInt != 6) {
                return attributeInt != 8 ? 0 : 270;
            }
            return 90;
        } catch (IOException e) {
            e.printStackTrace();
            return -1;
        }
    }

    /* renamed from: c */
    public static Bitmap m31472c(Bitmap bitmap) {
        return m31481b(bitmap, 0, 0, false);
    }

    /* renamed from: a */
    public static Bitmap m31504a(Bitmap bitmap, boolean z) {
        return m31481b(bitmap, 0, 0, z);
    }

    /* renamed from: b */
    public static Bitmap m31482b(Bitmap bitmap, @IntRange(from = 0) int i, @ColorInt int i2) {
        return m31481b(bitmap, i, i2, false);
    }

    /* renamed from: b */
    public static Bitmap m31481b(Bitmap bitmap, @IntRange(from = 0) int i, @ColorInt int i2, boolean z) {
        if (m31445f(bitmap)) {
            return null;
        }
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        int min = Math.min(width, height);
        Paint paint = new Paint(1);
        Bitmap createBitmap = Bitmap.createBitmap(width, height, bitmap.getConfig());
        float f = min;
        float f2 = f / 2.0f;
        float f3 = width;
        float f4 = height;
        RectF rectF = new RectF(0.0f, 0.0f, f3, f4);
        rectF.inset((width - min) / 2.0f, (height - min) / 2.0f);
        Matrix matrix = new Matrix();
        matrix.setTranslate(rectF.left, rectF.top);
        if (width != height) {
            matrix.preScale(f / f3, f / f4);
        }
        BitmapShader bitmapShader = new BitmapShader(bitmap, Shader.TileMode.CLAMP, Shader.TileMode.CLAMP);
        bitmapShader.setLocalMatrix(matrix);
        paint.setShader(bitmapShader);
        Canvas canvas = new Canvas(createBitmap);
        canvas.drawRoundRect(rectF, f2, f2, paint);
        if (i > 0) {
            paint.setShader(null);
            paint.setColor(i2);
            paint.setStyle(Paint.Style.STROKE);
            float f5 = i;
            paint.setStrokeWidth(f5);
            canvas.drawCircle(f3 / 2.0f, f4 / 2.0f, f2 - (f5 / 2.0f), paint);
        }
        if (z && !bitmap.isRecycled() && createBitmap != bitmap) {
            bitmap.recycle();
        }
        return createBitmap;
    }

    /* renamed from: a */
    public static Bitmap m31543a(Bitmap bitmap, float f) {
        return m31536a(bitmap, f, 0, 0, false);
    }

    /* renamed from: a */
    public static Bitmap m31535a(Bitmap bitmap, float f, boolean z) {
        return m31536a(bitmap, f, 0, 0, z);
    }

    /* renamed from: a */
    public static Bitmap m31537a(Bitmap bitmap, float f, @IntRange(from = 0) int i, @ColorInt int i2) {
        return m31536a(bitmap, f, i, i2, false);
    }

    /* renamed from: a */
    public static Bitmap m31536a(Bitmap bitmap, float f, @IntRange(from = 0) int i, @ColorInt int i2, boolean z) {
        if (m31445f(bitmap)) {
            return null;
        }
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        Paint paint = new Paint(1);
        Bitmap createBitmap = Bitmap.createBitmap(width, height, bitmap.getConfig());
        paint.setShader(new BitmapShader(bitmap, Shader.TileMode.CLAMP, Shader.TileMode.CLAMP));
        Canvas canvas = new Canvas(createBitmap);
        RectF rectF = new RectF(0.0f, 0.0f, width, height);
        float f2 = i;
        float f3 = f2 / 2.0f;
        rectF.inset(f3, f3);
        canvas.drawRoundRect(rectF, f, f, paint);
        if (i > 0) {
            paint.setShader(null);
            paint.setColor(i2);
            paint.setStyle(Paint.Style.STROKE);
            paint.setStrokeWidth(f2);
            paint.setStrokeCap(Paint.Cap.ROUND);
            canvas.drawRoundRect(rectF, f, f, paint);
        }
        if (z && !bitmap.isRecycled() && createBitmap != bitmap) {
            bitmap.recycle();
        }
        return createBitmap;
    }

    /* renamed from: a */
    public static Bitmap m31530a(Bitmap bitmap, @IntRange(from = 1) int i, @ColorInt int i2, @FloatRange(from = 0.0d) float f) {
        return m31525a(bitmap, i, i2, false, f, false);
    }

    /* renamed from: a */
    public static Bitmap m31529a(Bitmap bitmap, @IntRange(from = 1) int i, @ColorInt int i2, @FloatRange(from = 0.0d) float f, boolean z) {
        return m31525a(bitmap, i, i2, false, f, z);
    }

    /* renamed from: c */
    public static Bitmap m31468c(Bitmap bitmap, @IntRange(from = 1) int i, @ColorInt int i2) {
        return m31525a(bitmap, i, i2, true, 0.0f, false);
    }

    /* renamed from: c */
    public static Bitmap m31467c(Bitmap bitmap, @IntRange(from = 1) int i, @ColorInt int i2, boolean z) {
        return m31525a(bitmap, i, i2, true, 0.0f, z);
    }

    /* renamed from: a */
    private static Bitmap m31525a(Bitmap bitmap, @IntRange(from = 1) int i, @ColorInt int i2, boolean z, float f, boolean z2) {
        int i3;
        if (m31445f(bitmap)) {
            return null;
        }
        if (!z2) {
            bitmap = bitmap.copy(bitmap.getConfig(), true);
        }
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        Canvas canvas = new Canvas(bitmap);
        Paint paint = new Paint(1);
        paint.setColor(i2);
        paint.setStyle(Paint.Style.STROKE);
        float f2 = i;
        paint.setStrokeWidth(f2);
        if (z) {
            canvas.drawCircle(width / 2.0f, height / 2.0f, (Math.min(width, height) / 2.0f) - (f2 / 2.0f), paint);
        } else {
            float f3 = i >> 1;
            canvas.drawRoundRect(new RectF(f3, f3, width - i3, height - i3), f, f, paint);
        }
        return bitmap;
    }

    /* renamed from: b */
    public static Bitmap m31483b(Bitmap bitmap, int i) {
        return m31480b(bitmap, i, false);
    }

    /* renamed from: b */
    public static Bitmap m31480b(Bitmap bitmap, int i, boolean z) {
        if (m31445f(bitmap)) {
            return null;
        }
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        Matrix matrix = new Matrix();
        matrix.preScale(1.0f, -1.0f);
        Bitmap createBitmap = Bitmap.createBitmap(bitmap, 0, height - i, width, i, matrix, false);
        Bitmap createBitmap2 = Bitmap.createBitmap(width, height + i, bitmap.getConfig());
        Canvas canvas = new Canvas(createBitmap2);
        canvas.drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
        float f = height + 0;
        canvas.drawBitmap(createBitmap, 0.0f, f, (Paint) null);
        Paint paint = new Paint(1);
        paint.setShader(new LinearGradient(0.0f, height, 0.0f, createBitmap2.getHeight() + 0, 1895825407, (int) ViewCompat.f5178r, Shader.TileMode.MIRROR));
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
        canvas.drawRect(0.0f, f, width, createBitmap2.getHeight(), paint);
        if (!createBitmap.isRecycled()) {
            createBitmap.recycle();
        }
        if (z && !bitmap.isRecycled() && createBitmap2 != bitmap) {
            bitmap.recycle();
        }
        return createBitmap2;
    }

    /* renamed from: a */
    public static Bitmap m31509a(Bitmap bitmap, String str, int i, @ColorInt int i2, float f, float f2) {
        return m31510a(bitmap, str, i, i2, f, f2, false);
    }

    /* renamed from: a */
    public static Bitmap m31510a(Bitmap bitmap, String str, float f, @ColorInt int i, float f2, float f3, boolean z) {
        if (m31445f(bitmap) || str == null) {
            return null;
        }
        Bitmap copy = bitmap.copy(bitmap.getConfig(), true);
        Paint paint = new Paint(1);
        Canvas canvas = new Canvas(copy);
        paint.setColor(i);
        paint.setTextSize(f);
        paint.getTextBounds(str, 0, str.length(), new Rect());
        canvas.drawText(str, f2, f3 + f, paint);
        if (z && !bitmap.isRecycled() && copy != bitmap) {
            bitmap.recycle();
        }
        return copy;
    }

    /* renamed from: a */
    public static Bitmap m31517a(Bitmap bitmap, Bitmap bitmap2, int i, int i2, int i3) {
        return m31516a(bitmap, bitmap2, i, i2, i3, false);
    }

    /* renamed from: a */
    public static Bitmap m31516a(Bitmap bitmap, Bitmap bitmap2, int i, int i2, int i3, boolean z) {
        if (m31445f(bitmap)) {
            return null;
        }
        Bitmap copy = bitmap.copy(bitmap.getConfig(), true);
        if (!m31445f(bitmap2)) {
            Paint paint = new Paint(1);
            Canvas canvas = new Canvas(copy);
            paint.setAlpha(i3);
            canvas.drawBitmap(bitmap2, i, i2, paint);
        }
        if (z && !bitmap.isRecycled() && copy != bitmap) {
            bitmap.recycle();
        }
        return copy;
    }

    /* renamed from: d */
    public static Bitmap m31462d(Bitmap bitmap) {
        return m31511a(bitmap, (Boolean) false);
    }

    /* renamed from: a */
    public static Bitmap m31511a(Bitmap bitmap, Boolean bool) {
        if (m31445f(bitmap)) {
            return null;
        }
        Bitmap extractAlpha = bitmap.extractAlpha();
        if (bool.booleanValue() && !bitmap.isRecycled() && extractAlpha != bitmap) {
            bitmap.recycle();
        }
        return extractAlpha;
    }

    /* renamed from: e */
    public static Bitmap m31452e(Bitmap bitmap) {
        return m31478b(bitmap, false);
    }

    /* renamed from: b */
    public static Bitmap m31478b(Bitmap bitmap, boolean z) {
        if (m31445f(bitmap)) {
            return null;
        }
        Bitmap createBitmap = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), bitmap.getConfig());
        Canvas canvas = new Canvas(createBitmap);
        Paint paint = new Paint();
        ColorMatrix colorMatrix = new ColorMatrix();
        colorMatrix.setSaturation(0.0f);
        paint.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
        canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint);
        if (z && !bitmap.isRecycled() && createBitmap != bitmap) {
            bitmap.recycle();
        }
        return createBitmap;
    }

    /* renamed from: c */
    public static Bitmap m31471c(Bitmap bitmap, @FloatRange(from = 0.0d, fromInclusive = false, m43839to = 1.0d) float f, @FloatRange(from = 0.0d, fromInclusive = false, m43839to = 25.0d) float f2) {
        return m31538a(bitmap, f, f2, false, false);
    }

    /* renamed from: c */
    public static Bitmap m31470c(Bitmap bitmap, @FloatRange(from = 0.0d, fromInclusive = false, m43839to = 1.0d) float f, @FloatRange(from = 0.0d, fromInclusive = false, m43839to = 25.0d) float f2, boolean z) {
        return m31538a(bitmap, f, f2, z, false);
    }

    /* renamed from: a */
    public static Bitmap m31538a(Bitmap bitmap, @FloatRange(from = 0.0d, fromInclusive = false, m43839to = 1.0d) float f, @FloatRange(from = 0.0d, fromInclusive = false, m43839to = 25.0d) float f2, boolean z, boolean z2) {
        Bitmap bitmap2;
        if (m31445f(bitmap)) {
            return null;
        }
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        Matrix matrix = new Matrix();
        matrix.setScale(f, f);
        Bitmap createBitmap = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
        Paint paint = new Paint(3);
        Canvas canvas = new Canvas();
        paint.setColorFilter(new PorterDuffColorFilter(0, PorterDuff.Mode.SRC_ATOP));
        canvas.scale(f, f);
        canvas.drawBitmap(createBitmap, 0.0f, 0.0f, paint);
        if (Build.VERSION.SDK_INT >= 17) {
            bitmap2 = m31484b(createBitmap, f2, z);
        } else {
            bitmap2 = m31466c(createBitmap, (int) f2, z);
        }
        if (f == 1.0f || z2) {
            if (z && !bitmap.isRecycled() && bitmap2 != bitmap) {
                bitmap.recycle();
            }
            return bitmap2;
        }
        Bitmap createScaledBitmap = Bitmap.createScaledBitmap(bitmap2, width, height, true);
        if (!bitmap2.isRecycled()) {
            bitmap2.recycle();
        }
        if (z && !bitmap.isRecycled() && createScaledBitmap != bitmap) {
            bitmap.recycle();
        }
        return createScaledBitmap;
    }

    @RequiresApi(17)
    /* renamed from: b */
    public static Bitmap m31487b(Bitmap bitmap, @FloatRange(from = 0.0d, fromInclusive = false, m43839to = 25.0d) float f) {
        return m31484b(bitmap, f, false);
    }

    @RequiresApi(17)
    /* renamed from: b */
    public static Bitmap m31484b(Bitmap bitmap, @FloatRange(from = 0.0d, fromInclusive = false, m43839to = 25.0d) float f, boolean z) {
        if (!z) {
            bitmap = bitmap.copy(bitmap.getConfig(), true);
        }
        RenderScript renderScript = null;
        try {
            renderScript = RenderScript.create(C1973bg.m29992a());
            renderScript.setMessageHandler(new RenderScript.RSMessageHandler());
            Allocation createFromBitmap = Allocation.createFromBitmap(renderScript, bitmap, Allocation.MipmapControl.MIPMAP_NONE, 1);
            Allocation createTyped = Allocation.createTyped(renderScript, createFromBitmap.getType());
            ScriptIntrinsicBlur create = ScriptIntrinsicBlur.create(renderScript, Element.U8_4(renderScript));
            create.setInput(createFromBitmap);
            create.setRadius(f);
            create.forEach(createTyped);
            createTyped.copyTo(bitmap);
            return bitmap;
        } finally {
            if (renderScript != null) {
                renderScript.destroy();
            }
        }
    }

    /* renamed from: c */
    public static Bitmap m31469c(Bitmap bitmap, int i) {
        return m31466c(bitmap, i, false);
    }

    /* renamed from: c */
    public static Bitmap m31466c(Bitmap bitmap, int i, boolean z) {
        int i2;
        Bitmap copy = z ? bitmap : bitmap.copy(bitmap.getConfig(), true);
        int i3 = i < 1 ? 1 : i;
        int width = copy.getWidth();
        int height = copy.getHeight();
        int i4 = width * height;
        int[] iArr = new int[i4];
        copy.getPixels(iArr, 0, width, 0, 0, width, height);
        int i5 = width - 1;
        int i6 = height - 1;
        int i7 = i3 + i3 + 1;
        int[] iArr2 = new int[i4];
        int[] iArr3 = new int[i4];
        int[] iArr4 = new int[i4];
        int[] iArr5 = new int[Math.max(width, height)];
        int i8 = (i7 + 1) >> 1;
        int i9 = i8 * i8;
        int i10 = i9 * 256;
        int[] iArr6 = new int[i10];
        for (int i11 = 0; i11 < i10; i11++) {
            iArr6[i11] = i11 / i9;
        }
        int[][] iArr7 = (int[][]) Array.newInstance(int.class, i7, 3);
        int i12 = i3 + 1;
        int i13 = 0;
        int i14 = 0;
        int i15 = 0;
        while (i13 < height) {
            int i16 = -i3;
            int i17 = 0;
            int i18 = 0;
            int i19 = 0;
            int i20 = 0;
            int i21 = 0;
            int i22 = 0;
            int i23 = 0;
            int i24 = 0;
            int i25 = 0;
            while (i16 <= i3) {
                int i26 = iArr[i14 + Math.min(i5, Math.max(i16, 0))];
                int[] iArr8 = iArr7[i16 + i3];
                iArr8[0] = (i26 & 16711680) >> 16;
                iArr8[1] = (i26 & MotionEventCompat.f5570f) >> 8;
                iArr8[2] = i26 & 255;
                int abs = i12 - Math.abs(i16);
                i17 += iArr8[0] * abs;
                i18 += iArr8[1] * abs;
                i19 += iArr8[2] * abs;
                if (i16 > 0) {
                    i23 += iArr8[0];
                    i24 += iArr8[1];
                    i25 += iArr8[2];
                } else {
                    i20 += iArr8[0];
                    i21 += iArr8[1];
                    i22 += iArr8[2];
                }
                i16++;
                height = height;
                i6 = i6;
            }
            int i27 = i3;
            for (int i28 = 0; i28 < width; i28++) {
                iArr2[i14] = iArr6[i17];
                iArr3[i14] = iArr6[i18];
                iArr4[i14] = iArr6[i19];
                int i29 = i17 - i20;
                int i30 = i18 - i21;
                int i31 = i19 - i22;
                int[] iArr9 = iArr7[((i27 - i3) + i7) % i7];
                int i32 = i20 - iArr9[0];
                int i33 = i21 - iArr9[1];
                int i34 = i22 - iArr9[2];
                if (i13 == 0) {
                    iArr6 = iArr6;
                    iArr5[i28] = Math.min(i28 + i3 + 1, i5);
                } else {
                    iArr6 = iArr6;
                }
                int i35 = iArr[i15 + iArr5[i28]];
                iArr9[0] = (i35 & 16711680) >> 16;
                iArr9[1] = (i35 & MotionEventCompat.f5570f) >> 8;
                iArr9[2] = i35 & 255;
                int i36 = i23 + iArr9[0];
                int i37 = i24 + iArr9[1];
                int i38 = i25 + iArr9[2];
                i17 = i29 + i36;
                i18 = i30 + i37;
                i19 = i31 + i38;
                i27 = (i27 + 1) % i7;
                int[] iArr10 = iArr7[i27 % i7];
                i20 = i32 + iArr10[0];
                i21 = i33 + iArr10[1];
                i22 = i34 + iArr10[2];
                i23 = i36 - iArr10[0];
                i24 = i37 - iArr10[1];
                i25 = i38 - iArr10[2];
                i14++;
            }
            i15 += width;
            i13++;
            height = height;
            copy = copy;
            i6 = i6;
        }
        int i39 = i6;
        int i40 = height;
        int i41 = 0;
        while (i41 < width) {
            int i42 = -i3;
            int i43 = i42 * width;
            int i44 = 0;
            int i45 = 0;
            int i46 = 0;
            int i47 = 0;
            int i48 = 0;
            int i49 = 0;
            int i50 = 0;
            int i51 = 0;
            int i52 = 0;
            while (i42 <= i3) {
                int max = Math.max(0, i43) + i41;
                int[] iArr11 = iArr7[i42 + i3];
                iArr11[0] = iArr2[max];
                iArr11[1] = iArr3[max];
                iArr11[2] = iArr4[max];
                int abs2 = i12 - Math.abs(i42);
                i44 += iArr2[max] * abs2;
                i45 += iArr3[max] * abs2;
                i46 += iArr4[max] * abs2;
                if (i42 > 0) {
                    i50 += iArr11[0];
                    i51 += iArr11[1];
                    i52 += iArr11[2];
                    i2 = i39;
                } else {
                    i47 += iArr11[0];
                    i48 += iArr11[1];
                    i49 += iArr11[2];
                    i2 = i39;
                }
                if (i42 < i2) {
                    i43 += width;
                }
                i42++;
                i39 = i2;
                iArr5 = iArr5;
            }
            int i53 = i51;
            int i54 = i52;
            int i55 = i3;
            int i56 = i50;
            int i57 = i49;
            int i58 = i48;
            int i59 = i47;
            int i60 = i46;
            int i61 = i45;
            int i62 = i44;
            int i63 = i41;
            for (int i64 = 0; i64 < i40; i64++) {
                iArr[i63] = (iArr[i63] & ViewCompat.f5179s) | (iArr6[i62] << 16) | (iArr6[i61] << 8) | iArr6[i60];
                int i65 = i62 - i59;
                int i66 = i61 - i58;
                int i67 = i60 - i57;
                int[] iArr12 = iArr7[((i55 - i3) + i7) % i7];
                int i68 = i59 - iArr12[0];
                int i69 = i58 - iArr12[1];
                int i70 = i57 - iArr12[2];
                if (i41 == 0) {
                    i3 = i3;
                    iArr5[i64] = Math.min(i64 + i12, i39) * width;
                } else {
                    i3 = i3;
                }
                int i71 = iArr5[i64] + i41;
                iArr12[0] = iArr2[i71];
                iArr12[1] = iArr3[i71];
                iArr12[2] = iArr4[i71];
                int i72 = i56 + iArr12[0];
                int i73 = i53 + iArr12[1];
                int i74 = i54 + iArr12[2];
                i62 = i65 + i72;
                i61 = i66 + i73;
                i60 = i67 + i74;
                i55 = (i55 + 1) % i7;
                int[] iArr13 = iArr7[i55];
                i59 = i68 + iArr13[0];
                i58 = i69 + iArr13[1];
                i57 = i70 + iArr13[2];
                i56 = i72 - iArr13[0];
                i53 = i73 - iArr13[1];
                i54 = i74 - iArr13[2];
                i63 += width;
            }
            i41++;
            i39 = i39;
            i40 = i40;
            iArr5 = iArr5;
        }
        copy.setPixels(iArr, 0, width, 0, 0, width, i40);
        return copy;
    }

    /* renamed from: a */
    public static boolean m31508a(Bitmap bitmap, String str, Bitmap.CompressFormat compressFormat) {
        return m31506a(bitmap, str, compressFormat, 100, false);
    }

    /* renamed from: a */
    public static boolean m31515a(Bitmap bitmap, File file, Bitmap.CompressFormat compressFormat) {
        return m31513a(bitmap, file, compressFormat, 100, false);
    }

    /* renamed from: a */
    public static boolean m31505a(Bitmap bitmap, String str, Bitmap.CompressFormat compressFormat, boolean z) {
        return m31506a(bitmap, str, compressFormat, 100, z);
    }

    /* renamed from: a */
    public static boolean m31512a(Bitmap bitmap, File file, Bitmap.CompressFormat compressFormat, boolean z) {
        return m31513a(bitmap, file, compressFormat, 100, z);
    }

    /* renamed from: a */
    public static boolean m31507a(Bitmap bitmap, String str, Bitmap.CompressFormat compressFormat, int i) {
        return m31513a(bitmap, UtilsBridge.m29878f(str), compressFormat, i, false);
    }

    /* renamed from: a */
    public static boolean m31514a(Bitmap bitmap, File file, Bitmap.CompressFormat compressFormat, int i) {
        return m31513a(bitmap, file, compressFormat, i, false);
    }

    /* renamed from: a */
    public static boolean m31506a(Bitmap bitmap, String str, Bitmap.CompressFormat compressFormat, int i, boolean z) {
        return m31513a(bitmap, UtilsBridge.m29878f(str), compressFormat, i, z);
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x005e -> B:44:0x0073). Please submit an issue!!! */
    /* renamed from: a */
    public static boolean m31513a(Bitmap bitmap, File file, Bitmap.CompressFormat compressFormat, int i, boolean z) {
        Throwable th;
        IOException e;
        BufferedOutputStream bufferedOutputStream;
        boolean z2 = false;
        if (m31445f(bitmap)) {
            Log.e("ImageUtils", "bitmap is empty.");
            return false;
        } else if (bitmap.isRecycled()) {
            Log.e("ImageUtils", "bitmap is recycled.");
            return false;
        } else if (!UtilsBridge.m29879f(file)) {
            Log.e("ImageUtils", "create or delete file <" + file + "> failed.");
            return false;
        } else {
            BufferedOutputStream bufferedOutputStream2 = null;
            try {
                try {
                    try {
                        bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(file));
                    } catch (IOException e2) {
                        e = e2;
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (IOException e3) {
                e3.printStackTrace();
            }
            try {
                z2 = bitmap.compress(compressFormat, i, bufferedOutputStream);
                if (z && !bitmap.isRecycled()) {
                    bitmap.recycle();
                }
                bufferedOutputStream.close();
            } catch (IOException e4) {
                e = e4;
                bufferedOutputStream2 = bufferedOutputStream;
                e.printStackTrace();
                if (bufferedOutputStream2 != null) {
                    bufferedOutputStream2.close();
                }
                return z2;
            } catch (Throwable th3) {
                th = th3;
                bufferedOutputStream2 = bufferedOutputStream;
                if (bufferedOutputStream2 != null) {
                    try {
                        bufferedOutputStream2.close();
                    } catch (IOException e5) {
                        e5.printStackTrace();
                    }
                }
                throw th;
            }
            return z2;
        }
    }

    @Nullable
    /* renamed from: a */
    public static File m31521a(Bitmap bitmap, Bitmap.CompressFormat compressFormat) {
        return m31519a(bitmap, compressFormat, 100, false);
    }

    @Nullable
    /* renamed from: a */
    public static File m31518a(Bitmap bitmap, Bitmap.CompressFormat compressFormat, boolean z) {
        return m31519a(bitmap, compressFormat, 100, z);
    }

    @Nullable
    /* renamed from: b */
    public static File m31479b(Bitmap bitmap, Bitmap.CompressFormat compressFormat, int i) {
        return m31519a(bitmap, compressFormat, i, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x0106 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @androidx.annotation.Nullable
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.io.File m31519a(android.graphics.Bitmap r6, android.graphics.Bitmap.CompressFormat r7, int r8, boolean r9) {
        /*
            Method dump skipped, instructions count: 271
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.blankj.utilcode.util.ImageUtils.m31519a(android.graphics.Bitmap, android.graphics.Bitmap$CompressFormat, int, boolean):java.io.File");
    }

    /* renamed from: b */
    public static boolean m31476b(File file) {
        if (file == null || !file.exists()) {
            return false;
        }
        return m31464c(file.getPath());
    }

    /* renamed from: c */
    public static boolean m31464c(String str) {
        try {
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            BitmapFactory.decodeFile(str, options);
            if (options.outWidth > 0) {
                return options.outHeight > 0;
            }
            return false;
        } catch (Exception unused) {
            return false;
        }
    }

    /* renamed from: d */
    public static ImageType m31454d(String str) {
        return m31465c(UtilsBridge.m29878f(str));
    }

    /* renamed from: c */
    public static ImageType m31465c(File file) {
        Throwable th;
        IOException e;
        ImageType b;
        FileInputStream fileInputStream = null;
        try {
            try {
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (IOException e2) {
            e2.printStackTrace();
        }
        if (file == null) {
            return null;
        }
        try {
            fileInputStream = new FileInputStream(file);
            try {
                b = m31475b(fileInputStream);
            } catch (IOException e3) {
                e = e3;
                e.printStackTrace();
                if (fileInputStream != null) {
                    fileInputStream.close();
                }
                return null;
            }
        } catch (IOException e4) {
            e = e4;
            fileInputStream = null;
        } catch (Throwable th3) {
            th = th3;
            if (fileInputStream != null) {
                try {
                    fileInputStream.close();
                } catch (IOException e5) {
                    e5.printStackTrace();
                }
            }
            throw th;
        }
        if (b != null) {
            try {
                fileInputStream.close();
            } catch (IOException e6) {
                e6.printStackTrace();
            }
            return b;
        }
        fileInputStream.close();
        return null;
    }

    /* renamed from: b */
    private static ImageType m31475b(InputStream inputStream) {
        if (inputStream == null) {
            return null;
        }
        try {
            byte[] bArr = new byte[12];
            if (inputStream.read(bArr) != -1) {
                return m31463c(bArr);
            }
            return null;
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }

    /* renamed from: c */
    private static ImageType m31463c(byte[] bArr) {
        String upperCase = UtilsBridge.m29915a(bArr).toUpperCase();
        if (upperCase.contains("FFD8FF")) {
            return ImageType.TYPE_JPG;
        }
        if (upperCase.contains("89504E47")) {
            return ImageType.TYPE_PNG;
        }
        if (upperCase.contains("47494638")) {
            return ImageType.TYPE_GIF;
        }
        if (upperCase.contains("49492A00") || upperCase.contains("4D4D002A")) {
            return ImageType.TYPE_TIFF;
        }
        if (upperCase.contains("424D")) {
            return ImageType.TYPE_BMP;
        }
        if (upperCase.startsWith("52494646") && upperCase.endsWith("57454250")) {
            return ImageType.TYPE_WEBP;
        }
        if (upperCase.contains("00000100") || upperCase.contains("00000200")) {
            return ImageType.TYPE_ICO;
        }
        return ImageType.TYPE_UNKNOWN;
    }

    /* renamed from: d */
    private static boolean m31453d(byte[] bArr) {
        return bArr.length >= 2 && bArr[0] == -1 && bArr[1] == -40;
    }

    /* renamed from: e */
    private static boolean m31446e(byte[] bArr) {
        return bArr.length >= 6 && bArr[0] == 71 && bArr[1] == 73 && bArr[2] == 70 && bArr[3] == 56 && (bArr[4] == 55 || bArr[4] == 57) && bArr[5] == 97;
    }

    /* renamed from: f */
    private static boolean m31444f(byte[] bArr) {
        return bArr.length >= 8 && bArr[0] == -119 && bArr[1] == 80 && bArr[2] == 78 && bArr[3] == 71 && bArr[4] == 13 && bArr[5] == 10 && bArr[6] == 26 && bArr[7] == 10;
    }

    /* renamed from: g */
    private static boolean m31443g(byte[] bArr) {
        return bArr.length >= 2 && bArr[0] == 66 && bArr[1] == 77;
    }

    /* renamed from: f */
    private static boolean m31445f(Bitmap bitmap) {
        return bitmap == null || bitmap.getWidth() == 0 || bitmap.getHeight() == 0;
    }

    /* renamed from: d */
    public static Bitmap m31458d(Bitmap bitmap, int i, int i2) {
        return m31526a(bitmap, i, i2, false);
    }

    /* renamed from: d */
    public static Bitmap m31457d(Bitmap bitmap, int i, int i2, boolean z) {
        return m31526a(bitmap, i, i2, z);
    }

    /* renamed from: d */
    public static Bitmap m31461d(Bitmap bitmap, float f, float f2) {
        return m31539a(bitmap, f, f2, false);
    }

    /* renamed from: d */
    public static Bitmap m31460d(Bitmap bitmap, float f, float f2, boolean z) {
        return m31539a(bitmap, f, f2, z);
    }

    /* renamed from: d */
    public static byte[] m31459d(Bitmap bitmap, @IntRange(from = 0, m43838to = 100) int i) {
        return m31456d(bitmap, i, false);
    }

    /* renamed from: d */
    public static byte[] m31456d(Bitmap bitmap, @IntRange(from = 0, m43838to = 100) int i, boolean z) {
        if (m31445f(bitmap)) {
            return null;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        bitmap.compress(Bitmap.CompressFormat.JPEG, i, byteArrayOutputStream);
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        if (z && !bitmap.isRecycled()) {
            bitmap.recycle();
        }
        return byteArray;
    }

    /* renamed from: a */
    public static byte[] m31523a(Bitmap bitmap, long j) {
        return m31522a(bitmap, j, false);
    }

    /* renamed from: a */
    public static byte[] m31522a(Bitmap bitmap, long j, boolean z) {
        byte[] bArr;
        int i = 0;
        if (m31445f(bitmap) || j <= 0) {
            return new byte[0];
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        int i2 = 100;
        bitmap.compress(Bitmap.CompressFormat.JPEG, 100, byteArrayOutputStream);
        if (byteArrayOutputStream.size() <= j) {
            bArr = byteArrayOutputStream.toByteArray();
        } else {
            byteArrayOutputStream.reset();
            bitmap.compress(Bitmap.CompressFormat.JPEG, 0, byteArrayOutputStream);
            if (byteArrayOutputStream.size() >= j) {
                bArr = byteArrayOutputStream.toByteArray();
            } else {
                int i3 = 0;
                while (i < i2) {
                    i3 = (i + i2) / 2;
                    byteArrayOutputStream.reset();
                    bitmap.compress(Bitmap.CompressFormat.JPEG, i3, byteArrayOutputStream);
                    int i4 = (byteArrayOutputStream.size() > j ? 1 : (byteArrayOutputStream.size() == j ? 0 : -1));
                    if (i4 == 0) {
                        break;
                    } else if (i4 > 0) {
                        i2 = i3 - 1;
                    } else {
                        i = i3 + 1;
                    }
                }
                if (i2 == i3 - 1) {
                    byteArrayOutputStream.reset();
                    bitmap.compress(Bitmap.CompressFormat.JPEG, i, byteArrayOutputStream);
                }
                bArr = byteArrayOutputStream.toByteArray();
            }
        }
        if (z && !bitmap.isRecycled()) {
            bitmap.recycle();
        }
        return bArr;
    }

    /* renamed from: e */
    public static Bitmap m31451e(Bitmap bitmap, int i) {
        return m31448e(bitmap, i, false);
    }

    /* renamed from: e */
    public static Bitmap m31448e(Bitmap bitmap, int i, boolean z) {
        if (m31445f(bitmap)) {
            return null;
        }
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inSampleSize = i;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        bitmap.compress(Bitmap.CompressFormat.JPEG, 100, byteArrayOutputStream);
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        if (z && !bitmap.isRecycled()) {
            bitmap.recycle();
        }
        return BitmapFactory.decodeByteArray(byteArray, 0, byteArray.length, options);
    }

    /* renamed from: e */
    public static Bitmap m31450e(Bitmap bitmap, int i, int i2) {
        return m31449e(bitmap, i, i2, false);
    }

    /* renamed from: e */
    public static Bitmap m31449e(Bitmap bitmap, int i, int i2, boolean z) {
        if (m31445f(bitmap)) {
            return null;
        }
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        bitmap.compress(Bitmap.CompressFormat.JPEG, 100, byteArrayOutputStream);
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        BitmapFactory.decodeByteArray(byteArray, 0, byteArray.length, options);
        options.inSampleSize = m31503a(options, i, i2);
        options.inJustDecodeBounds = false;
        if (z && !bitmap.isRecycled()) {
            bitmap.recycle();
        }
        return BitmapFactory.decodeByteArray(byteArray, 0, byteArray.length, options);
    }

    /* renamed from: e */
    public static int[] m31447e(String str) {
        return m31455d(UtilsBridge.m29878f(str));
    }

    /* renamed from: d */
    public static int[] m31455d(File file) {
        if (file == null) {
            return new int[]{0, 0};
        }
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeFile(file.getAbsolutePath(), options);
        return new int[]{options.outWidth, options.outHeight};
    }

    /* renamed from: a */
    public static int m31503a(BitmapFactory.Options options, int i, int i2) {
        int i3 = options.outHeight;
        int i4 = options.outWidth;
        int i5 = 1;
        while (true) {
            if (i3 <= i2 && i4 <= i) {
                return i5;
            }
            i3 >>= 1;
            i4 >>= 1;
            i5 <<= 1;
        }
    }

    /* loaded from: classes.dex */
    public enum ImageType {
        TYPE_JPG("jpg"),
        TYPE_PNG("png"),
        TYPE_GIF("gif"),
        TYPE_TIFF("tiff"),
        TYPE_BMP("bmp"),
        TYPE_WEBP("webp"),
        TYPE_ICO("ico"),
        TYPE_UNKNOWN("unknown");
        
        String value;

        ImageType(String str) {
            this.value = str;
        }

        public String getValue() {
            return this.value;
        }
    }
}
