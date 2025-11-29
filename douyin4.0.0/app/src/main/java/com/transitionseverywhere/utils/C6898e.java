package com.transitionseverywhere.utils;

import android.animation.TypeEvaluator;
import android.annotation.TargetApi;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import java.lang.reflect.Field;

/* compiled from: MatrixUtils.java */
/* renamed from: com.transitionseverywhere.utils.e */
/* loaded from: classes2.dex */
public class C6898e {

    /* renamed from: a */
    public static Matrix f34753a = new Matrix() { // from class: com.transitionseverywhere.utils.e.1
        /* renamed from: a */
        void m4456a() {
            throw new IllegalStateException("Matrix can not be modified");
        }

        @Override // android.graphics.Matrix
        public void set(Matrix matrix) {
            m4456a();
        }

        @Override // android.graphics.Matrix
        public void reset() {
            m4456a();
        }

        @Override // android.graphics.Matrix
        public void setTranslate(float f, float f2) {
            m4456a();
        }

        @Override // android.graphics.Matrix
        public void setScale(float f, float f2, float f3, float f4) {
            m4456a();
        }

        @Override // android.graphics.Matrix
        public void setScale(float f, float f2) {
            m4456a();
        }

        @Override // android.graphics.Matrix
        public void setRotate(float f, float f2, float f3) {
            m4456a();
        }

        @Override // android.graphics.Matrix
        public void setRotate(float f) {
            m4456a();
        }

        @Override // android.graphics.Matrix
        public void setSinCos(float f, float f2, float f3, float f4) {
            m4456a();
        }

        @Override // android.graphics.Matrix
        public void setSinCos(float f, float f2) {
            m4456a();
        }

        @Override // android.graphics.Matrix
        public void setSkew(float f, float f2, float f3, float f4) {
            m4456a();
        }

        @Override // android.graphics.Matrix
        public void setSkew(float f, float f2) {
            m4456a();
        }

        @Override // android.graphics.Matrix
        public boolean setConcat(Matrix matrix, Matrix matrix2) {
            m4456a();
            return false;
        }

        @Override // android.graphics.Matrix
        public boolean preTranslate(float f, float f2) {
            m4456a();
            return false;
        }

        @Override // android.graphics.Matrix
        public boolean preScale(float f, float f2, float f3, float f4) {
            m4456a();
            return false;
        }

        @Override // android.graphics.Matrix
        public boolean preScale(float f, float f2) {
            m4456a();
            return false;
        }

        @Override // android.graphics.Matrix
        public boolean preRotate(float f, float f2, float f3) {
            m4456a();
            return false;
        }

        @Override // android.graphics.Matrix
        public boolean preRotate(float f) {
            m4456a();
            return false;
        }

        @Override // android.graphics.Matrix
        public boolean preSkew(float f, float f2, float f3, float f4) {
            m4456a();
            return false;
        }

        @Override // android.graphics.Matrix
        public boolean preSkew(float f, float f2) {
            m4456a();
            return false;
        }

        @Override // android.graphics.Matrix
        public boolean preConcat(Matrix matrix) {
            m4456a();
            return false;
        }

        @Override // android.graphics.Matrix
        public boolean postTranslate(float f, float f2) {
            m4456a();
            return false;
        }

        @Override // android.graphics.Matrix
        public boolean postScale(float f, float f2, float f3, float f4) {
            m4456a();
            return false;
        }

        @Override // android.graphics.Matrix
        public boolean postScale(float f, float f2) {
            m4456a();
            return false;
        }

        @Override // android.graphics.Matrix
        public boolean postRotate(float f, float f2, float f3) {
            m4456a();
            return false;
        }

        @Override // android.graphics.Matrix
        public boolean postRotate(float f) {
            m4456a();
            return false;
        }

        @Override // android.graphics.Matrix
        public boolean postSkew(float f, float f2, float f3, float f4) {
            m4456a();
            return false;
        }

        @Override // android.graphics.Matrix
        public boolean postSkew(float f, float f2) {
            m4456a();
            return false;
        }

        @Override // android.graphics.Matrix
        public boolean postConcat(Matrix matrix) {
            m4456a();
            return false;
        }

        @Override // android.graphics.Matrix
        public boolean setRectToRect(RectF rectF, RectF rectF2, Matrix.ScaleToFit scaleToFit) {
            m4456a();
            return false;
        }

        @Override // android.graphics.Matrix
        public boolean setPolyToPoly(float[] fArr, int i, float[] fArr2, int i2, int i3) {
            m4456a();
            return false;
        }

        @Override // android.graphics.Matrix
        public void setValues(float[] fArr) {
            m4456a();
        }
    };

    /* renamed from: b */
    private static final Field f34754b = ReflectionUtils.m4447a(ImageView.class, "mDrawMatrix");

    /* compiled from: MatrixUtils.java */
    @TargetApi(14)
    /* renamed from: com.transitionseverywhere.utils.e$b */
    /* loaded from: classes2.dex */
    public static class C6901b implements TypeEvaluator<Matrix> {
        /* renamed from: a */
        public Matrix evaluate(float f, Matrix matrix, Matrix matrix2) {
            return null;
        }
    }

    /* renamed from: a */
    public static void m4457a(ImageView imageView, Matrix matrix) {
        Drawable drawable = imageView.getDrawable();
        if (matrix == null || drawable.getIntrinsicWidth() == -1 || drawable.getIntrinsicHeight() == -1) {
            drawable.setBounds(0, 0, imageView.getWidth(), imageView.getHeight());
        } else {
            drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
            Matrix imageMatrix = imageView.getImageMatrix();
            if (imageMatrix.isIdentity()) {
                imageMatrix = new Matrix();
                ReflectionUtils.m4438a(imageView, f34754b, imageMatrix);
            }
            imageMatrix.set(matrix);
        }
        imageView.invalidate();
    }

    /* compiled from: MatrixUtils.java */
    @TargetApi(14)
    /* renamed from: com.transitionseverywhere.utils.e$a */
    /* loaded from: classes2.dex */
    public static class C6900a implements TypeEvaluator<Matrix> {

        /* renamed from: a */
        float[] f34755a = new float[9];

        /* renamed from: b */
        float[] f34756b = new float[9];

        /* renamed from: c */
        Matrix f34757c = new Matrix();

        /* renamed from: a */
        public Matrix evaluate(float f, Matrix matrix, Matrix matrix2) {
            matrix.getValues(this.f34755a);
            matrix2.getValues(this.f34756b);
            for (int i = 0; i < 9; i++) {
                float[] fArr = this.f34756b;
                float f2 = fArr[i];
                float[] fArr2 = this.f34755a;
                fArr[i] = fArr2[i] + ((f2 - fArr2[i]) * f);
            }
            this.f34757c.setValues(this.f34756b);
            return this.f34757c;
        }
    }
}
