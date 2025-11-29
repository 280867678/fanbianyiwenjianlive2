package com.transitionseverywhere.utils;

import android.animation.TypeEvaluator;
import android.annotation.TargetApi;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import java.lang.reflect.Field;

/* renamed from: com.transitionseverywhere.utils.e */
/* loaded from: classes5.dex */
public class C15907e {

    /* renamed from: a */
    public static Matrix f49424a = new Matrix() { // from class: com.transitionseverywhere.utils.e.1
        /* renamed from: a */
        void m24858a() {
            throw new IllegalStateException("Matrix can not be modified");
        }

        @Override // android.graphics.Matrix
        public void set(Matrix matrix) {
            m24858a();
        }

        @Override // android.graphics.Matrix
        public void reset() {
            m24858a();
        }

        @Override // android.graphics.Matrix
        public void setTranslate(float f, float f2) {
            m24858a();
        }

        @Override // android.graphics.Matrix
        public void setScale(float f, float f2, float f3, float f4) {
            m24858a();
        }

        @Override // android.graphics.Matrix
        public void setScale(float f, float f2) {
            m24858a();
        }

        @Override // android.graphics.Matrix
        public void setRotate(float f, float f2, float f3) {
            m24858a();
        }

        @Override // android.graphics.Matrix
        public void setRotate(float f) {
            m24858a();
        }

        @Override // android.graphics.Matrix
        public void setSinCos(float f, float f2, float f3, float f4) {
            m24858a();
        }

        @Override // android.graphics.Matrix
        public void setSinCos(float f, float f2) {
            m24858a();
        }

        @Override // android.graphics.Matrix
        public void setSkew(float f, float f2, float f3, float f4) {
            m24858a();
        }

        @Override // android.graphics.Matrix
        public void setSkew(float f, float f2) {
            m24858a();
        }

        @Override // android.graphics.Matrix
        public boolean setConcat(Matrix matrix, Matrix matrix2) {
            m24858a();
            return false;
        }

        @Override // android.graphics.Matrix
        public boolean preTranslate(float f, float f2) {
            m24858a();
            return false;
        }

        @Override // android.graphics.Matrix
        public boolean preScale(float f, float f2, float f3, float f4) {
            m24858a();
            return false;
        }

        @Override // android.graphics.Matrix
        public boolean preScale(float f, float f2) {
            m24858a();
            return false;
        }

        @Override // android.graphics.Matrix
        public boolean preRotate(float f, float f2, float f3) {
            m24858a();
            return false;
        }

        @Override // android.graphics.Matrix
        public boolean preRotate(float f) {
            m24858a();
            return false;
        }

        @Override // android.graphics.Matrix
        public boolean preSkew(float f, float f2, float f3, float f4) {
            m24858a();
            return false;
        }

        @Override // android.graphics.Matrix
        public boolean preSkew(float f, float f2) {
            m24858a();
            return false;
        }

        @Override // android.graphics.Matrix
        public boolean preConcat(Matrix matrix) {
            m24858a();
            return false;
        }

        @Override // android.graphics.Matrix
        public boolean postTranslate(float f, float f2) {
            m24858a();
            return false;
        }

        @Override // android.graphics.Matrix
        public boolean postScale(float f, float f2, float f3, float f4) {
            m24858a();
            return false;
        }

        @Override // android.graphics.Matrix
        public boolean postScale(float f, float f2) {
            m24858a();
            return false;
        }

        @Override // android.graphics.Matrix
        public boolean postRotate(float f, float f2, float f3) {
            m24858a();
            return false;
        }

        @Override // android.graphics.Matrix
        public boolean postRotate(float f) {
            m24858a();
            return false;
        }

        @Override // android.graphics.Matrix
        public boolean postSkew(float f, float f2, float f3, float f4) {
            m24858a();
            return false;
        }

        @Override // android.graphics.Matrix
        public boolean postSkew(float f, float f2) {
            m24858a();
            return false;
        }

        @Override // android.graphics.Matrix
        public boolean postConcat(Matrix matrix) {
            m24858a();
            return false;
        }

        @Override // android.graphics.Matrix
        public boolean setRectToRect(RectF rectF, RectF rectF2, Matrix.ScaleToFit scaleToFit) {
            m24858a();
            return false;
        }

        @Override // android.graphics.Matrix
        public boolean setPolyToPoly(float[] fArr, int i, float[] fArr2, int i2, int i3) {
            m24858a();
            return false;
        }

        @Override // android.graphics.Matrix
        public void setValues(float[] fArr) {
            m24858a();
        }
    };

    /* renamed from: b */
    private static final Field f49425b = C15915j.m24849a(ImageView.class, "mDrawMatrix");

    @TargetApi(14)
    /* renamed from: com.transitionseverywhere.utils.e$b */
    /* loaded from: classes5.dex */
    public static class C15910b implements TypeEvaluator<Matrix> {
        /* renamed from: a */
        public Matrix evaluate(float f, Matrix matrix, Matrix matrix2) {
            return null;
        }
    }

    /* renamed from: a */
    public static void m24859a(ImageView imageView, Matrix matrix) {
        Drawable drawable = imageView.getDrawable();
        if (matrix == null || drawable.getIntrinsicWidth() == -1 || drawable.getIntrinsicHeight() == -1) {
            drawable.setBounds(0, 0, imageView.getWidth(), imageView.getHeight());
        } else {
            drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
            Matrix imageMatrix = imageView.getImageMatrix();
            if (imageMatrix.isIdentity()) {
                imageMatrix = new Matrix();
                C15915j.m24840a(imageView, f49425b, imageMatrix);
            }
            imageMatrix.set(matrix);
        }
        imageView.invalidate();
    }

    @TargetApi(14)
    /* renamed from: com.transitionseverywhere.utils.e$a */
    /* loaded from: classes5.dex */
    public static class C15909a implements TypeEvaluator<Matrix> {

        /* renamed from: a */
        float[] f49426a = new float[9];

        /* renamed from: b */
        float[] f49427b = new float[9];

        /* renamed from: c */
        Matrix f49428c = new Matrix();

        /* renamed from: a */
        public Matrix evaluate(float f, Matrix matrix, Matrix matrix2) {
            matrix.getValues(this.f49426a);
            matrix2.getValues(this.f49427b);
            for (int i = 0; i < 9; i++) {
                float[] fArr = this.f49427b;
                float f2 = fArr[i];
                float[] fArr2 = this.f49426a;
                fArr[i] = fArr2[i] + ((f2 - fArr2[i]) * f);
            }
            this.f49428c.setValues(this.f49427b);
            return this.f49428c;
        }
    }
}
