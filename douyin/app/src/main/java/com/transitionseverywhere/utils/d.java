package com.transitionseverywhere.utils;

import a.a.b;
import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.os.Build;
import android.util.Property;

/* compiled from: IntProperty.java */
@TargetApi(14)
/* loaded from: classes2.dex */
public abstract class d<T> extends Property<T, Integer> {

    /* compiled from: IntProperty.java */
    /* loaded from: classes2.dex */
    class a extends b<T> {
        a(String str) {
            super(str);
        }

        @Override // a.a.b
        public void a(T t, int i) {
            d.this.a((d) t, i);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.util.Property
        public Integer get(T t) {
            return d.this.get((d) t);
        }
    }

    public d() {
        super(Integer.class, null);
    }

    public abstract void a(T t, int i);

    public final void a(T t, Integer num) {
        a((d<T>) t, num.intValue());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // android.util.Property
    public Integer get(T t) {
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.util.Property
    public /* bridge */ /* synthetic */ void set(Object obj, Integer num) {
        a((d<T>) obj, num);
    }

    @SuppressLint({"NewApi"})
    public Property<T, Integer> a() {
        return Build.VERSION.SDK_INT > 18 ? new a(null) : this;
    }
}
