package com.transitionseverywhere.utils;

/* loaded from: classes6.dex */
public abstract class FloatProperty<T> extends android.util.FloatProperty<T> {
    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.util.FloatProperty, android.util.Property
    /* renamed from: get  reason: collision with other method in class */
    public /* bridge */ /* synthetic */ Float mo2365get(Object obj) {
        return mo2365get((FloatProperty<T>) obj);
    }

    public FloatProperty() {
        super(null);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // android.util.FloatProperty, android.util.Property
    /* renamed from: get */
    public Float mo2365get(T t) {
        return Float.valueOf(0.0f);
    }
}
