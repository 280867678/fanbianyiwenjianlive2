package com.github.ybq.android.spinkit.animation;

import android.util.Property;

/* loaded from: classes.dex */
public abstract class IntProperty<T> extends Property<T, Integer> {
    public IntProperty(String str) {
        super(Integer.class, str);
    }

    /* renamed from: a */
    public abstract void mo31203a(T t, int i);

    /* renamed from: a */
    public final void m31275a(T t, Integer num) {
        mo31203a((IntProperty<T>) t, num.intValue());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.util.Property
    public /* bridge */ /* synthetic */ void set(Object obj, Integer num) {
        m31275a((IntProperty<T>) obj, num);
    }
}
