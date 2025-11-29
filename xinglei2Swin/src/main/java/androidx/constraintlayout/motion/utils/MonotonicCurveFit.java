package androidx.constraintlayout.motion.utils;

import java.lang.reflect.Array;

public class MonotonicCurveFit extends CurveFit {
    private static final String TAG = "MonotonicCurveFit";
    private double[] mT;
    private double[][] mTangent;
    private double[][] mY;

    private static double diff(double d, double d2, double d3, double d4, double d5, double d6) {
        double d7 = d2 * d2;
        double d8 = d2 * 6.0d;
        double d9 = 3.0d * d;
        return (((((((((-6.0d * d7) * d4) + (d8 * d4)) + ((6.0d * d7) * d3)) - (d8 * d3)) + ((d9 * d6) * d7)) + ((d9 * d5) * d7)) - (((2.0d * d) * d6) * d2)) - (((4.0d * d) * d5) * d2)) + (d * d5);
    }

    private static double interpolate(double d, double d2, double d3, double d4, double d5, double d6) {
        double d7 = d2 * d2;
        double d8 = d7 * d2;
        double d9 = 3.0d * d7;
        d9 = d * d6;
        double d10 = d * d5;
        return ((((((((((-2.0d * d8) * d4) + (d9 * d4)) + ((d8 * 2.0d) * d3)) - (d9 * d3)) + d3) + (d9 * d8)) + (d8 * d10)) - (d9 * d7)) - (((d * 2.0d) * d5) * d7)) + (d10 * d2);
    }

    public MonotonicCurveFit(double[] dArr, double[][] dArr2) {
        int i;
        MonotonicCurveFit monotonicCurveFit = this;
        double[] dArr3 = dArr;
        double[][] dArr4 = dArr2;
        Class cls = double.class;
        int length = dArr3.length;
        int length2 = dArr4[0].length;
        int i2 = length - 1;
        double[][] dArr5 = (double[][]) Array.newInstance(cls, new int[]{i2, length2});
        double[][] dArr6 = (double[][]) Array.newInstance(cls, new int[]{length, length2});
        for (i = 0; i < length2; i++) {
            int i3 = 0;
            while (i3 < i2) {
                int i4 = i3 + 1;
                dArr5[i3][i] = (dArr4[i4][i] - dArr4[i3][i]) / (dArr3[i4] - dArr3[i3]);
                if (i3 == 0) {
                    dArr6[i3][i] = dArr5[i3][i];
                } else {
                    dArr6[i3][i] = (dArr5[i3 - 1][i] + dArr5[i3][i]) * 0.5d;
                }
                i3 = i4;
            }
            dArr6[i2][i] = dArr5[length - 2][i];
        }
        for (length = 0; length < i2; length++) {
            for (i = 0; i < length2; i++) {
                if (dArr5[length][i] == 0.0d) {
                    dArr6[length][i] = 0.0d;
                    dArr6[length + 1][i] = 0.0d;
                } else {
                    double d = dArr6[length][i] / dArr5[length][i];
                    i3 = length + 1;
                    double d2 = dArr6[i3][i] / dArr5[length][i];
                    double hypot = Math.hypot(d, d2);
                    if (hypot > 9.0d) {
                        double d3 = 3.0d / hypot;
                        dArr6[length][i] = (d * d3) * dArr5[length][i];
                        dArr6[i3][i] = (d3 * d2) * dArr5[length][i];
                    }
                }
            }
        }
        monotonicCurveFit.mT = dArr3;
        monotonicCurveFit.mY = dArr4;
        monotonicCurveFit.mTangent = dArr6;
    }

    public void getPos(double d, double[] dArr) {
        double[] dArr2 = this.mT;
        int length = dArr2.length;
        int i = 0;
        int length2 = this.mY[0].length;
        int i2;
        if (d <= dArr2[0]) {
            for (i2 = 0; i2 < length2; i2++) {
                dArr[i2] = r0.mY[0][i2];
            }
            return;
        }
        length--;
        if (d >= dArr2[length]) {
            while (i < length2) {
                dArr[i] = r0.mY[length][i];
                i++;
            }
            return;
        }
        i2 = 0;
        while (i2 < length) {
            if (d == r0.mT[i2]) {
                for (int i3 = 0; i3 < length2; i3++) {
                    dArr[i3] = r0.mY[i2][i3];
                }
            }
            double[] dArr3 = r0.mT;
            int i4 = i2 + 1;
            if (d < dArr3[i4]) {
                double d2 = dArr3[i4] - dArr3[i2];
                double d3 = (d - dArr3[i2]) / d2;
                while (i < length2) {
                    double[][] dArr4 = r0.mY;
                    double d4 = dArr4[i2][i];
                    double d5 = dArr4[i4][i];
                    dArr4 = r0.mTangent;
                    dArr[i] = interpolate(d2, d3, d4, d5, dArr4[i2][i], dArr4[i4][i]);
                    i++;
                }
                return;
            }
            i2 = i4;
        }
    }

    public void getPos(double d, float[] fArr) {
        double[] dArr = this.mT;
        int length = dArr.length;
        int i = 0;
        int length2 = this.mY[0].length;
        int i2;
        if (d <= dArr[0]) {
            for (i2 = 0; i2 < length2; i2++) {
                fArr[i2] = (float) r0.mY[0][i2];
            }
            return;
        }
        length--;
        if (d >= dArr[length]) {
            while (i < length2) {
                fArr[i] = (float) r0.mY[length][i];
                i++;
            }
            return;
        }
        i2 = 0;
        while (i2 < length) {
            if (d == r0.mT[i2]) {
                for (int i3 = 0; i3 < length2; i3++) {
                    fArr[i3] = (float) r0.mY[i2][i3];
                }
            }
            double[] dArr2 = r0.mT;
            int i4 = i2 + 1;
            if (d < dArr2[i4]) {
                double d2 = dArr2[i4] - dArr2[i2];
                double d3 = (d - dArr2[i2]) / d2;
                while (i < length2) {
                    double[][] dArr3 = r0.mY;
                    double d4 = dArr3[i2][i];
                    double d5 = dArr3[i4][i];
                    dArr3 = r0.mTangent;
                    fArr[i] = (float) interpolate(d2, d3, d4, d5, dArr3[i2][i], dArr3[i4][i]);
                    i++;
                }
                return;
            }
            i2 = i4;
        }
    }

    public double getPos(double d, int i) {
        double[] dArr = this.mT;
        int length = dArr.length;
        int i2 = 0;
        if (d <= dArr[0]) {
            return r0.mY[0][i];
        }
        length--;
        if (d >= dArr[length]) {
            return r0.mY[length][i];
        }
        while (i2 < length) {
            dArr = r0.mT;
            if (d == dArr[i2]) {
                return r0.mY[i2][i];
            }
            int i3 = i2 + 1;
            if (d < dArr[i3]) {
                double d2 = dArr[i3] - dArr[i2];
                double d3 = (d - dArr[i2]) / d2;
                double[][] dArr2 = r0.mY;
                double d4 = dArr2[i2][i];
                double d5 = dArr2[i3][i];
                dArr2 = r0.mTangent;
                return interpolate(d2, d3, d4, d5, dArr2[i2][i], dArr2[i3][i]);
            }
            i2 = i3;
        }
        return 0.0d;
    }

    public void getSlope(double d, double[] dArr) {
        double d2;
        double[] dArr2 = this.mT;
        int length = dArr2.length;
        int i = 0;
        int length2 = this.mY[0].length;
        if (d <= dArr2[0]) {
            d2 = dArr2[0];
        } else {
            int i2 = length - 1;
            d2 = d >= dArr2[i2] ? dArr2[i2] : d;
        }
        int i3 = 0;
        while (i3 < length - 1) {
            double[] dArr3 = r0.mT;
            int i4 = i3 + 1;
            if (d2 <= dArr3[i4]) {
                double d3 = dArr3[i4] - dArr3[i3];
                d2 = (d2 - dArr3[i3]) / d3;
                while (i < length2) {
                    double[][] dArr4 = r0.mY;
                    double d4 = dArr4[i3][i];
                    double d5 = dArr4[i4][i];
                    dArr4 = r0.mTangent;
                    dArr[i] = diff(d3, d2, d4, d5, dArr4[i3][i], dArr4[i4][i]) / d3;
                    i++;
                }
                return;
            }
            i3 = i4;
        }
    }

    public double getSlope(double d, int i) {
        double d2;
        double[] dArr = this.mT;
        int length = dArr.length;
        int i2 = 0;
        if (d < dArr[0]) {
            d2 = dArr[0];
        } else {
            int i3 = length - 1;
            d2 = d >= dArr[i3] ? dArr[i3] : d;
        }
        while (i2 < length - 1) {
            dArr = r0.mT;
            int i4 = i2 + 1;
            if (d2 <= dArr[i4]) {
                double d3 = dArr[i4] - dArr[i2];
                double d4 = (d2 - dArr[i2]) / d3;
                double[][] dArr2 = r0.mY;
                double d5 = dArr2[i2][i];
                double d6 = dArr2[i4][i];
                dArr2 = r0.mTangent;
                return diff(d3, d4, d5, d6, dArr2[i2][i], dArr2[i4][i]) / d3;
            }
            i2 = i4;
        }
        return 0.0d;
    }

    public double[] getTimePoints() {
        return this.mT;
    }
}
