package com.transitionseverywhere.utils;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.os.Build;
import android.util.AbstractC0986b;
import android.util.Property;

@TargetApi(14)
/* renamed from: com.transitionseverywhere.utils.d */
/* loaded from: classes5.dex */
public abstract class AbstractC15905d<T> extends Property<T, Integer> {
    /* renamed from: a */
    public Integer get(T t) {
        return null;
    }

    /* renamed from: a */
    public abstract void mo24863a(T t, int i);

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.util.Property
    public /* synthetic */ void set(Object obj, Integer num) {
        m24862a((AbstractC15905d<T>) obj, num);
    }

    public AbstractC15905d() {
        super(Integer.class, null);
    }

    /* renamed from: a */
    public final void m24862a(T t, Integer num) {
        mo24863a((AbstractC15905d<T>) t, num.intValue());
    }

    @SuppressLint({"NewApi"})
    /* renamed from: a */
    public Property<T, Integer> m24865a() {
        return Build.VERSION.SDK_INT > 18 ? new AbstractC0986b<T>(null) { // from class: com.transitionseverywhere.utils.d.1
            @Override // android.util.AbstractC0986b
            /* renamed from: a */
            public void mo24860a(T t, int i) {
                AbstractC15905d.this.mo24863a((AbstractC15905d) t, i);
            }

            /* renamed from: a */
            public Integer get(T t) {
                return AbstractC15905d.this.get(t);
            }
        } : this;
    }
}
