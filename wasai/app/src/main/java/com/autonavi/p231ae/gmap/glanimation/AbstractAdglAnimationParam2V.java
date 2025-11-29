package com.autonavi.p231ae.gmap.glanimation;

/* renamed from: com.autonavi.ae.gmap.glanimation.AbstractAdglAnimationParam2V */
/* loaded from: classes.dex */
public class AbstractAdglAnimationParam2V extends AbstractAdglAnimationParam {
    public float fromXValue;
    public float fromYValue;
    public float toXValue;
    public float toYValue;

    public AbstractAdglAnimationParam2V() {
        reset();
    }

    @Override // com.autonavi.p231ae.gmap.glanimation.AbstractAdglAnimationParam
    public void reset() {
        super.reset();
        this.fromXValue = 0.0f;
        this.toXValue = 0.0f;
        this.fromYValue = 0.0f;
        this.toYValue = 0.0f;
    }

    public void setFromValue(float f, float f2) {
        this.fromXValue = f;
        this.fromYValue = f2;
        this.hasFromValue = true;
        this.hasCheckedParam = false;
    }

    public void setToValue(float f, float f2) {
        this.toXValue = f;
        this.toYValue = f2;
        this.hasToValue = true;
        this.hasCheckedParam = false;
    }

    public float getFromXValue() {
        return this.fromXValue;
    }

    public float getFromYValue() {
        return this.fromYValue;
    }

    public float getToXValue() {
        return this.toXValue;
    }

    public float getToYValue() {
        return this.toYValue;
    }

    public float getCurXValue() {
        float f = this.fromXValue;
        return f + ((this.toXValue - f) * this.mult);
    }

    public float getCurYValue() {
        float f = this.fromYValue;
        return f + ((this.toYValue - f) * this.mult);
    }

    @Override // com.autonavi.p231ae.gmap.glanimation.AbstractAdglAnimationParam
    public void checkParam() {
        this.needToCaculate = false;
        if (this.hasFromValue && this.hasToValue) {
            float f = this.toXValue - this.fromXValue;
            float f2 = this.toYValue - this.fromYValue;
            if (Math.abs(f) > 1.0E-4d || Math.abs(f2) > 1.0E-4d) {
                this.needToCaculate = true;
            }
        }
        this.hasCheckedParam = true;
    }
}
