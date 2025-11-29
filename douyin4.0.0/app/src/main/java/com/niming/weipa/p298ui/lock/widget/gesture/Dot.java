package com.niming.weipa.p298ui.lock.widget.gesture;

import java.io.Serializable;

/* renamed from: com.niming.weipa.ui.lock.widget.gesture.Dot */
/* loaded from: classes2.dex */
public class Dot implements Serializable {
    private int index;
    private boolean isSelected;

    /* renamed from: x */
    private float f31060x;

    /* renamed from: y */
    private float f31061y;

    public Dot(float f, float f2, int i) {
        this.f31060x = f;
        this.f31061y = f2;
        this.index = i;
    }

    public float getX() {
        return this.f31060x;
    }

    public void setX(float f) {
        this.f31060x = f;
    }

    public float getY() {
        return this.f31061y;
    }

    public void setY(float f) {
        this.f31061y = f;
    }

    public boolean isSelected() {
        return this.isSelected;
    }

    public void setSelected(boolean z) {
        this.isSelected = z;
    }

    public int getIndex() {
        return this.index;
    }

    public void setIndex(int i) {
        this.index = i;
    }
}
