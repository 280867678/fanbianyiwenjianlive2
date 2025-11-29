package com.slzhibo.library.ui.view.widget.pop.util.animation;

import android.util.Property;

public abstract class FloatPropertyCompat<T> extends Property<T, Float> {
    public abstract void setValue(T t, float f);

    public FloatPropertyCompat(String str) {
        super(Float.class, str);
    }

    public final void set(T t, Float f) {
        setValue(t, f.floatValue());
    }
}
