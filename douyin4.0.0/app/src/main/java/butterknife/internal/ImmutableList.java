package butterknife.internal;

import java.util.AbstractList;
import java.util.RandomAccess;

/* renamed from: butterknife.internal.c */
/* loaded from: classes.dex */
final class ImmutableList<T> extends AbstractList<T> implements RandomAccess {

    /* renamed from: a */
    private final T[] f10083a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public ImmutableList(T[] tArr) {
        this.f10083a = tArr;
    }

    @Override // java.util.AbstractList, java.util.List
    public T get(int i) {
        return this.f10083a[i];
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f10083a.length;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean contains(Object obj) {
        for (T t : this.f10083a) {
            if (t == obj) {
                return true;
            }
        }
        return false;
    }
}
