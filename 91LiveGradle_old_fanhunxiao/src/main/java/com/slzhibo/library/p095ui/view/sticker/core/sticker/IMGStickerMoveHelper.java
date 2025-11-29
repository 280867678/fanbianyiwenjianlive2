package com.slzhibo.library.p095ui.view.sticker.core.sticker;

import android.graphics.Matrix;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import com.blankj.utilcode.util.ScreenUtils;

/* renamed from: com.slzhibo.library.ui.view.sticker.core.sticker.IMGStickerMoveHelper */
public class IMGStickerMoveHelper {

    /* renamed from: M */
    private static final Matrix f1906M = new Matrix();
    private View mView;

    /* renamed from: mX */
    private float f1907mX;

    /* renamed from: mY */
    private float f1908mY;

    public IMGStickerMoveHelper(View view) {
        this.mView = view;
    }

    public boolean onTouch(View view, MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.f1907mX = motionEvent.getX();
            this.f1908mY = motionEvent.getY();
            f1906M.reset();
            f1906M.setRotate(view.getRotation());
            return true;
        } else if (actionMasked != 2) {
            return false;
        } else {
            ViewGroup viewGroup = (ViewGroup) view.getParent();
            float[] fArr = {motionEvent.getX() - this.f1907mX, motionEvent.getY() - this.f1908mY};
            f1906M.mapPoints(fArr);
            if (((float) view.getLeft()) + this.mView.getTranslationX() + fArr[0] >= 0.0f && ((float) view.getLeft()) + this.mView.getTranslationX() + fArr[0] + ((float) (view.getRight() - view.getLeft())) <= ((float) viewGroup.getWidth())) {
                view.setTranslationX(this.mView.getTranslationX() + fArr[0]);
            } else if (((float) view.getLeft()) + this.mView.getTranslationX() + fArr[0] < 0.0f) {
                if (fArr[0] >= 0.0f) {
                    view.setTranslationX(this.mView.getTranslationX() + fArr[0]);
                }
            } else if (((float) view.getLeft()) + this.mView.getTranslationX() + fArr[0] + ((float) (view.getRight() - view.getLeft())) > ((float) viewGroup.getWidth()) && fArr[0] <= 0.0f) {
                view.setTranslationX(this.mView.getTranslationX() + fArr[0]);
            }
            if (((float) view.getTop()) + this.mView.getTranslationY() + fArr[1] >= ((float) ((ScreenUtils.getScreenHeight() / 10) + 0)) && ((((float) view.getTop()) + (this.mView.getTranslationY() + fArr[1])) + ((float) view.getBottom())) - ((float) view.getTop()) <= ((float) (viewGroup.getHeight() - (ScreenUtils.getScreenHeight() / 10)))) {
                view.setTranslationY(this.mView.getTranslationY() + fArr[1]);
            } else if (((float) view.getTop()) + this.mView.getTranslationY() + fArr[1] < 0.0f) {
                if (fArr[1] >= ((float) ((ScreenUtils.getScreenHeight() / 10) + 0))) {
                    view.setTranslationY(this.mView.getTranslationY() + fArr[1]);
                }
            } else if (((((float) view.getTop()) + (this.mView.getTranslationY() + fArr[1])) + ((float) view.getBottom())) - ((float) view.getTop()) > ((float) (viewGroup.getHeight() - (ScreenUtils.getScreenHeight() / 10))) && fArr[1] <= 0.0f) {
                view.setTranslationY(this.mView.getTranslationY() + fArr[1]);
            }
            return true;
        }
    }
}
