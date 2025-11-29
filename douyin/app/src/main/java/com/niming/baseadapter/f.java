package com.niming.baseadapter;

import androidx.annotation.Nullable;
import androidx.recyclerview.widget.i;
import java.util.List;

/* compiled from: DefaultDiffCallback.java */
/* loaded from: classes2.dex */
public abstract class f<T> extends i.b {

    /* renamed from: a  reason: collision with root package name */
    private List<T> f8231a;

    /* renamed from: b  reason: collision with root package name */
    private List<T> f8232b;

    public f(List<T> list, List<T> list2) {
        this.f8231a = list;
        this.f8232b = list2;
    }

    public void a(List<T> list) {
        this.f8232b = list;
    }

    @Override // androidx.recyclerview.widget.i.b
    public abstract boolean a(int i, int i2);

    public void b(List<T> list) {
        this.f8231a = list;
    }

    @Override // androidx.recyclerview.widget.i.b
    public abstract boolean b(int i, int i2);

    public List<T> c() {
        return this.f8232b;
    }

    public List<T> d() {
        return this.f8231a;
    }

    @Override // androidx.recyclerview.widget.i.b
    public int a() {
        List<T> list = this.f8232b;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    @Override // androidx.recyclerview.widget.i.b
    public int b() {
        List<T> list = this.f8231a;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    @Override // androidx.recyclerview.widget.i.b
    @Nullable
    public Object c(int i, int i2) {
        return super.c(i, i2);
    }
}
