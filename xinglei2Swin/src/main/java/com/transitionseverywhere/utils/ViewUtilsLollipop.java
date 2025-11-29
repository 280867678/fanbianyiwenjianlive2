package com.transitionseverywhere.utils;

import android.annotation.TargetApi;
import android.graphics.Matrix;
import android.view.View;
import android.view.ViewGroup;
import java.lang.reflect.Method;

@TargetApi(21)
class ViewUtilsLollipop extends ViewUtilsKitKat {
    private static final Class CLASS_GhostView = ReflectionUtils.getClass("android.view.GhostView");
    private static final Method METHOD_addGhost = ReflectionUtils.getMethod(CLASS_GhostView, "addGhost", View.class, ViewGroup.class, Matrix.class);
    private static final Method METHOD_removeGhost = ReflectionUtils.getMethod(CLASS_GhostView, "removeGhost", View.class);
    private static final Method METHOD_setAnimationMatrix = ReflectionUtils.getMethod(View.class, "setAnimationMatrix", Matrix.class);
    private static final Method METHOD_transformMatrixToGlobal = ReflectionUtils.getMethod(View.class, "transformMatrixToGlobal", Matrix.class);
    private static final Method METHOD_transformMatrixToLocal = ReflectionUtils.getMethod(View.class, "transformMatrixToLocal", Matrix.class);

    ViewUtilsLollipop() {
    }

    public void transformMatrixToGlobal(View view, Matrix matrix) {
        ReflectionUtils.invoke((Object) view, null, METHOD_transformMatrixToGlobal, (Object) matrix);
    }

    public void transformMatrixToLocal(View view, Matrix matrix) {
        ReflectionUtils.invoke((Object) view, null, METHOD_transformMatrixToLocal, (Object) matrix);
    }

    public void setAnimationMatrix(View view, Matrix matrix) {
        ReflectionUtils.invoke((Object) view, null, METHOD_setAnimationMatrix, (Object) matrix);
    }

    public View addGhostView(View view, ViewGroup viewGroup, Matrix matrix) {
        return (View) ReflectionUtils.invoke(null, null, METHOD_addGhost, view, viewGroup, matrix);
    }

    public void removeGhostView(View view) {
        ReflectionUtils.invoke((Object) view, null, METHOD_removeGhost, (Object) view);
    }

    public void setTransitionName(View view, String str) {
        view.setTransitionName(str);
    }

    public String getTransitionName(View view) {
        return view.getTransitionName();
    }

    public float getTranslationZ(View view) {
        return view.getTranslationZ();
    }

    public void setTranslationZ(View view, float f) {
        view.setTranslationZ(f);
    }
}
