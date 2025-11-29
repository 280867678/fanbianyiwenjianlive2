package butterknife.internal;

import java.util.AbstractList;
import java.util.RandomAccess;

/* compiled from: ImmutableList.java */
/* loaded from: classes.dex */
final class d<T> extends AbstractList<T> implements RandomAccess {
    private final T[] o0;

    /* JADX INFO: Access modifiers changed from: package-private */
    public d(T[] tArr) {
        this.o0 = tArr;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean contains(Object obj) {
        for (T t : this.o0) {
            if (t == obj) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.AbstractList, java.util.List
    public T get(int i) {
        return this.o0[i];
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.o0.length;
    }
}
