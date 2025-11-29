package com.slzhibo.library.utils.ucrop.model;

import android.graphics.RectF;

/* loaded from: classes2.dex */
public class ImageState {
    public RectF mCropRect;
    public float mCurrentAngle;
    public RectF mCurrentImageRect;
    public float mCurrentScale;

    public ImageState(RectF rectF, RectF rectF2, float f, float f2) {
        this.mCropRect = rectF;
        this.mCurrentImageRect = rectF2;
        this.mCurrentScale = f;
        this.mCurrentAngle = f2;
    }

    public RectF getCropRect() {
        return this.mCropRect;
    }

    public float getCurrentAngle() {
        return this.mCurrentAngle;
    }

    public RectF getCurrentImageRect() {
        return this.mCurrentImageRect;
    }

    public float getCurrentScale() {
        return this.mCurrentScale;
    }
}
