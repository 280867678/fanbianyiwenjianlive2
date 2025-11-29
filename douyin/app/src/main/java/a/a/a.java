package a.a;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.util.Property;

/* compiled from: FloatProperty.java */
@TargetApi(14)
/* loaded from: classes.dex */
public abstract class a<T> extends Property<T, Float> {
    public a(String str) {
        super(Float.class, str);
    }

    public abstract void a(T t, float f);

    @SuppressLint({"NewApi"})
    public final void a(T t, Float f) {
        a((a<T>) t, f.floatValue());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.util.Property
    @SuppressLint({"NewApi"})
    public /* bridge */ /* synthetic */ void set(Object obj, Float f) {
        a((a<T>) obj, f);
    }
}
