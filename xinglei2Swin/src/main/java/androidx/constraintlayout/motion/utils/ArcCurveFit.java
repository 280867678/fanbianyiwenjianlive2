package androidx.constraintlayout.motion.utils;

import java.util.Arrays;

class ArcCurveFit extends CurveFit {
    public static final int ARC_START_FLIP = 3;
    public static final int ARC_START_HORIZONTAL = 2;
    public static final int ARC_START_LINEAR = 0;
    public static final int ARC_START_VERTICAL = 1;
    private static final int START_HORIZONTAL = 2;
    private static final int START_LINEAR = 3;
    private static final int START_VERTICAL = 1;
    Arc[] mArcs;
    private final double[] mTime;

    private static class Arc {
        private static final double EPSILON = 0.001d;
        private static final String TAG = "Arc";
        private static double[] ourPercent = new double[91];
        boolean linear = false;
        double mArcDistance;
        double mArcVelocity;
        double mEllipseA;
        double mEllipseB;
        double mEllipseCenterX;
        double mEllipseCenterY;
        double[] mLut;
        double mOneOverDeltaTime;
        double mTime1;
        double mTime2;
        double mTmpCosAngle;
        double mTmpSinAngle;
        boolean mVertical;
        double mX1;
        double mX2;
        double mY1;
        double mY2;

        Arc(int i, double d, double d2, double d3, double d4, double d5, double d6) {
            int i2 = i;
            double d7 = d3;
            double d8 = d4;
            double d9 = d5;
            double d10 = d6;
            boolean z = false;
            if (i2 == 1) {
                z = true;
            }
            r9.mVertical = z;
            r9.mTime1 = d;
            r9.mTime2 = d2;
            r9.mOneOverDeltaTime = 1.0d / (r9.mTime2 - r9.mTime1);
            if (3 == i2) {
                r9.linear = true;
            }
            d8 = d9 - d7;
            double d11 = d4;
            double d12 = d10 - d11;
            if (!r9.linear && Math.abs(d8) >= EPSILON) {
                if (Math.abs(d12) >= EPSILON) {
                    r9.mLut = new double[101];
                    double d13 = (double) (r9.mVertical ? -1 : 1);
                    Double.isNaN(d13);
                    r9.mEllipseA = d8 * d13;
                    d8 = (double) (r9.mVertical ? 1 : -1);
                    Double.isNaN(d8);
                    r9.mEllipseB = d12 * d8;
                    r9.mEllipseCenterX = r9.mVertical ? d9 : d7;
                    r9.mEllipseCenterY = r9.mVertical ? d11 : d10;
                    buildTable(d3, d4, d5, d6);
                    r9.mArcVelocity = r9.mArcDistance * r9.mOneOverDeltaTime;
                    return;
                }
            }
            r9.linear = true;
            r9.mX1 = d7;
            r9.mX2 = d9;
            r9.mY1 = d11;
            r9.mY2 = d10;
            r9.mArcDistance = Math.hypot(d12, d8);
            r9.mArcVelocity = r9.mArcDistance * r9.mOneOverDeltaTime;
            double d14 = r9.mTime2;
            d9 = r9.mTime1;
            r9.mEllipseCenterX = d8 / (d14 - d9);
            r9.mEllipseCenterY = d12 / (d14 - d9);
        }

        void setPoint(double d) {
            double lookup = lookup((this.mVertical ? this.mTime2 - d : d - this.mTime1) * this.mOneOverDeltaTime) * 1.5707963267948966d;
            this.mTmpSinAngle = Math.sin(lookup);
            this.mTmpCosAngle = Math.cos(lookup);
        }

        double getX() {
            return this.mEllipseCenterX + (this.mEllipseA * this.mTmpSinAngle);
        }

        double getY() {
            return this.mEllipseCenterY + (this.mEllipseB * this.mTmpCosAngle);
        }

        double getDX() {
            double d = this.mEllipseA * this.mTmpCosAngle;
            double hypot = this.mArcVelocity / Math.hypot(d, (-this.mEllipseB) * this.mTmpSinAngle);
            if (this.mVertical) {
                d = -d;
            }
            return d * hypot;
        }

        double getDY() {
            double d = (-this.mEllipseB) * this.mTmpSinAngle;
            double hypot = this.mArcVelocity / Math.hypot(this.mEllipseA * this.mTmpCosAngle, d);
            return this.mVertical ? (-d) * hypot : d * hypot;
        }

        public double getLinearX(double d) {
            d = (d - this.mTime1) * this.mOneOverDeltaTime;
            double d2 = this.mX1;
            return d2 + (d * (this.mX2 - d2));
        }

        public double getLinearY(double d) {
            d = (d - this.mTime1) * this.mOneOverDeltaTime;
            double d2 = this.mY1;
            return d2 + (d * (this.mY2 - d2));
        }

        public double getLinearDX(double d) {
            return this.mEllipseCenterX;
        }

        public double getLinearDY(double d) {
            return this.mEllipseCenterY;
        }

        double lookup(double d) {
            if (d <= 0.0d) {
                return 0.0d;
            }
            if (d >= 1.0d) {
                return 1.0d;
            }
            double[] dArr = this.mLut;
            double length = (double) (dArr.length - 1);
            Double.isNaN(length);
            d *= length;
            int i = (int) d;
            double d2 = (double) i;
            Double.isNaN(d2);
            return dArr[i] + ((d - d2) * (dArr[i + 1] - dArr[i]));
        }

        private void buildTable(double d, double d2, double d3, double d4) {
            Arc arc = this;
            double d5 = d3 - d;
            double d6 = d2 - d4;
            int i = 0;
            double d7 = 0.0d;
            double d8 = 0.0d;
            double d9 = 0.0d;
            while (true) {
                double[] dArr = ourPercent;
                if (i >= dArr.length) {
                    break;
                }
                double d10 = (double) i;
                Double.isNaN(d10);
                d10 *= 90.0d;
                double d11 = d7;
                d7 = (double) (dArr.length - 1);
                Double.isNaN(d7);
                double toRadians = Math.toRadians(d10 / d7);
                d7 = Math.sin(toRadians) * d5;
                toRadians = Math.cos(toRadians) * d6;
                if (i > 0) {
                    d8 = d11 + Math.hypot(d7 - d8, toRadians - d9);
                    ourPercent[i] = d8;
                } else {
                    d8 = d11;
                }
                i++;
                d9 = toRadians;
                double d12 = d7;
                d7 = d8;
                d8 = d12;
            }
            d8 = d7;
            arc.mArcDistance = d8;
            int i2 = 0;
            while (true) {
                double[] dArr2 = ourPercent;
                if (i2 >= dArr2.length) {
                    break;
                }
                dArr2[i2] = dArr2[i2] / d8;
                i2++;
            }
            i2 = 0;
            while (true) {
                dArr2 = arc.mLut;
                if (i2 < dArr2.length) {
                    d6 = (double) i2;
                    toRadians = (double) (dArr2.length - 1);
                    Double.isNaN(d6);
                    Double.isNaN(toRadians);
                    d6 /= toRadians;
                    int binarySearch = Arrays.binarySearch(ourPercent, d6);
                    if (binarySearch >= 0) {
                        arc.mLut[i2] = (double) (binarySearch / (ourPercent.length - 1));
                    } else if (binarySearch == -1) {
                        arc.mLut[i2] = 0.0d;
                    } else {
                        binarySearch = -binarySearch;
                        int i3 = binarySearch - 2;
                        binarySearch--;
                        double d13 = (double) i3;
                        double[] dArr3 = ourPercent;
                        d6 = (d6 - dArr3[i3]) / (dArr3[binarySearch] - dArr3[i3]);
                        Double.isNaN(d13);
                        d13 += d6;
                        double length = (double) (dArr3.length - 1);
                        Double.isNaN(length);
                        arc.mLut[i2] = d13 / length;
                    }
                    i2++;
                } else {
                    return;
                }
            }
        }
    }

    public void getPos(double d, double[] dArr) {
        Arc[] arcArr = this.mArcs;
        if (d < arcArr[0].mTime1) {
            d = arcArr[0].mTime1;
        }
        arcArr = this.mArcs;
        if (d > arcArr[arcArr.length - 1].mTime2) {
            d = arcArr[arcArr.length - Double.MIN_VALUE].mTime2;
        }
        int i = 0;
        while (true) {
            Arc[] arcArr2 = this.mArcs;
            if (i >= arcArr2.length) {
                return;
            }
            if (d <= arcArr2[i].mTime2) {
                break;
            }
            i++;
        }
        if (arcArr2[i].linear) {
            dArr[0] = arcArr2[i].getLinearX(d);
            dArr[1] = this.mArcs[i].getLinearY(d);
            return;
        }
        arcArr2[i].setPoint(d);
        dArr[0] = this.mArcs[i].getX();
        dArr[1] = this.mArcs[i].getY();
    }

    public void getPos(double d, float[] fArr) {
        Arc[] arcArr = this.mArcs;
        if (d < arcArr[0].mTime1) {
            d = arcArr[0].mTime1;
        } else if (d > arcArr[arcArr.length - 1].mTime2) {
            d = arcArr[arcArr.length - Double.MIN_VALUE].mTime2;
        }
        int i = 0;
        while (true) {
            Arc[] arcArr2 = this.mArcs;
            if (i >= arcArr2.length) {
                return;
            }
            if (d <= arcArr2[i].mTime2) {
                break;
            }
            i++;
        }
        if (arcArr2[i].linear) {
            fArr[0] = (float) arcArr2[i].getLinearX(d);
            fArr[1] = (float) this.mArcs[i].getLinearY(d);
            return;
        }
        arcArr2[i].setPoint(d);
        fArr[0] = (float) this.mArcs[i].getX();
        fArr[1] = (float) this.mArcs[i].getY();
    }

    public void getSlope(double d, double[] dArr) {
        Arc[] arcArr = this.mArcs;
        if (d < arcArr[0].mTime1) {
            d = arcArr[0].mTime1;
        } else if (d > arcArr[arcArr.length - 1].mTime2) {
            d = arcArr[arcArr.length - Double.MIN_VALUE].mTime2;
        }
        int i = 0;
        while (true) {
            Arc[] arcArr2 = this.mArcs;
            if (i >= arcArr2.length) {
                return;
            }
            if (d <= arcArr2[i].mTime2) {
                break;
            }
            i++;
        }
        if (arcArr2[i].linear) {
            dArr[0] = arcArr2[i].getLinearDX(d);
            dArr[1] = this.mArcs[i].getLinearDY(d);
            return;
        }
        arcArr2[i].setPoint(d);
        dArr[0] = this.mArcs[i].getDX();
        dArr[1] = this.mArcs[i].getDY();
    }

    public double getPos(double d, int i) {
        Arc[] arcArr = this.mArcs;
        int i2 = 0;
        if (d < arcArr[0].mTime1) {
            d = arcArr[0].mTime1;
        } else if (d > arcArr[arcArr.length - 1].mTime2) {
            d = arcArr[arcArr.length - 1].mTime2;
        }
        while (true) {
            arcArr = this.mArcs;
            if (i2 >= arcArr.length) {
                return Double.NaN;
            }
            if (d <= arcArr[i2].mTime2) {
                break;
            }
            i2++;
        }
        if (!arcArr[i2].linear) {
            arcArr[i2].setPoint(d);
            if (i == 0) {
                return this.mArcs[i2].getX();
            }
            return this.mArcs[i2].getY();
        } else if (i == 0) {
            return arcArr[i2].getLinearX(d);
        } else {
            return arcArr[i2].getLinearY(d);
        }
    }

    public double getSlope(double d, int i) {
        Arc[] arcArr = this.mArcs;
        int i2 = 0;
        if (d < arcArr[0].mTime1) {
            d = arcArr[0].mTime1;
        }
        arcArr = this.mArcs;
        if (d > arcArr[arcArr.length - 1].mTime2) {
            d = arcArr[arcArr.length - 1].mTime2;
        }
        while (true) {
            arcArr = this.mArcs;
            if (i2 >= arcArr.length) {
                return Double.NaN;
            }
            if (d <= arcArr[i2].mTime2) {
                break;
            }
            i2++;
        }
        if (!arcArr[i2].linear) {
            arcArr[i2].setPoint(d);
            if (i == 0) {
                return this.mArcs[i2].getDX();
            }
            return this.mArcs[i2].getDY();
        } else if (i == 0) {
            return arcArr[i2].getLinearDX(d);
        } else {
            return arcArr[i2].getLinearDY(d);
        }
    }

    public double[] getTimePoints() {
        return this.mTime;
    }

    public ArcCurveFit(int[] iArr, double[] dArr, double[][] dArr2) {
        double[] dArr3 = dArr;
        this.mTime = dArr3;
        this.mArcs = new Arc[(dArr3.length - 1)];
        int i = 0;
        int i2 = 1;
        int i3 = 1;
        while (i < r0.mArcs.length) {
            int i4 = iArr[i];
            int i5 = 2;
            if (i4 == 0) {
                i5 = 3;
            } else if (i4 == 1) {
                i2 = 1;
                i5 = 1;
            } else if (i4 == 2) {
                i2 = 2;
            } else if (i4 != 3) {
                i5 = i3;
            } else {
                if (i2 != 1) {
                    i5 = 1;
                }
                i2 = i5;
            }
            int i6 = i + 1;
            r0.mArcs[i] = new Arc(i5, dArr3[i], dArr3[i6], dArr2[i][0], dArr2[i][1], dArr2[i6][0], dArr2[i6][1]);
            i = i6;
            i3 = i5;
        }
    }
}
