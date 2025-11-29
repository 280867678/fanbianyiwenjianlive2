package tencent.p486os;

import java.util.Iterator;

/* compiled from: Iterators.kt */
/* renamed from: tencent.os.g */
/* loaded from: classes.dex */
public abstract class AbstractC4216g implements Iterator<Integer> {
    /* renamed from: a */
    public abstract int mo1187a();

    @Override // java.util.Iterator
    public /* bridge */ /* synthetic */ Integer next() {
        return Integer.valueOf(mo1187a());
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
