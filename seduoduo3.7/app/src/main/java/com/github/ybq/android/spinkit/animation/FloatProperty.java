package com.github.ybq.android.spinkit.animation;

import android.util.Property;

/* loaded from: classes.dex */
public abstract class FloatProperty<T> extends Property<T, Float> {
    public FloatProperty(String str) {
        super(Float.class, str);
    }

    /* renamed from: a */
    public abstract void mo31194a(T t, float f);

    /* renamed from: a */
    public final void m31276a(T t, Float f) {
        mo31194a((FloatProperty<T>) t, f.floatValue());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.util.Property
    public /* bridge */ /* synthetic */ void set(Object obj, Float f) {
        m31276a((FloatProperty<T>) obj, f);
    }
}
