package android.util;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;

@TargetApi(14)
/* renamed from: android.util.b */
/* loaded from: classes.dex */
public abstract class IntProperty<T> extends Property<T, Integer> {
    /* renamed from: a */
    public abstract void mo4542a(T t, int i);

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.util.Property
    @SuppressLint({"NewApi"})
    public /* synthetic */ void set(Object obj, Integer num) {
        m38944a((IntProperty<T>) obj, num);
    }

    public IntProperty(String str) {
        super(Integer.class, str);
    }

    @SuppressLint({"NewApi"})
    /* renamed from: a */
    public final void m38944a(T t, Integer num) {
        mo4542a((IntProperty<T>) t, num.intValue());
    }
}
