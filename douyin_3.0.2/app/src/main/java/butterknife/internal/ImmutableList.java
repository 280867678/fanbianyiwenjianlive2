package butterknife.internal;

import java.util.AbstractList;
import java.util.RandomAccess;

/* renamed from: butterknife.internal.c */
/* loaded from: classes.dex */
final class ImmutableList<T> extends AbstractList<T> implements RandomAccess {

    /* renamed from: a */
    private final T[] f8559a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public ImmutableList(T[] tArr) {
        this.f8559a = tArr;
    }

    @Override // java.util.AbstractList, java.util.List
    public T get(int i) {
        return this.f8559a[i];
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f8559a.length;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean contains(Object obj) {
        for (T t : this.f8559a) {
            if (t == obj) {
                return true;
            }
        }
        return false;
    }
}
