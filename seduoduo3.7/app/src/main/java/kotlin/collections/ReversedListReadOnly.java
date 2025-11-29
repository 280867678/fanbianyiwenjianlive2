package kotlin.collections;

import java.util.List;

/* compiled from: ReversedViews.kt */
/* loaded from: classes.dex */
public class ReversedListReadOnly<T> extends AbstractList<T> {

    /* renamed from: b */
    public final List<T> f40324b;

    @Override // kotlin.collections.AbstractCollection
    /* renamed from: a */
    public int mo3727a() {
        return this.f40324b.size();
    }

    @Override // kotlin.collections.AbstractList, java.util.List
    public T get(int i) {
        int c;
        List<T> list = this.f40324b;
        c = ReversedViews.m4196c(this, i);
        return list.get(c);
    }
}
