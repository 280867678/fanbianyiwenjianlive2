package com.beloo.widget.chipslayoutmanager.p117b;

import android.graphics.Rect;

/* renamed from: com.beloo.widget.chipslayoutmanager.b.o */
/* loaded from: classes.dex */
public class Item {

    /* renamed from: a */
    private Rect f10317a;

    /* renamed from: b */
    private int f10318b;

    public Item(Rect rect, int i) {
        this.f10317a = rect;
        this.f10318b = i;
    }

    /* renamed from: a */
    public Rect m28266a() {
        return this.f10317a;
    }

    /* renamed from: b */
    public int m28265b() {
        return this.f10318b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && getClass() == obj.getClass() && this.f10318b == ((Item) obj).f10318b;
    }

    public int hashCode() {
        return this.f10318b;
    }
}
