package defpackage;

import android.util.Property;

/* compiled from: IntProperty.java */
/* renamed from: q9  reason: default package */
/* loaded from: classes.dex */
public abstract class q9<T> extends Property<T, Integer> {
    public q9(String str) {
        super(Integer.class, str);
    }

    public abstract void a(T t, int i);

    public final void a(T t, Integer num) {
        a((q9<T>) t, num.intValue());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.util.Property
    public /* bridge */ /* synthetic */ void set(Object obj, Integer num) {
        a((q9<T>) obj, num);
    }
}
