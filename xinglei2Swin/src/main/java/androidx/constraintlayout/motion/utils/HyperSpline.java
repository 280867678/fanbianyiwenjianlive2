package androidx.constraintlayout.motion.utils;

import java.lang.reflect.Array;

public class HyperSpline {
    double[][] mCtl;
    Cubic[][] mCurve;
    double[] mCurveLength;
    int mDimensionality;
    int mPoints;
    double mTotalLength;

    public static class Cubic {
        public static final double HALF = 0.5d;
        public static final double THIRD = 0.3333333333333333d;
        double mA;
        double mB;
        double mC;
        double mD;

        public Cubic(double d, double d2, double d3, double d4) {
            this.mA = d;
            this.mB = d2;
            this.mC = d3;
            this.mD = d4;
        }

        public double eval(double d) {
            return (((((this.mD * d) + this.mC) * d) + this.mB) * d) + this.mA;
        }

        public double vel(double d) {
            return ((((this.mD * 0.3333333333333333d) * d) + (this.mC * 0.5d)) * d) + this.mB;
        }
    }

    public HyperSpline(double[][] dArr) {
        setup(dArr);
    }

    public void setup(double[][] dArr) {
        int i;
        int i2;
        this.mDimensionality = dArr[0].length;
        this.mPoints = dArr.length;
        this.mCtl = (double[][]) Array.newInstance(double.class, new int[]{this.mDimensionality, this.mPoints});
        this.mCurve = new Cubic[this.mDimensionality][];
        for (i = 0; i < this.mDimensionality; i++) {
            for (i2 = 0; i2 < this.mPoints; i2++) {
                this.mCtl[i][i2] = dArr[i2][i];
            }
        }
        dArr = null;
        while (true) {
            i = this.mDimensionality;
            if (dArr >= i) {
                break;
            }
            Cubic[][] cubicArr = this.mCurve;
            double[][] dArr2 = this.mCtl;
            cubicArr[dArr] = calcNaturalCubic(dArr2[dArr].length, dArr2[dArr]);
            dArr++;
        }
        this.mCurveLength = new double[(this.mPoints - 1)];
        this.mTotalLength = 0.0d;
        dArr = new Cubic[i];
        for (i = 0; i < this.mCurveLength.length; i++) {
            for (i2 = 0; i2 < this.mDimensionality; i2++) {
                dArr[i2] = this.mCurve[i2][i];
            }
            double d = this.mTotalLength;
            double[] dArr3 = this.mCurveLength;
            double approxLength = approxLength(dArr);
            dArr3[i] = approxLength;
            this.mTotalLength = d + approxLength;
        }
    }

    public void getVelocity(double d, double[] dArr) {
        int i = 0;
        double d2 = d * this.mTotalLength;
        d = null;
        while (true) {
            double[] dArr2 = this.mCurveLength;
            if (d >= dArr2.length - 1 || dArr2[d] >= d2) {
                while (i < dArr.length) {
                    dArr[i] = this.mCurve[i][d].vel(d2 / this.mCurveLength[d]);
                    i++;
                }
            } else {
                d2 -= dArr2[d];
                d++;
            }
        }
        while (i < dArr.length) {
            dArr[i] = this.mCurve[i][d].vel(d2 / this.mCurveLength[d]);
            i++;
        }
    }

    public void getPos(double d, double[] dArr) {
        int i = 0;
        double d2 = d * this.mTotalLength;
        d = null;
        while (true) {
            double[] dArr2 = this.mCurveLength;
            if (d >= dArr2.length - 1 || dArr2[d] >= d2) {
                while (i < dArr.length) {
                    dArr[i] = this.mCurve[i][d].eval(d2 / this.mCurveLength[d]);
                    i++;
                }
            } else {
                d2 -= dArr2[d];
                d++;
            }
        }
        while (i < dArr.length) {
            dArr[i] = this.mCurve[i][d].eval(d2 / this.mCurveLength[d]);
            i++;
        }
    }

    public void getPos(double d, float[] fArr) {
        int i = 0;
        double d2 = d * this.mTotalLength;
        d = null;
        while (true) {
            double[] dArr = this.mCurveLength;
            if (d >= dArr.length - 1 || dArr[d] >= d2) {
                while (i < fArr.length) {
                    fArr[i] = (float) this.mCurve[i][d].eval(d2 / this.mCurveLength[d]);
                    i++;
                }
            } else {
                d2 -= dArr[d];
                d++;
            }
        }
        while (i < fArr.length) {
            fArr[i] = (float) this.mCurve[i][d].eval(d2 / this.mCurveLength[d]);
            i++;
        }
    }

    public double getPos(double d, int i) {
        d *= this.mTotalLength;
        int i2 = 0;
        while (true) {
            double[] dArr = this.mCurveLength;
            if (i2 < dArr.length - 1 && dArr[i2] < d) {
                d -= dArr[i2];
                i2++;
            }
        }
        return this.mCurve[i][i2].eval(d / this.mCurveLength[i2]);
    }

    public double approxLength(Cubic[] cubicArr) {
        int length = cubicArr.length;
        double[] dArr = new double[cubicArr.length];
        double d = 0.0d;
        double d2 = 0.0d;
        double d3 = d2;
        while (true) {
            int i = 0;
            if (d2 >= 1.0d) {
                break;
            }
            double d4 = 0.0d;
            while (i < cubicArr.length) {
                double d5 = dArr[i];
                double eval = cubicArr[i].eval(d2);
                dArr[i] = eval;
                d5 -= eval;
                d4 += d5 * d5;
                i++;
            }
            if (d2 > 0.0d) {
                d3 += Math.sqrt(d4);
            }
            d2 += 0.1d;
        }
        while (i < cubicArr.length) {
            d2 = dArr[i];
            d5 = cubicArr[i].eval(1.0d);
            dArr[i] = d5;
            d2 -= d5;
            d += d2 * d2;
            i++;
        }
        return d3 + Math.sqrt(d);
    }

    static Cubic[] calcNaturalCubic(int i, double[] dArr) {
        int i2;
        int i3 = i;
        double[] dArr2 = new double[i3];
        double[] dArr3 = new double[i3];
        double[] dArr4 = new double[i3];
        i3--;
        int i4 = 0;
        dArr2[0] = 0.5d;
        int i5 = 1;
        for (i2 = 1; i2 < i3; i2++) {
            dArr2[i2] = 1.0d / (4.0d - dArr2[i2 - 1]);
        }
        i2 = i3 - 1;
        dArr2[i3] = 1.0d / (2.0d - dArr2[i2]);
        dArr3[0] = ((dArr[1] - dArr[0]) * 3.0d) * dArr2[0];
        while (i5 < i3) {
            int i6 = i5 + 1;
            int i7 = i5 - 1;
            dArr3[i5] = (((dArr[i6] - dArr[i7]) * 3.0d) - dArr3[i7]) * dArr2[i5];
            i5 = i6;
        }
        dArr3[i3] = (((dArr[i3] - dArr[i2]) * 3.0d) - dArr3[i2]) * dArr2[i3];
        dArr4[i3] = dArr3[i3];
        while (i2 >= 0) {
            dArr4[i2] = dArr3[i2] - (dArr2[i2] * dArr4[i2 + 1]);
            i2--;
        }
        Cubic[] cubicArr = new Cubic[i3];
        while (i4 < i3) {
            i5 = i4 + 1;
            cubicArr[i4] = new Cubic((double) ((float) dArr[i4]), dArr4[i4], (((dArr[i5] - dArr[i4]) * 3.0d) - (dArr4[i4] * 2.0d)) - dArr4[i5], (((dArr[i4] - dArr[i5]) * 2.0d) + dArr4[i4]) + dArr4[i5]);
            i4 = i5;
        }
        return cubicArr;
    }
}
