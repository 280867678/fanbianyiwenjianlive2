package com.transitionseverywhere.utils;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.os.Build.VERSION;
import android.util.Property;

@TargetApi(14)
public abstract class IntProperty<T> extends Property<T, Integer> {
    public Integer get(T t) {
        return null;
    }

    public abstract void setValue(T t, int i);

    public IntProperty() {
        super(Integer.class, null);
    }

    public final void set(T t, Integer num) {
        setValue(t, num.intValue());
    }

    @SuppressLint({"NewApi"})
    public Property<T, Integer> optimize() {
        return VERSION.SDK_INT > 18 ? new android.util.IntProperty<T>(null) {
            public void setValue(T t, int i) {
                IntProperty.this.setValue(t, i);
            }

            public Integer get(T t) {
                return IntProperty.this.get((Object) t);
            }
        } : this;
    }
}
