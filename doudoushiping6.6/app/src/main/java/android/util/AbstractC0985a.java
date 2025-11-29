package android.util;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;

@TargetApi(14)
/* renamed from: android.util.a */
/* loaded from: classes2.dex */
public abstract class AbstractC0985a<T> extends Property<T, Float> {
    /* renamed from: a */
    public abstract void m70526a(T t, float f);

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.util.Property
    @SuppressLint({"NewApi"})
    public /* synthetic */ void set(Object obj, Float f) {
        m70525a((AbstractC0985a<T>) obj, f);
    }

    public AbstractC0985a(String str) {
        super(Float.class, str);
    }

    @SuppressLint({"NewApi"})
    /* renamed from: a */
    public final void m70525a(T t, Float f) {
        m70526a((AbstractC0985a<T>) t, f.floatValue());
    }
}
