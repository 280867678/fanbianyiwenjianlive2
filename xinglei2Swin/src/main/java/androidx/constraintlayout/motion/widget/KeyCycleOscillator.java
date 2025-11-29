package androidx.constraintlayout.motion.widget;

import android.annotation.TargetApi;
import android.os.Build.VERSION;
import android.view.View;
import androidx.constraintlayout.motion.utils.CurveFit;
import androidx.constraintlayout.motion.utils.Oscillator;
import androidx.constraintlayout.widget.ConstraintAttribute;
import androidx.constraintlayout.widget.ConstraintAttribute.AttributeType;
import androidx.core.app.NotificationCompat;
import java.lang.reflect.Array;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;

public abstract class KeyCycleOscillator {
    private static final String TAG = "KeyCycleOscillator";
    private CurveFit mCurveFit;
    protected ConstraintAttribute mCustom;
    private CycleOscillator mCycleOscillator;
    private String mType;
    public int mVariesBy = 0;
    ArrayList<WavePoint> mWavePoints = new ArrayList();
    private int mWaveShape = 0;

    static class AlphaSet extends KeyCycleOscillator {
        AlphaSet() {
        }

        public void setProperty(View view, float f) {
            view.setAlpha(get(f));
        }
    }

    static class CustomSet extends KeyCycleOscillator {
        float[] value = new float[1];

        CustomSet() {
        }

        public void setProperty(View view, float f) {
            this.value[0] = get(f);
            this.mCustom.setInterpolatedValue(view, this.value);
        }
    }

    static class CycleOscillator {
        private static final String TAG = "CycleOscillator";
        static final int UNSET = -1;
        CurveFit mCurveFit;
        public HashMap<String, ConstraintAttribute> mCustomConstraints = new HashMap();
        float[] mOffset;
        Oscillator mOscillator = new Oscillator();
        float mPathLength;
        float[] mPeriod;
        double[] mPosition;
        float[] mScale;
        double[] mSplineSlopeCache;
        double[] mSplineValueCache;
        float[] mValues;
        private final int mVariesBy;
        int mWaveShape;

        CycleOscillator(int i, int i2, int i3) {
            this.mWaveShape = i;
            this.mVariesBy = i2;
            this.mOscillator.setType(i);
            this.mValues = new float[i3];
            this.mPosition = new double[i3];
            this.mPeriod = new float[i3];
            this.mOffset = new float[i3];
            this.mScale = new float[i3];
        }

        public double getValues(float f) {
            CurveFit curveFit = this.mCurveFit;
            if (curveFit != null) {
                curveFit.getPos((double) f, this.mSplineValueCache);
            } else {
                double[] dArr = this.mSplineValueCache;
                dArr[0] = (double) this.mOffset[0];
                dArr[1] = (double) this.mValues[0];
            }
            return this.mSplineValueCache[0] + (this.mOscillator.getValue((double) f) * this.mSplineValueCache[1]);
        }

        public double getSlope(float f) {
            double d;
            CurveFit curveFit = this.mCurveFit;
            if (curveFit != null) {
                d = (double) f;
                curveFit.getSlope(d, this.mSplineSlopeCache);
                this.mCurveFit.getPos(d, this.mSplineValueCache);
            } else {
                double[] dArr = this.mSplineSlopeCache;
                dArr[0] = 0.0d;
                dArr[1] = 0.0d;
            }
            d = (double) f;
            double value = this.mOscillator.getValue(d);
            d = this.mOscillator.getSlope(d);
            f = this.mSplineSlopeCache;
            return (f[0] + (value * f[1])) + (d * this.mSplineValueCache[1]);
        }

        private ConstraintAttribute get(String str, AttributeType attributeType) {
            if (this.mCustomConstraints.containsKey(str)) {
                ConstraintAttribute constraintAttribute = (ConstraintAttribute) this.mCustomConstraints.get(str);
                if (constraintAttribute.getType() == attributeType) {
                    return constraintAttribute;
                }
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("ConstraintAttribute is already a ");
                stringBuilder.append(constraintAttribute.getType().name());
                throw new IllegalArgumentException(stringBuilder.toString());
            }
            ConstraintAttribute constraintAttribute2 = new ConstraintAttribute(str, attributeType);
            this.mCustomConstraints.put(str, constraintAttribute2);
            return constraintAttribute2;
        }

        public void setPoint(int i, int i2, float f, float f2, float f3) {
            double[] dArr = this.mPosition;
            double d = (double) i2;
            Double.isNaN(d);
            dArr[i] = d / 100.0d;
            this.mPeriod[i] = f;
            this.mOffset[i] = f2;
            this.mValues[i] = f3;
        }

        public void setup(float f) {
            this.mPathLength = f;
            double[][] dArr = (double[][]) Array.newInstance(double.class, new int[]{this.mPosition.length, 2});
            float[] fArr = this.mValues;
            this.mSplineValueCache = new double[(fArr.length + 1)];
            this.mSplineSlopeCache = new double[(fArr.length + 1)];
            if (this.mPosition[0] > 0.0d) {
                this.mOscillator.addPoint(0.0d, this.mPeriod[0]);
            }
            double[] dArr2 = this.mPosition;
            int length = dArr2.length - 1;
            if (dArr2[length] < 1.0d) {
                this.mOscillator.addPoint(1.0d, this.mPeriod[length]);
            }
            for (int i = 0; i < dArr.length; i++) {
                dArr[i][0] = (double) this.mOffset[i];
                length = 0;
                while (true) {
                    float[] fArr2 = this.mValues;
                    if (length >= fArr2.length) {
                        break;
                    }
                    dArr[length][1] = (double) fArr2[length];
                    length++;
                }
                this.mOscillator.addPoint(this.mPosition[i], this.mPeriod[i]);
            }
            this.mOscillator.normalize();
            dArr2 = this.mPosition;
            if (dArr2.length > 1) {
                this.mCurveFit = CurveFit.get(0, dArr2, dArr);
            } else {
                this.mCurveFit = 0.0f;
            }
        }
    }

    static class ElevationSet extends KeyCycleOscillator {
        ElevationSet() {
        }

        public void setProperty(View view, float f) {
            if (VERSION.SDK_INT >= 21) {
                view.setElevation(get(f));
            }
        }
    }

    private static class IntDoubleSort {
        private IntDoubleSort() {
        }

        static void sort(int[] iArr, float[] fArr, int i, int i2) {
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

    private static class IntFloatFloatSort {
        private IntFloatFloatSort() {
        }

        static void sort(int[] iArr, float[] fArr, float[] fArr2, int i, int i2) {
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
                    int partition = partition(iArr, fArr, fArr2, i3, i4);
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

        private static int partition(int[] iArr, float[] fArr, float[] fArr2, int i, int i2) {
            int i3 = iArr[i2];
            int i4 = i;
            while (i < i2) {
                if (iArr[i] <= i3) {
                    swap(iArr, fArr, fArr2, i4, i);
                    i4++;
                }
                i++;
            }
            swap(iArr, fArr, fArr2, i4, i2);
            return i4;
        }

        private static void swap(int[] iArr, float[] fArr, float[] fArr2, int i, int i2) {
            int i3 = iArr[i];
            iArr[i] = iArr[i2];
            iArr[i2] = i3;
            iArr = fArr[i];
            fArr[i] = fArr[i2];
            fArr[i2] = iArr;
            iArr = fArr2[i];
            fArr2[i] = fArr2[i2];
            fArr2[i2] = iArr;
        }
    }

    static class PathRotateSet extends KeyCycleOscillator {
        public void setProperty(View view, float f) {
        }

        PathRotateSet() {
        }

        public void setPathRotate(View view, float f, double d, double d2) {
            view.setRotation(get(f) + ((float) Math.toDegrees(Math.atan2(d2, d))));
        }
    }

    static class ProgressSet extends KeyCycleOscillator {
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
            r1 = "KeyCycleOscillator";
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
            throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.KeyCycleOscillator.ProgressSet.setProperty(android.view.View, float):void");
        }
    }

    static class RotationSet extends KeyCycleOscillator {
        RotationSet() {
        }

        public void setProperty(View view, float f) {
            view.setRotation(get(f));
        }
    }

    static class RotationXset extends KeyCycleOscillator {
        RotationXset() {
        }

        public void setProperty(View view, float f) {
            view.setRotationX(get(f));
        }
    }

    static class RotationYset extends KeyCycleOscillator {
        RotationYset() {
        }

        public void setProperty(View view, float f) {
            view.setRotationY(get(f));
        }
    }

    static class ScaleXset extends KeyCycleOscillator {
        ScaleXset() {
        }

        public void setProperty(View view, float f) {
            view.setScaleX(get(f));
        }
    }

    static class ScaleYset extends KeyCycleOscillator {
        ScaleYset() {
        }

        public void setProperty(View view, float f) {
            view.setScaleY(get(f));
        }
    }

    static class TranslationXset extends KeyCycleOscillator {
        TranslationXset() {
        }

        public void setProperty(View view, float f) {
            view.setTranslationX(get(f));
        }
    }

    static class TranslationYset extends KeyCycleOscillator {
        TranslationYset() {
        }

        public void setProperty(View view, float f) {
            view.setTranslationY(get(f));
        }
    }

    static class TranslationZset extends KeyCycleOscillator {
        TranslationZset() {
        }

        public void setProperty(View view, float f) {
            if (VERSION.SDK_INT >= 21) {
                view.setTranslationZ(get(f));
            }
        }
    }

    static class WavePoint {
        float mOffset;
        float mPeriod;
        int mPosition;
        float mValue;

        public WavePoint(int i, float f, float f2, float f3) {
            this.mPosition = i;
            this.mValue = f3;
            this.mOffset = f2;
            this.mPeriod = f;
        }
    }

    public abstract void setProperty(View view, float f);

    public boolean variesByPath() {
        return this.mVariesBy == 1;
    }

    public String toString() {
        String str = this.mType;
        DecimalFormat decimalFormat = new DecimalFormat("##.##");
        Iterator it = this.mWavePoints.iterator();
        while (it.hasNext()) {
            WavePoint wavePoint = (WavePoint) it.next();
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(str);
            stringBuilder.append("[");
            stringBuilder.append(wavePoint.mPosition);
            stringBuilder.append(" , ");
            stringBuilder.append(decimalFormat.format((double) wavePoint.mValue));
            stringBuilder.append("] ");
            str = stringBuilder.toString();
        }
        return str;
    }

    public void setType(String str) {
        this.mType = str;
    }

    public float get(float f) {
        return (float) this.mCycleOscillator.getValues(f);
    }

    public float getSlope(float f) {
        return (float) this.mCycleOscillator.getSlope(f);
    }

    public CurveFit getCurveFit() {
        return this.mCurveFit;
    }

    static KeyCycleOscillator makeSpline(String str) {
        if (str.startsWith("CUSTOM")) {
            return new CustomSet();
        }
        Object obj = -1;
        switch (str.hashCode()) {
            case -1249320806:
                if (str.equals("rotationX") != null) {
                    obj = 3;
                    break;
                }
                break;
            case -1249320805:
                if (str.equals("rotationY") != null) {
                    obj = 4;
                    break;
                }
                break;
            case -1225497657:
                if (str.equals("translationX") != null) {
                    obj = 10;
                    break;
                }
                break;
            case -1225497656:
                if (str.equals("translationY") != null) {
                    obj = 11;
                    break;
                }
                break;
            case -1225497655:
                if (str.equals("translationZ") != null) {
                    obj = 12;
                    break;
                }
                break;
            case -1001078227:
                if (str.equals(NotificationCompat.CATEGORY_PROGRESS) != null) {
                    obj = 13;
                    break;
                }
                break;
            case -908189618:
                if (str.equals("scaleX") != null) {
                    obj = 6;
                    break;
                }
                break;
            case -908189617:
                if (str.equals("scaleY") != null) {
                    obj = 7;
                    break;
                }
                break;
            case -797520672:
                if (str.equals("waveVariesBy") != null) {
                    obj = 9;
                    break;
                }
                break;
            case -40300674:
                if (str.equals("rotation") != null) {
                    obj = 2;
                    break;
                }
                break;
            case -4379043:
                if (str.equals("elevation") != null) {
                    obj = 1;
                    break;
                }
                break;
            case 37232917:
                if (str.equals("transitionPathRotate") != null) {
                    obj = 5;
                    break;
                }
                break;
            case 92909918:
                if (str.equals("alpha") != null) {
                    obj = null;
                    break;
                }
                break;
            case 156108012:
                if (str.equals("waveOffset") != null) {
                    obj = 8;
                    break;
                }
                break;
            default:
                break;
        }
        switch (obj) {
            case null:
                return new AlphaSet();
            case 1:
                return new ElevationSet();
            case 2:
                return new RotationSet();
            case 3:
                return new RotationXset();
            case 4:
                return new RotationYset();
            case 5:
                return new PathRotateSet();
            case 6:
                return new ScaleXset();
            case 7:
                return new ScaleYset();
            case 8:
                return new AlphaSet();
            case 9:
                return new AlphaSet();
            case 10:
                return new TranslationXset();
            case 11:
                return new TranslationYset();
            case 12:
                return new TranslationZset();
            case 13:
                return new ProgressSet();
            default:
                return null;
        }
    }

    public void setPoint(int i, int i2, int i3, float f, float f2, float f3, ConstraintAttribute constraintAttribute) {
        this.mWavePoints.add(new WavePoint(i, f, f2, f3));
        if (i3 != -1) {
            this.mVariesBy = i3;
        }
        this.mWaveShape = i2;
        this.mCustom = constraintAttribute;
    }

    public void setPoint(int i, int i2, int i3, float f, float f2, float f3) {
        this.mWavePoints.add(new WavePoint(i, f, f2, f3));
        if (i3 != -1) {
            this.mVariesBy = i3;
        }
        this.mWaveShape = i2;
    }

    @TargetApi(19)
    public void setup(float f) {
        int size = this.mWavePoints.size();
        if (size != 0) {
            Collections.sort(this.mWavePoints, new Comparator<WavePoint>() {
                public int compare(WavePoint wavePoint, WavePoint wavePoint2) {
                    return Integer.compare(wavePoint.mPosition, wavePoint2.mPosition);
                }
            });
            double[] dArr = new double[size];
            double[][] dArr2 = (double[][]) Array.newInstance(double.class, new int[]{size, 2});
            this.mCycleOscillator = new CycleOscillator(this.mWaveShape, this.mVariesBy, size);
            Iterator it = this.mWavePoints.iterator();
            int i = 0;
            while (it.hasNext()) {
                WavePoint wavePoint = (WavePoint) it.next();
                float f2 = wavePoint.mPeriod;
                double d = (double) f2;
                Double.isNaN(d);
                dArr[i] = d * 0.01d;
                double[] dArr3 = dArr2[i];
                float f3 = wavePoint.mValue;
                dArr3[0] = (double) f3;
                dArr3 = dArr2[i];
                float f4 = wavePoint.mOffset;
                dArr3[1] = (double) f4;
                this.mCycleOscillator.setPoint(i, wavePoint.mPosition, f2, f4, f3);
                i++;
            }
            this.mCycleOscillator.setup(f);
            this.mCurveFit = CurveFit.get(0, dArr, dArr2);
        }
    }
}
