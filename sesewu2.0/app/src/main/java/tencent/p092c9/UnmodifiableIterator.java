package tencent.p092c9;

import java.util.Iterator;

/* renamed from: tencent.c9.z0 */
/* loaded from: classes.dex */
public abstract class UnmodifiableIterator<E> implements Iterator<E> {
    @Override // java.util.Iterator
    @Deprecated
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
