package androidx.constraintlayout.motion.widget;

import android.view.View;
import android.view.View.MeasureSpec;
import androidx.annotation.NonNull;
import androidx.constraintlayout.motion.utils.Easing;
import androidx.constraintlayout.widget.ConstraintAttribute;
import androidx.constraintlayout.widget.ConstraintAttribute.AttributeType;
import androidx.constraintlayout.widget.ConstraintSet.Constraint;
import androidx.constraintlayout.widget.ConstraintSet.Motion;
import java.util.Arrays;
import java.util.LinkedHashMap;

class MotionPaths implements Comparable<MotionPaths> {
    static final int CARTESIAN = 2;
    public static final boolean DEBUG = false;
    static final int OFF_HEIGHT = 4;
    static final int OFF_PATH_ROTATE = 5;
    static final int OFF_POSITION = 0;
    static final int OFF_WIDTH = 3;
    static final int OFF_X = 1;
    static final int OFF_Y = 2;
    public static final boolean OLD_WAY = false;
    static final int PERPENDICULAR = 1;
    static final int SCREEN = 3;
    public static final String TAG = "MotionPaths";
    static String[] names = new String[]{"position", "x", "y", "width", "height", "pathRotate"};
    LinkedHashMap<String, ConstraintAttribute> attributes;
    float height;
    int mDrawPath;
    Easing mKeyFrameEasing;
    int mLastMeasuredHeight;
    int mLastMeasuredWidth;
    int mMode;
    int mPathMotionArc;
    float mPathRotate;
    float mProgress;
    double[] mTempDelta;
    double[] mTempValue;
    float position;
    float time;
    float width;
    float x;
    float y;

    private static final float xRotate(float f, float f2, float f3, float f4, float f5, float f6) {
        return (((f5 - f3) * f2) - ((f6 - f4) * f)) + f3;
    }

    private static final float yRotate(float f, float f2, float f3, float f4, float f5, float f6) {
        return (((f5 - f3) * f) + ((f6 - f4) * f2)) + f4;
    }

    public MotionPaths() {
        this.mDrawPath = 0;
        this.mPathRotate = Float.NaN;
        this.mProgress = Float.NaN;
        this.mPathMotionArc = Key.UNSET;
        this.mLastMeasuredWidth = 0;
        this.mLastMeasuredHeight = 0;
        this.attributes = new LinkedHashMap();
        this.mMode = 0;
        this.mTempValue = new double[18];
        this.mTempDelta = new double[18];
    }

    void initCartesian(KeyPosition keyPosition, MotionPaths motionPaths, MotionPaths motionPaths2) {
        Key key = keyPosition;
        MotionPaths motionPaths3 = motionPaths;
        MotionPaths motionPaths4 = motionPaths2;
        float f = ((float) key.mFramePosition) / 100.0f;
        this.time = f;
        this.mDrawPath = key.mDrawPath;
        float f2 = Float.isNaN(key.mPercentWidth) ? f : key.mPercentWidth;
        float f3 = Float.isNaN(key.mPercentHeight) ? f : key.mPercentHeight;
        float f4 = motionPaths4.width;
        float f5 = motionPaths3.width;
        float f6 = f4 - f5;
        float f7 = motionPaths4.height;
        float f8 = motionPaths3.height;
        float f9 = f7 - f8;
        r0.position = r0.time;
        float f10 = motionPaths3.x;
        float f11 = (f5 / 2.0f) + f10;
        float f12 = motionPaths3.y;
        float f13 = (motionPaths4.x + (f4 / 2.0f)) - f11;
        float f14 = (motionPaths4.y + (f7 / 2.0f)) - (f12 + (f8 / 2.0f));
        f6 *= f2;
        f2 = f6 / 2.0f;
        r0.x = (float) ((int) ((f10 + (f13 * f)) - f2));
        f9 *= f3;
        f3 = f9 / 2.0f;
        r0.y = (float) ((int) ((f12 + (f14 * f)) - f3));
        r0.width = (float) ((int) (f5 + f6));
        r0.height = (float) ((int) (f8 + f9));
        KeyPosition keyPosition2 = keyPosition;
        f4 = Float.isNaN(keyPosition2.mPercentX) ? f : keyPosition2.mPercentX;
        f6 = 0.0f;
        f5 = Float.isNaN(keyPosition2.mAltPercentY) ? 0.0f : keyPosition2.mAltPercentY;
        if (!Float.isNaN(keyPosition2.mPercentY)) {
            f = keyPosition2.mPercentY;
        }
        if (!Float.isNaN(keyPosition2.mAltPercentX)) {
            f6 = keyPosition2.mAltPercentX;
        }
        r0.mMode = 2;
        MotionPaths motionPaths5 = motionPaths;
        r0.x = (float) ((int) (((motionPaths5.x + (f4 * f13)) + (f6 * f14)) - f2));
        r0.y = (float) ((int) (((motionPaths5.y + (f13 * f5)) + (f14 * f)) - f3));
        r0.mKeyFrameEasing = Easing.getInterpolator(keyPosition2.mTransitionEasing);
        r0.mPathMotionArc = keyPosition2.mPathMotionArc;
    }

    public MotionPaths(int i, int i2, KeyPosition keyPosition, MotionPaths motionPaths, MotionPaths motionPaths2) {
        this.mDrawPath = 0;
        this.mPathRotate = Float.NaN;
        this.mProgress = Float.NaN;
        this.mPathMotionArc = Key.UNSET;
        this.mLastMeasuredWidth = 0;
        this.mLastMeasuredHeight = 0;
        this.attributes = new LinkedHashMap();
        this.mMode = 0;
        this.mTempValue = new double[18];
        this.mTempDelta = new double[18];
        this.mLastMeasuredHeight = motionPaths2.mLastMeasuredHeight;
        this.mLastMeasuredWidth = motionPaths2.mLastMeasuredWidth;
        int i3 = keyPosition.mPositionType;
        if (i3 == 1) {
            initPath(keyPosition, motionPaths, motionPaths2);
        } else if (i3 != 2) {
            initCartesian(keyPosition, motionPaths, motionPaths2);
        } else {
            initScreen(i, i2, keyPosition, motionPaths, motionPaths2);
        }
    }

    void initScreen(int i, int i2, KeyPosition keyPosition, MotionPaths motionPaths, MotionPaths motionPaths2) {
        Key key = keyPosition;
        MotionPaths motionPaths3 = motionPaths;
        MotionPaths motionPaths4 = motionPaths2;
        float f = ((float) key.mFramePosition) / 100.0f;
        this.time = f;
        this.mDrawPath = key.mDrawPath;
        float f2 = Float.isNaN(key.mPercentWidth) ? f : key.mPercentWidth;
        float f3 = Float.isNaN(key.mPercentHeight) ? f : key.mPercentHeight;
        float f4 = motionPaths4.width;
        float f5 = motionPaths3.width;
        float f6 = f4 - f5;
        float f7 = motionPaths4.height;
        float f8 = motionPaths3.height;
        float f9 = f7 - f8;
        r0.position = r0.time;
        float f10 = motionPaths3.x;
        float f11 = (f5 / 2.0f) + f10;
        float f12 = motionPaths3.y;
        float f13 = motionPaths4.x + (f4 / 2.0f);
        float f14 = (motionPaths4.y + (f7 / 2.0f)) - (f12 + (f8 / 2.0f));
        f6 *= f2;
        r0.x = (float) ((int) ((f10 + ((f13 - f11) * f)) - (f6 / 2.0f)));
        f9 *= f3;
        r0.y = (float) ((int) ((f12 + (f14 * f)) - (f9 / 2.0f)));
        r0.width = (float) ((int) (f5 + f6));
        r0.height = (float) ((int) (f8 + f9));
        r0.mMode = 3;
        KeyPosition keyPosition2 = keyPosition;
        if (!Float.isNaN(keyPosition2.mPercentX)) {
            r0.x = (float) ((int) (keyPosition2.mPercentX * ((float) ((int) (((float) i) - r0.width)))));
        }
        if (!Float.isNaN(keyPosition2.mPercentY)) {
            r0.y = (float) ((int) (keyPosition2.mPercentY * ((float) ((int) (((float) i2) - r0.height)))));
        }
        r0.mKeyFrameEasing = Easing.getInterpolator(keyPosition2.mTransitionEasing);
        r0.mPathMotionArc = keyPosition2.mPathMotionArc;
    }

    void initPath(KeyPosition keyPosition, MotionPaths motionPaths, MotionPaths motionPaths2) {
        Key key = keyPosition;
        MotionPaths motionPaths3 = motionPaths;
        MotionPaths motionPaths4 = motionPaths2;
        float f = ((float) key.mFramePosition) / 100.0f;
        this.time = f;
        this.mDrawPath = key.mDrawPath;
        float f2 = Float.isNaN(key.mPercentWidth) ? f : key.mPercentWidth;
        float f3 = Float.isNaN(key.mPercentHeight) ? f : key.mPercentHeight;
        float f4 = motionPaths4.width - motionPaths3.width;
        float f5 = motionPaths4.height - motionPaths3.height;
        r0.position = r0.time;
        if (!Float.isNaN(key.mPercentX)) {
            f = key.mPercentX;
        }
        float f6 = motionPaths3.x;
        float f7 = motionPaths3.width;
        float f8 = (f7 / 2.0f) + f6;
        float f9 = motionPaths3.y;
        float f10 = motionPaths3.height;
        float f11 = (motionPaths4.x + (motionPaths4.width / 2.0f)) - f8;
        float f12 = (motionPaths4.y + (motionPaths4.height / 2.0f)) - ((f10 / 2.0f) + f9);
        float f13 = f11 * f;
        f4 *= f2;
        f2 = f4 / 2.0f;
        r0.x = (float) ((int) ((f6 + f13) - f2));
        f *= f12;
        f5 *= f3;
        f3 = f5 / 2.0f;
        r0.y = (float) ((int) ((f9 + f) - f3));
        r0.width = (float) ((int) (f7 + f4));
        r0.height = (float) ((int) (f10 + f5));
        KeyPosition keyPosition2 = keyPosition;
        f5 = Float.isNaN(keyPosition2.mPercentY) ? 0.0f : keyPosition2.mPercentY;
        f12 = (-f12) * f5;
        f11 *= f5;
        r0.mMode = 1;
        MotionPaths motionPaths5 = motionPaths;
        r0.x = (float) ((int) ((motionPaths5.x + f13) - f2));
        r0.y = (float) ((int) ((motionPaths5.y + f) - f3));
        r0.x += f12;
        r0.y += f11;
        r0.mKeyFrameEasing = Easing.getInterpolator(keyPosition2.mTransitionEasing);
        r0.mPathMotionArc = keyPosition2.mPathMotionArc;
    }

    private boolean diff(float f, float f2) {
        boolean z = true;
        if (!Float.isNaN(f)) {
            if (!Float.isNaN(f2)) {
                if (Math.abs(f - f2) <= 1.0E-6f) {
                    z = false;
                }
                return z;
            }
        }
        if (Float.isNaN(f) == Float.isNaN(f2)) {
            z = false;
        }
        return z;
    }

    void different(MotionPaths motionPaths, boolean[] zArr, String[] strArr, boolean z) {
        zArr[0] = zArr[0] | diff(this.position, motionPaths.position);
        zArr[1] = zArr[1] | (diff(this.x, motionPaths.x) | z);
        zArr[2] = (z | diff(this.y, motionPaths.y)) | zArr[2];
        zArr[3] = zArr[3] | diff(this.width, motionPaths.width);
        zArr[4] = diff(this.height, motionPaths.height) | zArr[4];
    }

    void getCenter(int[] iArr, double[] dArr, float[] fArr, int i) {
        float f = this.x;
        float f2 = this.y;
        float f3 = this.width;
        float f4 = this.height;
        for (int i2 = 0; i2 < iArr.length; i2++) {
            float f5 = (float) dArr[i2];
            int i3 = iArr[i2];
            if (i3 == 1) {
                f = f5;
            } else if (i3 == 2) {
                f2 = f5;
            } else if (i3 == 3) {
                f3 = f5;
            } else if (i3 == 4) {
                f4 = f5;
            }
        }
        fArr[i] = (f + (f3 / 2.0f)) + 0.0f;
        fArr[i + 1] = (f2 + (f4 / 2.0f)) + 0.0f;
    }

    void setView(View view, int[] iArr, double[] dArr, double[] dArr2, double[] dArr3) {
        int i;
        Object obj;
        View view2 = view;
        int[] iArr2 = iArr;
        float f = this.x;
        float f2 = this.y;
        float f3 = this.width;
        float f4 = this.height;
        if (iArr2.length != 0 && r0.mTempValue.length <= iArr2[iArr2.length - 1]) {
            i = iArr2[iArr2.length - 1] + 1;
            r0.mTempValue = new double[i];
            r0.mTempDelta = new double[i];
        }
        Arrays.fill(r0.mTempValue, Double.NaN);
        for (int i2 = 0; i2 < iArr2.length; i2++) {
            r0.mTempValue[iArr2[i2]] = dArr[i2];
            r0.mTempDelta[iArr2[i2]] = dArr2[i2];
        }
        float f5 = Float.NaN;
        float f6 = f;
        float f7 = f2;
        float f8 = f3;
        float f9 = f4;
        int i3 = 0;
        f2 = Float.NaN;
        f3 = 0.0f;
        f4 = 0.0f;
        float f10 = 0.0f;
        float f11 = 0.0f;
        while (true) {
            double[] dArr4 = r0.mTempValue;
            if (i3 >= dArr4.length) {
                break;
            }
            double d = 0.0d;
            if (Double.isNaN(dArr4[i3])) {
                if (dArr3 != null) {
                    if (dArr3[i3] == 0.0d) {
                    }
                }
                i3++;
            }
            if (dArr3 != null) {
                d = dArr3[i3];
            }
            if (!Double.isNaN(r0.mTempValue[i3])) {
                d = r0.mTempValue[i3] + d;
            }
            float f12 = (float) d;
            float f13 = (float) r0.mTempDelta[i3];
            if (i3 != 0) {
                if (i3 == 1) {
                    f3 = f13;
                    f6 = f12;
                } else if (i3 == 2) {
                    f10 = f13;
                    f7 = f12;
                } else if (i3 == 3) {
                    f4 = f13;
                    f8 = f12;
                } else if (i3 == 4) {
                    f11 = f13;
                    f9 = f12;
                } else if (i3 == 5) {
                    f2 = f12;
                }
            }
            i3++;
        }
        if (!Float.isNaN(f2)) {
            if (Float.isNaN(Float.NaN)) {
                f5 = 0.0f;
            }
            f3 += f4 / 2.0f;
            double d2 = (double) f5;
            double d3 = (double) f2;
            double toDegrees = Math.toDegrees(Math.atan2((double) (f10 + (f11 / 2.0f)), (double) f3));
            Double.isNaN(d3);
            d3 += toDegrees;
            Double.isNaN(d2);
            view2.setRotation((float) (d2 + d3));
        } else if (!Float.isNaN(Float.NaN)) {
            view2.setRotation(Float.NaN);
        }
        f6 += 0.5f;
        i3 = (int) f6;
        f7 += 0.5f;
        int i4 = (int) f7;
        int i5 = (int) (f6 + f8);
        int i6 = (int) (f7 + f9);
        int i7 = i5 - i3;
        i = i6 - i4;
        if (i7 == view.getWidth()) {
            if (i == view.getHeight()) {
                obj = null;
                i7 = MeasureSpec.makeMeasureSpec(i7, 1073741824);
                i = MeasureSpec.makeMeasureSpec(i, 1073741824);
                if (!(r0.mLastMeasuredWidth == i7 && r0.mLastMeasuredHeight == i)) {
                    obj = 1;
                }
                if (obj != null) {
                    r0.mLastMeasuredWidth = i7;
                    r0.mLastMeasuredHeight = i;
                    view2.measure(i7, i);
                }
                view2.layout(i3, i4, i5, i6);
            }
        }
        obj = 1;
        i7 = MeasureSpec.makeMeasureSpec(i7, 1073741824);
        i = MeasureSpec.makeMeasureSpec(i, 1073741824);
        obj = 1;
        if (obj != null) {
            r0.mLastMeasuredWidth = i7;
            r0.mLastMeasuredHeight = i;
            view2.measure(i7, i);
        }
        view2.layout(i3, i4, i5, i6);
    }

    void getRect(int[] iArr, double[] dArr, float[] fArr, int i) {
        float f;
        float f2 = this.x;
        float f3 = this.y;
        float f4 = this.width;
        float f5 = this.height;
        for (int i2 = 0; i2 < iArr.length; i2++) {
            f = (float) dArr[i2];
            int i3 = iArr[i2];
            if (i3 != 0) {
                if (i3 == 1) {
                    f2 = f;
                } else if (i3 == 2) {
                    f3 = f;
                } else if (i3 == 3) {
                    f4 = f;
                } else if (i3 == 4) {
                    f5 = f;
                }
            }
        }
        f4 += f2;
        f5 += f3;
        dArr = Float.isNaN(Float.NaN);
        iArr = Float.isNaN(Float.NaN);
        dArr = f2 + null;
        float f6 = f3 + 0.0f;
        f = f4 + 0.0f;
        f3 += 0.0f;
        f4 += 0.0f;
        float f7 = f5 + 0.0f;
        f2 += 0.0f;
        f5 += 0.0f;
        iArr = i + 1;
        fArr[i] = dArr;
        dArr = iArr + 1;
        fArr[iArr] = f6;
        iArr = dArr + 1;
        fArr[dArr] = f;
        dArr = iArr + 1;
        fArr[iArr] = f3;
        iArr = dArr + 1;
        fArr[dArr] = f4;
        dArr = iArr + 1;
        fArr[iArr] = f7;
        iArr = dArr + 1;
        fArr[dArr] = f2;
        fArr[iArr] = f5;
    }

    void setDpDt(float f, float f2, float[] fArr, int[] iArr, double[] dArr, double[] dArr2) {
        int[] iArr2 = iArr;
        float f3 = 0.0f;
        float f4 = 0.0f;
        float f5 = 0.0f;
        float f6 = 0.0f;
        for (int i = 0; i < iArr2.length; i++) {
            float f7 = (float) dArr[i];
            double d = dArr2[i];
            int i2 = iArr2[i];
            if (i2 != 0) {
                if (i2 == 1) {
                    f3 = f7;
                } else if (i2 == 2) {
                    f5 = f7;
                } else if (i2 == 3) {
                    f4 = f7;
                } else if (i2 == 4) {
                    f6 = f7;
                }
            }
        }
        f3 -= (0.0f * f4) / 2.0f;
        f5 -= (0.0f * f6) / 2.0f;
        f6 = (f6 * 1.0f) + f5;
        fArr[0] = ((f3 * (1.0f - f)) + (((f4 * 1.0f) + f3) * f)) + 0.0f;
        fArr[1] = ((f5 * (1.0f - f2)) + (f6 * f2)) + 0.0f;
    }

    void fillStandard(double[] dArr, int[] iArr) {
        r0 = new float[6];
        int i = 0;
        r0[0] = this.position;
        r0[1] = this.x;
        r0[2] = this.y;
        r0[3] = this.width;
        r0[4] = this.height;
        r0[5] = this.mPathRotate;
        int i2 = 0;
        while (i < iArr.length) {
            if (iArr[i] < r0.length) {
                int i3 = i2 + 1;
                dArr[i2] = (double) r0[iArr[i]];
                i2 = i3;
            }
            i++;
        }
    }

    boolean hasCustomData(String str) {
        return this.attributes.containsKey(str);
    }

    int getCustomDataCount(String str) {
        return ((ConstraintAttribute) this.attributes.get(str)).noOfInterpValues();
    }

    int getCustomData(String str, double[] dArr, int i) {
        ConstraintAttribute constraintAttribute = (ConstraintAttribute) this.attributes.get(str);
        if (constraintAttribute.noOfInterpValues() == 1) {
            dArr[i] = (double) constraintAttribute.getValueToInterpolate();
            return 1;
        }
        int noOfInterpValues = constraintAttribute.noOfInterpValues();
        float[] fArr = new float[noOfInterpValues];
        constraintAttribute.getValuesToInterpolate(fArr);
        str = null;
        while (str < noOfInterpValues) {
            int i2 = i + 1;
            dArr[i] = (double) fArr[str];
            str++;
            i = i2;
        }
        return noOfInterpValues;
    }

    void setBounds(float f, float f2, float f3, float f4) {
        this.x = f;
        this.y = f2;
        this.width = f3;
        this.height = f4;
        this.mLastMeasuredWidth = MeasureSpec.makeMeasureSpec((int) f3, 1073741824);
        this.mLastMeasuredHeight = MeasureSpec.makeMeasureSpec((int) f4, 1073741824);
    }

    public int compareTo(@NonNull MotionPaths motionPaths) {
        return Float.compare(this.position, motionPaths.position);
    }

    public void applyParameters(Constraint constraint) {
        this.mKeyFrameEasing = Easing.getInterpolator(constraint.motion.mTransitionEasing);
        Motion motion = constraint.motion;
        this.mPathMotionArc = motion.mPathMotionArc;
        this.mPathRotate = motion.mPathRotate;
        this.mDrawPath = motion.mDrawPath;
        this.mProgress = constraint.propertySet.mProgress;
        for (String str : constraint.mCustomConstraints.keySet()) {
            ConstraintAttribute constraintAttribute = (ConstraintAttribute) constraint.mCustomConstraints.get(str);
            if (constraintAttribute.getType() != AttributeType.STRING_TYPE) {
                this.attributes.put(str, constraintAttribute);
            }
        }
    }
}
