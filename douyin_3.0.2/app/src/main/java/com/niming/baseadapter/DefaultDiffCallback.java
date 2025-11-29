package com.niming.baseadapter;

import androidx.annotation.Nullable;
import androidx.recyclerview.widget.DiffUtil;
import java.util.List;

/* renamed from: com.niming.baseadapter.f */
/* loaded from: classes2.dex */
public abstract class DefaultDiffCallback<T> extends DiffUtil.AbstractC0873a {

    /* renamed from: a */
    private List<T> f26456a;

    /* renamed from: b */
    private List<T> f26457b;

    @Override // androidx.recyclerview.widget.DiffUtil.AbstractC0873a
    /* renamed from: a */
    public abstract boolean mo9838a(int i, int i2);

    @Override // androidx.recyclerview.widget.DiffUtil.AbstractC0873a
    /* renamed from: b */
    public abstract boolean mo9835b(int i, int i2);

    public DefaultDiffCallback(List<T> list, List<T> list2) {
        this.f26456a = list;
        this.f26457b = list2;
    }

    /* renamed from: c */
    public List<T> m9833c() {
        return this.f26456a;
    }

    /* renamed from: a */
    public void m9837a(List<T> list) {
        this.f26456a = list;
    }

    /* renamed from: d */
    public List<T> m9831d() {
        return this.f26457b;
    }

    /* renamed from: b */
    public void m9834b(List<T> list) {
        this.f26457b = list;
    }

    @Override // androidx.recyclerview.widget.DiffUtil.AbstractC0873a
    /* renamed from: a */
    public int mo9839a() {
        List<T> list = this.f26456a;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    @Override // androidx.recyclerview.widget.DiffUtil.AbstractC0873a
    /* renamed from: b */
    public int mo9836b() {
        List<T> list = this.f26457b;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    @Override // androidx.recyclerview.widget.DiffUtil.AbstractC0873a
    @Nullable
    /* renamed from: c */
    public Object mo9832c(int i, int i2) {
        return super.mo9832c(i, i2);
    }
}
