package p063c.p118i.p182b.p184b;

import java.util.NoSuchElementException;
import p063c.p118i.p182b.p183a.C2627g;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: c.i.b.b.a */
/* loaded from: classes.dex */
public abstract class AbstractC2636a<E> extends AbstractC2731t0<E> {

    /* renamed from: a */
    private final int f11997a;

    /* renamed from: b */
    private int f11998b;

    /* JADX INFO: Access modifiers changed from: protected */
    public AbstractC2636a(int i, int i2) {
        C2627g.m13063j(i2, i);
        this.f11997a = i;
        this.f11998b = i2;
    }

    /* renamed from: a */
    protected abstract E mo9425a(int i);

    @Override // java.util.Iterator, java.util.ListIterator
    public final boolean hasNext() {
        return this.f11998b < this.f11997a;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f11998b > 0;
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final E next() {
        if (hasNext()) {
            int i = this.f11998b;
            this.f11998b = i + 1;
            return mo9425a(i);
        }
        throw new NoSuchElementException();
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f11998b;
    }

    @Override // java.util.ListIterator
    public final E previous() {
        if (hasPrevious()) {
            int i = this.f11998b - 1;
            this.f11998b = i;
            return mo9425a(i);
        }
        throw new NoSuchElementException();
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f11998b - 1;
    }
}
