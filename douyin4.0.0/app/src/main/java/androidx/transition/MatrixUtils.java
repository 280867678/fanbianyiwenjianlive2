package androidx.transition;

import android.graphics.Matrix;
import android.graphics.RectF;

/* renamed from: androidx.transition.j */
/* loaded from: classes.dex */
class MatrixUtils {

    /* renamed from: a */
    static final Matrix f8814a = new Matrix() { // from class: androidx.transition.j.1
        /* renamed from: a */
        void m35427a() {
            throw new IllegalStateException("Matrix can not be modified");
        }

        @Override // android.graphics.Matrix
        public void set(Matrix matrix) {
            m35427a();
        }

        @Override // android.graphics.Matrix
        public void reset() {
            m35427a();
        }

        @Override // android.graphics.Matrix
        public void setTranslate(float f, float f2) {
            m35427a();
        }

        @Override // android.graphics.Matrix
        public void setScale(float f, float f2, float f3, float f4) {
            m35427a();
        }

        @Override // android.graphics.Matrix
        public void setScale(float f, float f2) {
            m35427a();
        }

        @Override // android.graphics.Matrix
        public void setRotate(float f, float f2, float f3) {
            m35427a();
        }

        @Override // android.graphics.Matrix
        public void setRotate(float f) {
            m35427a();
        }

        @Override // android.graphics.Matrix
        public void setSinCos(float f, float f2, float f3, float f4) {
            m35427a();
        }

        @Override // android.graphics.Matrix
        public void setSinCos(float f, float f2) {
            m35427a();
        }

        @Override // android.graphics.Matrix
        public void setSkew(float f, float f2, float f3, float f4) {
            m35427a();
        }

        @Override // android.graphics.Matrix
        public void setSkew(float f, float f2) {
            m35427a();
        }

        @Override // android.graphics.Matrix
        public boolean setConcat(Matrix matrix, Matrix matrix2) {
            m35427a();
            return false;
        }

        @Override // android.graphics.Matrix
        public boolean preTranslate(float f, float f2) {
            m35427a();
            return false;
        }

        @Override // android.graphics.Matrix
        public boolean preScale(float f, float f2, float f3, float f4) {
            m35427a();
            return false;
        }

        @Override // android.graphics.Matrix
        public boolean preScale(float f, float f2) {
            m35427a();
            return false;
        }

        @Override // android.graphics.Matrix
        public boolean preRotate(float f, float f2, float f3) {
            m35427a();
            return false;
        }

        @Override // android.graphics.Matrix
        public boolean preRotate(float f) {
            m35427a();
            return false;
        }

        @Override // android.graphics.Matrix
        public boolean preSkew(float f, float f2, float f3, float f4) {
            m35427a();
            return false;
        }

        @Override // android.graphics.Matrix
        public boolean preSkew(float f, float f2) {
            m35427a();
            return false;
        }

        @Override // android.graphics.Matrix
        public boolean preConcat(Matrix matrix) {
            m35427a();
            return false;
        }

        @Override // android.graphics.Matrix
        public boolean postTranslate(float f, float f2) {
            m35427a();
            return false;
        }

        @Override // android.graphics.Matrix
        public boolean postScale(float f, float f2, float f3, float f4) {
            m35427a();
            return false;
        }

        @Override // android.graphics.Matrix
        public boolean postScale(float f, float f2) {
            m35427a();
            return false;
        }

        @Override // android.graphics.Matrix
        public boolean postRotate(float f, float f2, float f3) {
            m35427a();
            return false;
        }

        @Override // android.graphics.Matrix
        public boolean postRotate(float f) {
            m35427a();
            return false;
        }

        @Override // android.graphics.Matrix
        public boolean postSkew(float f, float f2, float f3, float f4) {
            m35427a();
            return false;
        }

        @Override // android.graphics.Matrix
        public boolean postSkew(float f, float f2) {
            m35427a();
            return false;
        }

        @Override // android.graphics.Matrix
        public boolean postConcat(Matrix matrix) {
            m35427a();
            return false;
        }

        @Override // android.graphics.Matrix
        public boolean setRectToRect(RectF rectF, RectF rectF2, Matrix.ScaleToFit scaleToFit) {
            m35427a();
            return false;
        }

        @Override // android.graphics.Matrix
        public boolean setPolyToPoly(float[] fArr, int i, float[] fArr2, int i2, int i3) {
            m35427a();
            return false;
        }

        @Override // android.graphics.Matrix
        public void setValues(float[] fArr) {
            m35427a();
        }
    };

    private MatrixUtils() {
    }
}
