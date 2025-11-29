package com.niming.baseadapter;

import androidx.annotation.Nullable;
import androidx.recyclerview.widget.DiffUtil;
import java.util.List;

/* renamed from: com.niming.baseadapter.f */
/* loaded from: classes2.dex */
public abstract class DefaultDiffCallback<T> extends DiffUtil.AbstractC1014a {

    /* renamed from: a */
    private List<T> f28641a;

    /* renamed from: b */
    private List<T> f28642b;

    @Override // androidx.recyclerview.widget.DiffUtil.AbstractC1014a
    /* renamed from: a */
    public abstract boolean mo12261a(int i, int i2);

    @Override // androidx.recyclerview.widget.DiffUtil.AbstractC1014a
    /* renamed from: b */
    public abstract boolean mo12258b(int i, int i2);

    public DefaultDiffCallback(List<T> list, List<T> list2) {
        this.f28641a = list;
        this.f28642b = list2;
    }

    /* renamed from: c */
    public List<T> m12256c() {
        return this.f28641a;
    }

    /* renamed from: a */
    public void m12260a(List<T> list) {
        this.f28641a = list;
    }

    /* renamed from: d */
    public List<T> m12254d() {
        return this.f28642b;
    }

    /* renamed from: b */
    public void m12257b(List<T> list) {
        this.f28642b = list;
    }

    @Override // androidx.recyclerview.widget.DiffUtil.AbstractC1014a
    /* renamed from: a */
    public int mo12262a() {
        List<T> list = this.f28641a;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    @Override // androidx.recyclerview.widget.DiffUtil.AbstractC1014a
    /* renamed from: b */
    public int mo12259b() {
        List<T> list = this.f28642b;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    @Override // androidx.recyclerview.widget.DiffUtil.AbstractC1014a
    @Nullable
    /* renamed from: c */
    public Object mo12255c(int i, int i2) {
        return super.mo12255c(i, i2);
    }
}
