package com.slzhibo.library.utils.ucrop.util;

import android.view.MotionEvent;
import androidx.annotation.NonNull;

public class RotationGestureDetector {
    private static final int INVALID_POINTER_INDEX = -1;
    private float fX;
    private float fY;
    private float mAngle;
    private boolean mIsFirstTouch;
    private OnRotationGestureListener mListener;
    private int mPointerIndex1 = -1;
    private int mPointerIndex2 = -1;
    private float sX;
    private float sY;

    public interface OnRotationGestureListener {
        boolean onRotation(RotationGestureDetector rotationGestureDetector);
    }

    public static class SimpleOnRotationGestureListener implements OnRotationGestureListener {
        public boolean onRotation(RotationGestureDetector rotationGestureDetector) {
            return false;
        }
    }

    public RotationGestureDetector(OnRotationGestureListener onRotationGestureListener) {
        this.mListener = onRotationGestureListener;
    }

    public float getAngle() {
        return this.mAngle;
    }

    public boolean onTouchEvent(@NonNull MotionEvent motionEvent) {
        RotationGestureDetector rotationGestureDetector = this;
        MotionEvent motionEvent2 = motionEvent;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            rotationGestureDetector.sX = motionEvent.getX();
            rotationGestureDetector.sY = motionEvent.getY();
            rotationGestureDetector.mPointerIndex1 = motionEvent2.findPointerIndex(motionEvent2.getPointerId(0));
            rotationGestureDetector.mAngle = 0.0f;
            rotationGestureDetector.mIsFirstTouch = true;
        } else if (actionMasked == 1) {
            rotationGestureDetector.mPointerIndex1 = -1;
        } else if (actionMasked != 2) {
            if (actionMasked == 5) {
                rotationGestureDetector.fX = motionEvent.getX();
                rotationGestureDetector.fY = motionEvent.getY();
                rotationGestureDetector.mPointerIndex2 = motionEvent2.findPointerIndex(motionEvent2.getPointerId(motionEvent.getActionIndex()));
                rotationGestureDetector.mAngle = 0.0f;
                rotationGestureDetector.mIsFirstTouch = true;
            } else if (actionMasked == 6) {
                rotationGestureDetector.mPointerIndex2 = -1;
            }
        } else if (!(rotationGestureDetector.mPointerIndex1 == -1 || rotationGestureDetector.mPointerIndex2 == -1 || motionEvent.getPointerCount() <= rotationGestureDetector.mPointerIndex2)) {
            float x = motionEvent2.getX(rotationGestureDetector.mPointerIndex1);
            float y = motionEvent2.getY(rotationGestureDetector.mPointerIndex1);
            float x2 = motionEvent2.getX(rotationGestureDetector.mPointerIndex2);
            float y2 = motionEvent2.getY(rotationGestureDetector.mPointerIndex2);
            if (rotationGestureDetector.mIsFirstTouch) {
                rotationGestureDetector.mAngle = 0.0f;
                rotationGestureDetector.mIsFirstTouch = false;
            } else {
                calculateAngleBetweenLines(rotationGestureDetector.fX, rotationGestureDetector.fY, rotationGestureDetector.sX, rotationGestureDetector.sY, x2, y2, x, y);
            }
            OnRotationGestureListener onRotationGestureListener = rotationGestureDetector.mListener;
            if (onRotationGestureListener != null) {
                onRotationGestureListener.onRotation(this);
            }
            rotationGestureDetector.fX = x2;
            rotationGestureDetector.fY = y2;
            rotationGestureDetector.sX = x;
            rotationGestureDetector.sY = y;
        }
        return true;
    }

    private float calculateAngleBetweenLines(float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8) {
        return calculateAngleDelta((float) Math.toDegrees((double) ((float) Math.atan2((double) (f2 - f4), (double) (f - f3)))), (float) Math.toDegrees((double) ((float) Math.atan2((double) (f6 - f8), (double) (f5 - f7)))));
    }

    private float calculateAngleDelta(float f, float f2) {
        this.mAngle = (f2 % 360.0f) - (f % 360.0f);
        f = this.mAngle;
        if (f < -180.0f) {
            this.mAngle = f + 360.0f;
        } else if (f > 180.0f) {
            this.mAngle = f - 360.0f;
        }
        return this.mAngle;
    }
}
