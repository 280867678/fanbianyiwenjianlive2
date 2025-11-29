package com.github.ybq.android.spinkit.p184a;

import android.util.Property;

/* renamed from: com.github.ybq.android.spinkit.a.b */
/* loaded from: classes4.dex */
public abstract class AbstractC5851b<T> extends Property<T, Float> {
    /* renamed from: a */
    public abstract void mo51321a(T t, float f);

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.util.Property
    public /* synthetic */ void set(Object obj, Float f) {
        m51402a((AbstractC5851b<T>) obj, f);
    }

    public AbstractC5851b(String str) {
        super(Float.class, str);
    }

    /* renamed from: a */
    public final void m51402a(T t, Float f) {
        mo51321a((AbstractC5851b<T>) t, f.floatValue());
    }
}
