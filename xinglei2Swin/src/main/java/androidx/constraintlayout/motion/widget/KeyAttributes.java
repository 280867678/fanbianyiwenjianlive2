package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Build.VERSION;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import androidx.constraintlayout.widget.R;
import androidx.core.app.NotificationCompat;
import java.util.HashMap;
import java.util.HashSet;

public class KeyAttributes extends Key {
    public static final int KEY_TYPE = 1;
    static final String NAME = "KeyAttribute";
    private static final String TAG = "KeyAttribute";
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
    private boolean mVisibility = false;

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
        private static SparseIntArray mAttrMap = new SparseIntArray();

        private Loader() {
        }

        static {
            mAttrMap.append(R.styleable.KeyAttribute_android_alpha, 1);
            mAttrMap.append(R.styleable.KeyAttribute_android_elevation, 2);
            mAttrMap.append(R.styleable.KeyAttribute_android_rotation, 4);
            mAttrMap.append(R.styleable.KeyAttribute_android_rotationX, 5);
            mAttrMap.append(R.styleable.KeyAttribute_android_rotationY, 6);
            mAttrMap.append(R.styleable.KeyAttribute_android_scaleX, 7);
            mAttrMap.append(R.styleable.KeyAttribute_transitionPathRotate, 8);
            mAttrMap.append(R.styleable.KeyAttribute_transitionEasing, 9);
            mAttrMap.append(R.styleable.KeyAttribute_motionTarget, 10);
            mAttrMap.append(R.styleable.KeyAttribute_framePosition, 12);
            mAttrMap.append(R.styleable.KeyAttribute_curveFit, 13);
            mAttrMap.append(R.styleable.KeyAttribute_android_scaleY, 14);
            mAttrMap.append(R.styleable.KeyAttribute_android_translationX, 15);
            mAttrMap.append(R.styleable.KeyAttribute_android_translationY, 16);
            mAttrMap.append(R.styleable.KeyAttribute_android_translationZ, 17);
            mAttrMap.append(R.styleable.KeyAttribute_motionProgress, 18);
        }

        public static void read(KeyAttributes keyAttributes, TypedArray typedArray) {
            int indexCount = typedArray.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = typedArray.getIndex(i);
                switch (mAttrMap.get(index)) {
                    case 1:
                        keyAttributes.mAlpha = typedArray.getFloat(index, keyAttributes.mAlpha);
                        break;
                    case 2:
                        keyAttributes.mElevation = typedArray.getDimension(index, keyAttributes.mElevation);
                        break;
                    case 4:
                        keyAttributes.mRotation = typedArray.getFloat(index, keyAttributes.mRotation);
                        break;
                    case 5:
                        keyAttributes.mRotationX = typedArray.getFloat(index, keyAttributes.mRotationX);
                        break;
                    case 6:
                        keyAttributes.mRotationY = typedArray.getFloat(index, keyAttributes.mRotationY);
                        break;
                    case 7:
                        keyAttributes.mScaleX = typedArray.getFloat(index, keyAttributes.mScaleX);
                        break;
                    case 8:
                        keyAttributes.mTransitionPathRotate = typedArray.getFloat(index, keyAttributes.mTransitionPathRotate);
                        break;
                    case 9:
                        keyAttributes.mTransitionEasing = typedArray.getString(index);
                        break;
                    case 10:
                        if (!MotionLayout.IS_IN_EDIT_MODE) {
                            if (typedArray.peekValue(index).type != 3) {
                                keyAttributes.mTargetId = typedArray.getResourceId(index, keyAttributes.mTargetId);
                                break;
                            } else {
                                keyAttributes.mTargetString = typedArray.getString(index);
                                break;
                            }
                        }
                        keyAttributes.mTargetId = typedArray.getResourceId(index, keyAttributes.mTargetId);
                        if (keyAttributes.mTargetId != -1) {
                            break;
                        }
                        keyAttributes.mTargetString = typedArray.getString(index);
                        break;
                    case 12:
                        keyAttributes.mFramePosition = typedArray.getInt(index, keyAttributes.mFramePosition);
                        break;
                    case 13:
                        keyAttributes.mCurveFit = typedArray.getInteger(index, keyAttributes.mCurveFit);
                        break;
                    case 14:
                        keyAttributes.mScaleY = typedArray.getFloat(index, keyAttributes.mScaleY);
                        break;
                    case 15:
                        keyAttributes.mTranslationX = typedArray.getDimension(index, keyAttributes.mTranslationX);
                        break;
                    case 16:
                        keyAttributes.mTranslationY = typedArray.getDimension(index, keyAttributes.mTranslationY);
                        break;
                    case 17:
                        if (VERSION.SDK_INT < 21) {
                            break;
                        }
                        keyAttributes.mTranslationZ = typedArray.getDimension(index, keyAttributes.mTranslationZ);
                        break;
                    case 18:
                        keyAttributes.mProgress = typedArray.getFloat(index, keyAttributes.mProgress);
                        break;
                    default:
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append("unused attribute 0x");
                        stringBuilder.append(Integer.toHexString(index));
                        stringBuilder.append("   ");
                        stringBuilder.append(mAttrMap.get(index));
                        Log.e("KeyAttribute", stringBuilder.toString());
                        break;
                }
            }
        }
    }

    public void load(Context context, AttributeSet attributeSet) {
        Loader.read(this, context.obtainStyledAttributes(attributeSet, R.styleable.KeyAttribute));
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
        if (!Float.isNaN(this.mScaleX)) {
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
            if (!Float.isNaN(this.mScaleY)) {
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

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void addValues(java.util.HashMap<java.lang.String, androidx.constraintlayout.motion.widget.SplineSet> r7) {
        /*
        r6 = this;
        r0 = r7.keySet();
        r0 = r0.iterator();
    L_0x0008:
        r1 = r0.hasNext();
        if (r1 == 0) goto L_0x01ad;
    L_0x000e:
        r1 = r0.next();
        r1 = (java.lang.String) r1;
        r2 = r7.get(r1);
        r2 = (androidx.constraintlayout.motion.widget.SplineSet) r2;
        r3 = "CUSTOM";
        r3 = r1.startsWith(r3);
        r4 = 7;
        if (r3 == 0) goto L_0x0039;
    L_0x0023:
        r1 = r1.substring(r4);
        r3 = r6.mCustomConstraints;
        r1 = r3.get(r1);
        r1 = (androidx.constraintlayout.widget.ConstraintAttribute) r1;
        if (r1 == 0) goto L_0x0008;
    L_0x0031:
        r2 = (androidx.constraintlayout.motion.widget.SplineSet.CustomSet) r2;
        r3 = r6.mFramePosition;
        r2.setPoint(r3, r1);
        goto L_0x0008;
    L_0x0039:
        r3 = -1;
        r5 = r1.hashCode();
        switch(r5) {
            case -1249320806: goto L_0x00b6;
            case -1249320805: goto L_0x00ac;
            case -1225497657: goto L_0x00a1;
            case -1225497656: goto L_0x0096;
            case -1225497655: goto L_0x008b;
            case -1001078227: goto L_0x0080;
            case -908189618: goto L_0x0076;
            case -908189617: goto L_0x006d;
            case -40300674: goto L_0x0063;
            case -4379043: goto L_0x0059;
            case 37232917: goto L_0x004e;
            case 92909918: goto L_0x0043;
            default: goto L_0x0041;
        };
    L_0x0041:
        goto L_0x00c0;
    L_0x0043:
        r4 = "alpha";
        r4 = r1.equals(r4);
        if (r4 == 0) goto L_0x00c0;
    L_0x004b:
        r4 = 0;
        goto L_0x00c1;
    L_0x004e:
        r4 = "transitionPathRotate";
        r4 = r1.equals(r4);
        if (r4 == 0) goto L_0x00c0;
    L_0x0056:
        r4 = 5;
        goto L_0x00c1;
    L_0x0059:
        r4 = "elevation";
        r4 = r1.equals(r4);
        if (r4 == 0) goto L_0x00c0;
    L_0x0061:
        r4 = 1;
        goto L_0x00c1;
    L_0x0063:
        r4 = "rotation";
        r4 = r1.equals(r4);
        if (r4 == 0) goto L_0x00c0;
    L_0x006b:
        r4 = 2;
        goto L_0x00c1;
    L_0x006d:
        r5 = "scaleY";
        r5 = r1.equals(r5);
        if (r5 == 0) goto L_0x00c0;
    L_0x0075:
        goto L_0x00c1;
    L_0x0076:
        r4 = "scaleX";
        r4 = r1.equals(r4);
        if (r4 == 0) goto L_0x00c0;
    L_0x007e:
        r4 = 6;
        goto L_0x00c1;
    L_0x0080:
        r4 = "progress";
        r4 = r1.equals(r4);
        if (r4 == 0) goto L_0x00c0;
    L_0x0088:
        r4 = 11;
        goto L_0x00c1;
    L_0x008b:
        r4 = "translationZ";
        r4 = r1.equals(r4);
        if (r4 == 0) goto L_0x00c0;
    L_0x0093:
        r4 = 10;
        goto L_0x00c1;
    L_0x0096:
        r4 = "translationY";
        r4 = r1.equals(r4);
        if (r4 == 0) goto L_0x00c0;
    L_0x009e:
        r4 = 9;
        goto L_0x00c1;
    L_0x00a1:
        r4 = "translationX";
        r4 = r1.equals(r4);
        if (r4 == 0) goto L_0x00c0;
    L_0x00a9:
        r4 = 8;
        goto L_0x00c1;
    L_0x00ac:
        r4 = "rotationY";
        r4 = r1.equals(r4);
        if (r4 == 0) goto L_0x00c0;
    L_0x00b4:
        r4 = 4;
        goto L_0x00c1;
    L_0x00b6:
        r4 = "rotationX";
        r4 = r1.equals(r4);
        if (r4 == 0) goto L_0x00c0;
    L_0x00be:
        r4 = 3;
        goto L_0x00c1;
    L_0x00c0:
        r4 = -1;
    L_0x00c1:
        switch(r4) {
            case 0: goto L_0x019c;
            case 1: goto L_0x018b;
            case 2: goto L_0x017a;
            case 3: goto L_0x0169;
            case 4: goto L_0x0158;
            case 5: goto L_0x0147;
            case 6: goto L_0x0136;
            case 7: goto L_0x0125;
            case 8: goto L_0x0114;
            case 9: goto L_0x0103;
            case 10: goto L_0x00f2;
            case 11: goto L_0x00e1;
            default: goto L_0x00c4;
        };
    L_0x00c4:
        r2 = new java.lang.StringBuilder;
        r2.<init>();
        r3 = "UNKNOWN addValues \"";
        r2.append(r3);
        r2.append(r1);
        r1 = "\"";
        r2.append(r1);
        r1 = r2.toString();
        r2 = "KeyAttributes";
        android.util.Log.v(r2, r1);
        goto L_0x0008;
    L_0x00e1:
        r1 = r6.mProgress;
        r1 = java.lang.Float.isNaN(r1);
        if (r1 != 0) goto L_0x0008;
    L_0x00e9:
        r1 = r6.mFramePosition;
        r3 = r6.mProgress;
        r2.setPoint(r1, r3);
        goto L_0x0008;
    L_0x00f2:
        r1 = r6.mTranslationZ;
        r1 = java.lang.Float.isNaN(r1);
        if (r1 != 0) goto L_0x0008;
    L_0x00fa:
        r1 = r6.mFramePosition;
        r3 = r6.mTranslationZ;
        r2.setPoint(r1, r3);
        goto L_0x0008;
    L_0x0103:
        r1 = r6.mTranslationY;
        r1 = java.lang.Float.isNaN(r1);
        if (r1 != 0) goto L_0x0008;
    L_0x010b:
        r1 = r6.mFramePosition;
        r3 = r6.mTranslationY;
        r2.setPoint(r1, r3);
        goto L_0x0008;
    L_0x0114:
        r1 = r6.mTranslationX;
        r1 = java.lang.Float.isNaN(r1);
        if (r1 != 0) goto L_0x0008;
    L_0x011c:
        r1 = r6.mFramePosition;
        r3 = r6.mTranslationX;
        r2.setPoint(r1, r3);
        goto L_0x0008;
    L_0x0125:
        r1 = r6.mScaleY;
        r1 = java.lang.Float.isNaN(r1);
        if (r1 != 0) goto L_0x0008;
    L_0x012d:
        r1 = r6.mFramePosition;
        r3 = r6.mScaleY;
        r2.setPoint(r1, r3);
        goto L_0x0008;
    L_0x0136:
        r1 = r6.mScaleX;
        r1 = java.lang.Float.isNaN(r1);
        if (r1 != 0) goto L_0x0008;
    L_0x013e:
        r1 = r6.mFramePosition;
        r3 = r6.mScaleX;
        r2.setPoint(r1, r3);
        goto L_0x0008;
    L_0x0147:
        r1 = r6.mTransitionPathRotate;
        r1 = java.lang.Float.isNaN(r1);
        if (r1 != 0) goto L_0x0008;
    L_0x014f:
        r1 = r6.mFramePosition;
        r3 = r6.mTransitionPathRotate;
        r2.setPoint(r1, r3);
        goto L_0x0008;
    L_0x0158:
        r1 = r6.mRotationY;
        r1 = java.lang.Float.isNaN(r1);
        if (r1 != 0) goto L_0x0008;
    L_0x0160:
        r1 = r6.mFramePosition;
        r3 = r6.mRotationY;
        r2.setPoint(r1, r3);
        goto L_0x0008;
    L_0x0169:
        r1 = r6.mRotationX;
        r1 = java.lang.Float.isNaN(r1);
        if (r1 != 0) goto L_0x0008;
    L_0x0171:
        r1 = r6.mFramePosition;
        r3 = r6.mRotationX;
        r2.setPoint(r1, r3);
        goto L_0x0008;
    L_0x017a:
        r1 = r6.mRotation;
        r1 = java.lang.Float.isNaN(r1);
        if (r1 != 0) goto L_0x0008;
    L_0x0182:
        r1 = r6.mFramePosition;
        r3 = r6.mRotation;
        r2.setPoint(r1, r3);
        goto L_0x0008;
    L_0x018b:
        r1 = r6.mElevation;
        r1 = java.lang.Float.isNaN(r1);
        if (r1 != 0) goto L_0x0008;
    L_0x0193:
        r1 = r6.mFramePosition;
        r3 = r6.mElevation;
        r2.setPoint(r1, r3);
        goto L_0x0008;
    L_0x019c:
        r1 = r6.mAlpha;
        r1 = java.lang.Float.isNaN(r1);
        if (r1 != 0) goto L_0x0008;
    L_0x01a4:
        r1 = r6.mFramePosition;
        r3 = r6.mAlpha;
        r2.setPoint(r1, r3);
        goto L_0x0008;
    L_0x01ad:
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.KeyAttributes.addValues(java.util.HashMap):void");
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void setValue(java.lang.String r2, java.lang.Object r3) {
        /*
        r1 = this;
        r0 = r2.hashCode();
        switch(r0) {
            case -1913008125: goto L_0x00a2;
            case -1812823328: goto L_0x0097;
            case -1249320806: goto L_0x008d;
            case -1249320805: goto L_0x0083;
            case -1225497657: goto L_0x0078;
            case -1225497656: goto L_0x006d;
            case -908189618: goto L_0x0063;
            case -908189617: goto L_0x0058;
            case -40300674: goto L_0x004e;
            case -4379043: goto L_0x0044;
            case 37232917: goto L_0x0038;
            case 92909918: goto L_0x002d;
            case 579057826: goto L_0x0022;
            case 1317633238: goto L_0x0016;
            case 1941332754: goto L_0x0009;
            default: goto L_0x0007;
        };
    L_0x0007:
        goto L_0x00ac;
    L_0x0009:
        r0 = "visibility";
        r2 = r2.equals(r0);
        if (r2 == 0) goto L_0x00ac;
    L_0x0012:
        r2 = 10;
        goto L_0x00ad;
    L_0x0016:
        r0 = "mTranslationZ";
        r2 = r2.equals(r0);
        if (r2 == 0) goto L_0x00ac;
    L_0x001e:
        r2 = 14;
        goto L_0x00ad;
    L_0x0022:
        r0 = "curveFit";
        r2 = r2.equals(r0);
        if (r2 == 0) goto L_0x00ac;
    L_0x002a:
        r2 = 1;
        goto L_0x00ad;
    L_0x002d:
        r0 = "alpha";
        r2 = r2.equals(r0);
        if (r2 == 0) goto L_0x00ac;
    L_0x0035:
        r2 = 0;
        goto L_0x00ad;
    L_0x0038:
        r0 = "transitionPathRotate";
        r2 = r2.equals(r0);
        if (r2 == 0) goto L_0x00ac;
    L_0x0040:
        r2 = 11;
        goto L_0x00ad;
    L_0x0044:
        r0 = "elevation";
        r2 = r2.equals(r0);
        if (r2 == 0) goto L_0x00ac;
    L_0x004c:
        r2 = 2;
        goto L_0x00ad;
    L_0x004e:
        r0 = "rotation";
        r2 = r2.equals(r0);
        if (r2 == 0) goto L_0x00ac;
    L_0x0056:
        r2 = 4;
        goto L_0x00ad;
    L_0x0058:
        r0 = "scaleY";
        r2 = r2.equals(r0);
        if (r2 == 0) goto L_0x00ac;
    L_0x0060:
        r2 = 8;
        goto L_0x00ad;
    L_0x0063:
        r0 = "scaleX";
        r2 = r2.equals(r0);
        if (r2 == 0) goto L_0x00ac;
    L_0x006b:
        r2 = 7;
        goto L_0x00ad;
    L_0x006d:
        r0 = "translationY";
        r2 = r2.equals(r0);
        if (r2 == 0) goto L_0x00ac;
    L_0x0075:
        r2 = 13;
        goto L_0x00ad;
    L_0x0078:
        r0 = "translationX";
        r2 = r2.equals(r0);
        if (r2 == 0) goto L_0x00ac;
    L_0x0080:
        r2 = 12;
        goto L_0x00ad;
    L_0x0083:
        r0 = "rotationY";
        r2 = r2.equals(r0);
        if (r2 == 0) goto L_0x00ac;
    L_0x008b:
        r2 = 6;
        goto L_0x00ad;
    L_0x008d:
        r0 = "rotationX";
        r2 = r2.equals(r0);
        if (r2 == 0) goto L_0x00ac;
    L_0x0095:
        r2 = 5;
        goto L_0x00ad;
    L_0x0097:
        r0 = "transitionEasing";
        r2 = r2.equals(r0);
        if (r2 == 0) goto L_0x00ac;
    L_0x009f:
        r2 = 9;
        goto L_0x00ad;
    L_0x00a2:
        r0 = "motionProgress";
        r2 = r2.equals(r0);
        if (r2 == 0) goto L_0x00ac;
    L_0x00aa:
        r2 = 3;
        goto L_0x00ad;
    L_0x00ac:
        r2 = -1;
    L_0x00ad:
        switch(r2) {
            case 0: goto L_0x0114;
            case 1: goto L_0x010d;
            case 2: goto L_0x0106;
            case 3: goto L_0x00ff;
            case 4: goto L_0x00f8;
            case 5: goto L_0x00f1;
            case 6: goto L_0x00ea;
            case 7: goto L_0x00e3;
            case 8: goto L_0x00dc;
            case 9: goto L_0x00d5;
            case 10: goto L_0x00ce;
            case 11: goto L_0x00c7;
            case 12: goto L_0x00c0;
            case 13: goto L_0x00b9;
            case 14: goto L_0x00b2;
            default: goto L_0x00b0;
        };
    L_0x00b0:
        goto L_0x011a;
    L_0x00b2:
        r2 = r1.toFloat(r3);
        r1.mTranslationZ = r2;
        goto L_0x011a;
    L_0x00b9:
        r2 = r1.toFloat(r3);
        r1.mTranslationY = r2;
        goto L_0x011a;
    L_0x00c0:
        r2 = r1.toFloat(r3);
        r1.mTranslationX = r2;
        goto L_0x011a;
    L_0x00c7:
        r2 = r1.toFloat(r3);
        r1.mTransitionPathRotate = r2;
        goto L_0x011a;
    L_0x00ce:
        r2 = r1.toBoolean(r3);
        r1.mVisibility = r2;
        goto L_0x011a;
    L_0x00d5:
        r2 = r3.toString();
        r1.mTransitionEasing = r2;
        goto L_0x011a;
    L_0x00dc:
        r2 = r1.toFloat(r3);
        r1.mScaleY = r2;
        goto L_0x011a;
    L_0x00e3:
        r2 = r1.toFloat(r3);
        r1.mScaleX = r2;
        goto L_0x011a;
    L_0x00ea:
        r2 = r1.toFloat(r3);
        r1.mRotationY = r2;
        goto L_0x011a;
    L_0x00f1:
        r2 = r1.toFloat(r3);
        r1.mRotationX = r2;
        goto L_0x011a;
    L_0x00f8:
        r2 = r1.toFloat(r3);
        r1.mRotation = r2;
        goto L_0x011a;
    L_0x00ff:
        r2 = r1.toFloat(r3);
        r1.mProgress = r2;
        goto L_0x011a;
    L_0x0106:
        r2 = r1.toFloat(r3);
        r1.mElevation = r2;
        goto L_0x011a;
    L_0x010d:
        r2 = r1.toInt(r3);
        r1.mCurveFit = r2;
        goto L_0x011a;
    L_0x0114:
        r2 = r1.toFloat(r3);
        r1.mAlpha = r2;
    L_0x011a:
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.KeyAttributes.setValue(java.lang.String, java.lang.Object):void");
    }
}
