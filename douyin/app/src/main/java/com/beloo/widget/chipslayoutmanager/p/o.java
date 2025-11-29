package com.beloo.widget.chipslayoutmanager.p;

import android.graphics.Rect;

/* compiled from: Item.java */
/* loaded from: classes.dex */
public class o {

    /* renamed from: a  reason: collision with root package name */
    private Rect f3319a;

    /* renamed from: b  reason: collision with root package name */
    private int f3320b;

    public o(Rect rect, int i) {
        this.f3319a = rect;
        this.f3320b = i;
    }

    public int a() {
        return this.f3320b;
    }

    public Rect b() {
        return this.f3319a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && o.class == obj.getClass() && this.f3320b == ((o) obj).f3320b;
    }

    public int hashCode() {
        return this.f3320b;
    }
}
