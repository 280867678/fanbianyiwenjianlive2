package kotlin.collections;

import java.util.List;
import java.util.RandomAccess;

/* renamed from: kotlin.collections.MovingSubList */
/* loaded from: classes.dex */
public final class SlidingWindow<E> extends AbstractList<E> implements RandomAccess {

    /* renamed from: b */
    public int f40319b;

    /* renamed from: c */
    public int f40320c;

    /* renamed from: d */
    public final List<E> f40321d;

    @Override // kotlin.collections.AbstractCollection
    /* renamed from: a */
    public int mo3727a() {
        return this.f40320c;
    }

    @Override // kotlin.collections.AbstractList, java.util.List
    public E get(int i) {
        AbstractList.f40252a.m4314a(i, this.f40320c);
        return this.f40321d.get(this.f40319b + i);
    }
}
