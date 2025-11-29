package com.autonavi.amap.mapcore.animation;

import com.amap.api.maps.model.LatLng;

/* loaded from: classes.dex */
public class GLTranslateAnimation extends GLAnimation {
    public double mToXDelta;
    public double mToYDelta;
    public double mFromXDelta = 0.0d;
    public double mFromYDelta = 0.0d;
    public double mCurXDelta = 0.0d;
    public double mCurYDelta = 0.0d;

    public GLTranslateAnimation(LatLng latLng) {
        this.mToXDelta = 0.0d;
        this.mToYDelta = 0.0d;
        this.mToXDelta = latLng.longitude;
        this.mToYDelta = latLng.latitude;
    }

    public void setFromPoint(LatLng latLng) {
        this.mFromXDelta = latLng.longitude;
        this.mFromYDelta = latLng.latitude;
    }

    @Override // com.autonavi.amap.mapcore.animation.GLAnimation
    protected void applyTransformation(float f, GLTransformation gLTransformation) {
        double d = this.mFromXDelta;
        this.mCurXDelta = d;
        this.mCurYDelta = this.mFromYDelta;
        double d2 = this.mToXDelta;
        if (d != d2) {
            this.mCurXDelta = d + ((d2 - d) * f);
        }
        double d3 = this.mFromYDelta;
        double d4 = this.mToYDelta;
        if (d3 != d4) {
            this.mCurYDelta = d3 + ((d4 - d3) * f);
        }
        gLTransformation.f12354x = this.mCurXDelta;
        gLTransformation.f12355y = this.mCurYDelta;
    }
}
