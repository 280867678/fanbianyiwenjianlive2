package androidx.constraintlayout.motion.widget;

import android.os.Build.VERSION;
import android.util.SparseArray;
import android.view.View;
import androidx.constraintlayout.motion.utils.CurveFit;
import androidx.constraintlayout.widget.ConstraintAttribute;
import java.lang.reflect.Array;
import java.text.DecimalFormat;
import java.util.Arrays;

public abstract class SplineSet {
    private static final String TAG = "SplineSet";
    private int count;
    protected CurveFit mCurveFit;
    protected int[] mTimePoints = new int[10];
    private String mType;
    protected float[] mValues = new float[10];

    static class AlphaSet extends SplineSet {
        AlphaSet() {
        }

        public void setProperty(View view, float f) {
            view.setAlpha(get(f));
        }
    }

    static class CustomSet extends SplineSet {
        String mAttributeName;
        SparseArray<ConstraintAttribute> mConstraintAttributeList;
        float[] mTempValues;

        public CustomSet(String str, SparseArray<ConstraintAttribute> sparseArray) {
            this.mAttributeName = str.split(",")[1];
            this.mConstraintAttributeList = sparseArray;
        }

        public void setup(int i) {
            int size = this.mConstraintAttributeList.size();
            int noOfInterpValues = ((ConstraintAttribute) this.mConstraintAttributeList.valueAt(0)).noOfInterpValues();
            double[] dArr = new double[size];
            this.mTempValues = new float[noOfInterpValues];
            double[][] dArr2 = (double[][]) Array.newInstance(double.class, new int[]{size, noOfInterpValues});
            for (int i2 = 0; i2 < size; i2++) {
                ConstraintAttribute constraintAttribute = (ConstraintAttribute) this.mConstraintAttributeList.valueAt(i2);
                double keyAt = (double) this.mConstraintAttributeList.keyAt(i2);
                Double.isNaN(keyAt);
                dArr[i2] = keyAt * 0.01d;
                constraintAttribute.getValuesToInterpolate(this.mTempValues);
                int i3 = 0;
                while (true) {
                    float[] fArr = this.mTempValues;
                    if (i3 >= fArr.length) {
                        break;
                    }
                    dArr2[i2][i3] = (double) fArr[i3];
                    i3++;
                }
            }
            this.mCurveFit = CurveFit.get(i, dArr, dArr2);
        }

        public void setPoint(int i, float f) {
            throw new RuntimeException("don't call for custom attribute call setPoint(pos, ConstraintAttribute)");
        }

        public void setPoint(int i, ConstraintAttribute constraintAttribute) {
            this.mConstraintAttributeList.append(i, constraintAttribute);
        }

        public void setProperty(View view, float f) {
            this.mCurveFit.getPos((double) f, this.mTempValues);
            ((ConstraintAttribute) this.mConstraintAttributeList.valueAt(0)).setInterpolatedValue(view, this.mTempValues);
        }
    }

    static class ElevationSet extends SplineSet {
        ElevationSet() {
        }

        public void setProperty(View view, float f) {
            if (VERSION.SDK_INT >= 21) {
                view.setElevation(get(f));
            }
        }
    }

    static class PathRotate extends SplineSet {
        public void setProperty(View view, float f) {
        }

        PathRotate() {
        }

        public void setPathRotate(View view, float f, double d, double d2) {
            view.setRotation(get(f) + ((float) Math.toDegrees(Math.atan2(d2, d))));
        }
    }

    static class ProgressSet extends SplineSet {
        boolean mNoMethod = false;

        ProgressSet() {
        }

        public void setProperty(android.view.View r10, float r11) {
            /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
            /*
            r9 = this;
            r0 = "unable to setProgress";
            r1 = "SplineSet";
            r2 = r10 instanceof androidx.constraintlayout.motion.widget.MotionLayout;
            if (r2 == 0) goto L_0x0012;
        L_0x0008:
            r10 = (androidx.constraintlayout.motion.widget.MotionLayout) r10;
            r11 = r9.get(r11);
            r10.setProgress(r11);
            goto L_0x0048;
        L_0x0012:
            r2 = r9.mNoMethod;
            if (r2 == 0) goto L_0x0017;
        L_0x0016:
            return;
        L_0x0017:
            r2 = 0;
            r3 = 0;
            r4 = 1;
            r5 = r10.getClass();	 Catch:{ NoSuchMethodException -> 0x002b }
            r6 = "setProgress";	 Catch:{ NoSuchMethodException -> 0x002b }
            r7 = new java.lang.Class[r4];	 Catch:{ NoSuchMethodException -> 0x002b }
            r8 = java.lang.Float.TYPE;	 Catch:{ NoSuchMethodException -> 0x002b }
            r7[r3] = r8;	 Catch:{ NoSuchMethodException -> 0x002b }
            r2 = r5.getMethod(r6, r7);	 Catch:{ NoSuchMethodException -> 0x002b }
            goto L_0x002d;
        L_0x002b:
            r9.mNoMethod = r4;
        L_0x002d:
            if (r2 == 0) goto L_0x0048;
        L_0x002f:
            r4 = new java.lang.Object[r4];	 Catch:{ IllegalAccessException -> 0x0044, InvocationTargetException -> 0x003f }
            r11 = r9.get(r11);	 Catch:{ IllegalAccessException -> 0x0044, InvocationTargetException -> 0x003f }
            r11 = java.lang.Float.valueOf(r11);	 Catch:{ IllegalAccessException -> 0x0044, InvocationTargetException -> 0x003f }
            r4[r3] = r11;	 Catch:{ IllegalAccessException -> 0x0044, InvocationTargetException -> 0x003f }
            r2.invoke(r10, r4);	 Catch:{ IllegalAccessException -> 0x0044, InvocationTargetException -> 0x003f }
            goto L_0x0048;
        L_0x003f:
            r10 = move-exception;
            android.util.Log.e(r1, r0, r10);
            goto L_0x0048;
        L_0x0044:
            r10 = move-exception;
            android.util.Log.e(r1, r0, r10);
        L_0x0048:
            return;
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.SplineSet.ProgressSet.setProperty(android.view.View, float):void");
        }
    }

    static class RotationSet extends SplineSet {
        RotationSet() {
        }

        public void setProperty(View view, float f) {
            view.setRotation(get(f));
        }
    }

    static class RotationXset extends SplineSet {
        RotationXset() {
        }

        public void setProperty(View view, float f) {
            view.setRotationX(get(f));
        }
    }

    static class RotationYset extends SplineSet {
        RotationYset() {
        }

        public void setProperty(View view, float f) {
            view.setRotationY(get(f));
        }
    }

    static class ScaleXset extends SplineSet {
        ScaleXset() {
        }

        public void setProperty(View view, float f) {
            view.setScaleX(get(f));
        }
    }

    static class ScaleYset extends SplineSet {
        ScaleYset() {
        }

        public void setProperty(View view, float f) {
            view.setScaleY(get(f));
        }
    }

    private static class Sort {
        private Sort() {
        }

        static void doubleQuickSort(int[] iArr, float[] fArr, int i, int i2) {
            int[] iArr2 = new int[(iArr.length + 10)];
            iArr2[0] = i2;
            iArr2[1] = i;
            i = 2;
            while (i > 0) {
                i--;
                int i3 = iArr2[i];
                i--;
                int i4 = iArr2[i];
                if (i3 < i4) {
                    int partition = partition(iArr, fArr, i3, i4);
                    int i5 = i + 1;
                    iArr2[i] = partition - 1;
                    i = i5 + 1;
                    iArr2[i5] = i3;
                    i3 = i + 1;
                    iArr2[i] = i4;
                    i = i3 + 1;
                    iArr2[i3] = partition + 1;
                }
            }
        }

        private static int partition(int[] iArr, float[] fArr, int i, int i2) {
            int i3 = iArr[i2];
            int i4 = i;
            while (i < i2) {
                if (iArr[i] <= i3) {
                    swap(iArr, fArr, i4, i);
                    i4++;
                }
                i++;
            }
            swap(iArr, fArr, i4, i2);
            return i4;
        }

        private static void swap(int[] iArr, float[] fArr, int i, int i2) {
            int i3 = iArr[i];
            iArr[i] = iArr[i2];
            iArr[i2] = i3;
            iArr = fArr[i];
            fArr[i] = fArr[i2];
            fArr[i2] = iArr;
        }
    }

    static class TranslationXset extends SplineSet {
        TranslationXset() {
        }

        public void setProperty(View view, float f) {
            view.setTranslationX(get(f));
        }
    }

    static class TranslationYset extends SplineSet {
        TranslationYset() {
        }

        public void setProperty(View view, float f) {
            view.setTranslationY(get(f));
        }
    }

    static class TranslationZset extends SplineSet {
        TranslationZset() {
        }

        public void setProperty(View view, float f) {
            if (VERSION.SDK_INT >= 21) {
                view.setTranslationZ(get(f));
            }
        }
    }

    public abstract void setProperty(View view, float f);

    public String toString() {
        String str = this.mType;
        DecimalFormat decimalFormat = new DecimalFormat("##.##");
        for (int i = 0; i < this.count; i++) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(str);
            stringBuilder.append("[");
            stringBuilder.append(this.mTimePoints[i]);
            stringBuilder.append(" , ");
            stringBuilder.append(decimalFormat.format((double) this.mValues[i]));
            stringBuilder.append("] ");
            str = stringBuilder.toString();
        }
        return str;
    }

    public void setType(String str) {
        this.mType = str;
    }

    public float get(float f) {
        return (float) this.mCurveFit.getPos((double) f, (int) 0.0f);
    }

    public float getSlope(float f) {
        return (float) this.mCurveFit.getSlope((double) f, (int) 0.0f);
    }

    public CurveFit getCurveFit() {
        return this.mCurveFit;
    }

    static SplineSet makeCustomSpline(String str, SparseArray<ConstraintAttribute> sparseArray) {
        return new CustomSet(str, sparseArray);
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    static androidx.constraintlayout.motion.widget.SplineSet makeSpline(java.lang.String r1) {
        /*
        r0 = r1.hashCode();
        switch(r0) {
            case -1249320806: goto L_0x0097;
            case -1249320805: goto L_0x008d;
            case -1225497657: goto L_0x0082;
            case -1225497656: goto L_0x0077;
            case -1225497655: goto L_0x006c;
            case -1001078227: goto L_0x0061;
            case -908189618: goto L_0x0057;
            case -908189617: goto L_0x004d;
            case -797520672: goto L_0x0041;
            case -40300674: goto L_0x0037;
            case -4379043: goto L_0x002c;
            case 37232917: goto L_0x0021;
            case 92909918: goto L_0x0016;
            case 156108012: goto L_0x0009;
            default: goto L_0x0007;
        };
    L_0x0007:
        goto L_0x00a1;
    L_0x0009:
        r0 = "waveOffset";
        r1 = r1.equals(r0);
        if (r1 == 0) goto L_0x00a1;
    L_0x0012:
        r1 = 8;
        goto L_0x00a2;
    L_0x0016:
        r0 = "alpha";
        r1 = r1.equals(r0);
        if (r1 == 0) goto L_0x00a1;
    L_0x001e:
        r1 = 0;
        goto L_0x00a2;
    L_0x0021:
        r0 = "transitionPathRotate";
        r1 = r1.equals(r0);
        if (r1 == 0) goto L_0x00a1;
    L_0x0029:
        r1 = 5;
        goto L_0x00a2;
    L_0x002c:
        r0 = "elevation";
        r1 = r1.equals(r0);
        if (r1 == 0) goto L_0x00a1;
    L_0x0034:
        r1 = 1;
        goto L_0x00a2;
    L_0x0037:
        r0 = "rotation";
        r1 = r1.equals(r0);
        if (r1 == 0) goto L_0x00a1;
    L_0x003f:
        r1 = 2;
        goto L_0x00a2;
    L_0x0041:
        r0 = "waveVariesBy";
        r1 = r1.equals(r0);
        if (r1 == 0) goto L_0x00a1;
    L_0x004a:
        r1 = 9;
        goto L_0x00a2;
    L_0x004d:
        r0 = "scaleY";
        r1 = r1.equals(r0);
        if (r1 == 0) goto L_0x00a1;
    L_0x0055:
        r1 = 7;
        goto L_0x00a2;
    L_0x0057:
        r0 = "scaleX";
        r1 = r1.equals(r0);
        if (r1 == 0) goto L_0x00a1;
    L_0x005f:
        r1 = 6;
        goto L_0x00a2;
    L_0x0061:
        r0 = "progress";
        r1 = r1.equals(r0);
        if (r1 == 0) goto L_0x00a1;
    L_0x0069:
        r1 = 13;
        goto L_0x00a2;
    L_0x006c:
        r0 = "translationZ";
        r1 = r1.equals(r0);
        if (r1 == 0) goto L_0x00a1;
    L_0x0074:
        r1 = 12;
        goto L_0x00a2;
    L_0x0077:
        r0 = "translationY";
        r1 = r1.equals(r0);
        if (r1 == 0) goto L_0x00a1;
    L_0x007f:
        r1 = 11;
        goto L_0x00a2;
    L_0x0082:
        r0 = "translationX";
        r1 = r1.equals(r0);
        if (r1 == 0) goto L_0x00a1;
    L_0x008a:
        r1 = 10;
        goto L_0x00a2;
    L_0x008d:
        r0 = "rotationY";
        r1 = r1.equals(r0);
        if (r1 == 0) goto L_0x00a1;
    L_0x0095:
        r1 = 4;
        goto L_0x00a2;
    L_0x0097:
        r0 = "rotationX";
        r1 = r1.equals(r0);
        if (r1 == 0) goto L_0x00a1;
    L_0x009f:
        r1 = 3;
        goto L_0x00a2;
    L_0x00a1:
        r1 = -1;
    L_0x00a2:
        switch(r1) {
            case 0: goto L_0x00f5;
            case 1: goto L_0x00ef;
            case 2: goto L_0x00e9;
            case 3: goto L_0x00e3;
            case 4: goto L_0x00dd;
            case 5: goto L_0x00d7;
            case 6: goto L_0x00d1;
            case 7: goto L_0x00cb;
            case 8: goto L_0x00c5;
            case 9: goto L_0x00bf;
            case 10: goto L_0x00b9;
            case 11: goto L_0x00b3;
            case 12: goto L_0x00ad;
            case 13: goto L_0x00a7;
            default: goto L_0x00a5;
        };
    L_0x00a5:
        r1 = 0;
        return r1;
    L_0x00a7:
        r1 = new androidx.constraintlayout.motion.widget.SplineSet$ProgressSet;
        r1.<init>();
        return r1;
    L_0x00ad:
        r1 = new androidx.constraintlayout.motion.widget.SplineSet$TranslationZset;
        r1.<init>();
        return r1;
    L_0x00b3:
        r1 = new androidx.constraintlayout.motion.widget.SplineSet$TranslationYset;
        r1.<init>();
        return r1;
    L_0x00b9:
        r1 = new androidx.constraintlayout.motion.widget.SplineSet$TranslationXset;
        r1.<init>();
        return r1;
    L_0x00bf:
        r1 = new androidx.constraintlayout.motion.widget.SplineSet$AlphaSet;
        r1.<init>();
        return r1;
    L_0x00c5:
        r1 = new androidx.constraintlayout.motion.widget.SplineSet$AlphaSet;
        r1.<init>();
        return r1;
    L_0x00cb:
        r1 = new androidx.constraintlayout.motion.widget.SplineSet$ScaleYset;
        r1.<init>();
        return r1;
    L_0x00d1:
        r1 = new androidx.constraintlayout.motion.widget.SplineSet$ScaleXset;
        r1.<init>();
        return r1;
    L_0x00d7:
        r1 = new androidx.constraintlayout.motion.widget.SplineSet$PathRotate;
        r1.<init>();
        return r1;
    L_0x00dd:
        r1 = new androidx.constraintlayout.motion.widget.SplineSet$RotationYset;
        r1.<init>();
        return r1;
    L_0x00e3:
        r1 = new androidx.constraintlayout.motion.widget.SplineSet$RotationXset;
        r1.<init>();
        return r1;
    L_0x00e9:
        r1 = new androidx.constraintlayout.motion.widget.SplineSet$RotationSet;
        r1.<init>();
        return r1;
    L_0x00ef:
        r1 = new androidx.constraintlayout.motion.widget.SplineSet$ElevationSet;
        r1.<init>();
        return r1;
    L_0x00f5:
        r1 = new androidx.constraintlayout.motion.widget.SplineSet$AlphaSet;
        r1.<init>();
        return r1;
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.SplineSet.makeSpline(java.lang.String):androidx.constraintlayout.motion.widget.SplineSet");
    }

    public void setPoint(int i, float f) {
        int[] iArr = this.mTimePoints;
        if (iArr.length < this.count + 1) {
            this.mTimePoints = Arrays.copyOf(iArr, iArr.length * 2);
            float[] fArr = this.mValues;
            this.mValues = Arrays.copyOf(fArr, fArr.length * 2);
        }
        iArr = this.mTimePoints;
        int i2 = this.count;
        iArr[i2] = i;
        this.mValues[i2] = f;
        this.count = i2 + 1;
    }

    public void setup(int i) {
        int i2 = this.count;
        if (i2 != 0) {
            Sort.doubleQuickSort(this.mTimePoints, this.mValues, 0, i2 - 1);
            int i3 = 1;
            for (i2 = 1; i2 < this.count; i2++) {
                int[] iArr = this.mTimePoints;
                if (iArr[i2 - 1] != iArr[i2]) {
                    i3++;
                }
            }
            double[] dArr = new double[i3];
            double[][] dArr2 = (double[][]) Array.newInstance(double.class, new int[]{i3, 1});
            int i4 = 0;
            for (int i5 = 0; i5 < this.count; i5++) {
                if (i5 > 0) {
                    int[] iArr2 = this.mTimePoints;
                    if (iArr2[i5] == iArr2[i5 - 1]) {
                    }
                }
                double d = (double) this.mTimePoints[i5];
                Double.isNaN(d);
                dArr[i4] = d * 0.01d;
                dArr2[i4][0] = (double) this.mValues[i5];
                i4++;
            }
            this.mCurveFit = CurveFit.get(i, dArr, dArr2);
        }
    }
}
