package androidx.transition;

import android.annotation.SuppressLint;
import android.graphics.Matrix;
import android.util.Log;
import android.view.View;
import android.view.ViewParent;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

class ViewUtilsBase {
    private static final String TAG = "ViewUtilsBase";
    private static final int VISIBILITY_MASK = 12;
    private static boolean sSetFrameFetched;
    private static Method sSetFrameMethod;
    private static Field sViewFlagsField;
    private static boolean sViewFlagsFieldFetched;
    private float[] mMatrixValues;

    ViewUtilsBase() {
    }

    public void setTransitionAlpha(@NonNull View view, float f) {
        Float f2 = (Float) view.getTag(R.id.save_non_transition_alpha);
        if (f2 != null) {
            view.setAlpha(f2.floatValue() * f);
        } else {
            view.setAlpha(f);
        }
    }

    public float getTransitionAlpha(@NonNull View view) {
        Float f = (Float) view.getTag(R.id.save_non_transition_alpha);
        if (f != null) {
            return view.getAlpha() / f.floatValue();
        }
        return view.getAlpha();
    }

    public void saveNonTransitionAlpha(@NonNull View view) {
        if (view.getTag(R.id.save_non_transition_alpha) == null) {
            view.setTag(R.id.save_non_transition_alpha, Float.valueOf(view.getAlpha()));
        }
    }

    public void clearNonTransitionAlpha(@NonNull View view) {
        if (view.getVisibility() == 0) {
            view.setTag(R.id.save_non_transition_alpha, null);
        }
    }

    public void transformMatrixToGlobal(@NonNull View view, @NonNull Matrix matrix) {
        ViewParent parent = view.getParent();
        if (parent instanceof View) {
            View view2 = (View) parent;
            transformMatrixToGlobal(view2, matrix);
            matrix.preTranslate((float) (-view2.getScrollX()), (float) (-view2.getScrollY()));
        }
        matrix.preTranslate((float) view.getLeft(), (float) view.getTop());
        view = view.getMatrix();
        if (!view.isIdentity()) {
            matrix.preConcat(view);
        }
    }

    public void transformMatrixToLocal(@NonNull View view, @NonNull Matrix matrix) {
        ViewParent parent = view.getParent();
        if (parent instanceof View) {
            View view2 = (View) parent;
            transformMatrixToLocal(view2, matrix);
            matrix.postTranslate((float) view2.getScrollX(), (float) view2.getScrollY());
        }
        matrix.postTranslate((float) (-view.getLeft()), (float) (-view.getTop()));
        view = view.getMatrix();
        if (!view.isIdentity()) {
            Matrix matrix2 = new Matrix();
            if (view.invert(matrix2) != null) {
                matrix.postConcat(matrix2);
            }
        }
    }

    public void setAnimationMatrix(@NonNull View view, @Nullable Matrix matrix) {
        if (matrix != null) {
            if (!matrix.isIdentity()) {
                float[] fArr = this.mMatrixValues;
                if (fArr == null) {
                    fArr = new float[9];
                    this.mMatrixValues = fArr;
                }
                matrix.getValues(fArr);
                matrix = fArr[3];
                float sqrt = ((float) Math.sqrt((double) (1.0f - (matrix * matrix)))) * ((float) (fArr[0] < 0.0f ? -1 : 1));
                matrix = (float) Math.toDegrees(Math.atan2((double) matrix, (double) sqrt));
                float f = fArr[0] / sqrt;
                float f2 = fArr[4] / sqrt;
                sqrt = fArr[2];
                float f3 = fArr[5];
                view.setPivotX(0.0f);
                view.setPivotY(0.0f);
                view.setTranslationX(sqrt);
                view.setTranslationY(f3);
                view.setRotation(matrix);
                view.setScaleX(f);
                view.setScaleY(f2);
                return;
            }
        }
        view.setPivotX((float) (view.getWidth() / 2));
        view.setPivotY((float) (view.getHeight() / 2));
        view.setTranslationX(0.0f);
        view.setTranslationY(0.0f);
        view.setScaleX(1.0f);
        view.setScaleY(1.0f);
        view.setRotation(0.0f);
    }

    public void setLeftTopRightBottom(@androidx.annotation.NonNull android.view.View r4, int r5, int r6, int r7, int r8) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r3 = this;
        r3.fetchSetFrame();
        r0 = sSetFrameMethod;
        if (r0 == 0) goto L_0x0035;
    L_0x0007:
        r1 = 4;
        r1 = new java.lang.Object[r1];	 Catch:{ IllegalAccessException -> 0x0035, InvocationTargetException -> 0x002a }
        r2 = 0;	 Catch:{ IllegalAccessException -> 0x0035, InvocationTargetException -> 0x002a }
        r5 = java.lang.Integer.valueOf(r5);	 Catch:{ IllegalAccessException -> 0x0035, InvocationTargetException -> 0x002a }
        r1[r2] = r5;	 Catch:{ IllegalAccessException -> 0x0035, InvocationTargetException -> 0x002a }
        r5 = 1;	 Catch:{ IllegalAccessException -> 0x0035, InvocationTargetException -> 0x002a }
        r6 = java.lang.Integer.valueOf(r6);	 Catch:{ IllegalAccessException -> 0x0035, InvocationTargetException -> 0x002a }
        r1[r5] = r6;	 Catch:{ IllegalAccessException -> 0x0035, InvocationTargetException -> 0x002a }
        r5 = 2;	 Catch:{ IllegalAccessException -> 0x0035, InvocationTargetException -> 0x002a }
        r6 = java.lang.Integer.valueOf(r7);	 Catch:{ IllegalAccessException -> 0x0035, InvocationTargetException -> 0x002a }
        r1[r5] = r6;	 Catch:{ IllegalAccessException -> 0x0035, InvocationTargetException -> 0x002a }
        r5 = 3;	 Catch:{ IllegalAccessException -> 0x0035, InvocationTargetException -> 0x002a }
        r6 = java.lang.Integer.valueOf(r8);	 Catch:{ IllegalAccessException -> 0x0035, InvocationTargetException -> 0x002a }
        r1[r5] = r6;	 Catch:{ IllegalAccessException -> 0x0035, InvocationTargetException -> 0x002a }
        r0.invoke(r4, r1);	 Catch:{ IllegalAccessException -> 0x0035, InvocationTargetException -> 0x002a }
        goto L_0x0035;
    L_0x002a:
        r4 = move-exception;
        r5 = new java.lang.RuntimeException;
        r4 = r4.getCause();
        r5.<init>(r4);
        throw r5;
    L_0x0035:
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.ViewUtilsBase.setLeftTopRightBottom(android.view.View, int, int, int, int):void");
    }

    public void setTransitionVisibility(@androidx.annotation.NonNull android.view.View r4, int r5) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r3 = this;
        r0 = sViewFlagsFieldFetched;
        if (r0 != 0) goto L_0x001e;
    L_0x0004:
        r0 = 1;
        r1 = android.view.View.class;	 Catch:{ NoSuchFieldException -> 0x0015 }
        r2 = "mViewFlags";	 Catch:{ NoSuchFieldException -> 0x0015 }
        r1 = r1.getDeclaredField(r2);	 Catch:{ NoSuchFieldException -> 0x0015 }
        sViewFlagsField = r1;	 Catch:{ NoSuchFieldException -> 0x0015 }
        r1 = sViewFlagsField;	 Catch:{ NoSuchFieldException -> 0x0015 }
        r1.setAccessible(r0);	 Catch:{ NoSuchFieldException -> 0x0015 }
        goto L_0x001c;
    L_0x0015:
        r1 = "ViewUtilsBase";
        r2 = "fetchViewFlagsField: ";
        android.util.Log.i(r1, r2);
    L_0x001c:
        sViewFlagsFieldFetched = r0;
    L_0x001e:
        r0 = sViewFlagsField;
        if (r0 == 0) goto L_0x002e;
    L_0x0022:
        r0 = r0.getInt(r4);	 Catch:{ IllegalAccessException -> 0x002e }
        r1 = sViewFlagsField;	 Catch:{ IllegalAccessException -> 0x002e }
        r0 = r0 & -13;	 Catch:{ IllegalAccessException -> 0x002e }
        r5 = r5 | r0;	 Catch:{ IllegalAccessException -> 0x002e }
        r1.setInt(r4, r5);	 Catch:{ IllegalAccessException -> 0x002e }
    L_0x002e:
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.ViewUtilsBase.setTransitionVisibility(android.view.View, int):void");
    }

    @SuppressLint({"PrivateApi"})
    private void fetchSetFrame() {
        if (!sSetFrameFetched) {
            try {
                sSetFrameMethod = View.class.getDeclaredMethod("setFrame", new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, Integer.TYPE});
                sSetFrameMethod.setAccessible(true);
            } catch (Throwable e) {
                Log.i(TAG, "Failed to retrieve setFrame method", e);
            }
            sSetFrameFetched = true;
        }
    }
}
