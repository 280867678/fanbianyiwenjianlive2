package com.github.ybq.android.spinkit.p184a;

import android.util.Property;

/* renamed from: com.github.ybq.android.spinkit.a.c */
/* loaded from: classes4.dex */
public abstract class AbstractC5852c<T> extends Property<T, Integer> {
    /* renamed from: a */
    public abstract void mo51326a(T t, int i);

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.util.Property
    public /* synthetic */ void set(Object obj, Integer num) {
        m51401a((AbstractC5852c<T>) obj, num);
    }

    public AbstractC5852c(String str) {
        super(Integer.class, str);
    }

    /* renamed from: a */
    public final void m51401a(T t, Integer num) {
        mo51326a((AbstractC5852c<T>) t, num.intValue());
    }
}
