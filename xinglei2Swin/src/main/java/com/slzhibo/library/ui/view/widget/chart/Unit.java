package com.slzhibo.library.ui.view.widget.chart;

import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.animation.ValueAnimator.AnimatorUpdateListener;
import android.graphics.PointF;
import android.util.Log;

public class Unit implements Comparable<Unit>, Cloneable {
    static long DURATION = 800;
    private ValueAnimator VALUEANIMATOR = ValueAnimator.ofFloat(new float[]{0.0f, 1.0f});
    private String extX;
    private float percent = 1.0f;
    private float value;
    private PointF xy;

    public Unit(float f) {
        this.value = f;
    }

    public Unit(float f, String str) {
        this.value = f;
        this.extX = str;
    }

    public float getValue() {
        return this.value;
    }

    public int getFormatValue() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("原始值：");
        stringBuilder.append(this.value);
        Log.i("meme", stringBuilder.toString());
        return Math.round(this.value);
    }

    void setXY(PointF pointF) {
        this.xy = pointF;
    }

    PointF getXY() {
        return this.xy;
    }

    void setPercent(float f) {
        this.percent = f;
    }

    float getPercent() {
        return this.percent;
    }

    public void setExtX(String str) {
        this.extX = str;
    }

    String getExtX() {
        return this.extX;
    }

    void cancelToEndAnim() {
        if (this.VALUEANIMATOR.isRunning()) {
            this.VALUEANIMATOR.cancel();
        }
        this.percent = 1.0f;
    }

    void startAnim(TimeInterpolator timeInterpolator) {
        if (this.percent <= 0.0f) {
            if (!this.VALUEANIMATOR.isRunning()) {
                if (((double) Math.abs((int) this.value)) < 0.1d) {
                    this.percent = 1.0f;
                    return;
                }
                this.VALUEANIMATOR.setFloatValues(new float[]{0.0f, 1.0f});
                this.VALUEANIMATOR.setDuration(DURATION);
                this.VALUEANIMATOR.setInterpolator(timeInterpolator);
                this.VALUEANIMATOR.addUpdateListener(new AnimatorUpdateListener() {
                    public void onAnimationUpdate(ValueAnimator valueAnimator) {
                        Unit.this.percent = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                    }
                });
                this.VALUEANIMATOR.start();
            }
        }
    }

    public int compareTo(Unit unit) {
        float f = this.value;
        unit = unit.value;
        if (f == unit) {
            return null;
        }
        return f > unit ? 1 : -1;
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean equals(java.lang.Object r4) {
        /*
        r3 = this;
        r0 = r4 instanceof com.slzhibo.library.ui.view.widget.chart.Unit;
        r1 = 0;
        if (r0 != 0) goto L_0x0006;
    L_0x0005:
        return r1;
    L_0x0006:
        r4 = (com.slzhibo.library.ui.view.widget.chart.Unit) r4;
        r0 = r3.value;
        r2 = r4.value;
        r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1));
        if (r0 != 0) goto L_0x0016;
    L_0x0010:
        r0 = r3.extX;
        r2 = r4.extX;
        if (r0 == r2) goto L_0x0022;
    L_0x0016:
        r0 = r3.extX;
        if (r0 == 0) goto L_0x0023;
    L_0x001a:
        r4 = r4.extX;
        r4 = r0.equals(r4);
        if (r4 == 0) goto L_0x0023;
    L_0x0022:
        r1 = 1;
    L_0x0023:
        return r1;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.ui.view.widget.chart.Unit.equals(java.lang.Object):boolean");
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Unit{xy=");
        stringBuilder.append(this.xy);
        stringBuilder.append(",value =");
        stringBuilder.append(this.value);
        stringBuilder.append('}');
        return stringBuilder.toString();
    }

    protected Unit clone() {
        try {
            return (Unit) super.clone();
        } catch (CloneNotSupportedException e) {
            e.printStackTrace();
            return null;
        }
    }
}
