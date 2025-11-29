package com.slzhibo.library.p095ui.view.widget.chart;

import android.animation.ValueAnimator;
import android.graphics.PointF;
import android.util.Log;

/* renamed from: com.slzhibo.library.ui.view.widget.chart.Unit */
public class Unit implements Comparable<Unit>, Cloneable {
    private ValueAnimator VALUEANIMATOR = ValueAnimator.ofFloat(0.0f, 1.0f);
    private String extX;
    private float percent = 1.0f;
    private float value;

    /* renamed from: xy */
    private PointF f1914xy;

    public Unit(float f) {
        this.value = f;
    }

    public float getValue() {
        return this.value;
    }

    public int getFormatValue() {
        Log.i("meme", "原始值：" + this.value);
        return Math.round(this.value);
    }

    /* access modifiers changed from: package-private */
    public void setXY(PointF pointF) {
        this.f1914xy = pointF;
    }

    /* access modifiers changed from: package-private */
    public PointF getXY() {
        return this.f1914xy;
    }

    /* access modifiers changed from: package-private */
    public float getPercent() {
        return this.percent;
    }

    /* access modifiers changed from: package-private */
    public void cancelToEndAnim() {
        if (this.VALUEANIMATOR.isRunning()) {
            this.VALUEANIMATOR.cancel();
        }
        this.percent = 1.0f;
    }

    public int compareTo(Unit unit) {
        float f = this.value;
        float f2 = unit.value;
        if (f == f2) {
            return 0;
        }
        return f > f2 ? 1 : -1;
    }

    public boolean equals(Object obj) {
        String str;
        if (!(obj instanceof Unit)) {
            return false;
        }
        Unit unit = (Unit) obj;
        if ((this.value != unit.value || this.extX != unit.extX) && ((str = this.extX) == null || !str.equals(unit.extX))) {
            return false;
        }
        return true;
    }

    public String toString() {
        return "Unit{xy=" + this.f1914xy + ",value =" + this.value + '}';
    }

    /* access modifiers changed from: protected */
    @Override // java.lang.Object
    public Unit clone() {
        try {
            return (Unit) super.clone();
        } catch (CloneNotSupportedException e) {
            e.printStackTrace();
            return null;
        }
    }
}
