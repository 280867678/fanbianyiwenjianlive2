package com.slzhibo.library.ui.view.sticker.core.sticker;

import android.graphics.Matrix;
import android.view.MotionEvent;
import android.view.View;
import android.view.View.OnTouchListener;
import com.slzhibo.library.ui.view.sticker.view.IMGStickerView;

public class IMGStickerAdjustHelper implements OnTouchListener {
    private static final String TAG = "IMGStickerAdjustHelper";
    private Matrix M = new Matrix();
    private float lastScale;
    private float mCenterX;
    private float mCenterY;
    private IMGStickerView mContainer;
    private double mDegrees;
    private double mRadius;
    private View mView;

    public IMGStickerAdjustHelper(IMGStickerView iMGStickerView, View view) {
        this.mView = view;
        this.mContainer = iMGStickerView;
        this.mView.setOnTouchListener(this);
    }

    public boolean onTouch(View view, MotionEvent motionEvent) {
        view = motionEvent.getAction();
        if (view == null) {
            view = motionEvent.getX();
            motionEvent = motionEvent.getY();
            this.mCenterY = 0.0f;
            this.mCenterX = 0.0f;
            float x = (this.mView.getX() + view) - this.mContainer.getPivotX();
            float y = (this.mView.getY() + motionEvent) - this.mContainer.getPivotY();
            this.mRadius = toLength(0.0f, 0.0f, x, y);
            this.mDegrees = toDegrees(y, x);
            this.M.setTranslate(x - view, y - motionEvent);
            return true;
        } else if (view != 2) {
            return false;
        } else {
            view = new float[]{motionEvent.getX(), motionEvent.getY()};
            view = toLength(0.0f, 0.0f, (this.mView.getX() + view[0]) - this.mContainer.getPivotX(), (this.mView.getY() + view[1]) - this.mContainer.getPivotY());
            float f = (float) (view / this.mRadius);
            this.mContainer.addScale(f);
            this.lastScale = f;
            this.mRadius = view;
            return true;
        }
    }

    private static double toDegrees(float f, float f2) {
        return Math.toDegrees(Math.atan2((double) f, (double) f2));
    }

    private static double toLength(float f, float f2, float f3, float f4) {
        f -= f3;
        f2 -= f4;
        return Math.sqrt((double) ((f * f) + (f2 * f2)));
    }
}
