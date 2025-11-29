package kotlin.collections;

import java.util.List;

/* compiled from: ReversedViews.kt */
/* loaded from: classes.dex */
public final class ReversedList<T> extends AbstractMutableList<T> {

    /* renamed from: a */
    public final List<T> f40323a;

    @Override // kotlin.collections.AbstractMutableList
    /* renamed from: a */
    public int mo4129a() {
        return this.f40323a.size();
    }

    @Override // java.util.AbstractList, java.util.List
    public void add(int i, T t) {
        int d;
        List<T> list = this.f40323a;
        d = ReversedViews.m4195d(this, i);
        list.add(d, t);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        this.f40323a.clear();
    }

    @Override // kotlin.collections.AbstractMutableList
    /* renamed from: d */
    public T mo4119d(int i) {
        int c;
        List<T> list = this.f40323a;
        c = ReversedViews.m4196c(this, i);
        return list.remove(c);
    }

    @Override // java.util.AbstractList, java.util.List
    public T get(int i) {
        int c;
        List<T> list = this.f40323a;
        c = ReversedViews.m4196c(this, i);
        return list.get(c);
    }

    @Override // java.util.AbstractList, java.util.List
    public T set(int i, T t) {
        int c;
        List<T> list = this.f40323a;
        c = ReversedViews.m4196c(this, i);
        return list.set(c, t);
    }
}
