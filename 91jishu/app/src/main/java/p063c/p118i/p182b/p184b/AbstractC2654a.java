package p063c.p118i.p182b.p184b;

import java.util.NoSuchElementException;
import p063c.p118i.p182b.p183a.C2645g;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: c.i.b.b.a */
/* loaded from: classes.dex */
public abstract class AbstractC2654a<E> extends AbstractC2749t0<E> {

    /* renamed from: a */
    private final int f12003a;

    /* renamed from: b */
    private int f12004b;

    /* JADX INFO: Access modifiers changed from: protected */
    public AbstractC2654a(int i, int i2) {
        C2645g.m16385j(i2, i);
        this.f12003a = i;
        this.f12004b = i2;
    }

    /* renamed from: a */
    protected abstract E mo16120a(int i);

    @Override // java.util.Iterator, java.util.ListIterator
    public final boolean hasNext() {
        return this.f12004b < this.f12003a;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f12004b > 0;
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final E next() {
        if (hasNext()) {
            int i = this.f12004b;
            this.f12004b = i + 1;
            return mo16120a(i);
        }
        throw new NoSuchElementException();
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f12004b;
    }

    @Override // java.util.ListIterator
    public final E previous() {
        if (hasPrevious()) {
            int i = this.f12004b - 1;
            this.f12004b = i;
            return mo16120a(i);
        }
        throw new NoSuchElementException();
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f12004b - 1;
    }
}
