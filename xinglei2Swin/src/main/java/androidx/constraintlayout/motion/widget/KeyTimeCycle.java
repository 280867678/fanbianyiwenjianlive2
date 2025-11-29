package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Build.VERSION;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import androidx.constraintlayout.motion.utils.CurveFit;
import androidx.constraintlayout.widget.R;
import androidx.core.app.NotificationCompat;
import java.util.HashMap;
import java.util.HashSet;

public class KeyTimeCycle extends Key {
    public static final int KEY_TYPE = 3;
    static final String NAME = "KeyTimeCycle";
    private static final String TAG = "KeyTimeCycle";
    private float mAlpha = Float.NaN;
    private int mCurveFit = -1;
    private float mElevation = Float.NaN;
    private float mProgress = Float.NaN;
    private float mRotation = Float.NaN;
    private float mRotationX = Float.NaN;
    private float mRotationY = Float.NaN;
    private float mScaleX = Float.NaN;
    private float mScaleY = Float.NaN;
    private String mTransitionEasing;
    private float mTransitionPathRotate = Float.NaN;
    private float mTranslationX = Float.NaN;
    private float mTranslationY = Float.NaN;
    private float mTranslationZ = Float.NaN;
    private float mWaveOffset = 0.0f;
    private CurveFit mWaveOffsetSpline;
    private float mWavePeriod = Float.NaN;
    private CurveFit mWavePeriodSpline;
    private int mWaveShape = 0;

    private static class Loader {
        private static final int ANDROID_ALPHA = 1;
        private static final int ANDROID_ELEVATION = 2;
        private static final int ANDROID_ROTATION = 4;
        private static final int ANDROID_ROTATION_X = 5;
        private static final int ANDROID_ROTATION_Y = 6;
        private static final int ANDROID_SCALE_X = 7;
        private static final int ANDROID_SCALE_Y = 14;
        private static final int ANDROID_TRANSLATION_X = 15;
        private static final int ANDROID_TRANSLATION_Y = 16;
        private static final int ANDROID_TRANSLATION_Z = 17;
        private static final int CURVE_FIT = 13;
        private static final int FRAME_POSITION = 12;
        private static final int PROGRESS = 18;
        private static final int TARGET_ID = 10;
        private static final int TRANSITION_EASING = 9;
        private static final int TRANSITION_PATH_ROTATE = 8;
        private static final int WAVE_OFFSET = 21;
        private static final int WAVE_PERIOD = 20;
        private static final int WAVE_SHAPE = 19;
        private static SparseIntArray mAttrMap = new SparseIntArray();

        private Loader() {
        }

        static {
            mAttrMap.append(R.styleable.KeyTimeCycle_android_alpha, 1);
            mAttrMap.append(R.styleable.KeyTimeCycle_android_elevation, 2);
            mAttrMap.append(R.styleable.KeyTimeCycle_android_rotation, 4);
            mAttrMap.append(R.styleable.KeyTimeCycle_android_rotationX, 5);
            mAttrMap.append(R.styleable.KeyTimeCycle_android_rotationY, 6);
            mAttrMap.append(R.styleable.KeyTimeCycle_android_scaleX, 7);
            mAttrMap.append(R.styleable.KeyTimeCycle_transitionPathRotate, 8);
            mAttrMap.append(R.styleable.KeyTimeCycle_transitionEasing, 9);
            mAttrMap.append(R.styleable.KeyTimeCycle_motionTarget, 10);
            mAttrMap.append(R.styleable.KeyTimeCycle_framePosition, 12);
            mAttrMap.append(R.styleable.KeyTimeCycle_curveFit, 13);
            mAttrMap.append(R.styleable.KeyTimeCycle_android_scaleY, 14);
            mAttrMap.append(R.styleable.KeyTimeCycle_android_translationX, 15);
            mAttrMap.append(R.styleable.KeyTimeCycle_android_translationY, 16);
            mAttrMap.append(R.styleable.KeyTimeCycle_android_translationZ, 17);
            mAttrMap.append(R.styleable.KeyTimeCycle_motionProgress, 18);
            mAttrMap.append(R.styleable.KeyTimeCycle_wavePeriod, 20);
            mAttrMap.append(R.styleable.KeyTimeCycle_waveOffset, 21);
            mAttrMap.append(R.styleable.KeyTimeCycle_waveShape, 19);
        }

        public static void read(KeyTimeCycle keyTimeCycle, TypedArray typedArray) {
            int indexCount = typedArray.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = typedArray.getIndex(i);
                switch (mAttrMap.get(index)) {
                    case 1:
                        keyTimeCycle.mAlpha = typedArray.getFloat(index, keyTimeCycle.mAlpha);
                        break;
                    case 2:
                        keyTimeCycle.mElevation = typedArray.getDimension(index, keyTimeCycle.mElevation);
                        break;
                    case 4:
                        keyTimeCycle.mRotation = typedArray.getFloat(index, keyTimeCycle.mRotation);
                        break;
                    case 5:
                        keyTimeCycle.mRotationX = typedArray.getFloat(index, keyTimeCycle.mRotationX);
                        break;
                    case 6:
                        keyTimeCycle.mRotationY = typedArray.getFloat(index, keyTimeCycle.mRotationY);
                        break;
                    case 7:
                        keyTimeCycle.mScaleX = typedArray.getFloat(index, keyTimeCycle.mScaleX);
                        break;
                    case 8:
                        keyTimeCycle.mTransitionPathRotate = typedArray.getFloat(index, keyTimeCycle.mTransitionPathRotate);
                        break;
                    case 9:
                        keyTimeCycle.mTransitionEasing = typedArray.getString(index);
                        break;
                    case 10:
                        if (!MotionLayout.IS_IN_EDIT_MODE) {
                            if (typedArray.peekValue(index).type != 3) {
                                keyTimeCycle.mTargetId = typedArray.getResourceId(index, keyTimeCycle.mTargetId);
                                break;
                            } else {
                                keyTimeCycle.mTargetString = typedArray.getString(index);
                                break;
                            }
                        }
                        keyTimeCycle.mTargetId = typedArray.getResourceId(index, keyTimeCycle.mTargetId);
                        if (keyTimeCycle.mTargetId != -1) {
                            break;
                        }
                        keyTimeCycle.mTargetString = typedArray.getString(index);
                        break;
                    case 12:
                        keyTimeCycle.mFramePosition = typedArray.getInt(index, keyTimeCycle.mFramePosition);
                        break;
                    case 13:
                        keyTimeCycle.mCurveFit = typedArray.getInteger(index, keyTimeCycle.mCurveFit);
                        break;
                    case 14:
                        keyTimeCycle.mScaleY = typedArray.getFloat(index, keyTimeCycle.mScaleY);
                        break;
                    case 15:
                        keyTimeCycle.mTranslationX = typedArray.getDimension(index, keyTimeCycle.mTranslationX);
                        break;
                    case 16:
                        keyTimeCycle.mTranslationY = typedArray.getDimension(index, keyTimeCycle.mTranslationY);
                        break;
                    case 17:
                        if (VERSION.SDK_INT < 21) {
                            break;
                        }
                        keyTimeCycle.mTranslationZ = typedArray.getDimension(index, keyTimeCycle.mTranslationZ);
                        break;
                    case 18:
                        keyTimeCycle.mProgress = typedArray.getFloat(index, keyTimeCycle.mProgress);
                        break;
                    case 19:
                        keyTimeCycle.mWaveShape = typedArray.getInt(index, keyTimeCycle.mWaveShape);
                        break;
                    case 20:
                        keyTimeCycle.mWavePeriod = typedArray.getFloat(index, keyTimeCycle.mWavePeriod);
                        break;
                    case 21:
                        if (typedArray.peekValue(index).type != 5) {
                            keyTimeCycle.mWaveOffset = typedArray.getFloat(index, keyTimeCycle.mWaveOffset);
                            break;
                        } else {
                            keyTimeCycle.mWaveOffset = typedArray.getDimension(index, keyTimeCycle.mWaveOffset);
                            break;
                        }
                    default:
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append("unused attribute 0x");
                        stringBuilder.append(Integer.toHexString(index));
                        stringBuilder.append("   ");
                        stringBuilder.append(mAttrMap.get(index));
                        Log.e("KeyTimeCycle", stringBuilder.toString());
                        break;
                }
            }
        }
    }

    public void load(Context context, AttributeSet attributeSet) {
        Loader.read(this, context.obtainStyledAttributes(attributeSet, R.styleable.KeyTimeCycle));
    }

    int getCurveFit() {
        return this.mCurveFit;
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
        if (!Float.isNaN(this.mTranslationX)) {
            hashSet.add("translationX");
        }
        if (!Float.isNaN(this.mTranslationY)) {
            hashSet.add("translationY");
        }
        if (!Float.isNaN(this.mTranslationZ)) {
            hashSet.add("translationZ");
        }
        if (!Float.isNaN(this.mTransitionPathRotate)) {
            hashSet.add("transitionPathRotate");
        }
        if (!Float.isNaN(this.mScaleX)) {
            hashSet.add("scaleX");
        }
        if (!Float.isNaN(this.mScaleY)) {
            hashSet.add("scaleY");
        }
        if (!Float.isNaN(this.mProgress)) {
            hashSet.add(NotificationCompat.CATEGORY_PROGRESS);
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

    public void setInterpolation(HashMap<String, Integer> hashMap) {
        if (this.mCurveFit != -1) {
            if (!Float.isNaN(this.mAlpha)) {
                hashMap.put("alpha", Integer.valueOf(this.mCurveFit));
            }
            if (!Float.isNaN(this.mElevation)) {
                hashMap.put("elevation", Integer.valueOf(this.mCurveFit));
            }
            if (!Float.isNaN(this.mRotation)) {
                hashMap.put("rotation", Integer.valueOf(this.mCurveFit));
            }
            if (!Float.isNaN(this.mRotationX)) {
                hashMap.put("rotationX", Integer.valueOf(this.mCurveFit));
            }
            if (!Float.isNaN(this.mRotationY)) {
                hashMap.put("rotationY", Integer.valueOf(this.mCurveFit));
            }
            if (!Float.isNaN(this.mTranslationX)) {
                hashMap.put("translationX", Integer.valueOf(this.mCurveFit));
            }
            if (!Float.isNaN(this.mTranslationY)) {
                hashMap.put("translationY", Integer.valueOf(this.mCurveFit));
            }
            if (!Float.isNaN(this.mTranslationZ)) {
                hashMap.put("translationZ", Integer.valueOf(this.mCurveFit));
            }
            if (!Float.isNaN(this.mTransitionPathRotate)) {
                hashMap.put("transitionPathRotate", Integer.valueOf(this.mCurveFit));
            }
            if (!Float.isNaN(this.mScaleX)) {
                hashMap.put("scaleX", Integer.valueOf(this.mCurveFit));
            }
            if (!Float.isNaN(this.mScaleX)) {
                hashMap.put("scaleY", Integer.valueOf(this.mCurveFit));
            }
            if (!Float.isNaN(this.mProgress)) {
                hashMap.put(NotificationCompat.CATEGORY_PROGRESS, Integer.valueOf(this.mCurveFit));
            }
            if (this.mCustomConstraints.size() > 0) {
                for (String str : this.mCustomConstraints.keySet()) {
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("CUSTOM,");
                    stringBuilder.append(str);
                    hashMap.put(stringBuilder.toString(), Integer.valueOf(this.mCurveFit));
                }
            }
        }
    }

    public void addValues(HashMap<String, SplineSet> hashMap) {
        throw new IllegalArgumentException(" KeyTimeCycles do not support SplineSet");
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void addTimeValues(java.util.HashMap<java.lang.String, androidx.constraintlayout.motion.widget.TimeCycleSplineSet> r11) {
        /*
        r10 = this;
        r0 = r11.keySet();
        r0 = r0.iterator();
    L_0x0008:
        r1 = r0.hasNext();
        if (r1 == 0) goto L_0x01fe;
    L_0x000e:
        r1 = r0.next();
        r1 = (java.lang.String) r1;
        r2 = r11.get(r1);
        r3 = r2;
        r3 = (androidx.constraintlayout.motion.widget.TimeCycleSplineSet) r3;
        r2 = "CUSTOM";
        r2 = r1.startsWith(r2);
        r4 = 7;
        if (r2 == 0) goto L_0x0042;
    L_0x0024:
        r1 = r1.substring(r4);
        r2 = r10.mCustomConstraints;
        r1 = r2.get(r1);
        r6 = r1;
        r6 = (androidx.constraintlayout.widget.ConstraintAttribute) r6;
        if (r6 == 0) goto L_0x0008;
    L_0x0033:
        r4 = r3;
        r4 = (androidx.constraintlayout.motion.widget.TimeCycleSplineSet.CustomSet) r4;
        r5 = r10.mFramePosition;
        r7 = r10.mWavePeriod;
        r8 = r10.mWaveShape;
        r9 = r10.mWaveOffset;
        r4.setPoint(r5, r6, r7, r8, r9);
        goto L_0x0008;
    L_0x0042:
        r2 = -1;
        r5 = r1.hashCode();
        switch(r5) {
            case -1249320806: goto L_0x00bf;
            case -1249320805: goto L_0x00b5;
            case -1225497657: goto L_0x00aa;
            case -1225497656: goto L_0x009f;
            case -1225497655: goto L_0x0094;
            case -1001078227: goto L_0x0089;
            case -908189618: goto L_0x007f;
            case -908189617: goto L_0x0076;
            case -40300674: goto L_0x006c;
            case -4379043: goto L_0x0062;
            case 37232917: goto L_0x0057;
            case 92909918: goto L_0x004c;
            default: goto L_0x004a;
        };
    L_0x004a:
        goto L_0x00c9;
    L_0x004c:
        r4 = "alpha";
        r4 = r1.equals(r4);
        if (r4 == 0) goto L_0x00c9;
    L_0x0054:
        r4 = 0;
        goto L_0x00ca;
    L_0x0057:
        r4 = "transitionPathRotate";
        r4 = r1.equals(r4);
        if (r4 == 0) goto L_0x00c9;
    L_0x005f:
        r4 = 5;
        goto L_0x00ca;
    L_0x0062:
        r4 = "elevation";
        r4 = r1.equals(r4);
        if (r4 == 0) goto L_0x00c9;
    L_0x006a:
        r4 = 1;
        goto L_0x00ca;
    L_0x006c:
        r4 = "rotation";
        r4 = r1.equals(r4);
        if (r4 == 0) goto L_0x00c9;
    L_0x0074:
        r4 = 2;
        goto L_0x00ca;
    L_0x0076:
        r5 = "scaleY";
        r5 = r1.equals(r5);
        if (r5 == 0) goto L_0x00c9;
    L_0x007e:
        goto L_0x00ca;
    L_0x007f:
        r4 = "scaleX";
        r4 = r1.equals(r4);
        if (r4 == 0) goto L_0x00c9;
    L_0x0087:
        r4 = 6;
        goto L_0x00ca;
    L_0x0089:
        r4 = "progress";
        r4 = r1.equals(r4);
        if (r4 == 0) goto L_0x00c9;
    L_0x0091:
        r4 = 11;
        goto L_0x00ca;
    L_0x0094:
        r4 = "translationZ";
        r4 = r1.equals(r4);
        if (r4 == 0) goto L_0x00c9;
    L_0x009c:
        r4 = 10;
        goto L_0x00ca;
    L_0x009f:
        r4 = "translationY";
        r4 = r1.equals(r4);
        if (r4 == 0) goto L_0x00c9;
    L_0x00a7:
        r4 = 9;
        goto L_0x00ca;
    L_0x00aa:
        r4 = "translationX";
        r4 = r1.equals(r4);
        if (r4 == 0) goto L_0x00c9;
    L_0x00b2:
        r4 = 8;
        goto L_0x00ca;
    L_0x00b5:
        r4 = "rotationY";
        r4 = r1.equals(r4);
        if (r4 == 0) goto L_0x00c9;
    L_0x00bd:
        r4 = 4;
        goto L_0x00ca;
    L_0x00bf:
        r4 = "rotationX";
        r4 = r1.equals(r4);
        if (r4 == 0) goto L_0x00c9;
    L_0x00c7:
        r4 = 3;
        goto L_0x00ca;
    L_0x00c9:
        r4 = -1;
    L_0x00ca:
        switch(r4) {
            case 0: goto L_0x01e7;
            case 1: goto L_0x01d0;
            case 2: goto L_0x01b9;
            case 3: goto L_0x01a2;
            case 4: goto L_0x018b;
            case 5: goto L_0x0174;
            case 6: goto L_0x015d;
            case 7: goto L_0x0146;
            case 8: goto L_0x012f;
            case 9: goto L_0x0118;
            case 10: goto L_0x0101;
            case 11: goto L_0x00ea;
            default: goto L_0x00cd;
        };
    L_0x00cd:
        r2 = new java.lang.StringBuilder;
        r2.<init>();
        r3 = "UNKNOWN addValues \"";
        r2.append(r3);
        r2.append(r1);
        r1 = "\"";
        r2.append(r1);
        r1 = r2.toString();
        r2 = "KeyTimeCycles";
        android.util.Log.e(r2, r1);
        goto L_0x0008;
    L_0x00ea:
        r1 = r10.mProgress;
        r1 = java.lang.Float.isNaN(r1);
        if (r1 != 0) goto L_0x0008;
    L_0x00f2:
        r4 = r10.mFramePosition;
        r5 = r10.mProgress;
        r6 = r10.mWavePeriod;
        r7 = r10.mWaveShape;
        r8 = r10.mWaveOffset;
        r3.setPoint(r4, r5, r6, r7, r8);
        goto L_0x0008;
    L_0x0101:
        r1 = r10.mTranslationZ;
        r1 = java.lang.Float.isNaN(r1);
        if (r1 != 0) goto L_0x0008;
    L_0x0109:
        r4 = r10.mFramePosition;
        r5 = r10.mTranslationZ;
        r6 = r10.mWavePeriod;
        r7 = r10.mWaveShape;
        r8 = r10.mWaveOffset;
        r3.setPoint(r4, r5, r6, r7, r8);
        goto L_0x0008;
    L_0x0118:
        r1 = r10.mTranslationY;
        r1 = java.lang.Float.isNaN(r1);
        if (r1 != 0) goto L_0x0008;
    L_0x0120:
        r4 = r10.mFramePosition;
        r5 = r10.mTranslationY;
        r6 = r10.mWavePeriod;
        r7 = r10.mWaveShape;
        r8 = r10.mWaveOffset;
        r3.setPoint(r4, r5, r6, r7, r8);
        goto L_0x0008;
    L_0x012f:
        r1 = r10.mTranslationX;
        r1 = java.lang.Float.isNaN(r1);
        if (r1 != 0) goto L_0x0008;
    L_0x0137:
        r4 = r10.mFramePosition;
        r5 = r10.mTranslationX;
        r6 = r10.mWavePeriod;
        r7 = r10.mWaveShape;
        r8 = r10.mWaveOffset;
        r3.setPoint(r4, r5, r6, r7, r8);
        goto L_0x0008;
    L_0x0146:
        r1 = r10.mScaleY;
        r1 = java.lang.Float.isNaN(r1);
        if (r1 != 0) goto L_0x0008;
    L_0x014e:
        r4 = r10.mFramePosition;
        r5 = r10.mScaleY;
        r6 = r10.mWavePeriod;
        r7 = r10.mWaveShape;
        r8 = r10.mWaveOffset;
        r3.setPoint(r4, r5, r6, r7, r8);
        goto L_0x0008;
    L_0x015d:
        r1 = r10.mScaleX;
        r1 = java.lang.Float.isNaN(r1);
        if (r1 != 0) goto L_0x0008;
    L_0x0165:
        r4 = r10.mFramePosition;
        r5 = r10.mScaleX;
        r6 = r10.mWavePeriod;
        r7 = r10.mWaveShape;
        r8 = r10.mWaveOffset;
        r3.setPoint(r4, r5, r6, r7, r8);
        goto L_0x0008;
    L_0x0174:
        r1 = r10.mTransitionPathRotate;
        r1 = java.lang.Float.isNaN(r1);
        if (r1 != 0) goto L_0x0008;
    L_0x017c:
        r4 = r10.mFramePosition;
        r5 = r10.mTransitionPathRotate;
        r6 = r10.mWavePeriod;
        r7 = r10.mWaveShape;
        r8 = r10.mWaveOffset;
        r3.setPoint(r4, r5, r6, r7, r8);
        goto L_0x0008;
    L_0x018b:
        r1 = r10.mRotationY;
        r1 = java.lang.Float.isNaN(r1);
        if (r1 != 0) goto L_0x0008;
    L_0x0193:
        r4 = r10.mFramePosition;
        r5 = r10.mRotationY;
        r6 = r10.mWavePeriod;
        r7 = r10.mWaveShape;
        r8 = r10.mWaveOffset;
        r3.setPoint(r4, r5, r6, r7, r8);
        goto L_0x0008;
    L_0x01a2:
        r1 = r10.mRotationX;
        r1 = java.lang.Float.isNaN(r1);
        if (r1 != 0) goto L_0x0008;
    L_0x01aa:
        r4 = r10.mFramePosition;
        r5 = r10.mRotationX;
        r6 = r10.mWavePeriod;
        r7 = r10.mWaveShape;
        r8 = r10.mWaveOffset;
        r3.setPoint(r4, r5, r6, r7, r8);
        goto L_0x0008;
    L_0x01b9:
        r1 = r10.mRotation;
        r1 = java.lang.Float.isNaN(r1);
        if (r1 != 0) goto L_0x0008;
    L_0x01c1:
        r4 = r10.mFramePosition;
        r5 = r10.mRotation;
        r6 = r10.mWavePeriod;
        r7 = r10.mWaveShape;
        r8 = r10.mWaveOffset;
        r3.setPoint(r4, r5, r6, r7, r8);
        goto L_0x0008;
    L_0x01d0:
        r1 = r10.mElevation;
        r1 = java.lang.Float.isNaN(r1);
        if (r1 != 0) goto L_0x0008;
    L_0x01d8:
        r4 = r10.mFramePosition;
        r5 = r10.mElevation;
        r6 = r10.mWavePeriod;
        r7 = r10.mWaveShape;
        r8 = r10.mWaveOffset;
        r3.setPoint(r4, r5, r6, r7, r8);
        goto L_0x0008;
    L_0x01e7:
        r1 = r10.mAlpha;
        r1 = java.lang.Float.isNaN(r1);
        if (r1 != 0) goto L_0x0008;
    L_0x01ef:
        r4 = r10.mFramePosition;
        r5 = r10.mAlpha;
        r6 = r10.mWavePeriod;
        r7 = r10.mWaveShape;
        r8 = r10.mWaveOffset;
        r3.setPoint(r4, r5, r6, r7, r8);
        goto L_0x0008;
    L_0x01fe:
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.KeyTimeCycle.addTimeValues(java.util.HashMap):void");
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void setValue(java.lang.String r2, java.lang.Object r3) {
        /*
        r1 = this;
        r0 = r2.hashCode();
        switch(r0) {
            case -1812823328: goto L_0x0094;
            case -1249320806: goto L_0x008a;
            case -1249320805: goto L_0x0080;
            case -1225497657: goto L_0x0075;
            case -1225497656: goto L_0x006a;
            case -1001078227: goto L_0x0060;
            case -908189618: goto L_0x0056;
            case -908189617: goto L_0x004b;
            case -40300674: goto L_0x0041;
            case -4379043: goto L_0x0037;
            case 37232917: goto L_0x002b;
            case 92909918: goto L_0x0020;
            case 579057826: goto L_0x0015;
            case 1317633238: goto L_0x0009;
            default: goto L_0x0007;
        };
    L_0x0007:
        goto L_0x009f;
    L_0x0009:
        r0 = "mTranslationZ";
        r2 = r2.equals(r0);
        if (r2 == 0) goto L_0x009f;
    L_0x0011:
        r2 = 13;
        goto L_0x00a0;
    L_0x0015:
        r0 = "curveFit";
        r2 = r2.equals(r0);
        if (r2 == 0) goto L_0x009f;
    L_0x001d:
        r2 = 1;
        goto L_0x00a0;
    L_0x0020:
        r0 = "alpha";
        r2 = r2.equals(r0);
        if (r2 == 0) goto L_0x009f;
    L_0x0028:
        r2 = 0;
        goto L_0x00a0;
    L_0x002b:
        r0 = "transitionPathRotate";
        r2 = r2.equals(r0);
        if (r2 == 0) goto L_0x009f;
    L_0x0033:
        r2 = 10;
        goto L_0x00a0;
    L_0x0037:
        r0 = "elevation";
        r2 = r2.equals(r0);
        if (r2 == 0) goto L_0x009f;
    L_0x003f:
        r2 = 2;
        goto L_0x00a0;
    L_0x0041:
        r0 = "rotation";
        r2 = r2.equals(r0);
        if (r2 == 0) goto L_0x009f;
    L_0x0049:
        r2 = 4;
        goto L_0x00a0;
    L_0x004b:
        r0 = "scaleY";
        r2 = r2.equals(r0);
        if (r2 == 0) goto L_0x009f;
    L_0x0053:
        r2 = 8;
        goto L_0x00a0;
    L_0x0056:
        r0 = "scaleX";
        r2 = r2.equals(r0);
        if (r2 == 0) goto L_0x009f;
    L_0x005e:
        r2 = 7;
        goto L_0x00a0;
    L_0x0060:
        r0 = "progress";
        r2 = r2.equals(r0);
        if (r2 == 0) goto L_0x009f;
    L_0x0068:
        r2 = 3;
        goto L_0x00a0;
    L_0x006a:
        r0 = "translationY";
        r2 = r2.equals(r0);
        if (r2 == 0) goto L_0x009f;
    L_0x0072:
        r2 = 12;
        goto L_0x00a0;
    L_0x0075:
        r0 = "translationX";
        r2 = r2.equals(r0);
        if (r2 == 0) goto L_0x009f;
    L_0x007d:
        r2 = 11;
        goto L_0x00a0;
    L_0x0080:
        r0 = "rotationY";
        r2 = r2.equals(r0);
        if (r2 == 0) goto L_0x009f;
    L_0x0088:
        r2 = 6;
        goto L_0x00a0;
    L_0x008a:
        r0 = "rotationX";
        r2 = r2.equals(r0);
        if (r2 == 0) goto L_0x009f;
    L_0x0092:
        r2 = 5;
        goto L_0x00a0;
    L_0x0094:
        r0 = "transitionEasing";
        r2 = r2.equals(r0);
        if (r2 == 0) goto L_0x009f;
    L_0x009c:
        r2 = 9;
        goto L_0x00a0;
    L_0x009f:
        r2 = -1;
    L_0x00a0:
        switch(r2) {
            case 0: goto L_0x00ff;
            case 1: goto L_0x00f8;
            case 2: goto L_0x00f1;
            case 3: goto L_0x00ea;
            case 4: goto L_0x00e3;
            case 5: goto L_0x00dc;
            case 6: goto L_0x00d5;
            case 7: goto L_0x00ce;
            case 8: goto L_0x00c7;
            case 9: goto L_0x00c0;
            case 10: goto L_0x00b9;
            case 11: goto L_0x00b2;
            case 12: goto L_0x00ab;
            case 13: goto L_0x00a4;
            default: goto L_0x00a3;
        };
    L_0x00a3:
        goto L_0x0105;
    L_0x00a4:
        r2 = r1.toFloat(r3);
        r1.mTranslationZ = r2;
        goto L_0x0105;
    L_0x00ab:
        r2 = r1.toFloat(r3);
        r1.mTranslationY = r2;
        goto L_0x0105;
    L_0x00b2:
        r2 = r1.toFloat(r3);
        r1.mTranslationX = r2;
        goto L_0x0105;
    L_0x00b9:
        r2 = r1.toFloat(r3);
        r1.mTransitionPathRotate = r2;
        goto L_0x0105;
    L_0x00c0:
        r2 = r3.toString();
        r1.mTransitionEasing = r2;
        goto L_0x0105;
    L_0x00c7:
        r2 = r1.toFloat(r3);
        r1.mScaleY = r2;
        goto L_0x0105;
    L_0x00ce:
        r2 = r1.toFloat(r3);
        r1.mScaleX = r2;
        goto L_0x0105;
    L_0x00d5:
        r2 = r1.toFloat(r3);
        r1.mRotationY = r2;
        goto L_0x0105;
    L_0x00dc:
        r2 = r1.toFloat(r3);
        r1.mRotationX = r2;
        goto L_0x0105;
    L_0x00e3:
        r2 = r1.toFloat(r3);
        r1.mRotation = r2;
        goto L_0x0105;
    L_0x00ea:
        r2 = r1.toFloat(r3);
        r1.mProgress = r2;
        goto L_0x0105;
    L_0x00f1:
        r2 = r1.toFloat(r3);
        r1.mElevation = r2;
        goto L_0x0105;
    L_0x00f8:
        r2 = r1.toInt(r3);
        r1.mCurveFit = r2;
        goto L_0x0105;
    L_0x00ff:
        r2 = r1.toFloat(r3);
        r1.mAlpha = r2;
    L_0x0105:
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.KeyTimeCycle.setValue(java.lang.String, java.lang.Object):void");
    }
}
