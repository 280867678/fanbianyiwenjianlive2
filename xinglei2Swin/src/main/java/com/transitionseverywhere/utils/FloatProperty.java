package com.transitionseverywhere.utils;

import android.annotation.SuppressLint;

@SuppressLint({"NewApi, Override"})
public abstract class FloatProperty<T> extends android.util.FloatProperty<T> {
    public Float get(T t) {
        return null;
    }

    public FloatProperty() {
        super(null);
    }
}
