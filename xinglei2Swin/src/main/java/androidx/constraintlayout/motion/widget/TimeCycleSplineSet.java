package androidx.constraintlayout.motion.widget;

import android.os.Build.VERSION;
import android.util.Log;
import android.util.SparseArray;
import android.view.View;
import androidx.constraintlayout.motion.utils.CurveFit;
import androidx.constraintlayout.widget.ConstraintAttribute;
import java.lang.reflect.Array;
import java.text.DecimalFormat;

public abstract class TimeCycleSplineSet {
    private static final int CURVE_OFFSET = 2;
    private static final int CURVE_PERIOD = 1;
    private static final int CURVE_VALUE = 0;
    private static final String TAG = "SplineSet";
    private static float VAL_2PI = 6.2831855f;
    private int count;
    float last_cycle = Float.NaN;
    long last_time;
    private float[] mCache = new float[3];
    protected boolean mContinue = false;
    protected CurveFit mCurveFit;
    protected int[] mTimePoints = new int[10];
    private String mType;
    protected float[][] mValues = ((float[][]) Array.newInstance(float.class, new int[]{10, 3}));
    protected int mWaveShape = 0;

    static class AlphaSet extends TimeCycleSplineSet {
        AlphaSet() {
        }

        public boolean setProperty(View view, float f, long j, KeyCache keyCache) {
            view.setAlpha(get(f, j, view, keyCache));
            return this.mContinue;
        }
    }

    static class CustomSet extends TimeCycleSplineSet {
        String mAttributeName;
        float[] mCache;
        SparseArray<ConstraintAttribute> mConstraintAttributeList;
        float[] mTempValues;
        SparseArray<float[]> mWaveProperties = new SparseArray();

        public CustomSet(String str, SparseArray<ConstraintAttribute> sparseArray) {
            this.mAttributeName = str.split(",")[1];
            this.mConstraintAttributeList = sparseArray;
        }

        public void setup(int i) {
            int size = this.mConstraintAttributeList.size();
            int noOfInterpValues = ((ConstraintAttribute) this.mConstraintAttributeList.valueAt(0)).noOfInterpValues();
            double[] dArr = new double[size];
            int i2 = noOfInterpValues + 2;
            this.mTempValues = new float[i2];
            this.mCache = new float[noOfInterpValues];
            double[][] dArr2 = (double[][]) Array.newInstance(double.class, new int[]{size, i2});
            for (int i3 = 0; i3 < size; i3++) {
                ConstraintAttribute constraintAttribute = (ConstraintAttribute) this.mConstraintAttributeList.valueAt(i3);
                float[] fArr = (float[]) this.mWaveProperties.valueAt(i3);
                double keyAt = (double) this.mConstraintAttributeList.keyAt(i3);
                Double.isNaN(keyAt);
                dArr[i3] = keyAt * 0.01d;
                constraintAttribute.getValuesToInterpolate(this.mTempValues);
                int i4 = 0;
                while (true) {
                    float[] fArr2 = this.mTempValues;
                    if (i4 >= fArr2.length) {
                        break;
                    }
                    dArr2[i3][i4] = (double) fArr2[i4];
                    i4++;
                }
                dArr2[i3][noOfInterpValues] = (double) fArr[0];
                dArr2[i3][noOfInterpValues + 1] = (double) fArr[1];
            }
            this.mCurveFit = CurveFit.get(i, dArr, dArr2);
        }

        public void setPoint(int i, float f, float f2, int i2, float f3) {
            throw new RuntimeException("don't call for custom attribute call setPoint(pos, ConstraintAttribute,...)");
        }

        public void setPoint(int i, ConstraintAttribute constraintAttribute, float f, int i2, float f2) {
            this.mConstraintAttributeList.append(i, constraintAttribute);
            this.mWaveProperties.append(i, new float[]{f, f2});
            this.mWaveShape = Math.max(this.mWaveShape, i2);
        }

        public boolean setProperty(View view, float f, long j, KeyCache keyCache) {
            this.mCurveFit.getPos((double) f, this.mTempValues);
            f = this.mTempValues;
            keyCache = f[f.length - 2];
            f = f[f.length - 1];
            double d = (double) this.last_cycle;
            double d2 = (double) (j - this.last_time);
            Double.isNaN(d2);
            d2 *= 1.0E-9d;
            double d3 = (double) keyCache;
            Double.isNaN(d3);
            d2 *= d3;
            Double.isNaN(d);
            this.last_cycle = (float) ((d + d2) % 1.0d);
            this.last_time = j;
            j = calcWave(this.last_cycle);
            this.mContinue = false;
            for (int i = 0; i < this.mCache.length; i++) {
                this.mContinue |= ((double) this.mTempValues[i]) != 0.0d ? 1 : 0;
                this.mCache[i] = (this.mTempValues[i] * j) + f;
            }
            ((ConstraintAttribute) this.mConstraintAttributeList.valueAt(0)).setInterpolatedValue(view, this.mCache);
            if (keyCache != null) {
                this.mContinue = true;
            }
            return this.mContinue;
        }
    }

    static class ElevationSet extends TimeCycleSplineSet {
        ElevationSet() {
        }

        public boolean setProperty(View view, float f, long j, KeyCache keyCache) {
            if (VERSION.SDK_INT >= 21) {
                view.setElevation(get(f, j, view, keyCache));
            }
            return this.mContinue;
        }
    }

    static class PathRotate extends TimeCycleSplineSet {
        PathRotate() {
        }

        public boolean setProperty(View view, float f, long j, KeyCache keyCache) {
            return this.mContinue;
        }

        public boolean setPathRotate(View view, KeyCache keyCache, float f, long j, double d, double d2) {
            view.setRotation(get(f, j, view, keyCache) + ((float) Math.toDegrees(Math.atan2(d2, d))));
            return this.mContinue;
        }
    }

    static class ProgressSet extends TimeCycleSplineSet {
        boolean mNoMethod = false;

        ProgressSet() {
        }

        public boolean setProperty(android.view.View r14, float r15, long r16, androidx.constraintlayout.motion.widget.KeyCache r18) {
            /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
            /*
            r13 = this;
            r7 = r13;
            r0 = r14;
            r8 = "unable to setProgress";
            r9 = "SplineSet";
            r1 = r0 instanceof androidx.constraintlayout.motion.widget.MotionLayout;
            if (r1 == 0) goto L_0x001c;
        L_0x000a:
            r8 = r0;
            r8 = (androidx.constraintlayout.motion.widget.MotionLayout) r8;
            r1 = r13;
            r2 = r15;
            r3 = r16;
            r5 = r14;
            r6 = r18;
            r0 = r1.get(r2, r3, r5, r6);
            r8.setProgress(r0);
            goto L_0x005a;
        L_0x001c:
            r1 = r7.mNoMethod;
            r10 = 0;
            if (r1 == 0) goto L_0x0022;
        L_0x0021:
            return r10;
        L_0x0022:
            r1 = 0;
            r2 = 1;
            r3 = r14.getClass();	 Catch:{ NoSuchMethodException -> 0x0035 }
            r4 = "setProgress";	 Catch:{ NoSuchMethodException -> 0x0035 }
            r5 = new java.lang.Class[r2];	 Catch:{ NoSuchMethodException -> 0x0035 }
            r6 = java.lang.Float.TYPE;	 Catch:{ NoSuchMethodException -> 0x0035 }
            r5[r10] = r6;	 Catch:{ NoSuchMethodException -> 0x0035 }
            r1 = r3.getMethod(r4, r5);	 Catch:{ NoSuchMethodException -> 0x0035 }
            goto L_0x0037;
        L_0x0035:
            r7.mNoMethod = r2;
        L_0x0037:
            r11 = r1;
            if (r11 == 0) goto L_0x005a;
        L_0x003a:
            r12 = new java.lang.Object[r2];	 Catch:{ IllegalAccessException -> 0x0056, InvocationTargetException -> 0x0051 }
            r1 = r13;	 Catch:{ IllegalAccessException -> 0x0056, InvocationTargetException -> 0x0051 }
            r2 = r15;	 Catch:{ IllegalAccessException -> 0x0056, InvocationTargetException -> 0x0051 }
            r3 = r16;	 Catch:{ IllegalAccessException -> 0x0056, InvocationTargetException -> 0x0051 }
            r5 = r14;	 Catch:{ IllegalAccessException -> 0x0056, InvocationTargetException -> 0x0051 }
            r6 = r18;	 Catch:{ IllegalAccessException -> 0x0056, InvocationTargetException -> 0x0051 }
            r1 = r1.get(r2, r3, r5, r6);	 Catch:{ IllegalAccessException -> 0x0056, InvocationTargetException -> 0x0051 }
            r1 = java.lang.Float.valueOf(r1);	 Catch:{ IllegalAccessException -> 0x0056, InvocationTargetException -> 0x0051 }
            r12[r10] = r1;	 Catch:{ IllegalAccessException -> 0x0056, InvocationTargetException -> 0x0051 }
            r11.invoke(r14, r12);	 Catch:{ IllegalAccessException -> 0x0056, InvocationTargetException -> 0x0051 }
            goto L_0x005a;
        L_0x0051:
            r0 = move-exception;
            android.util.Log.e(r9, r8, r0);
            goto L_0x005a;
        L_0x0056:
            r0 = move-exception;
            android.util.Log.e(r9, r8, r0);
        L_0x005a:
            r0 = r7.mContinue;
            return r0;
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.TimeCycleSplineSet.ProgressSet.setProperty(android.view.View, float, long, androidx.constraintlayout.motion.widget.KeyCache):boolean");
        }
    }

    static class RotationSet extends TimeCycleSplineSet {
        RotationSet() {
        }

        public boolean setProperty(View view, float f, long j, KeyCache keyCache) {
            view.setRotation(get(f, j, view, keyCache));
            return this.mContinue;
        }
    }

    static class RotationXset extends TimeCycleSplineSet {
        RotationXset() {
        }

        public boolean setProperty(View view, float f, long j, KeyCache keyCache) {
            view.setRotationX(get(f, j, view, keyCache));
            return this.mContinue;
        }
    }

    static class RotationYset extends TimeCycleSplineSet {
        RotationYset() {
        }

        public boolean setProperty(View view, float f, long j, KeyCache keyCache) {
            view.setRotationY(get(f, j, view, keyCache));
            return this.mContinue;
        }
    }

    static class ScaleXset extends TimeCycleSplineSet {
        ScaleXset() {
        }

        public boolean setProperty(View view, float f, long j, KeyCache keyCache) {
            view.setScaleX(get(f, j, view, keyCache));
            return this.mContinue;
        }
    }

    static class ScaleYset extends TimeCycleSplineSet {
        ScaleYset() {
        }

        public boolean setProperty(View view, float f, long j, KeyCache keyCache) {
            view.setScaleY(get(f, j, view, keyCache));
            return this.mContinue;
        }
    }

    private static class Sort {
        private Sort() {
        }

        static void doubleQuickSort(int[] iArr, float[][] fArr, int i, int i2) {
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

        private static int partition(int[] iArr, float[][] fArr, int i, int i2) {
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

        private static void swap(int[] iArr, float[][] fArr, int i, int i2) {
            int i3 = iArr[i];
            iArr[i] = iArr[i2];
            iArr[i2] = i3;
            iArr = fArr[i];
            fArr[i] = fArr[i2];
            fArr[i2] = iArr;
        }
    }

    static class TranslationXset extends TimeCycleSplineSet {
        TranslationXset() {
        }

        public boolean setProperty(View view, float f, long j, KeyCache keyCache) {
            view.setTranslationX(get(f, j, view, keyCache));
            return this.mContinue;
        }
    }

    static class TranslationYset extends TimeCycleSplineSet {
        TranslationYset() {
        }

        public boolean setProperty(View view, float f, long j, KeyCache keyCache) {
            view.setTranslationY(get(f, j, view, keyCache));
            return this.mContinue;
        }
    }

    static class TranslationZset extends TimeCycleSplineSet {
        TranslationZset() {
        }

        public boolean setProperty(View view, float f, long j, KeyCache keyCache) {
            if (VERSION.SDK_INT >= 21) {
                view.setTranslationZ(get(f, j, view, keyCache));
            }
            return this.mContinue;
        }
    }

    public abstract boolean setProperty(View view, float f, long j, KeyCache keyCache);

    public String toString() {
        String str = this.mType;
        DecimalFormat decimalFormat = new DecimalFormat("##.##");
        for (int i = 0; i < this.count; i++) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(str);
            stringBuilder.append("[");
            stringBuilder.append(this.mTimePoints[i]);
            stringBuilder.append(" , ");
            stringBuilder.append(decimalFormat.format(this.mValues[i]));
            stringBuilder.append("] ");
            str = stringBuilder.toString();
        }
        return str;
    }

    public void setType(String str) {
        this.mType = str;
    }

    public float get(float f, long j, View view, KeyCache keyCache) {
        long j2 = j;
        View view2 = view;
        KeyCache keyCache2 = keyCache;
        this.mCurveFit.getPos((double) f, this.mCache);
        float[] fArr = this.mCache;
        float f2 = fArr[1];
        boolean z = false;
        if (f2 == 0.0f) {
            r0.mContinue = false;
            return fArr[2];
        }
        if (Float.isNaN(r0.last_cycle)) {
            r0.last_cycle = keyCache2.getFloatValue(view2, r0.mType, 0);
            if (Float.isNaN(r0.last_cycle)) {
                r0.last_cycle = 0.0f;
            }
        }
        double d = (double) r0.last_cycle;
        double d2 = (double) (j2 - r0.last_time);
        Double.isNaN(d2);
        d2 *= 1.0E-9d;
        double d3 = (double) f2;
        Double.isNaN(d3);
        d2 *= d3;
        Double.isNaN(d);
        r0.last_cycle = (float) ((d + d2) % 1.0d);
        keyCache2.setFloatValue(view2, r0.mType, 0, r0.last_cycle);
        r0.last_time = j2;
        float f3 = r0.mCache[0];
        float calcWave = (calcWave(r0.last_cycle) * f3) + r0.mCache[2];
        if (!(f3 == 0.0f && f2 == 0.0f)) {
            z = true;
        }
        r0.mContinue = z;
        return calcWave;
    }

    protected float calcWave(float f) {
        switch (this.mWaveShape) {
            case 1:
                return Math.signum(f * VAL_2PI);
            case 2:
                f = Math.abs(f);
                break;
            case 3:
                return (((f * 2.0f) + 1.0f) % 2.0f) - 1.0f;
            case 4:
                f = ((f * 2.0f) + 1.0f) % 2.0f;
                break;
            case 5:
                return (float) Math.cos((double) (f * VAL_2PI));
            case 6:
                f = 1.0f - Math.abs(((f * 4.0f) % 4.0f) - 2.0f);
                f *= f;
                break;
            default:
                return (float) Math.sin((double) (f * VAL_2PI));
        }
        return 1.0f - f;
    }

    public CurveFit getCurveFit() {
        return this.mCurveFit;
    }

    static TimeCycleSplineSet makeCustomSpline(String str, SparseArray<ConstraintAttribute> sparseArray) {
        return new CustomSet(str, sparseArray);
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    static androidx.constraintlayout.motion.widget.TimeCycleSplineSet makeSpline(java.lang.String r1, long r2) {
        /*
        r0 = r1.hashCode();
        switch(r0) {
            case -1249320806: goto L_0x007d;
            case -1249320805: goto L_0x0073;
            case -1225497657: goto L_0x0068;
            case -1225497656: goto L_0x005d;
            case -1225497655: goto L_0x0052;
            case -1001078227: goto L_0x0047;
            case -908189618: goto L_0x003d;
            case -908189617: goto L_0x0033;
            case -40300674: goto L_0x0029;
            case -4379043: goto L_0x001f;
            case 37232917: goto L_0x0014;
            case 92909918: goto L_0x0009;
            default: goto L_0x0007;
        };
    L_0x0007:
        goto L_0x0087;
    L_0x0009:
        r0 = "alpha";
        r1 = r1.equals(r0);
        if (r1 == 0) goto L_0x0087;
    L_0x0011:
        r1 = 0;
        goto L_0x0088;
    L_0x0014:
        r0 = "transitionPathRotate";
        r1 = r1.equals(r0);
        if (r1 == 0) goto L_0x0087;
    L_0x001c:
        r1 = 5;
        goto L_0x0088;
    L_0x001f:
        r0 = "elevation";
        r1 = r1.equals(r0);
        if (r1 == 0) goto L_0x0087;
    L_0x0027:
        r1 = 1;
        goto L_0x0088;
    L_0x0029:
        r0 = "rotation";
        r1 = r1.equals(r0);
        if (r1 == 0) goto L_0x0087;
    L_0x0031:
        r1 = 2;
        goto L_0x0088;
    L_0x0033:
        r0 = "scaleY";
        r1 = r1.equals(r0);
        if (r1 == 0) goto L_0x0087;
    L_0x003b:
        r1 = 7;
        goto L_0x0088;
    L_0x003d:
        r0 = "scaleX";
        r1 = r1.equals(r0);
        if (r1 == 0) goto L_0x0087;
    L_0x0045:
        r1 = 6;
        goto L_0x0088;
    L_0x0047:
        r0 = "progress";
        r1 = r1.equals(r0);
        if (r1 == 0) goto L_0x0087;
    L_0x004f:
        r1 = 11;
        goto L_0x0088;
    L_0x0052:
        r0 = "translationZ";
        r1 = r1.equals(r0);
        if (r1 == 0) goto L_0x0087;
    L_0x005a:
        r1 = 10;
        goto L_0x0088;
    L_0x005d:
        r0 = "translationY";
        r1 = r1.equals(r0);
        if (r1 == 0) goto L_0x0087;
    L_0x0065:
        r1 = 9;
        goto L_0x0088;
    L_0x0068:
        r0 = "translationX";
        r1 = r1.equals(r0);
        if (r1 == 0) goto L_0x0087;
    L_0x0070:
        r1 = 8;
        goto L_0x0088;
    L_0x0073:
        r0 = "rotationY";
        r1 = r1.equals(r0);
        if (r1 == 0) goto L_0x0087;
    L_0x007b:
        r1 = 4;
        goto L_0x0088;
    L_0x007d:
        r0 = "rotationX";
        r1 = r1.equals(r0);
        if (r1 == 0) goto L_0x0087;
    L_0x0085:
        r1 = 3;
        goto L_0x0088;
    L_0x0087:
        r1 = -1;
    L_0x0088:
        switch(r1) {
            case 0: goto L_0x00cf;
            case 1: goto L_0x00c9;
            case 2: goto L_0x00c3;
            case 3: goto L_0x00bd;
            case 4: goto L_0x00b7;
            case 5: goto L_0x00b1;
            case 6: goto L_0x00ab;
            case 7: goto L_0x00a5;
            case 8: goto L_0x009f;
            case 9: goto L_0x0099;
            case 10: goto L_0x0093;
            case 11: goto L_0x008d;
            default: goto L_0x008b;
        };
    L_0x008b:
        r1 = 0;
        return r1;
    L_0x008d:
        r1 = new androidx.constraintlayout.motion.widget.TimeCycleSplineSet$ProgressSet;
        r1.<init>();
        goto L_0x00d4;
    L_0x0093:
        r1 = new androidx.constraintlayout.motion.widget.TimeCycleSplineSet$TranslationZset;
        r1.<init>();
        goto L_0x00d4;
    L_0x0099:
        r1 = new androidx.constraintlayout.motion.widget.TimeCycleSplineSet$TranslationYset;
        r1.<init>();
        goto L_0x00d4;
    L_0x009f:
        r1 = new androidx.constraintlayout.motion.widget.TimeCycleSplineSet$TranslationXset;
        r1.<init>();
        goto L_0x00d4;
    L_0x00a5:
        r1 = new androidx.constraintlayout.motion.widget.TimeCycleSplineSet$ScaleYset;
        r1.<init>();
        goto L_0x00d4;
    L_0x00ab:
        r1 = new androidx.constraintlayout.motion.widget.TimeCycleSplineSet$ScaleXset;
        r1.<init>();
        goto L_0x00d4;
    L_0x00b1:
        r1 = new androidx.constraintlayout.motion.widget.TimeCycleSplineSet$PathRotate;
        r1.<init>();
        goto L_0x00d4;
    L_0x00b7:
        r1 = new androidx.constraintlayout.motion.widget.TimeCycleSplineSet$RotationYset;
        r1.<init>();
        goto L_0x00d4;
    L_0x00bd:
        r1 = new androidx.constraintlayout.motion.widget.TimeCycleSplineSet$RotationXset;
        r1.<init>();
        goto L_0x00d4;
    L_0x00c3:
        r1 = new androidx.constraintlayout.motion.widget.TimeCycleSplineSet$RotationSet;
        r1.<init>();
        goto L_0x00d4;
    L_0x00c9:
        r1 = new androidx.constraintlayout.motion.widget.TimeCycleSplineSet$ElevationSet;
        r1.<init>();
        goto L_0x00d4;
    L_0x00cf:
        r1 = new androidx.constraintlayout.motion.widget.TimeCycleSplineSet$AlphaSet;
        r1.<init>();
    L_0x00d4:
        r1.setStartTime(r2);
        return r1;
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.TimeCycleSplineSet.makeSpline(java.lang.String, long):androidx.constraintlayout.motion.widget.TimeCycleSplineSet");
    }

    protected void setStartTime(long j) {
        this.last_time = j;
    }

    public void setPoint(int i, float f, float f2, int i2, float f3) {
        int[] iArr = this.mTimePoints;
        int i3 = this.count;
        iArr[i3] = i;
        i = this.mValues;
        i[i3][0] = f;
        i[i3][1] = f2;
        i[i3][2] = f3;
        this.mWaveShape = Math.max(this.mWaveShape, i2);
        this.count++;
    }

    public void setup(int i) {
        int i2 = this.count;
        if (i2 == 0) {
            i = new StringBuilder();
            i.append("Error no points added to ");
            i.append(this.mType);
            Log.e(TAG, i.toString());
            return;
        }
        Sort.doubleQuickSort(this.mTimePoints, this.mValues, 0, i2 - 1);
        i2 = 1;
        int i3 = 0;
        while (true) {
            int[] iArr = this.mTimePoints;
            if (i2 >= iArr.length) {
                break;
            }
            if (iArr[i2] != iArr[i2 - 1]) {
                i3++;
            }
            i2++;
        }
        double[] dArr = new double[i3];
        double[][] dArr2 = (double[][]) Array.newInstance(double.class, new int[]{i3, 3});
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
            double[] dArr3 = dArr2[i4];
            float[][] fArr = this.mValues;
            dArr3[0] = (double) fArr[i5][0];
            dArr2[i4][1] = (double) fArr[i5][1];
            dArr2[i4][2] = (double) fArr[i5][2];
            i4++;
        }
        this.mCurveFit = CurveFit.get(i, dArr, dArr2);
    }
}
