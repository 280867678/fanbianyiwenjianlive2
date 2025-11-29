package tencent.p092c9;

import com.google.errorprone.annotations.concurrent.LazyInit;
import java.util.Objects;
import tencent.p583s1.outline;

/* renamed from: tencent.c9.x0 */
/* loaded from: classes.dex */
public final class SingletonImmutableSet<E> extends ImmutableSet<E> {

    /* renamed from: d */
    public final transient E f6768d;
    @LazyInit

    /* renamed from: e */
    public transient int f6769e;

    public SingletonImmutableSet(E e) {
        Objects.requireNonNull(e);
        this.f6768d = e;
    }

    @Override // tencent.p092c9.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        return this.f6768d.equals(obj);
    }

    @Override // tencent.p092c9.ImmutableCollection
    /* renamed from: g */
    public int mo9390g(Object[] objArr, int i) {
        objArr[i] = this.f6768d;
        return i + 1;
    }

    @Override // tencent.p092c9.ImmutableSet, java.util.Collection, java.util.Set
    public final int hashCode() {
        int i = this.f6769e;
        if (i != 0) {
            return i;
        }
        int hashCode = this.f6768d.hashCode();
        this.f6769e = hashCode;
        return hashCode;
    }

    @Override // tencent.p092c9.ImmutableCollection
    /* renamed from: l */
    public boolean mo9389l() {
        return false;
    }

    @Override // tencent.p092c9.ImmutableCollection
    /* renamed from: m */
    public UnmodifiableIterator<E> iterator() {
        return new Iterators(this.f6768d);
    }

    @Override // tencent.p092c9.ImmutableSet
    /* renamed from: s */
    public ImmutableList<E> mo9387s() {
        return ImmutableList.m9424v(this.f6768d);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public int size() {
        return 1;
    }

    @Override // java.util.AbstractCollection
    public String toString() {
        StringBuilder P = outline.m3650P('[');
        P.append(this.f6768d.toString());
        P.append(']');
        return P.toString();
    }

    @Override // tencent.p092c9.ImmutableSet
    /* renamed from: u */
    public boolean mo9386u() {
        return this.f6769e != 0;
    }

    public SingletonImmutableSet(E e, int i) {
        this.f6768d = e;
        this.f6769e = i;
    }
}
