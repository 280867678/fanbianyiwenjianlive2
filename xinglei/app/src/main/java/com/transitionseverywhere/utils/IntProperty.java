package com.transitionseverywhere.utils;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.os.Build;
import android.util.Property;

@TargetApi(14)
/* loaded from: classes12.dex */
public abstract class IntProperty<T> extends Property<T, Integer> {
    /* JADX WARN: Can't rename method to resolve collision */
    @Override // android.util.Property
    public Integer get(T t) {
        return null;
    }

    public abstract void setValue(T t, int i);

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.util.Property
    public /* bridge */ /* synthetic */ void set(Object obj, Integer num) {
        set2((IntProperty<T>) obj, num);
    }

    public IntProperty() {
        super(Integer.class, null);
    }

    /* renamed from: set  reason: avoid collision after fix types in other method */
    public final void set2(T t, Integer num) {
        setValue(t, num.intValue());
    }

    @SuppressLint({"NewApi"})
    public Property<T, Integer> optimize() {
        return Build.VERSION.SDK_INT > 18 ? new android.util.IntProperty<T>(null) { // from class: com.transitionseverywhere.utils.IntProperty.1
            @Override // android.util.IntProperty
            public void setValue(T t, int i) {
                IntProperty.this.setValue(t, i);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.util.Property
            public Integer get(T t) {
                return IntProperty.this.get((IntProperty) t);
            }
        } : this;
    }
}
