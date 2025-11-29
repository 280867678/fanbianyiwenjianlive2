package androidx.constraintlayout.motion.widget;

import android.graphics.RectF;
import android.util.Log;
import android.util.SparseArray;
import android.view.View;
import android.view.View.MeasureSpec;
import androidx.constraintlayout.motion.utils.CurveFit;
import androidx.constraintlayout.motion.utils.Easing;
import androidx.constraintlayout.motion.utils.VelocityMatrix;
import androidx.constraintlayout.solver.widgets.ConstraintWidget;
import androidx.constraintlayout.widget.ConstraintAttribute;
import androidx.constraintlayout.widget.ConstraintLayout.LayoutParams;
import androidx.constraintlayout.widget.ConstraintSet;
import androidx.constraintlayout.widget.ConstraintSet.Constraint;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;

public class MotionController {
    private static final boolean DEBUG = false;
    public static final int DRAW_PATH_AS_CONFIGURED = 4;
    public static final int DRAW_PATH_BASIC = 1;
    public static final int DRAW_PATH_CARTESIAN = 3;
    public static final int DRAW_PATH_NONE = 0;
    public static final int DRAW_PATH_RECTANGLE = 5;
    public static final int DRAW_PATH_RELATIVE = 2;
    public static final int DRAW_PATH_SCREEN = 6;
    private static final boolean FAVOR_FIXED_SIZE_VIEWS = false;
    public static final int HORIZONTAL_PATH_X = 2;
    public static final int HORIZONTAL_PATH_Y = 3;
    public static final int PATH_PERCENT = 0;
    public static final int PATH_PERPENDICULAR = 1;
    private static final String TAG = "MotionController";
    public static final int VERTICAL_PATH_X = 4;
    public static final int VERTICAL_PATH_Y = 5;
    private int MAX_DIMENSION = 4;
    String[] attributeTable;
    private CurveFit mArcSpline;
    private int[] mAttributeInterpCount;
    private String[] mAttributeNames;
    private HashMap<String, SplineSet> mAttributesMap;
    String mConstraintTag;
    private int mCurveFitType = -1;
    private HashMap<String, KeyCycleOscillator> mCycleMap;
    private MotionPaths mEndMotionPath = new MotionPaths();
    private MotionConstrainedPoint mEndPoint = new MotionConstrainedPoint();
    int mId;
    private double[] mInterpolateData;
    private int[] mInterpolateVariables;
    private double[] mInterpolateVelocity;
    private ArrayList<Key> mKeyList = new ArrayList();
    private KeyTrigger[] mKeyTriggers;
    private ArrayList<MotionPaths> mMotionPaths = new ArrayList();
    float mMotionStagger = Float.NaN;
    private int mPathMotionArc = Key.UNSET;
    private CurveFit[] mSpline;
    float mStaggerOffset = 0.0f;
    float mStaggerScale = 1.0f;
    private MotionPaths mStartMotionPath = new MotionPaths();
    private MotionConstrainedPoint mStartPoint = new MotionConstrainedPoint();
    private HashMap<String, TimeCycleSplineSet> mTimeCycleAttributesMap;
    private float[] mValuesBuff = new float[this.MAX_DIMENSION];
    private float[] mVelocity = new float[1];
    View mView;

    MotionPaths getKeyFrame(int i) {
        return (MotionPaths) this.mMotionPaths.get(i);
    }

    MotionController(View view) {
        setView(view);
    }

    float getStartX() {
        return this.mStartMotionPath.x;
    }

    float getStartY() {
        return this.mStartMotionPath.y;
    }

    float getFinalX() {
        return this.mEndMotionPath.x;
    }

    float getFinalY() {
        return this.mEndMotionPath.y;
    }

    void buildPath(float[] fArr, int i) {
        float[] fArr2 = fArr;
        int i2 = i;
        float f = 1.0f;
        float f2 = 1.0f / ((float) (i2 - 1));
        HashMap hashMap = this.mAttributesMap;
        String str = "translationX";
        KeyCycleOscillator keyCycleOscillator = null;
        SplineSet splineSet = hashMap == null ? null : (SplineSet) hashMap.get(str);
        HashMap hashMap2 = r0.mAttributesMap;
        String str2 = "translationY";
        SplineSet splineSet2 = hashMap2 == null ? null : (SplineSet) hashMap2.get(str2);
        HashMap hashMap3 = r0.mCycleMap;
        KeyCycleOscillator keyCycleOscillator2 = hashMap3 == null ? null : (KeyCycleOscillator) hashMap3.get(str);
        hashMap3 = r0.mCycleMap;
        if (hashMap3 != null) {
            keyCycleOscillator = (KeyCycleOscillator) hashMap3.get(str2);
        }
        int i3 = 0;
        while (i3 < i2) {
            float f3 = ((float) i3) * f2;
            float f4 = 0.0f;
            if (r0.mStaggerScale != f) {
                if (f3 < r0.mStaggerOffset) {
                    f3 = 0.0f;
                }
                float f5 = r0.mStaggerOffset;
                if (f3 > f5 && ((double) f3) < 1.0d) {
                    f3 = (f3 - f5) * r0.mStaggerScale;
                }
            }
            double d = (double) f3;
            Easing easing = r0.mStartMotionPath.mKeyFrameEasing;
            float f6 = Float.NaN;
            Iterator it = r0.mMotionPaths.iterator();
            while (it.hasNext()) {
                MotionPaths motionPaths = (MotionPaths) it.next();
                Easing easing2 = motionPaths.mKeyFrameEasing;
                if (easing2 != null) {
                    Easing easing3 = easing2;
                    float f7 = motionPaths.time;
                    if (f7 < f3) {
                        f4 = f7;
                        easing = easing3;
                    } else if (Float.isNaN(f6)) {
                        f6 = motionPaths.time;
                    }
                }
                i2 = i;
            }
            if (easing != null) {
                if (Float.isNaN(f6)) {
                    f6 = 1.0f;
                }
                f6 -= f4;
                d = (double) ((((float) easing.get((double) ((f3 - f4) / f6))) * f6) + f4);
            }
            r0.mSpline[0].getPos(d, r0.mInterpolateData);
            CurveFit curveFit = r0.mArcSpline;
            if (curveFit != null) {
                double[] dArr = r0.mInterpolateData;
                if (dArr.length > 0) {
                    curveFit.getPos(d, dArr);
                }
            }
            int i4 = i3 * 2;
            r0.mStartMotionPath.getCenter(r0.mInterpolateVariables, r0.mInterpolateData, fArr2, i4);
            if (keyCycleOscillator2 != null) {
                fArr2[i4] = fArr2[i4] + keyCycleOscillator2.get(f3);
            } else if (splineSet != null) {
                fArr2[i4] = fArr2[i4] + splineSet.get(f3);
            }
            if (keyCycleOscillator != null) {
                i4++;
                fArr2[i4] = fArr2[i4] + keyCycleOscillator.get(f3);
            } else if (splineSet2 != null) {
                i4++;
                fArr2[i4] = fArr2[i4] + splineSet2.get(f3);
            }
            i3++;
            i2 = i;
            f = 1.0f;
        }
    }

    private float getPreCycleDistance() {
        MotionController motionController = this;
        float[] fArr = new float[2];
        float f = 1.0f / ((float) 99);
        double d = 0.0d;
        double d2 = d;
        int i = 0;
        float f2 = 0.0f;
        while (i < 100) {
            float f3;
            float f4 = ((float) i) * f;
            double d3 = (double) f4;
            Easing easing = motionController.mStartMotionPath.mKeyFrameEasing;
            float f5 = Float.NaN;
            Iterator it = motionController.mMotionPaths.iterator();
            float f6 = 0.0f;
            while (it.hasNext()) {
                MotionPaths motionPaths = (MotionPaths) it.next();
                Easing easing2 = motionPaths.mKeyFrameEasing;
                f3 = f;
                if (easing2 != null) {
                    f = motionPaths.time;
                    if (f < f4) {
                        f6 = f;
                        easing = easing2;
                    } else if (Float.isNaN(f5)) {
                        f5 = motionPaths.time;
                    }
                }
                f = f3;
            }
            f3 = f;
            if (easing != null) {
                if (Float.isNaN(f5)) {
                    f5 = 1.0f;
                }
                f5 -= f6;
                d3 = (double) ((((float) easing.get((double) ((f4 - f6) / f5))) * f5) + f6);
            }
            motionController.mSpline[0].getPos(d3, motionController.mInterpolateData);
            motionController.mStartMotionPath.getCenter(motionController.mInterpolateVariables, motionController.mInterpolateData, fArr, 0);
            if (i > 0) {
                double d4 = (double) f2;
                double d5 = (double) fArr[1];
                Double.isNaN(d5);
                d2 -= d5;
                d5 = (double) fArr[0];
                Double.isNaN(d5);
                double hypot = Math.hypot(d2, d - d5);
                Double.isNaN(d4);
                f2 = (float) (d4 + hypot);
            }
            d = (double) fArr[0];
            d2 = (double) fArr[1];
            i++;
            f = f3;
        }
        return f2;
    }

    KeyPositionBase getPositionKeyframe(int i, int i2, float f, float f2) {
        RectF rectF = new RectF();
        MotionPaths motionPaths = this.mStartMotionPath;
        rectF.left = motionPaths.x;
        rectF.top = motionPaths.y;
        rectF.right = rectF.left + motionPaths.width;
        rectF.bottom = rectF.top + motionPaths.height;
        RectF rectF2 = new RectF();
        motionPaths = this.mEndMotionPath;
        rectF2.left = motionPaths.x;
        rectF2.top = motionPaths.y;
        rectF2.right = rectF2.left + motionPaths.width;
        rectF2.bottom = rectF2.top + motionPaths.height;
        Iterator it = this.mKeyList.iterator();
        while (it.hasNext()) {
            Key key = (Key) it.next();
            if (key instanceof KeyPositionBase) {
                KeyPositionBase keyPositionBase = (KeyPositionBase) key;
                if (keyPositionBase.intersects(i, i2, rectF, rectF2, f, f2)) {
                    return keyPositionBase;
                }
            }
        }
        return 0;
    }

    int buildKeyFrames(float[] fArr, int[] iArr) {
        if (fArr == null) {
            return 0;
        }
        double[] timePoints = this.mSpline[0].getTimePoints();
        if (iArr != null) {
            Iterator it = this.mMotionPaths.iterator();
            int i = 0;
            while (it.hasNext()) {
                int i2 = i + 1;
                iArr[i] = ((MotionPaths) it.next()).mMode;
                i = i2;
            }
        }
        int i3 = 0;
        for (double pos : timePoints) {
            this.mSpline[0].getPos(pos, this.mInterpolateData);
            this.mStartMotionPath.getCenter(this.mInterpolateVariables, this.mInterpolateData, fArr, i3);
            i3 += 2;
        }
        return i3 / 2;
    }

    int getAttributeValues(String str, float[] fArr, int i) {
        SplineSet splineSet = (SplineSet) this.mAttributesMap.get(str);
        if (splineSet == null) {
            return -1;
        }
        for (i = 0; i < fArr.length; i++) {
            fArr[i] = splineSet.get((float) (i / (fArr.length - 1)));
        }
        return fArr.length;
    }

    void buildRect(float f, float[] fArr, int i) {
        this.mSpline[0].getPos((double) getAdjustedPosition(f, null), this.mInterpolateData);
        this.mStartMotionPath.getRect(this.mInterpolateVariables, this.mInterpolateData, fArr, i);
    }

    void buildRectangles(float[] fArr, int i) {
        float f = 1.0f / ((float) (i - 1));
        for (int i2 = 0; i2 < i; i2++) {
            this.mSpline[0].getPos((double) getAdjustedPosition(((float) i2) * f, null), this.mInterpolateData);
            this.mStartMotionPath.getRect(this.mInterpolateVariables, this.mInterpolateData, fArr, i2 * 8);
        }
    }

    float getKeyFrameParameter(int i, float f, float f2) {
        MotionPaths motionPaths = this.mEndMotionPath;
        float f3 = motionPaths.x;
        MotionPaths motionPaths2 = this.mStartMotionPath;
        float f4 = motionPaths2.x;
        f3 -= f4;
        float f5 = motionPaths.y;
        float f6 = motionPaths2.y;
        f5 -= f6;
        f4 += motionPaths2.width / 2.0f;
        f6 += motionPaths2.height / 2.0f;
        float hypot = (float) Math.hypot((double) f3, (double) f5);
        if (((double) hypot) < 1.0E-7d) {
            return 2143289344;
        }
        f -= f4;
        f2 -= f6;
        if (((float) Math.hypot((double) f, (double) f2)) == 0.0f) {
            return 0.0f;
        }
        f4 = (f * f3) + (f2 * f5);
        if (i == 0) {
            return f4 / hypot;
        }
        if (i == 1) {
            return (float) Math.sqrt((double) ((hypot * hypot) - (f4 * f4)));
        }
        if (i == 2) {
            return f / f3;
        }
        if (i == 3) {
            return f2 / f3;
        }
        if (i != 4) {
            return i != 5 ? 0.0f : f2 / f5;
        } else {
            return f / f5;
        }
    }

    private void insertKey(MotionPaths motionPaths) {
        int binarySearch = Collections.binarySearch(this.mMotionPaths, motionPaths);
        if (binarySearch == 0) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(" KeyPath positon \"");
            stringBuilder.append(motionPaths.position);
            stringBuilder.append("\" outside of range");
            Log.e(TAG, stringBuilder.toString());
        }
        this.mMotionPaths.add((-binarySearch) - 1, motionPaths);
    }

    void addKeys(ArrayList<Key> arrayList) {
        this.mKeyList.addAll(arrayList);
    }

    void addKey(Key key) {
        this.mKeyList.add(key);
    }

    public void setPathMotionArc(int i) {
        this.mPathMotionArc = i;
    }

    public void setup(int i, int i2, float f, long j) {
        ArrayList arrayList;
        int i3;
        Key key;
        Iterator it;
        Iterator it2;
        Class cls = double.class;
        HashSet hashSet = new HashSet();
        hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        HashSet hashSet3 = new HashSet();
        HashMap hashMap = new HashMap();
        int i4 = this.mPathMotionArc;
        if (i4 != Key.UNSET) {
            r0.mStartMotionPath.mPathMotionArc = i4;
        }
        r0.mStartPoint.different(r0.mEndPoint, hashSet2);
        ArrayList arrayList2 = r0.mKeyList;
        if (arrayList2 != null) {
            Iterator it3 = arrayList2.iterator();
            arrayList = null;
            while (it3.hasNext()) {
                Key key2 = (Key) it3.next();
                if (key2 instanceof KeyPosition) {
                    KeyPosition keyPosition = (KeyPosition) key2;
                    insertKey(new MotionPaths(i, i2, keyPosition, r0.mStartMotionPath, r0.mEndMotionPath));
                    i3 = keyPosition.mCurveFit;
                    if (i3 != Key.UNSET) {
                        r0.mCurveFitType = i3;
                    }
                } else if (key2 instanceof KeyCycle) {
                    key2.getAttributeNames(hashSet3);
                } else if (key2 instanceof KeyTimeCycle) {
                    key2.getAttributeNames(hashSet);
                } else if (key2 instanceof KeyTrigger) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add((KeyTrigger) key2);
                } else {
                    key2.setInterpolation(hashMap);
                    key2.getAttributeNames(hashSet2);
                }
            }
        } else {
            arrayList = null;
        }
        if (arrayList != null) {
            r0.mKeyTriggers = (KeyTrigger[]) arrayList.toArray(new KeyTrigger[0]);
        }
        String str = ",";
        String str2 = "CUSTOM,";
        int i5 = 1;
        if (!hashSet2.isEmpty()) {
            r0.mAttributesMap = new HashMap();
            Iterator it4 = hashSet2.iterator();
            while (it4.hasNext()) {
                SplineSet makeCustomSpline;
                String str3 = (String) it4.next();
                if (str3.startsWith(str2)) {
                    SparseArray sparseArray = new SparseArray();
                    Object obj = str3.split(str)[i5];
                    Iterator it5 = r0.mKeyList.iterator();
                    while (it5.hasNext()) {
                        key = (Key) it5.next();
                        HashMap hashMap2 = key.mCustomConstraints;
                        if (hashMap2 != null) {
                            ConstraintAttribute constraintAttribute = (ConstraintAttribute) hashMap2.get(obj);
                            if (constraintAttribute != null) {
                                sparseArray.append(key.mFramePosition, constraintAttribute);
                            }
                        }
                    }
                    makeCustomSpline = SplineSet.makeCustomSpline(str3, sparseArray);
                } else {
                    makeCustomSpline = SplineSet.makeSpline(str3);
                }
                if (makeCustomSpline != null) {
                    makeCustomSpline.setType(str3);
                    r0.mAttributesMap.put(str3, makeCustomSpline);
                }
                i5 = 1;
            }
            ArrayList arrayList3 = r0.mKeyList;
            if (arrayList3 != null) {
                it = arrayList3.iterator();
                while (it.hasNext()) {
                    Key key3 = (Key) it.next();
                    if (key3 instanceof KeyAttributes) {
                        key3.addValues(r0.mAttributesMap);
                    }
                }
            }
            r0.mStartPoint.addValues(r0.mAttributesMap, 0);
            r0.mEndPoint.addValues(r0.mAttributesMap, 100);
            for (String str4 : r0.mAttributesMap.keySet()) {
                ((SplineSet) r0.mAttributesMap.get(str4)).setup(hashMap.containsKey(str4) ? ((Integer) hashMap.get(str4)).intValue() : 0);
            }
        }
        if (!hashSet.isEmpty()) {
            String str5;
            if (r0.mTimeCycleAttributesMap == null) {
                r0.mTimeCycleAttributesMap = new HashMap();
            }
            it2 = hashSet.iterator();
            while (it2.hasNext()) {
                str5 = (String) it2.next();
                if (!r0.mTimeCycleAttributesMap.containsKey(str5)) {
                    TimeCycleSplineSet makeCustomSpline2;
                    if (str5.startsWith(str2)) {
                        SparseArray sparseArray2 = new SparseArray();
                        Object obj2 = str5.split(str)[1];
                        Iterator it6 = r0.mKeyList.iterator();
                        while (it6.hasNext()) {
                            Key key4 = (Key) it6.next();
                            HashMap hashMap3 = key4.mCustomConstraints;
                            if (hashMap3 != null) {
                                ConstraintAttribute constraintAttribute2 = (ConstraintAttribute) hashMap3.get(obj2);
                                if (constraintAttribute2 != null) {
                                    sparseArray2.append(key4.mFramePosition, constraintAttribute2);
                                }
                            }
                        }
                        makeCustomSpline2 = TimeCycleSplineSet.makeCustomSpline(str5, sparseArray2);
                        long j2 = j;
                    } else {
                        makeCustomSpline2 = TimeCycleSplineSet.makeSpline(str5, j);
                    }
                    if (makeCustomSpline2 != null) {
                        makeCustomSpline2.setType(str5);
                        r0.mTimeCycleAttributesMap.put(str5, makeCustomSpline2);
                    }
                }
            }
            ArrayList arrayList4 = r0.mKeyList;
            if (arrayList4 != null) {
                it2 = arrayList4.iterator();
                while (it2.hasNext()) {
                    key = (Key) it2.next();
                    if (key instanceof KeyTimeCycle) {
                        ((KeyTimeCycle) key).addTimeValues(r0.mTimeCycleAttributesMap);
                    }
                }
            }
            for (String str52 : r0.mTimeCycleAttributesMap.keySet()) {
                ((TimeCycleSplineSet) r0.mTimeCycleAttributesMap.get(str52)).setup(hashMap.containsKey(str52) ? ((Integer) hashMap.get(str52)).intValue() : 0);
            }
        }
        MotionPaths[] motionPathsArr = new MotionPaths[(r0.mMotionPaths.size() + 2)];
        motionPathsArr[0] = r0.mStartMotionPath;
        motionPathsArr[motionPathsArr.length - 1] = r0.mEndMotionPath;
        if (r0.mMotionPaths.size() > 0 && r0.mCurveFitType == -1) {
            r0.mCurveFitType = 0;
        }
        it = r0.mMotionPaths.iterator();
        int i6 = 1;
        while (it.hasNext()) {
            i5 = i6 + 1;
            motionPathsArr[i6] = (MotionPaths) it.next();
            i6 = i5;
        }
        HashSet hashSet4 = new HashSet();
        for (String str6 : r0.mEndMotionPath.attributes.keySet()) {
            if (r0.mStartMotionPath.attributes.containsKey(str6)) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(str2);
                stringBuilder.append(str6);
                if (!hashSet2.contains(stringBuilder.toString())) {
                    hashSet4.add(str6);
                }
            }
        }
        r0.mAttributeNames = (String[]) hashSet4.toArray(new String[0]);
        r0.mAttributeInterpCount = new int[r0.mAttributeNames.length];
        int i7 = 0;
        while (true) {
            String[] strArr = r0.mAttributeNames;
            if (i7 >= strArr.length) {
                break;
            }
            Object obj3 = strArr[i7];
            r0.mAttributeInterpCount[i7] = 0;
            for (i3 = 0; i3 < motionPathsArr.length; i3++) {
                if (motionPathsArr[i3].attributes.containsKey(obj3)) {
                    int[] iArr = r0.mAttributeInterpCount;
                    iArr[i7] = iArr[i7] + ((ConstraintAttribute) motionPathsArr[i3].attributes.get(obj3)).noOfInterpValues();
                    break;
                }
            }
            i7++;
        }
        boolean z = motionPathsArr[0].mPathMotionArc != Key.UNSET;
        boolean[] zArr = new boolean[(18 + r0.mAttributeNames.length)];
        for (i6 = 1; i6 < motionPathsArr.length; i6++) {
            motionPathsArr[i6].different(motionPathsArr[i6 - 1], zArr, r0.mAttributeNames, z);
        }
        i6 = 0;
        for (i7 = 1; i7 < zArr.length; i7++) {
            if (zArr[i7]) {
                i6++;
            }
        }
        r0.mInterpolateVariables = new int[i6];
        int[] iArr2 = r0.mInterpolateVariables;
        r0.mInterpolateData = new double[iArr2.length];
        r0.mInterpolateVelocity = new double[iArr2.length];
        i6 = 0;
        for (i7 = 1; i7 < zArr.length; i7++) {
            if (zArr[i7]) {
                int i8 = i6 + 1;
                r0.mInterpolateVariables[i6] = i7;
                i6 = i8;
            }
        }
        double[][] dArr = (double[][]) Array.newInstance(cls, new int[]{motionPathsArr.length, r0.mInterpolateVariables.length});
        double[] dArr2 = new double[motionPathsArr.length];
        for (i6 = 0; i6 < motionPathsArr.length; i6++) {
            motionPathsArr[i6].fillStandard(dArr[i6], r0.mInterpolateVariables);
            dArr2[i6] = (double) motionPathsArr[i6].time;
        }
        i6 = 0;
        while (true) {
            int[] iArr3 = r0.mInterpolateVariables;
            if (i6 >= iArr3.length) {
                break;
            }
            if (iArr3[i6] < MotionPaths.names.length) {
                StringBuilder stringBuilder2 = new StringBuilder();
                stringBuilder2.append(MotionPaths.names[r0.mInterpolateVariables[i6]]);
                stringBuilder2.append(" [");
                str2 = stringBuilder2.toString();
                for (i3 = 0; i3 < motionPathsArr.length; i3++) {
                    StringBuilder stringBuilder3 = new StringBuilder();
                    stringBuilder3.append(str2);
                    stringBuilder3.append(dArr[i3][i6]);
                    str2 = stringBuilder3.toString();
                }
            }
            i6++;
        }
        r0.mSpline = new CurveFit[(r0.mAttributeNames.length + 1)];
        i6 = 0;
        while (true) {
            String[] strArr2 = r0.mAttributeNames;
            if (i6 >= strArr2.length) {
                break;
            }
            str = strArr2[i6];
            double[] dArr3 = null;
            int i9 = 0;
            Object[] objArr = null;
            for (i8 = 0; i8 < motionPathsArr.length; i8++) {
                if (motionPathsArr[i8].hasCustomData(str)) {
                    if (objArr == null) {
                        dArr3 = new double[motionPathsArr.length];
                        objArr = (double[][]) Array.newInstance(cls, new int[]{motionPathsArr.length, motionPathsArr[i8].getCustomDataCount(str)});
                    }
                    dArr3[i9] = (double) motionPathsArr[i8].time;
                    motionPathsArr[i8].getCustomData(str, objArr[i9], 0);
                    i9++;
                }
            }
            i6++;
            r0.mSpline[i6] = CurveFit.get(r0.mCurveFitType, Arrays.copyOf(dArr3, i9), (double[][]) Arrays.copyOf(objArr, i9));
        }
        r0.mSpline[0] = CurveFit.get(r0.mCurveFitType, dArr2, dArr);
        if (motionPathsArr[0].mPathMotionArc != Key.UNSET) {
            i7 = motionPathsArr.length;
            int[] iArr4 = new int[i7];
            double[] dArr4 = new double[i7];
            double[][] dArr5 = (double[][]) Array.newInstance(cls, new int[]{i7, 2});
            for (int i10 = 0; i10 < i7; i10++) {
                iArr4[i10] = motionPathsArr[i10].mPathMotionArc;
                dArr4[i10] = (double) motionPathsArr[i10].time;
                dArr5[i10][0] = (double) motionPathsArr[i10].x;
                dArr5[i10][1] = (double) motionPathsArr[i10].y;
            }
            r0.mArcSpline = CurveFit.getArc(iArr4, dArr4, dArr5);
        }
        float f2 = Float.NaN;
        r0.mCycleMap = new HashMap();
        if (r0.mKeyList != null) {
            it2 = hashSet3.iterator();
            while (it2.hasNext()) {
                String str7 = (String) it2.next();
                KeyCycleOscillator makeSpline = KeyCycleOscillator.makeSpline(str7);
                if (makeSpline != null) {
                    if (makeSpline.variesByPath() && Float.isNaN(f2)) {
                        f2 = getPreCycleDistance();
                    }
                    makeSpline.setType(str7);
                    r0.mCycleMap.put(str7, makeSpline);
                }
            }
            it2 = r0.mKeyList.iterator();
            while (it2.hasNext()) {
                Key key5 = (Key) it2.next();
                if (key5 instanceof KeyCycle) {
                    ((KeyCycle) key5).addCycleValues(r0.mCycleMap);
                }
            }
            for (KeyCycleOscillator upVar : r0.mCycleMap.values()) {
                upVar.setup(f2);
            }
        }
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(" start: x: ");
        stringBuilder.append(this.mStartMotionPath.x);
        String str = " y: ";
        stringBuilder.append(str);
        stringBuilder.append(this.mStartMotionPath.y);
        stringBuilder.append(" end: x: ");
        stringBuilder.append(this.mEndMotionPath.x);
        stringBuilder.append(str);
        stringBuilder.append(this.mEndMotionPath.y);
        return stringBuilder.toString();
    }

    private void readView(MotionPaths motionPaths) {
        motionPaths.setBounds((float) ((int) this.mView.getX()), (float) ((int) this.mView.getY()), (float) this.mView.getWidth(), (float) this.mView.getHeight());
    }

    public void setView(View view) {
        this.mView = view;
        this.mId = view.getId();
        view = view.getLayoutParams();
        if (view instanceof LayoutParams) {
            this.mConstraintTag = ((LayoutParams) view).getConstraintTag();
        }
    }

    void setStartCurrentState(View view) {
        MotionPaths motionPaths = this.mStartMotionPath;
        motionPaths.time = 0.0f;
        motionPaths.position = 0.0f;
        motionPaths.setBounds(view.getX(), view.getY(), (float) view.getWidth(), (float) view.getHeight());
        this.mStartPoint.setState(view);
    }

    void setStartState(ConstraintWidget constraintWidget, ConstraintSet constraintSet) {
        MotionPaths motionPaths = this.mStartMotionPath;
        motionPaths.time = 0.0f;
        motionPaths.position = 0.0f;
        readView(motionPaths);
        this.mStartMotionPath.setBounds((float) constraintWidget.getX(), (float) constraintWidget.getY(), (float) constraintWidget.getWidth(), (float) constraintWidget.getHeight());
        Constraint parameters = constraintSet.getParameters(this.mId);
        this.mStartMotionPath.applyParameters(parameters);
        this.mMotionStagger = parameters.motion.mMotionStagger;
        this.mStartPoint.setState(constraintWidget, constraintSet, this.mId);
    }

    void setEndState(ConstraintWidget constraintWidget, ConstraintSet constraintSet) {
        MotionPaths motionPaths = this.mEndMotionPath;
        motionPaths.time = 1.0f;
        motionPaths.position = 1.0f;
        readView(motionPaths);
        this.mEndMotionPath.setBounds((float) constraintWidget.getX(), (float) constraintWidget.getY(), (float) constraintWidget.getWidth(), (float) constraintWidget.getHeight());
        this.mEndMotionPath.applyParameters(constraintSet.getParameters(this.mId));
        this.mEndPoint.setState(constraintWidget, constraintSet, this.mId);
    }

    private float getAdjustedPosition(float f, float[] fArr) {
        float f2 = 0.0f;
        float f3 = 1.0f;
        if (fArr != null) {
            fArr[0] = 1.0f;
        } else if (((double) this.mStaggerScale) != 1.0d) {
            if (f < this.mStaggerOffset) {
                f = 0.0f;
            }
            float f4 = this.mStaggerOffset;
            if (f > f4 && ((double) f) < 1.0d) {
                f = (f - f4) * this.mStaggerScale;
            }
        }
        Easing easing = this.mStartMotionPath.mKeyFrameEasing;
        float f5 = Float.NaN;
        Iterator it = this.mMotionPaths.iterator();
        while (it.hasNext()) {
            MotionPaths motionPaths = (MotionPaths) it.next();
            Easing easing2 = motionPaths.mKeyFrameEasing;
            if (easing2 != null) {
                float f6 = motionPaths.time;
                if (f6 < f) {
                    easing = easing2;
                    f2 = f6;
                } else if (Float.isNaN(f5)) {
                    f5 = motionPaths.time;
                }
            }
        }
        if (easing != null) {
            if (!Float.isNaN(f5)) {
                f3 = f5;
            }
            f3 -= f2;
            double d = (double) ((f - f2) / f3);
            f = (((float) easing.get(d)) * f3) + f2;
            if (fArr != null) {
                fArr[0] = (float) easing.getDiff(d);
            }
        }
        return f;
    }

    boolean interpolate(View view, float f, long j, KeyCache keyCache) {
        PathRotate pathRotate;
        int i;
        boolean z;
        double[] dArr;
        HashMap hashMap;
        View view2 = view;
        float adjustedPosition = getAdjustedPosition(f, null);
        HashMap hashMap2 = this.mAttributesMap;
        if (hashMap2 != null) {
            for (SplineSet property : hashMap2.values()) {
                property.setProperty(view2, adjustedPosition);
            }
        }
        hashMap2 = r0.mTimeCycleAttributesMap;
        if (hashMap2 != null) {
            pathRotate = null;
            i = 0;
            for (TimeCycleSplineSet timeCycleSplineSet : hashMap2.values()) {
                if (timeCycleSplineSet instanceof PathRotate) {
                    pathRotate = (PathRotate) timeCycleSplineSet;
                } else {
                    i |= timeCycleSplineSet.setProperty(view, adjustedPosition, j, keyCache);
                }
            }
            z = i;
        } else {
            pathRotate = null;
            z = false;
        }
        CurveFit[] curveFitArr = r0.mSpline;
        if (curveFitArr != null) {
            double d;
            double d2 = (double) adjustedPosition;
            curveFitArr[0].getPos(d2, r0.mInterpolateData);
            r0.mSpline[0].getSlope(d2, r0.mInterpolateVelocity);
            CurveFit curveFit = r0.mArcSpline;
            if (curveFit != null) {
                dArr = r0.mInterpolateData;
                if (dArr.length > 0) {
                    curveFit.getPos(d2, dArr);
                    r0.mArcSpline.getSlope(d2, r0.mInterpolateVelocity);
                }
            }
            r0.mStartMotionPath.setView(view, r0.mInterpolateVariables, r0.mInterpolateData, r0.mInterpolateVelocity, null);
            hashMap = r0.mAttributesMap;
            if (hashMap != null) {
                for (SplineSet splineSet : hashMap.values()) {
                    if (splineSet instanceof PathRotate) {
                        PathRotate pathRotate2 = (PathRotate) splineSet;
                        dArr = r0.mInterpolateVelocity;
                        d = d2;
                        pathRotate2.setPathRotate(view, adjustedPosition, dArr[0], dArr[1]);
                    } else {
                        d = d2;
                    }
                    d2 = d;
                }
            }
            d = d2;
            if (pathRotate != null) {
                double[] dArr2 = r0.mInterpolateVelocity;
                z = pathRotate.setPathRotate(view, keyCache, adjustedPosition, j, dArr2[0], dArr2[1]) | z;
            }
            int i2 = 1;
            while (true) {
                CurveFit[] curveFitArr2 = r0.mSpline;
                if (i2 >= curveFitArr2.length) {
                    break;
                }
                curveFitArr2[i2].getPos(d, r0.mValuesBuff);
                ((ConstraintAttribute) r0.mStartMotionPath.attributes.get(r0.mAttributeNames[i2 - 1])).setInterpolatedValue(view2, r0.mValuesBuff);
                i2++;
            }
            MotionConstrainedPoint motionConstrainedPoint = r0.mStartPoint;
            if (motionConstrainedPoint.mVisibilityMode == 0) {
                if (adjustedPosition <= 0.0f) {
                    view2.setVisibility(motionConstrainedPoint.visibility);
                } else if (adjustedPosition >= 1.0f) {
                    view2.setVisibility(r0.mEndPoint.visibility);
                } else if (r0.mEndPoint.visibility != motionConstrainedPoint.visibility) {
                    view2.setVisibility(0);
                }
            }
            if (r0.mKeyTriggers != null) {
                i2 = 0;
                while (true) {
                    KeyTrigger[] keyTriggerArr = r0.mKeyTriggers;
                    if (i2 >= keyTriggerArr.length) {
                        break;
                    }
                    keyTriggerArr[i2].conditionallyFire(adjustedPosition, view2);
                    i2++;
                }
            }
        } else {
            MotionPaths motionPaths = r0.mStartMotionPath;
            float f2 = motionPaths.x;
            MotionPaths motionPaths2 = r0.mEndMotionPath;
            f2 += (motionPaths2.x - f2) * adjustedPosition;
            float f3 = motionPaths.y;
            f3 += (motionPaths2.y - f3) * adjustedPosition;
            float f4 = motionPaths.width;
            float f5 = motionPaths2.width;
            float f6 = ((f5 - f4) * adjustedPosition) + f4;
            float f7 = motionPaths.height;
            float f8 = motionPaths2.height;
            f2 += 0.5f;
            int i3 = (int) f2;
            f3 += 0.5f;
            int i4 = (int) f3;
            int i5 = (int) (f2 + f6);
            int i6 = (int) (f3 + (((f8 - f7) * adjustedPosition) + f7));
            int i7 = i5 - i3;
            i = i6 - i4;
            if (!(f5 == f4 && f8 == f7)) {
                view2.measure(MeasureSpec.makeMeasureSpec(i7, 1073741824), MeasureSpec.makeMeasureSpec(i, 1073741824));
            }
            view2.layout(i3, i4, i5, i6);
        }
        hashMap = r0.mCycleMap;
        if (hashMap != null) {
            for (KeyCycleOscillator keyCycleOscillator : hashMap.values()) {
                if (keyCycleOscillator instanceof PathRotateSet) {
                    PathRotateSet pathRotateSet = (PathRotateSet) keyCycleOscillator;
                    dArr = r0.mInterpolateVelocity;
                    pathRotateSet.setPathRotate(view, adjustedPosition, dArr[0], dArr[1]);
                } else {
                    keyCycleOscillator.setProperty(view2, adjustedPosition);
                }
            }
        }
        return z;
    }

    void getDpDt(float f, float f2, float f3, float[] fArr) {
        f = getAdjustedPosition(f, this.mVelocity);
        CurveFit[] curveFitArr = this.mSpline;
        int i = 0;
        if (curveFitArr != null) {
            double[] dArr;
            double d = (double) f;
            curveFitArr[0].getSlope(d, this.mInterpolateVelocity);
            this.mSpline[0].getPos(d, this.mInterpolateData);
            f = this.mVelocity[0];
            while (true) {
                dArr = this.mInterpolateVelocity;
                if (i >= dArr.length) {
                    break;
                }
                double d2 = dArr[i];
                double d3 = (double) f;
                Double.isNaN(d3);
                dArr[i] = d2 * d3;
                i++;
            }
            f = this.mArcSpline;
            if (f != null) {
                double[] dArr2 = this.mInterpolateData;
                if (dArr2.length > 0) {
                    f.getPos(d, dArr2);
                    this.mArcSpline.getSlope(d, this.mInterpolateVelocity);
                    this.mStartMotionPath.setDpDt(f2, f3, fArr, this.mInterpolateVariables, this.mInterpolateVelocity, this.mInterpolateData);
                }
                return;
            }
            this.mStartMotionPath.setDpDt(f2, f3, fArr, this.mInterpolateVariables, dArr, this.mInterpolateData);
            return;
        }
        f = this.mEndMotionPath;
        float f4 = f.x;
        MotionPaths motionPaths = this.mStartMotionPath;
        f4 -= motionPaths.x;
        float f5 = f.y - motionPaths.y;
        f = (f.height - motionPaths.height) + f5;
        fArr[0] = (f4 * (1.0f - f2)) + (((f.width - motionPaths.width) + f4) * f2);
        fArr[1] = (f5 * (1.0f - f3)) + (f * f3);
    }

    void getPostLayoutDvDp(float f, int i, int i2, float f2, float f3, float[] fArr) {
        float adjustedPosition = getAdjustedPosition(f, this.mVelocity);
        HashMap hashMap = this.mAttributesMap;
        String str = "translationX";
        KeyCycleOscillator keyCycleOscillator = null;
        SplineSet splineSet = hashMap == null ? null : (SplineSet) hashMap.get(str);
        HashMap hashMap2 = r0.mAttributesMap;
        String str2 = "translationY";
        SplineSet splineSet2 = hashMap2 == null ? null : (SplineSet) hashMap2.get(str2);
        HashMap hashMap3 = r0.mAttributesMap;
        String str3 = "rotation";
        SplineSet splineSet3 = hashMap3 == null ? null : (SplineSet) hashMap3.get(str3);
        HashMap hashMap4 = r0.mAttributesMap;
        String str4 = "scaleX";
        SplineSet splineSet4 = hashMap4 == null ? null : (SplineSet) hashMap4.get(str4);
        HashMap hashMap5 = r0.mAttributesMap;
        String str5 = "scaleY";
        SplineSet splineSet5 = hashMap5 == null ? null : (SplineSet) hashMap5.get(str5);
        HashMap hashMap6 = r0.mCycleMap;
        KeyCycleOscillator keyCycleOscillator2 = hashMap6 == null ? null : (KeyCycleOscillator) hashMap6.get(str);
        hashMap6 = r0.mCycleMap;
        KeyCycleOscillator keyCycleOscillator3 = hashMap6 == null ? null : (KeyCycleOscillator) hashMap6.get(str2);
        hashMap6 = r0.mCycleMap;
        KeyCycleOscillator keyCycleOscillator4 = hashMap6 == null ? null : (KeyCycleOscillator) hashMap6.get(str3);
        hashMap6 = r0.mCycleMap;
        KeyCycleOscillator keyCycleOscillator5 = hashMap6 == null ? null : (KeyCycleOscillator) hashMap6.get(str4);
        hashMap6 = r0.mCycleMap;
        if (hashMap6 != null) {
            keyCycleOscillator = (KeyCycleOscillator) hashMap6.get(str5);
        }
        VelocityMatrix velocityMatrix = new VelocityMatrix();
        velocityMatrix.clear();
        velocityMatrix.setRotationVelocity(splineSet3, adjustedPosition);
        velocityMatrix.setTranslationVelocity(splineSet, splineSet2, adjustedPosition);
        velocityMatrix.setScaleVelocity(splineSet4, splineSet5, adjustedPosition);
        velocityMatrix.setRotationVelocity(keyCycleOscillator4, adjustedPosition);
        velocityMatrix.setTranslationVelocity(keyCycleOscillator2, keyCycleOscillator3, adjustedPosition);
        velocityMatrix.setScaleVelocity(keyCycleOscillator5, keyCycleOscillator, adjustedPosition);
        CurveFit curveFit = r0.mArcSpline;
        if (curveFit != null) {
            double[] dArr = r0.mInterpolateData;
            if (dArr.length > 0) {
                double d = (double) adjustedPosition;
                curveFit.getPos(d, dArr);
                r0.mArcSpline.getSlope(d, r0.mInterpolateVelocity);
                r0.mStartMotionPath.setDpDt(f2, f3, fArr, r0.mInterpolateVariables, r0.mInterpolateVelocity, r0.mInterpolateData);
            }
            velocityMatrix.applyTransform(f2, f3, i, i2, fArr);
            return;
        }
        int i3 = 0;
        if (r0.mSpline != null) {
            d = (double) getAdjustedPosition(adjustedPosition, r0.mVelocity);
            r0.mSpline[0].getSlope(d, r0.mInterpolateVelocity);
            r0.mSpline[0].getPos(d, r0.mInterpolateData);
            adjustedPosition = r0.mVelocity[0];
            while (true) {
                double[] dArr2 = r0.mInterpolateVelocity;
                if (i3 < dArr2.length) {
                    double d2 = dArr2[i3];
                    double d3 = (double) adjustedPosition;
                    Double.isNaN(d3);
                    dArr2[i3] = d2 * d3;
                    i3++;
                } else {
                    float f4 = f2;
                    float f5 = f3;
                    r0.mStartMotionPath.setDpDt(f4, f5, fArr, r0.mInterpolateVariables, dArr2, r0.mInterpolateData);
                    velocityMatrix.applyTransform(f4, f5, i, i2, fArr);
                    return;
                }
            }
        }
        MotionPaths motionPaths = r0.mEndMotionPath;
        float f6 = motionPaths.x;
        MotionPaths motionPaths2 = r0.mStartMotionPath;
        f6 -= motionPaths2.x;
        KeyCycleOscillator keyCycleOscillator6 = keyCycleOscillator;
        float f7 = motionPaths.y - motionPaths2.y;
        KeyCycleOscillator keyCycleOscillator7 = keyCycleOscillator5;
        float f8 = (motionPaths.height - motionPaths2.height) + f7;
        fArr[0] = (f6 * (1.0f - f2)) + (((motionPaths.width - motionPaths2.width) + f6) * f2);
        fArr[1] = (f7 * (1.0f - f3)) + (f8 * f3);
        velocityMatrix.clear();
        velocityMatrix.setRotationVelocity(splineSet3, adjustedPosition);
        velocityMatrix.setTranslationVelocity(splineSet, splineSet2, adjustedPosition);
        velocityMatrix.setScaleVelocity(splineSet4, splineSet5, adjustedPosition);
        velocityMatrix.setRotationVelocity(keyCycleOscillator4, adjustedPosition);
        velocityMatrix.setTranslationVelocity(keyCycleOscillator2, keyCycleOscillator3, adjustedPosition);
        velocityMatrix.setScaleVelocity(keyCycleOscillator7, keyCycleOscillator6, adjustedPosition);
        velocityMatrix.applyTransform(f2, f3, i, i2, fArr);
    }

    public int getDrawPath() {
        int i = this.mStartMotionPath.mDrawPath;
        Iterator it = this.mMotionPaths.iterator();
        while (it.hasNext()) {
            i = Math.max(i, ((MotionPaths) it.next()).mDrawPath);
        }
        return Math.max(i, this.mEndMotionPath.mDrawPath);
    }

    public void setDrawPath(int i) {
        this.mStartMotionPath.mDrawPath = i;
    }

    String name() {
        return this.mView.getContext().getResources().getResourceEntryName(this.mView.getId());
    }

    void positionKeyframe(View view, KeyPositionBase keyPositionBase, float f, float f2, String[] strArr, float[] fArr) {
        RectF rectF = new RectF();
        MotionPaths motionPaths = this.mStartMotionPath;
        rectF.left = motionPaths.x;
        rectF.top = motionPaths.y;
        rectF.right = rectF.left + motionPaths.width;
        rectF.bottom = rectF.top + motionPaths.height;
        RectF rectF2 = new RectF();
        motionPaths = this.mEndMotionPath;
        rectF2.left = motionPaths.x;
        rectF2.top = motionPaths.y;
        rectF2.right = rectF2.left + motionPaths.width;
        rectF2.bottom = rectF2.top + motionPaths.height;
        keyPositionBase.positionAttributes(view, rectF, rectF2, f, f2, strArr, fArr);
    }

    public int getkeyFramePositions(int[] iArr, float[] fArr) {
        Iterator it = this.mKeyList.iterator();
        int i = 0;
        int i2 = 0;
        while (it.hasNext()) {
            Key key = (Key) it.next();
            int i3 = i + 1;
            int i4 = key.mFramePosition;
            iArr[i] = (key.mType * 1000) + i4;
            this.mSpline[0].getPos((double) (((float) i4) / 100.0f), this.mInterpolateData);
            this.mStartMotionPath.getCenter(this.mInterpolateVariables, this.mInterpolateData, fArr, i2);
            i2 += 2;
            i = i3;
        }
        return i;
    }

    public int getKeyFrameInfo(int i, int[] iArr) {
        float[] fArr = new float[2];
        Iterator it = this.mKeyList.iterator();
        int i2 = 0;
        int i3 = 0;
        while (it.hasNext()) {
            Key key = (Key) it.next();
            if (key.mType == i || i != -1) {
                iArr[i3] = 0;
                int i4 = i3 + 1;
                iArr[i4] = key.mType;
                i4++;
                int i5 = key.mFramePosition;
                iArr[i4] = i5;
                this.mSpline[0].getPos((double) (((float) i5) / 100.0f), this.mInterpolateData);
                this.mStartMotionPath.getCenter(this.mInterpolateVariables, this.mInterpolateData, fArr, 0);
                i4++;
                iArr[i4] = Float.floatToIntBits(fArr[0]);
                i4++;
                iArr[i4] = Float.floatToIntBits(fArr[1]);
                if (key instanceof KeyPosition) {
                    KeyPosition keyPosition = (KeyPosition) key;
                    i4++;
                    iArr[i4] = keyPosition.mPositionType;
                    i4++;
                    iArr[i4] = Float.floatToIntBits(keyPosition.mPercentX);
                    i4++;
                    iArr[i4] = Float.floatToIntBits(keyPosition.mPercentY);
                }
                int i6 = i4 + 1;
                iArr[i3] = i6 - i3;
                i2++;
                i3 = i6;
            }
        }
        return i2;
    }
}
