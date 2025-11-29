package com.transitionseverywhere.utils;

import android.annotation.TargetApi;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PointF;

@TargetApi(14)
public class PathAnimatorCompat extends BasePointFAnimator {
    private float mPathLength;
    private PathMeasure mPathMeasure;
    private float[] mTempArray = new float[2];

    private PathAnimatorCompat(Object obj, PointFProperty pointFProperty) {
        super(obj, pointFProperty);
    }

    public static <T> PathAnimatorCompat ofPointF(T t, PointFProperty<T> pointFProperty, Path path) {
        if (t == null || pointFProperty == null || path == null) {
            return null;
        }
        PathAnimatorCompat pathAnimatorCompat = new PathAnimatorCompat(t, pointFProperty);
        pathAnimatorCompat.mPathMeasure = new PathMeasure(path, null);
        pathAnimatorCompat.mPathLength = pathAnimatorCompat.mPathMeasure.getLength();
        return pathAnimatorCompat;
    }

    protected void applyAnimatedFraction(PointF pointF, float f) {
        if (f < 0.0f) {
            f = 0.0f;
        }
        if (f > 1.0f) {
            f = 1.0f;
        }
        this.mPathMeasure.getPosTan(f * this.mPathLength, this.mTempArray, null);
        f = this.mTempArray;
        pointF.set(f[0], f[1]);
    }
}
