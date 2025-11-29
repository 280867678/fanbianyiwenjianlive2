package com.beloo.widget.chipslayoutmanager.p124b;

import android.graphics.Rect;

/* renamed from: com.beloo.widget.chipslayoutmanager.b.o */
/* loaded from: classes.dex */
public class Item {

    /* renamed from: a */
    private Rect f11847a;

    /* renamed from: b */
    private int f11848b;

    public Item(Rect rect, int i) {
        this.f11847a = rect;
        this.f11848b = i;
    }

    /* renamed from: a */
    public Rect m32114a() {
        return this.f11847a;
    }

    /* renamed from: b */
    public int m32113b() {
        return this.f11848b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && getClass() == obj.getClass() && this.f11848b == ((Item) obj).f11848b;
    }

    public int hashCode() {
        return this.f11848b;
    }
}
