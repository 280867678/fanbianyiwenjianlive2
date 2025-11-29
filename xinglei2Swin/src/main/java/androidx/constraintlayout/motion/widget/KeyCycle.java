package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Build.VERSION;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import androidx.constraintlayout.widget.ConstraintAttribute;
import androidx.constraintlayout.widget.ConstraintAttribute.AttributeType;
import androidx.constraintlayout.widget.R;
import androidx.core.app.NotificationCompat;
import java.util.HashMap;
import java.util.HashSet;

public class KeyCycle extends Key {
    public static final int KEY_TYPE = 4;
    static final String NAME = "KeyCycle";
    private static final String TAG = "KeyCycle";
    private float mAlpha = Float.NaN;
    private int mCurveFit = 0;
    private float mElevation = Float.NaN;
    private float mProgress = Float.NaN;
    private float mRotation = Float.NaN;
    private float mRotationX = Float.NaN;
    private float mRotationY = Float.NaN;
    private float mScaleX = Float.NaN;
    private float mScaleY = Float.NaN;
    private String mTransitionEasing = null;
    private float mTransitionPathRotate = Float.NaN;
    private float mTranslationX = Float.NaN;
    private float mTranslationY = Float.NaN;
    private float mTranslationZ = Float.NaN;
    private float mWaveOffset = 0.0f;
    private float mWavePeriod = Float.NaN;
    private int mWaveShape = -1;
    private int mWaveVariesBy = -1;

    private static class Loader {
        private static final int ANDROID_ALPHA = 9;
        private static final int ANDROID_ELEVATION = 10;
        private static final int ANDROID_ROTATION = 11;
        private static final int ANDROID_ROTATION_X = 12;
        private static final int ANDROID_ROTATION_Y = 13;
        private static final int ANDROID_SCALE_X = 15;
        private static final int ANDROID_SCALE_Y = 16;
        private static final int ANDROID_TRANSLATION_X = 17;
        private static final int ANDROID_TRANSLATION_Y = 18;
        private static final int ANDROID_TRANSLATION_Z = 19;
        private static final int CURVE_FIT = 4;
        private static final int FRAME_POSITION = 2;
        private static final int PROGRESS = 20;
        private static final int TARGET_ID = 1;
        private static final int TRANSITION_EASING = 3;
        private static final int TRANSITION_PATH_ROTATE = 14;
        private static final int WAVE_OFFSET = 7;
        private static final int WAVE_PERIOD = 6;
        private static final int WAVE_SHAPE = 5;
        private static final int WAVE_VARIES_BY = 8;
        private static SparseIntArray mAttrMap = new SparseIntArray();

        private Loader() {
        }

        static {
            mAttrMap.append(R.styleable.KeyCycle_motionTarget, 1);
            mAttrMap.append(R.styleable.KeyCycle_framePosition, 2);
            mAttrMap.append(R.styleable.KeyCycle_transitionEasing, 3);
            mAttrMap.append(R.styleable.KeyCycle_curveFit, 4);
            mAttrMap.append(R.styleable.KeyCycle_waveShape, 5);
            mAttrMap.append(R.styleable.KeyCycle_wavePeriod, 6);
            mAttrMap.append(R.styleable.KeyCycle_waveOffset, 7);
            mAttrMap.append(R.styleable.KeyCycle_waveVariesBy, 8);
            mAttrMap.append(R.styleable.KeyCycle_android_alpha, 9);
            mAttrMap.append(R.styleable.KeyCycle_android_elevation, 10);
            mAttrMap.append(R.styleable.KeyCycle_android_rotation, 11);
            mAttrMap.append(R.styleable.KeyCycle_android_rotationX, 12);
            mAttrMap.append(R.styleable.KeyCycle_android_rotationY, 13);
            mAttrMap.append(R.styleable.KeyCycle_transitionPathRotate, 14);
            mAttrMap.append(R.styleable.KeyCycle_android_scaleX, 15);
            mAttrMap.append(R.styleable.KeyCycle_android_scaleY, 16);
            mAttrMap.append(R.styleable.KeyCycle_android_translationX, 17);
            mAttrMap.append(R.styleable.KeyCycle_android_translationY, 18);
            mAttrMap.append(R.styleable.KeyCycle_android_translationZ, 19);
            mAttrMap.append(R.styleable.KeyCycle_motionProgress, 20);
        }

        private static void read(KeyCycle keyCycle, TypedArray typedArray) {
            int indexCount = typedArray.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = typedArray.getIndex(i);
                switch (mAttrMap.get(index)) {
                    case 1:
                        if (!MotionLayout.IS_IN_EDIT_MODE) {
                            if (typedArray.peekValue(index).type != 3) {
                                keyCycle.mTargetId = typedArray.getResourceId(index, keyCycle.mTargetId);
                                break;
                            } else {
                                keyCycle.mTargetString = typedArray.getString(index);
                                break;
                            }
                        }
                        keyCycle.mTargetId = typedArray.getResourceId(index, keyCycle.mTargetId);
                        if (keyCycle.mTargetId != -1) {
                            break;
                        }
                        keyCycle.mTargetString = typedArray.getString(index);
                        break;
                    case 2:
                        keyCycle.mFramePosition = typedArray.getInt(index, keyCycle.mFramePosition);
                        break;
                    case 3:
                        keyCycle.mTransitionEasing = typedArray.getString(index);
                        break;
                    case 4:
                        keyCycle.mCurveFit = typedArray.getInteger(index, keyCycle.mCurveFit);
                        break;
                    case 5:
                        keyCycle.mWaveShape = typedArray.getInt(index, keyCycle.mWaveShape);
                        break;
                    case 6:
                        keyCycle.mWavePeriod = typedArray.getFloat(index, keyCycle.mWavePeriod);
                        break;
                    case 7:
                        if (typedArray.peekValue(index).type != 5) {
                            keyCycle.mWaveOffset = typedArray.getFloat(index, keyCycle.mWaveOffset);
                            break;
                        } else {
                            keyCycle.mWaveOffset = typedArray.getDimension(index, keyCycle.mWaveOffset);
                            break;
                        }
                    case 8:
                        keyCycle.mWaveVariesBy = typedArray.getInt(index, keyCycle.mWaveVariesBy);
                        break;
                    case 9:
                        keyCycle.mAlpha = typedArray.getFloat(index, keyCycle.mAlpha);
                        break;
                    case 10:
                        keyCycle.mElevation = typedArray.getDimension(index, keyCycle.mElevation);
                        break;
                    case 11:
                        keyCycle.mRotation = typedArray.getFloat(index, keyCycle.mRotation);
                        break;
                    case 12:
                        keyCycle.mRotationX = typedArray.getFloat(index, keyCycle.mRotationX);
                        break;
                    case 13:
                        keyCycle.mRotationY = typedArray.getFloat(index, keyCycle.mRotationY);
                        break;
                    case 14:
                        keyCycle.mTransitionPathRotate = typedArray.getFloat(index, keyCycle.mTransitionPathRotate);
                        break;
                    case 15:
                        keyCycle.mScaleX = typedArray.getFloat(index, keyCycle.mScaleX);
                        break;
                    case 16:
                        keyCycle.mScaleY = typedArray.getFloat(index, keyCycle.mScaleY);
                        break;
                    case 17:
                        keyCycle.mTranslationX = typedArray.getDimension(index, keyCycle.mTranslationX);
                        break;
                    case 18:
                        keyCycle.mTranslationY = typedArray.getDimension(index, keyCycle.mTranslationY);
                        break;
                    case 19:
                        if (VERSION.SDK_INT < 21) {
                            break;
                        }
                        keyCycle.mTranslationZ = typedArray.getDimension(index, keyCycle.mTranslationZ);
                        break;
                    case 20:
                        keyCycle.mProgress = typedArray.getFloat(index, keyCycle.mProgress);
                        break;
                    default:
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append("unused attribute 0x");
                        stringBuilder.append(Integer.toHexString(index));
                        stringBuilder.append("   ");
                        stringBuilder.append(mAttrMap.get(index));
                        Log.e("KeyCycle", stringBuilder.toString());
                        break;
                }
            }
        }
    }

    public void load(Context context, AttributeSet attributeSet) {
        Loader.read(this, context.obtainStyledAttributes(attributeSet, R.styleable.KeyCycle));
    }

    public void getAttributeNames(HashSet<String> hashSet) {
        if (!Float.isNaN(this.mAlpha)) {
            hashSet.add("alpha");
        }
        if (!Float.isNaN(this.mElevation)) {
            hashSet.add("elevation");
        }
        if (!Float.isNaN(this.mRotation)) {
            hashSet.add("rotation");
        }
        if (!Float.isNaN(this.mRotationX)) {
            hashSet.add("rotationX");
        }
        if (!Float.isNaN(this.mRotationY)) {
            hashSet.add("rotationY");
        }
        if (!Float.isNaN(this.mScaleX)) {
            hashSet.add("scaleX");
        }
        if (!Float.isNaN(this.mScaleY)) {
            hashSet.add("scaleY");
        }
        if (!Float.isNaN(this.mTransitionPathRotate)) {
            hashSet.add("transitionPathRotate");
        }
        if (!Float.isNaN(this.mTranslationX)) {
            hashSet.add("translationX");
        }
        if (!Float.isNaN(this.mTranslationY)) {
            hashSet.add("translationY");
        }
        if (!Float.isNaN(this.mTranslationZ)) {
            hashSet.add("translationZ");
        }
        if (this.mCustomConstraints.size() > 0) {
            for (String str : this.mCustomConstraints.keySet()) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("CUSTOM,");
                stringBuilder.append(str);
                hashSet.add(stringBuilder.toString());
            }
        }
    }

    public void addCycleValues(HashMap<String, KeyCycleOscillator> hashMap) {
        Key key = this;
        HashMap<String, KeyCycleOscillator> hashMap2 = hashMap;
        for (String str : hashMap.keySet()) {
            if (str.startsWith("CUSTOM")) {
                ConstraintAttribute constraintAttribute = (ConstraintAttribute) key.mCustomConstraints.get(str.substring(7));
                if (constraintAttribute != null && constraintAttribute.getType() == AttributeType.FLOAT_TYPE) {
                    ((KeyCycleOscillator) hashMap2.get(str)).setPoint(key.mFramePosition, key.mWaveShape, key.mWaveVariesBy, key.mWavePeriod, key.mWaveOffset, constraintAttribute.getValueToInterpolate(), constraintAttribute);
                }
            }
            float value = getValue(str);
            if (!Float.isNaN(value)) {
                ((KeyCycleOscillator) hashMap2.get(str)).setPoint(key.mFramePosition, key.mWaveShape, key.mWaveVariesBy, key.mWavePeriod, key.mWaveOffset, value);
            }
        }
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public float getValue(java.lang.String r3) {
        /*
        r2 = this;
        r0 = r3.hashCode();
        switch(r0) {
            case -1249320806: goto L_0x008a;
            case -1249320805: goto L_0x0080;
            case -1225497657: goto L_0x0075;
            case -1225497656: goto L_0x006a;
            case -1225497655: goto L_0x005f;
            case -1001078227: goto L_0x0054;
            case -908189618: goto L_0x004a;
            case -908189617: goto L_0x0040;
            case -40300674: goto L_0x0036;
            case -4379043: goto L_0x002c;
            case 37232917: goto L_0x0021;
            case 92909918: goto L_0x0016;
            case 156108012: goto L_0x0009;
            default: goto L_0x0007;
        };
    L_0x0007:
        goto L_0x0094;
    L_0x0009:
        r0 = "waveOffset";
        r0 = r3.equals(r0);
        if (r0 == 0) goto L_0x0094;
    L_0x0012:
        r0 = 11;
        goto L_0x0095;
    L_0x0016:
        r0 = "alpha";
        r0 = r3.equals(r0);
        if (r0 == 0) goto L_0x0094;
    L_0x001e:
        r0 = 0;
        goto L_0x0095;
    L_0x0021:
        r0 = "transitionPathRotate";
        r0 = r3.equals(r0);
        if (r0 == 0) goto L_0x0094;
    L_0x0029:
        r0 = 5;
        goto L_0x0095;
    L_0x002c:
        r0 = "elevation";
        r0 = r3.equals(r0);
        if (r0 == 0) goto L_0x0094;
    L_0x0034:
        r0 = 1;
        goto L_0x0095;
    L_0x0036:
        r0 = "rotation";
        r0 = r3.equals(r0);
        if (r0 == 0) goto L_0x0094;
    L_0x003e:
        r0 = 2;
        goto L_0x0095;
    L_0x0040:
        r0 = "scaleY";
        r0 = r3.equals(r0);
        if (r0 == 0) goto L_0x0094;
    L_0x0048:
        r0 = 7;
        goto L_0x0095;
    L_0x004a:
        r0 = "scaleX";
        r0 = r3.equals(r0);
        if (r0 == 0) goto L_0x0094;
    L_0x0052:
        r0 = 6;
        goto L_0x0095;
    L_0x0054:
        r0 = "progress";
        r0 = r3.equals(r0);
        if (r0 == 0) goto L_0x0094;
    L_0x005c:
        r0 = 12;
        goto L_0x0095;
    L_0x005f:
        r0 = "translationZ";
        r0 = r3.equals(r0);
        if (r0 == 0) goto L_0x0094;
    L_0x0067:
        r0 = 10;
        goto L_0x0095;
    L_0x006a:
        r0 = "translationY";
        r0 = r3.equals(r0);
        if (r0 == 0) goto L_0x0094;
    L_0x0072:
        r0 = 9;
        goto L_0x0095;
    L_0x0075:
        r0 = "translationX";
        r0 = r3.equals(r0);
        if (r0 == 0) goto L_0x0094;
    L_0x007d:
        r0 = 8;
        goto L_0x0095;
    L_0x0080:
        r0 = "rotationY";
        r0 = r3.equals(r0);
        if (r0 == 0) goto L_0x0094;
    L_0x0088:
        r0 = 4;
        goto L_0x0095;
    L_0x008a:
        r0 = "rotationX";
        r0 = r3.equals(r0);
        if (r0 == 0) goto L_0x0094;
    L_0x0092:
        r0 = 3;
        goto L_0x0095;
    L_0x0094:
        r0 = -1;
    L_0x0095:
        switch(r0) {
            case 0: goto L_0x00d5;
            case 1: goto L_0x00d2;
            case 2: goto L_0x00cf;
            case 3: goto L_0x00cc;
            case 4: goto L_0x00c9;
            case 5: goto L_0x00c6;
            case 6: goto L_0x00c3;
            case 7: goto L_0x00c0;
            case 8: goto L_0x00bd;
            case 9: goto L_0x00ba;
            case 10: goto L_0x00b7;
            case 11: goto L_0x00b4;
            case 12: goto L_0x00b1;
            default: goto L_0x0098;
        };
    L_0x0098:
        r0 = new java.lang.StringBuilder;
        r0.<init>();
        r1 = "  UNKNOWN  ";
        r0.append(r1);
        r0.append(r3);
        r3 = r0.toString();
        r0 = "WARNING! KeyCycle";
        android.util.Log.v(r0, r3);
        r3 = 2143289344; // 0x7fc00000 float:NaN double:1.058925634E-314;
        return r3;
    L_0x00b1:
        r3 = r2.mProgress;
        return r3;
    L_0x00b4:
        r3 = r2.mWaveOffset;
        return r3;
    L_0x00b7:
        r3 = r2.mTranslationZ;
        return r3;
    L_0x00ba:
        r3 = r2.mTranslationY;
        return r3;
    L_0x00bd:
        r3 = r2.mTranslationX;
        return r3;
    L_0x00c0:
        r3 = r2.mScaleY;
        return r3;
    L_0x00c3:
        r3 = r2.mScaleX;
        return r3;
    L_0x00c6:
        r3 = r2.mTransitionPathRotate;
        return r3;
    L_0x00c9:
        r3 = r2.mRotationY;
        return r3;
    L_0x00cc:
        r3 = r2.mRotationX;
        return r3;
    L_0x00cf:
        r3 = r2.mRotation;
        return r3;
    L_0x00d2:
        r3 = r2.mElevation;
        return r3;
    L_0x00d5:
        r3 = r2.mAlpha;
        return r3;
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.KeyCycle.getValue(java.lang.String):float");
    }

    public void addValues(HashMap<String, SplineSet> hashMap) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("add ");
        stringBuilder.append(hashMap.size());
        stringBuilder.append(" values");
        Debug.logStack("KeyCycle", stringBuilder.toString(), 2);
        for (String str : hashMap.keySet()) {
            SplineSet splineSet = (SplineSet) hashMap.get(str);
            Object obj = -1;
            switch (str.hashCode()) {
                case -1249320806:
                    if (str.equals("rotationX")) {
                        obj = 3;
                        break;
                    }
                    break;
                case -1249320805:
                    if (str.equals("rotationY")) {
                        obj = 4;
                        break;
                    }
                    break;
                case -1225497657:
                    if (str.equals("translationX")) {
                        obj = 8;
                        break;
                    }
                    break;
                case -1225497656:
                    if (str.equals("translationY")) {
                        obj = 9;
                        break;
                    }
                    break;
                case -1225497655:
                    if (str.equals("translationZ")) {
                        obj = 10;
                        break;
                    }
                    break;
                case -1001078227:
                    if (str.equals(NotificationCompat.CATEGORY_PROGRESS)) {
                        obj = 12;
                        break;
                    }
                    break;
                case -908189618:
                    if (str.equals("scaleX")) {
                        obj = 6;
                        break;
                    }
                    break;
                case -908189617:
                    if (str.equals("scaleY")) {
                        obj = 7;
                        break;
                    }
                    break;
                case -40300674:
                    if (str.equals("rotation")) {
                        obj = 2;
                        break;
                    }
                    break;
                case -4379043:
                    if (str.equals("elevation")) {
                        obj = 1;
                        break;
                    }
                    break;
                case 37232917:
                    if (str.equals("transitionPathRotate")) {
                        obj = 5;
                        break;
                    }
                    break;
                case 92909918:
                    if (str.equals("alpha")) {
                        obj = null;
                        break;
                    }
                    break;
                case 156108012:
                    if (str.equals("waveOffset")) {
                        obj = 11;
                        break;
                    }
                    break;
                default:
                    break;
            }
            switch (obj) {
                case null:
                    splineSet.setPoint(this.mFramePosition, this.mAlpha);
                    break;
                case 1:
                    splineSet.setPoint(this.mFramePosition, this.mElevation);
                    break;
                case 2:
                    splineSet.setPoint(this.mFramePosition, this.mRotation);
                    break;
                case 3:
                    splineSet.setPoint(this.mFramePosition, this.mRotationX);
                    break;
                case 4:
                    splineSet.setPoint(this.mFramePosition, this.mRotationY);
                    break;
                case 5:
                    splineSet.setPoint(this.mFramePosition, this.mTransitionPathRotate);
                    break;
                case 6:
                    splineSet.setPoint(this.mFramePosition, this.mScaleX);
                    break;
                case 7:
                    splineSet.setPoint(this.mFramePosition, this.mScaleY);
                    break;
                case 8:
                    splineSet.setPoint(this.mFramePosition, this.mTranslationX);
                    break;
                case 9:
                    splineSet.setPoint(this.mFramePosition, this.mTranslationY);
                    break;
                case 10:
                    splineSet.setPoint(this.mFramePosition, this.mTranslationZ);
                    break;
                case 11:
                    splineSet.setPoint(this.mFramePosition, this.mWaveOffset);
                    break;
                case 12:
                    splineSet.setPoint(this.mFramePosition, this.mProgress);
                    break;
                default:
                    StringBuilder stringBuilder2 = new StringBuilder();
                    stringBuilder2.append("  UNKNOWN  ");
                    stringBuilder2.append(str);
                    Log.v("WARNING KeyCycle", stringBuilder2.toString());
                    break;
            }
        }
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void setValue(java.lang.String r2, java.lang.Object r3) {
        /*
        r1 = this;
        r0 = r2.hashCode();
        switch(r0) {
            case -1812823328: goto L_0x00ae;
            case -1249320806: goto L_0x00a4;
            case -1249320805: goto L_0x009a;
            case -1225497657: goto L_0x008f;
            case -1225497656: goto L_0x0084;
            case -1001078227: goto L_0x007a;
            case -908189618: goto L_0x0070;
            case -908189617: goto L_0x0065;
            case -40300674: goto L_0x005b;
            case -4379043: goto L_0x0051;
            case 37232917: goto L_0x0045;
            case 92909918: goto L_0x003a;
            case 156108012: goto L_0x002d;
            case 184161818: goto L_0x0020;
            case 579057826: goto L_0x0015;
            case 1317633238: goto L_0x0009;
            default: goto L_0x0007;
        };
    L_0x0007:
        goto L_0x00b9;
    L_0x0009:
        r0 = "mTranslationZ";
        r2 = r2.equals(r0);
        if (r2 == 0) goto L_0x00b9;
    L_0x0011:
        r2 = 13;
        goto L_0x00ba;
    L_0x0015:
        r0 = "curveFit";
        r2 = r2.equals(r0);
        if (r2 == 0) goto L_0x00b9;
    L_0x001d:
        r2 = 1;
        goto L_0x00ba;
    L_0x0020:
        r0 = "wavePeriod";
        r2 = r2.equals(r0);
        if (r2 == 0) goto L_0x00b9;
    L_0x0029:
        r2 = 14;
        goto L_0x00ba;
    L_0x002d:
        r0 = "waveOffset";
        r2 = r2.equals(r0);
        if (r2 == 0) goto L_0x00b9;
    L_0x0036:
        r2 = 15;
        goto L_0x00ba;
    L_0x003a:
        r0 = "alpha";
        r2 = r2.equals(r0);
        if (r2 == 0) goto L_0x00b9;
    L_0x0042:
        r2 = 0;
        goto L_0x00ba;
    L_0x0045:
        r0 = "transitionPathRotate";
        r2 = r2.equals(r0);
        if (r2 == 0) goto L_0x00b9;
    L_0x004d:
        r2 = 10;
        goto L_0x00ba;
    L_0x0051:
        r0 = "elevation";
        r2 = r2.equals(r0);
        if (r2 == 0) goto L_0x00b9;
    L_0x0059:
        r2 = 2;
        goto L_0x00ba;
    L_0x005b:
        r0 = "rotation";
        r2 = r2.equals(r0);
        if (r2 == 0) goto L_0x00b9;
    L_0x0063:
        r2 = 4;
        goto L_0x00ba;
    L_0x0065:
        r0 = "scaleY";
        r2 = r2.equals(r0);
        if (r2 == 0) goto L_0x00b9;
    L_0x006d:
        r2 = 8;
        goto L_0x00ba;
    L_0x0070:
        r0 = "scaleX";
        r2 = r2.equals(r0);
        if (r2 == 0) goto L_0x00b9;
    L_0x0078:
        r2 = 7;
        goto L_0x00ba;
    L_0x007a:
        r0 = "progress";
        r2 = r2.equals(r0);
        if (r2 == 0) goto L_0x00b9;
    L_0x0082:
        r2 = 3;
        goto L_0x00ba;
    L_0x0084:
        r0 = "translationY";
        r2 = r2.equals(r0);
        if (r2 == 0) goto L_0x00b9;
    L_0x008c:
        r2 = 12;
        goto L_0x00ba;
    L_0x008f:
        r0 = "translationX";
        r2 = r2.equals(r0);
        if (r2 == 0) goto L_0x00b9;
    L_0x0097:
        r2 = 11;
        goto L_0x00ba;
    L_0x009a:
        r0 = "rotationY";
        r2 = r2.equals(r0);
        if (r2 == 0) goto L_0x00b9;
    L_0x00a2:
        r2 = 6;
        goto L_0x00ba;
    L_0x00a4:
        r0 = "rotationX";
        r2 = r2.equals(r0);
        if (r2 == 0) goto L_0x00b9;
    L_0x00ac:
        r2 = 5;
        goto L_0x00ba;
    L_0x00ae:
        r0 = "transitionEasing";
        r2 = r2.equals(r0);
        if (r2 == 0) goto L_0x00b9;
    L_0x00b6:
        r2 = 9;
        goto L_0x00ba;
    L_0x00b9:
        r2 = -1;
    L_0x00ba:
        switch(r2) {
            case 0: goto L_0x0129;
            case 1: goto L_0x0122;
            case 2: goto L_0x011b;
            case 3: goto L_0x0114;
            case 4: goto L_0x010d;
            case 5: goto L_0x0106;
            case 6: goto L_0x00ff;
            case 7: goto L_0x00f8;
            case 8: goto L_0x00f1;
            case 9: goto L_0x00ea;
            case 10: goto L_0x00e3;
            case 11: goto L_0x00dc;
            case 12: goto L_0x00d5;
            case 13: goto L_0x00ce;
            case 14: goto L_0x00c7;
            case 15: goto L_0x00bf;
            default: goto L_0x00bd;
        };
    L_0x00bd:
        goto L_0x012f;
    L_0x00bf:
        r2 = r1.toFloat(r3);
        r1.mWaveOffset = r2;
        goto L_0x012f;
    L_0x00c7:
        r2 = r1.toFloat(r3);
        r1.mWavePeriod = r2;
        goto L_0x012f;
    L_0x00ce:
        r2 = r1.toFloat(r3);
        r1.mTranslationZ = r2;
        goto L_0x012f;
    L_0x00d5:
        r2 = r1.toFloat(r3);
        r1.mTranslationY = r2;
        goto L_0x012f;
    L_0x00dc:
        r2 = r1.toFloat(r3);
        r1.mTranslationX = r2;
        goto L_0x012f;
    L_0x00e3:
        r2 = r1.toFloat(r3);
        r1.mTransitionPathRotate = r2;
        goto L_0x012f;
    L_0x00ea:
        r2 = r3.toString();
        r1.mTransitionEasing = r2;
        goto L_0x012f;
    L_0x00f1:
        r2 = r1.toFloat(r3);
        r1.mScaleY = r2;
        goto L_0x012f;
    L_0x00f8:
        r2 = r1.toFloat(r3);
        r1.mScaleX = r2;
        goto L_0x012f;
    L_0x00ff:
        r2 = r1.toFloat(r3);
        r1.mRotationY = r2;
        goto L_0x012f;
    L_0x0106:
        r2 = r1.toFloat(r3);
        r1.mRotationX = r2;
        goto L_0x012f;
    L_0x010d:
        r2 = r1.toFloat(r3);
        r1.mRotation = r2;
        goto L_0x012f;
    L_0x0114:
        r2 = r1.toFloat(r3);
        r1.mProgress = r2;
        goto L_0x012f;
    L_0x011b:
        r2 = r1.toFloat(r3);
        r1.mElevation = r2;
        goto L_0x012f;
    L_0x0122:
        r2 = r1.toInt(r3);
        r1.mCurveFit = r2;
        goto L_0x012f;
    L_0x0129:
        r2 = r1.toFloat(r3);
        r1.mAlpha = r2;
    L_0x012f:
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.KeyCycle.setValue(java.lang.String, java.lang.Object):void");
    }
}
