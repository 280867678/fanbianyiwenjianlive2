package com.transitionseverywhere.utils;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.os.Build;
import android.util.IntProperty;
import android.util.Property;

/* compiled from: IntProperty.java */
@TargetApi(14)
/* renamed from: com.transitionseverywhere.utils.d */
/* loaded from: classes2.dex */
public abstract class AbstractC6896d<T> extends Property<T, Integer> {
    /* renamed from: a */
    public Integer get(T t) {
        return null;
    }

    /* renamed from: a */
    public abstract void mo4461a(T t, int i);

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.util.Property
    public /* synthetic */ void set(Object obj, Integer num) {
        m4460a((AbstractC6896d<T>) obj, num);
    }

    public AbstractC6896d() {
        super(Integer.class, null);
    }

    /* renamed from: a */
    public final void m4460a(T t, Integer num) {
        mo4461a((AbstractC6896d<T>) t, num.intValue());
    }

    @SuppressLint({"NewApi"})
    /* renamed from: a */
    public Property<T, Integer> m4463a() {
        return Build.VERSION.SDK_INT > 18 ? new IntProperty<T>(null) { // from class: com.transitionseverywhere.utils.d.1
            @Override // android.util.IntProperty
            /* renamed from: a */
            public void mo4458a(T t, int i) {
                AbstractC6896d.this.mo4461a((AbstractC6896d) t, i);
            }

            /* renamed from: a */
            public Integer get(T t) {
                return AbstractC6896d.this.get(t);
            }
        } : this;
    }
}
