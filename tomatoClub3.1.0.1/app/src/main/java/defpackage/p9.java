package defpackage;

import android.util.Property;

/* compiled from: FloatProperty.java */
/* renamed from: p9  reason: default package */
/* loaded from: classes.dex */
public abstract class p9<T> extends Property<T, Float> {
    public p9(String str) {
        super(Float.class, str);
    }

    public abstract void a(T t, float f);

    public final void a(T t, Float f) {
        a((p9<T>) t, f.floatValue());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.util.Property
    public /* bridge */ /* synthetic */ void set(Object obj, Float f) {
        a((p9<T>) obj, f);
    }
}
