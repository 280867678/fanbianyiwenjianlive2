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
import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0213ak;
import android.support.annotation.AbstractC0237k;
import android.support.annotation.AbstractC0242p;
import android.support.annotation.AbstractC0243q;
import android.support.annotation.AbstractC0250x;
import android.support.p014f.C0460a;
import android.support.p019v4.content.ContextCompat;
import android.view.View;
import java.io.BufferedOutputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileDescriptor;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Array;

/* renamed from: com.blankj.utilcode.util.aa */
/* loaded from: classes2.dex */
public final class C3608aa {
    private C3608aa() {
        throw new UnsupportedOperationException("u can't instantiate me...");
    }

    /* renamed from: a */
    public static byte[] m59626a(Bitmap bitmap, Bitmap.CompressFormat compressFormat) {
        if (bitmap == null) {
            return null;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        bitmap.compress(compressFormat, 100, byteArrayOutputStream);
        return byteArrayOutputStream.toByteArray();
    }

    /* renamed from: a */
    public static Bitmap m59603a(byte[] bArr) {
        if (bArr == null || bArr.length == 0) {
            return null;
        }
        return BitmapFactory.decodeByteArray(bArr, 0, bArr.length);
    }

    /* renamed from: a */
    public static Bitmap m59614a(Drawable drawable) {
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

    /* renamed from: a */
    public static Drawable m59649a(Bitmap bitmap) {
        if (bitmap == null) {
            return null;
        }
        return new BitmapDrawable(Utils.m59791a().getResources(), bitmap);
    }

    /* renamed from: a */
    public static byte[] m59613a(Drawable drawable, Bitmap.CompressFormat compressFormat) {
        if (drawable == null) {
            return null;
        }
        return m59626a(m59614a(drawable), compressFormat);
    }

    /* renamed from: b */
    public static Drawable m59587b(byte[] bArr) {
        return m59649a(m59603a(bArr));
    }

    /* renamed from: a */
    public static Bitmap m59612a(View view) {
        if (view == null) {
            return null;
        }
        Bitmap createBitmap = Bitmap.createBitmap(view.getWidth(), view.getHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        Drawable background = view.getBackground();
        if (background != null) {
            background.draw(canvas);
        } else {
            canvas.drawColor(-1);
        }
        view.draw(canvas);
        return createBitmap;
    }

    /* renamed from: a */
    public static Bitmap m59611a(File file) {
        if (file == null) {
            return null;
        }
        return BitmapFactory.decodeFile(file.getAbsolutePath());
    }

    /* renamed from: a */
    public static Bitmap m59610a(File file, int i, int i2) {
        if (file == null) {
            return null;
        }
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeFile(file.getAbsolutePath(), options);
        options.inSampleSize = m59615a(options, i, i2);
        options.inJustDecodeBounds = false;
        return BitmapFactory.decodeFile(file.getAbsolutePath(), options);
    }

    /* renamed from: a */
    public static Bitmap m59605a(String str) {
        if (m59552h(str)) {
            return null;
        }
        return BitmapFactory.decodeFile(str);
    }

    /* renamed from: a */
    public static Bitmap m59604a(String str, int i, int i2) {
        if (m59552h(str)) {
            return null;
        }
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeFile(str, options);
        options.inSampleSize = m59615a(options, i, i2);
        options.inJustDecodeBounds = false;
        return BitmapFactory.decodeFile(str, options);
    }

    /* renamed from: a */
    public static Bitmap m59607a(InputStream inputStream) {
        if (inputStream == null) {
            return null;
        }
        return BitmapFactory.decodeStream(inputStream);
    }

    /* renamed from: a */
    public static Bitmap m59606a(InputStream inputStream, int i, int i2) {
        if (inputStream == null) {
            return null;
        }
        return m59601a(m59578c(inputStream), 0, i, i2);
    }

    /* renamed from: a */
    public static Bitmap m59602a(byte[] bArr, int i) {
        if (bArr.length == 0) {
            return null;
        }
        return BitmapFactory.decodeByteArray(bArr, i, bArr.length);
    }

    /* renamed from: a */
    public static Bitmap m59601a(byte[] bArr, int i, int i2, int i3) {
        if (bArr.length == 0) {
            return null;
        }
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeByteArray(bArr, i, bArr.length, options);
        options.inSampleSize = m59615a(options, i2, i3);
        options.inJustDecodeBounds = false;
        return BitmapFactory.decodeByteArray(bArr, i, bArr.length, options);
    }

    /* renamed from: a */
    public static Bitmap m59651a(@AbstractC0242p int i) {
        Drawable drawable = ContextCompat.getDrawable(Utils.m59791a(), i);
        Canvas canvas = new Canvas();
        Bitmap createBitmap = Bitmap.createBitmap(drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight(), Bitmap.Config.ARGB_8888);
        canvas.setBitmap(createBitmap);
        drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
        drawable.draw(canvas);
        return createBitmap;
    }

    /* renamed from: a */
    public static Bitmap m59650a(@AbstractC0242p int i, int i2, int i3) {
        BitmapFactory.Options options = new BitmapFactory.Options();
        Resources resources = Utils.m59791a().getResources();
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeResource(resources, i, options);
        options.inSampleSize = m59615a(options, i2, i3);
        options.inJustDecodeBounds = false;
        return BitmapFactory.decodeResource(resources, i, options);
    }

    /* renamed from: a */
    public static Bitmap m59609a(FileDescriptor fileDescriptor) {
        if (fileDescriptor == null) {
            return null;
        }
        return BitmapFactory.decodeFileDescriptor(fileDescriptor);
    }

    /* renamed from: a */
    public static Bitmap m59608a(FileDescriptor fileDescriptor, int i, int i2) {
        if (fileDescriptor == null) {
            return null;
        }
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeFileDescriptor(fileDescriptor, null, options);
        options.inSampleSize = m59615a(options, i, i2);
        options.inJustDecodeBounds = false;
        return BitmapFactory.decodeFileDescriptor(fileDescriptor, null, options);
    }

    /* renamed from: a */
    public static Bitmap m59639a(@AbstractC0208af Bitmap bitmap, @AbstractC0237k int i) {
        if (bitmap != null) {
            return m59629a(bitmap, i, false);
        }
        throw new NullPointerException("Argument 'src' of type Bitmap (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public static Bitmap m59629a(@AbstractC0208af Bitmap bitmap, @AbstractC0237k int i, boolean z) {
        if (bitmap == null) {
            throw new NullPointerException("Argument 'src' of type Bitmap (#0 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (m59565e(bitmap)) {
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
    public static Bitmap m59636a(Bitmap bitmap, int i, int i2) {
        return m59631a(bitmap, i, i2, false);
    }

    /* renamed from: a */
    public static Bitmap m59631a(Bitmap bitmap, int i, int i2, boolean z) {
        if (m59565e(bitmap)) {
            return null;
        }
        Bitmap createScaledBitmap = Bitmap.createScaledBitmap(bitmap, i, i2, true);
        if (z && !bitmap.isRecycled() && createScaledBitmap != bitmap) {
            bitmap.recycle();
        }
        return createScaledBitmap;
    }

    /* renamed from: a */
    public static Bitmap m59647a(Bitmap bitmap, float f, float f2) {
        return m59644a(bitmap, f, f2, false);
    }

    /* renamed from: a */
    public static Bitmap m59644a(Bitmap bitmap, float f, float f2, boolean z) {
        if (m59565e(bitmap)) {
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
    public static Bitmap m59633a(Bitmap bitmap, int i, int i2, int i3, int i4) {
        return m59632a(bitmap, i, i2, i3, i4, false);
    }

    /* renamed from: a */
    public static Bitmap m59632a(Bitmap bitmap, int i, int i2, int i3, int i4, boolean z) {
        if (m59565e(bitmap)) {
            return null;
        }
        Bitmap createBitmap = Bitmap.createBitmap(bitmap, i, i2, i3, i4);
        if (z && !bitmap.isRecycled() && createBitmap != bitmap) {
            bitmap.recycle();
        }
        return createBitmap;
    }

    /* renamed from: b */
    public static Bitmap m59598b(Bitmap bitmap, float f, float f2) {
        return m59645a(bitmap, f, f2, 0.0f, 0.0f, false);
    }

    /* renamed from: b */
    public static Bitmap m59597b(Bitmap bitmap, float f, float f2, boolean z) {
        return m59645a(bitmap, f, f2, 0.0f, 0.0f, z);
    }

    /* renamed from: a */
    public static Bitmap m59646a(Bitmap bitmap, float f, float f2, float f3, float f4) {
        return m59645a(bitmap, f, f2, f3, f4, false);
    }

    /* renamed from: a */
    public static Bitmap m59645a(Bitmap bitmap, float f, float f2, float f3, float f4, boolean z) {
        if (m59565e(bitmap)) {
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
    public static Bitmap m59638a(Bitmap bitmap, int i, float f, float f2) {
        return m59637a(bitmap, i, f, f2, false);
    }

    /* renamed from: a */
    public static Bitmap m59637a(Bitmap bitmap, int i, float f, float f2, boolean z) {
        if (m59565e(bitmap)) {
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
    public static int m59588b(String str) {
        try {
            int attributeInt = new ExifInterface(str).getAttributeInt(C0460a.f1921f, 1);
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

    /* renamed from: b */
    public static Bitmap m59600b(Bitmap bitmap) {
        return m59593b(bitmap, 0, 0, false);
    }

    /* renamed from: a */
    public static Bitmap m59616a(Bitmap bitmap, boolean z) {
        return m59593b(bitmap, 0, 0, z);
    }

    /* renamed from: b */
    public static Bitmap m59594b(Bitmap bitmap, @AbstractC0250x(m72204a = 0) int i, @AbstractC0237k int i2) {
        return m59593b(bitmap, i, i2, false);
    }

    /* renamed from: b */
    public static Bitmap m59593b(Bitmap bitmap, @AbstractC0250x(m72204a = 0) int i, @AbstractC0237k int i2, boolean z) {
        if (m59565e(bitmap)) {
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
    public static Bitmap m59648a(Bitmap bitmap, float f) {
        return m59641a(bitmap, f, 0, 0, false);
    }

    /* renamed from: a */
    public static Bitmap m59640a(Bitmap bitmap, float f, boolean z) {
        return m59641a(bitmap, f, 0, 0, z);
    }

    /* renamed from: a */
    public static Bitmap m59642a(Bitmap bitmap, float f, @AbstractC0250x(m72204a = 0) int i, @AbstractC0237k int i2) {
        return m59641a(bitmap, f, i, i2, false);
    }

    /* renamed from: a */
    public static Bitmap m59641a(Bitmap bitmap, float f, @AbstractC0250x(m72204a = 0) int i, @AbstractC0237k int i2, boolean z) {
        if (m59565e(bitmap)) {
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
    public static Bitmap m59635a(Bitmap bitmap, @AbstractC0250x(m72204a = 1) int i, @AbstractC0237k int i2, @AbstractC0243q(m72211a = 0.0d) float f) {
        return m59630a(bitmap, i, i2, false, f, false);
    }

    /* renamed from: a */
    public static Bitmap m59634a(Bitmap bitmap, @AbstractC0250x(m72204a = 1) int i, @AbstractC0237k int i2, @AbstractC0243q(m72211a = 0.0d) float f, boolean z) {
        return m59630a(bitmap, i, i2, false, f, z);
    }

    /* renamed from: c */
    public static Bitmap m59582c(Bitmap bitmap, @AbstractC0250x(m72204a = 1) int i, @AbstractC0237k int i2) {
        return m59630a(bitmap, i, i2, true, 0.0f, false);
    }

    /* renamed from: c */
    public static Bitmap m59581c(Bitmap bitmap, @AbstractC0250x(m72204a = 1) int i, @AbstractC0237k int i2, boolean z) {
        return m59630a(bitmap, i, i2, true, 0.0f, z);
    }

    /* renamed from: a */
    private static Bitmap m59630a(Bitmap bitmap, @AbstractC0250x(m72204a = 1) int i, @AbstractC0237k int i2, boolean z, float f, boolean z2) {
        int i3;
        if (m59565e(bitmap)) {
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
    public static Bitmap m59595b(Bitmap bitmap, int i) {
        return m59592b(bitmap, i, false);
    }

    /* renamed from: b */
    public static Bitmap m59592b(Bitmap bitmap, int i, boolean z) {
        if (m59565e(bitmap)) {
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
        paint.setShader(new LinearGradient(0.0f, height, 0.0f, createBitmap2.getHeight() + 0, 1895825407, 16777215, Shader.TileMode.MIRROR));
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
    public static Bitmap m59619a(Bitmap bitmap, String str, int i, @AbstractC0237k int i2, float f, float f2) {
        return m59620a(bitmap, str, i, i2, f, f2, false);
    }

    /* renamed from: a */
    public static Bitmap m59620a(Bitmap bitmap, String str, float f, @AbstractC0237k int i, float f2, float f3, boolean z) {
        if (m59565e(bitmap) || str == null) {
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
    public static Bitmap m59625a(Bitmap bitmap, Bitmap bitmap2, int i, int i2, int i3) {
        return m59624a(bitmap, bitmap2, i, i2, i3, false);
    }

    /* renamed from: a */
    public static Bitmap m59624a(Bitmap bitmap, Bitmap bitmap2, int i, int i2, int i3, boolean z) {
        if (m59565e(bitmap)) {
            return null;
        }
        Bitmap copy = bitmap.copy(bitmap.getConfig(), true);
        if (!m59565e(bitmap2)) {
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

    /* renamed from: c */
    public static Bitmap m59586c(Bitmap bitmap) {
        return m59621a(bitmap, (Boolean) false);
    }

    /* renamed from: a */
    public static Bitmap m59621a(Bitmap bitmap, Boolean bool) {
        if (m59565e(bitmap)) {
            return null;
        }
        Bitmap extractAlpha = bitmap.extractAlpha();
        if (bool.booleanValue() && !bitmap.isRecycled() && extractAlpha != bitmap) {
            bitmap.recycle();
        }
        return extractAlpha;
    }

    /* renamed from: d */
    public static Bitmap m59575d(Bitmap bitmap) {
        return m59591b(bitmap, false);
    }

    /* renamed from: b */
    public static Bitmap m59591b(Bitmap bitmap, boolean z) {
        if (m59565e(bitmap)) {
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
    public static Bitmap m59585c(Bitmap bitmap, @AbstractC0243q(m72211a = 0.0d, m72210b = 1.0d, m72209c = false) float f, @AbstractC0243q(m72211a = 0.0d, m72210b = 25.0d, m72209c = false) float f2) {
        return m59643a(bitmap, f, f2, false, false);
    }

    /* renamed from: c */
    public static Bitmap m59584c(Bitmap bitmap, @AbstractC0243q(m72211a = 0.0d, m72210b = 1.0d, m72209c = false) float f, @AbstractC0243q(m72211a = 0.0d, m72210b = 25.0d, m72209c = false) float f2, boolean z) {
        return m59643a(bitmap, f, f2, z, false);
    }

    /* renamed from: a */
    public static Bitmap m59643a(Bitmap bitmap, @AbstractC0243q(m72211a = 0.0d, m72210b = 1.0d, m72209c = false) float f, @AbstractC0243q(m72211a = 0.0d, m72210b = 25.0d, m72209c = false) float f2, boolean z, boolean z2) {
        Bitmap bitmap2;
        if (m59565e(bitmap)) {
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
            bitmap2 = m59596b(createBitmap, f2, z);
        } else {
            bitmap2 = m59580c(createBitmap, (int) f2, z);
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

    @AbstractC0213ak(m72229a = 17)
    /* renamed from: b */
    public static Bitmap m59599b(Bitmap bitmap, @AbstractC0243q(m72211a = 0.0d, m72210b = 25.0d, m72209c = false) float f) {
        return m59596b(bitmap, f, false);
    }

    @AbstractC0213ak(m72229a = 17)
    /* renamed from: b */
    public static Bitmap m59596b(Bitmap bitmap, @AbstractC0243q(m72211a = 0.0d, m72210b = 25.0d, m72209c = false) float f, boolean z) {
        if (!z) {
            bitmap = bitmap.copy(bitmap.getConfig(), true);
        }
        RenderScript renderScript = null;
        try {
            renderScript = RenderScript.create(Utils.m59791a());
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
    public static Bitmap m59583c(Bitmap bitmap, int i) {
        return m59580c(bitmap, i, false);
    }

    /* renamed from: c */
    public static Bitmap m59580c(Bitmap bitmap, int i, boolean z) {
        int i2;
        int[] iArr;
        Bitmap copy = z ? bitmap : bitmap.copy(bitmap.getConfig(), true);
        int i3 = i < 1 ? 1 : i;
        int width = copy.getWidth();
        int height = copy.getHeight();
        int i4 = width * height;
        int[] iArr2 = new int[i4];
        copy.getPixels(iArr2, 0, width, 0, 0, width, height);
        int i5 = width - 1;
        int i6 = height - 1;
        int i7 = i3 + i3 + 1;
        int[] iArr3 = new int[i4];
        int[] iArr4 = new int[i4];
        int[] iArr5 = new int[i4];
        int[] iArr6 = new int[Math.max(width, height)];
        int i8 = (i7 + 1) >> 1;
        int i9 = i8 * i8;
        int i10 = i9 * 256;
        int[] iArr7 = new int[i10];
        for (int i11 = 0; i11 < i10; i11++) {
            iArr7[i11] = i11 / i9;
        }
        int[][] iArr8 = (int[][]) Array.newInstance(int.class, i7, 3);
        int i12 = i3 + 1;
        int i13 = 0;
        int i14 = 0;
        for (int i15 = 0; i15 < height; i15++) {
            copy = copy;
            int i16 = 0;
            int i17 = 0;
            int i18 = 0;
            int i19 = 0;
            int i20 = 0;
            int i21 = 0;
            int i22 = 0;
            int i23 = 0;
            int i24 = 0;
            for (int i25 = -i3; i25 <= i3; i25++) {
                i6 = i6;
                height = height;
                int i26 = iArr2[i13 + Math.min(i5, Math.max(i25, 0))];
                int[] iArr9 = iArr8[i25 + i3];
                iArr9[0] = (i26 & 16711680) >> 16;
                iArr9[1] = (i26 & 65280) >> 8;
                iArr9[2] = i26 & 255;
                int abs = i12 - Math.abs(i25);
                i16 += iArr9[0] * abs;
                i17 += iArr9[1] * abs;
                i18 += iArr9[2] * abs;
                if (i25 > 0) {
                    i22 += iArr9[0];
                    i23 += iArr9[1];
                    i24 += iArr9[2];
                } else {
                    i19 += iArr9[0];
                    i20 += iArr9[1];
                    i21 += iArr9[2];
                }
            }
            i6 = i6;
            height = height;
            int i27 = i3;
            int i28 = 0;
            while (i28 < width) {
                iArr3[i13] = iArr7[i16];
                iArr4[i13] = iArr7[i17];
                iArr5[i13] = iArr7[i18];
                int i29 = i16 - i19;
                int i30 = i17 - i20;
                int i31 = i18 - i21;
                int[] iArr10 = iArr8[((i27 - i3) + i7) % i7];
                int i32 = i19 - iArr10[0];
                int i33 = i20 - iArr10[1];
                int i34 = i21 - iArr10[2];
                if (i15 == 0) {
                    iArr = iArr7;
                    iArr6[i28] = Math.min(i28 + i3 + 1, i5);
                } else {
                    iArr = iArr7;
                }
                int i35 = iArr2[i14 + iArr6[i28]];
                iArr10[0] = (i35 & 16711680) >> 16;
                iArr10[1] = (i35 & 65280) >> 8;
                iArr10[2] = i35 & 255;
                int i36 = i22 + iArr10[0];
                int i37 = i23 + iArr10[1];
                int i38 = i24 + iArr10[2];
                i16 = i29 + i36;
                i17 = i30 + i37;
                i18 = i31 + i38;
                i27 = (i27 + 1) % i7;
                int[] iArr11 = iArr8[i27 % i7];
                i19 = i32 + iArr11[0];
                i20 = i33 + iArr11[1];
                i21 = i34 + iArr11[2];
                i22 = i36 - iArr11[0];
                i23 = i37 - iArr11[1];
                i24 = i38 - iArr11[2];
                i13++;
                i28++;
                iArr7 = iArr;
            }
            i14 += width;
        }
        int i39 = i6;
        Bitmap bitmap2 = copy;
        int i40 = height;
        int[] iArr12 = iArr7;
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
                iArr6 = iArr6;
                int max = Math.max(0, i43) + i41;
                int[] iArr13 = iArr8[i42 + i3];
                iArr13[0] = iArr3[max];
                iArr13[1] = iArr4[max];
                iArr13[2] = iArr5[max];
                int abs2 = i12 - Math.abs(i42);
                i44 += iArr3[max] * abs2;
                i45 += iArr4[max] * abs2;
                i46 += iArr5[max] * abs2;
                if (i42 > 0) {
                    i50 += iArr13[0];
                    i51 += iArr13[1];
                    i52 += iArr13[2];
                } else {
                    i47 += iArr13[0];
                    i48 += iArr13[1];
                    i49 += iArr13[2];
                }
                int i53 = i39;
                if (i42 < i53) {
                    i43 += width;
                }
                i42++;
                i39 = i53;
            }
            int[] iArr14 = iArr6;
            int i54 = i39;
            int i55 = i40;
            int i56 = i51;
            int i57 = i52;
            int i58 = 0;
            int i59 = i3;
            int i60 = i50;
            int i61 = i49;
            int i62 = i48;
            int i63 = i47;
            int i64 = i46;
            int i65 = i45;
            int i66 = i44;
            int i67 = i41;
            while (i58 < i55) {
                iArr2[i67] = (iArr2[i67] & (-16777216)) | (iArr12[i66] << 16) | (iArr12[i65] << 8) | iArr12[i64];
                int i68 = i66 - i63;
                int i69 = i65 - i62;
                int i70 = i64 - i61;
                int[] iArr15 = iArr8[((i59 - i3) + i7) % i7];
                int i71 = i63 - iArr15[0];
                int i72 = i62 - iArr15[1];
                int i73 = i61 - iArr15[2];
                if (i41 == 0) {
                    i2 = i3;
                    iArr14[i58] = Math.min(i58 + i12, i54) * width;
                } else {
                    i2 = i3;
                }
                int i74 = iArr14[i58] + i41;
                iArr15[0] = iArr3[i74];
                iArr15[1] = iArr4[i74];
                iArr15[2] = iArr5[i74];
                int i75 = i60 + iArr15[0];
                int i76 = i56 + iArr15[1];
                int i77 = i57 + iArr15[2];
                i66 = i68 + i75;
                i65 = i69 + i76;
                i64 = i70 + i77;
                i59 = (i59 + 1) % i7;
                int[] iArr16 = iArr8[i59];
                i63 = i71 + iArr16[0];
                i62 = i72 + iArr16[1];
                i61 = i73 + iArr16[2];
                i60 = i75 - iArr16[0];
                i56 = i76 - iArr16[1];
                i57 = i77 - iArr16[2];
                i67 += width;
                i58++;
                i3 = i2;
            }
            i41++;
            i39 = i54;
            i40 = i55;
            iArr6 = iArr14;
        }
        bitmap2.setPixels(iArr2, 0, width, 0, 0, width, i40);
        return bitmap2;
    }

    /* renamed from: a */
    public static boolean m59618a(Bitmap bitmap, String str, Bitmap.CompressFormat compressFormat) {
        return m59622a(bitmap, m59554g(str), compressFormat, false);
    }

    /* renamed from: a */
    public static boolean m59623a(Bitmap bitmap, File file, Bitmap.CompressFormat compressFormat) {
        return m59622a(bitmap, file, compressFormat, false);
    }

    /* renamed from: a */
    public static boolean m59617a(Bitmap bitmap, String str, Bitmap.CompressFormat compressFormat, boolean z) {
        return m59622a(bitmap, m59554g(str), compressFormat, z);
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x002f -> B:35:0x0044). Please submit an issue!!! */
    /* renamed from: a */
    public static boolean m59622a(Bitmap bitmap, File file, Bitmap.CompressFormat compressFormat, boolean z) {
        IOException e;
        BufferedOutputStream bufferedOutputStream;
        boolean z2 = false;
        if (m59565e(bitmap) || !m59560e(file)) {
            return false;
        }
        BufferedOutputStream bufferedOutputStream2 = null;
        try {
            try {
                try {
                    bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(file));
                } catch (Throwable th) {
                    th = th;
                }
            } catch (IOException e2) {
                e = e2;
            }
        } catch (IOException e3) {
            e3.printStackTrace();
        }
        try {
            z2 = bitmap.compress(compressFormat, 100, bufferedOutputStream);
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
        } catch (Throwable th2) {
            th = th2;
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

    /* renamed from: b */
    public static boolean m59590b(File file) {
        if (file == null || !file.exists()) {
            return false;
        }
        return m59577c(file.getPath());
    }

    /* renamed from: c */
    public static boolean m59577c(String str) {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        try {
            BitmapFactory.decodeFile(str, options);
            if (options.outWidth != -1) {
                if (options.outHeight != -1) {
                    return true;
                }
            }
            return false;
        } catch (Exception unused) {
            return false;
        }
    }

    /* renamed from: d */
    public static String m59567d(String str) {
        return m59579c(m59554g(str));
    }

    /* renamed from: c */
    public static String m59579c(File file) {
        Throwable th;
        IOException e;
        FileInputStream fileInputStream;
        String b;
        if (file == null) {
            return "";
        }
        FileInputStream fileInputStream2 = null;
        try {
            try {
                try {
                    fileInputStream = new FileInputStream(file);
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
            b = m59589b(fileInputStream);
        } catch (IOException e4) {
            e = e4;
            fileInputStream2 = fileInputStream;
            e.printStackTrace();
            if (fileInputStream2 != null) {
                fileInputStream2.close();
            }
            return m59556f(file.getAbsolutePath()).toUpperCase();
        } catch (Throwable th3) {
            th = th3;
            fileInputStream2 = fileInputStream;
            if (fileInputStream2 != null) {
                try {
                    fileInputStream2.close();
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
        return m59556f(file.getAbsolutePath()).toUpperCase();
    }

    /* renamed from: f */
    private static String m59556f(String str) {
        if (m59552h(str)) {
            return str;
        }
        int lastIndexOf = str.lastIndexOf(46);
        return (lastIndexOf == -1 || str.lastIndexOf(File.separator) >= lastIndexOf) ? "" : str.substring(lastIndexOf + 1);
    }

    /* renamed from: b */
    private static String m59589b(InputStream inputStream) {
        if (inputStream == null) {
            return null;
        }
        try {
            byte[] bArr = new byte[8];
            if (inputStream.read(bArr, 0, 8) != -1) {
                return m59576c(bArr);
            }
            return null;
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }

    /* renamed from: c */
    private static String m59576c(byte[] bArr) {
        if (m59566d(bArr)) {
            return "JPEG";
        }
        if (m59558e(bArr)) {
            return "GIF";
        }
        if (m59555f(bArr)) {
            return "PNG";
        }
        if (m59553g(bArr)) {
            return "BMP";
        }
        return null;
    }

    /* renamed from: d */
    private static boolean m59566d(byte[] bArr) {
        return bArr.length >= 2 && bArr[0] == -1 && bArr[1] == -40;
    }

    /* renamed from: e */
    private static boolean m59558e(byte[] bArr) {
        return bArr.length >= 6 && bArr[0] == 71 && bArr[1] == 73 && bArr[2] == 70 && bArr[3] == 56 && (bArr[4] == 55 || bArr[4] == 57) && bArr[5] == 97;
    }

    /* renamed from: f */
    private static boolean m59555f(byte[] bArr) {
        return bArr.length >= 8 && bArr[0] == -119 && bArr[1] == 80 && bArr[2] == 78 && bArr[3] == 71 && bArr[4] == 13 && bArr[5] == 10 && bArr[6] == 26 && bArr[7] == 10;
    }

    /* renamed from: g */
    private static boolean m59553g(byte[] bArr) {
        return bArr.length >= 2 && bArr[0] == 66 && bArr[1] == 77;
    }

    /* renamed from: e */
    private static boolean m59565e(Bitmap bitmap) {
        return bitmap == null || bitmap.getWidth() == 0 || bitmap.getHeight() == 0;
    }

    /* renamed from: d */
    public static Bitmap m59571d(Bitmap bitmap, int i, int i2) {
        return m59631a(bitmap, i, i2, false);
    }

    /* renamed from: d */
    public static Bitmap m59570d(Bitmap bitmap, int i, int i2, boolean z) {
        return m59631a(bitmap, i, i2, z);
    }

    /* renamed from: d */
    public static Bitmap m59574d(Bitmap bitmap, float f, float f2) {
        return m59644a(bitmap, f, f2, false);
    }

    /* renamed from: d */
    public static Bitmap m59573d(Bitmap bitmap, float f, float f2, boolean z) {
        return m59644a(bitmap, f, f2, z);
    }

    /* renamed from: d */
    public static Bitmap m59572d(Bitmap bitmap, @AbstractC0250x(m72204a = 0, m72203b = 100) int i) {
        return m59569d(bitmap, i, false);
    }

    /* renamed from: d */
    public static Bitmap m59569d(Bitmap bitmap, @AbstractC0250x(m72204a = 0, m72203b = 100) int i, boolean z) {
        if (m59565e(bitmap)) {
            return null;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        bitmap.compress(Bitmap.CompressFormat.JPEG, i, byteArrayOutputStream);
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        if (z && !bitmap.isRecycled()) {
            bitmap.recycle();
        }
        return BitmapFactory.decodeByteArray(byteArray, 0, byteArray.length);
    }

    /* renamed from: a */
    public static Bitmap m59628a(Bitmap bitmap, long j) {
        return m59627a(bitmap, j, false);
    }

    /* renamed from: a */
    public static Bitmap m59627a(Bitmap bitmap, long j, boolean z) {
        byte[] bArr;
        if (m59565e(bitmap) || j <= 0) {
            return null;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        bitmap.compress(Bitmap.CompressFormat.JPEG, 100, byteArrayOutputStream);
        if (byteArrayOutputStream.size() <= j) {
            bArr = byteArrayOutputStream.toByteArray();
        } else {
            byteArrayOutputStream.reset();
            bitmap.compress(Bitmap.CompressFormat.JPEG, 0, byteArrayOutputStream);
            if (byteArrayOutputStream.size() >= j) {
                bArr = byteArrayOutputStream.toByteArray();
            } else {
                int i = 0;
                int i2 = 100;
                int i3 = 0;
                while (i < i2) {
                    i3 = (i + i2) / 2;
                    byteArrayOutputStream.reset();
                    bitmap.compress(Bitmap.CompressFormat.JPEG, i3, byteArrayOutputStream);
                    long size = byteArrayOutputStream.size();
                    if (size == j) {
                        break;
                    } else if (size > j) {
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
        return BitmapFactory.decodeByteArray(bArr, 0, bArr.length);
    }

    /* renamed from: e */
    public static Bitmap m59564e(Bitmap bitmap, int i) {
        return m59561e(bitmap, i, false);
    }

    /* renamed from: e */
    public static Bitmap m59561e(Bitmap bitmap, int i, boolean z) {
        if (m59565e(bitmap)) {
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
    public static Bitmap m59563e(Bitmap bitmap, int i, int i2) {
        return m59562e(bitmap, i, i2, false);
    }

    /* renamed from: e */
    public static Bitmap m59562e(Bitmap bitmap, int i, int i2, boolean z) {
        if (m59565e(bitmap)) {
            return null;
        }
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        bitmap.compress(Bitmap.CompressFormat.JPEG, 100, byteArrayOutputStream);
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        BitmapFactory.decodeByteArray(byteArray, 0, byteArray.length, options);
        options.inSampleSize = m59615a(options, i, i2);
        options.inJustDecodeBounds = false;
        if (z && !bitmap.isRecycled()) {
            bitmap.recycle();
        }
        return BitmapFactory.decodeByteArray(byteArray, 0, byteArray.length, options);
    }

    /* renamed from: e */
    public static int[] m59559e(String str) {
        return m59568d(m59554g(str));
    }

    /* renamed from: d */
    public static int[] m59568d(File file) {
        if (file == null) {
            return new int[]{0, 0};
        }
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeFile(file.getAbsolutePath(), options);
        return new int[]{options.outWidth, options.outHeight};
    }

    /* renamed from: a */
    private static int m59615a(BitmapFactory.Options options, int i, int i2) {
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

    /* renamed from: g */
    private static File m59554g(String str) {
        if (m59552h(str)) {
            return null;
        }
        return new File(str);
    }

    /* renamed from: e */
    private static boolean m59560e(File file) {
        if (file == null) {
            return false;
        }
        if ((file.exists() && !file.delete()) || !m59557f(file.getParentFile())) {
            return false;
        }
        try {
            return file.createNewFile();
        } catch (IOException e) {
            e.printStackTrace();
            return false;
        }
    }

    /* renamed from: f */
    private static boolean m59557f(File file) {
        return file != null && (!file.exists() ? file.mkdirs() : file.isDirectory());
    }

    /* renamed from: h */
    private static boolean m59552h(String str) {
        if (str == null) {
            return true;
        }
        int length = str.length();
        for (int i = 0; i < length; i++) {
            if (!Character.isWhitespace(str.charAt(i))) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: c */
    private static byte[] m59578c(InputStream inputStream) {
        if (inputStream == null) {
            return null;
        }
        try {
            try {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                byte[] bArr = new byte[1024];
                while (true) {
                    int read = inputStream.read(bArr, 0, 1024);
                    if (read == -1) {
                        break;
                    }
                    byteArrayOutputStream.write(bArr, 0, read);
                }
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                try {
                    inputStream.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }
                return byteArray;
            } catch (IOException e2) {
                e2.printStackTrace();
                try {
                    inputStream.close();
                } catch (IOException e3) {
                    e3.printStackTrace();
                }
                return null;
            }
        } catch (Throwable th) {
            try {
                inputStream.close();
            } catch (IOException e4) {
                e4.printStackTrace();
            }
            throw th;
        }
    }
}
