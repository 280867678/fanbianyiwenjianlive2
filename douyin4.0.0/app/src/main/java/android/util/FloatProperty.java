package android.util;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;

@TargetApi(14)
/* renamed from: android.util.a */
/* loaded from: classes.dex */
public abstract class FloatProperty<T> extends Property<T, Float> {
    /* renamed from: a */
    public abstract void m43880a(T t, float f);

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.util.Property
    @SuppressLint({"NewApi"})
    public /* synthetic */ void set(Object obj, Float f) {
        m43879a((FloatProperty<T>) obj, f);
    }

    public FloatProperty(String str) {
        super(Float.class, str);
    }

    @SuppressLint({"NewApi"})
    /* renamed from: a */
    public final void m43879a(T t, Float f) {
        m43880a((FloatProperty<T>) t, f.floatValue());
    }
}
