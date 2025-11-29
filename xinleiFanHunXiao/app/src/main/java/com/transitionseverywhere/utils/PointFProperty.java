package com.transitionseverywhere.utils;

import android.annotation.TargetApi;
import android.graphics.PointF;
import android.util.Property;

@TargetApi(14)
/* loaded from: classes12.dex */
public abstract class PointFProperty<T> extends Property<T, PointF> {
    /* JADX WARN: Can't rename method to resolve collision */
    @Override // android.util.Property
    public PointF get(T t) {
        return null;
    }

    public PointFProperty() {
        super(PointF.class, null);
    }
}
