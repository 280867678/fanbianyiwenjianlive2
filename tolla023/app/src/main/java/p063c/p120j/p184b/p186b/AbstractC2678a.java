package p063c.p120j.p184b.p186b;

import java.util.NoSuchElementException;
import p063c.p120j.p184b.p185a.C2669g;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: c.j.b.b.a */
/* loaded from: classes.dex */
public abstract class AbstractC2678a<E> extends AbstractC2773t0<E> {

    /* renamed from: a */
    private final int f12031a;

    /* renamed from: b */
    private int f12032b;

    /* JADX INFO: Access modifiers changed from: protected */
    public AbstractC2678a(int i, int i2) {
        C2669g.m17392j(i2, i);
        this.f12031a = i;
        this.f12032b = i2;
    }

    /* renamed from: a */
    protected abstract E mo17127a(int i);

    @Override // java.util.Iterator, java.util.ListIterator
    public final boolean hasNext() {
        return this.f12032b < this.f12031a;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f12032b > 0;
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final E next() {
        if (hasNext()) {
            int i = this.f12032b;
            this.f12032b = i + 1;
            return mo17127a(i);
        }
        throw new NoSuchElementException();
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f12032b;
    }

    @Override // java.util.ListIterator
    public final E previous() {
        if (hasPrevious()) {
            int i = this.f12032b - 1;
            this.f12032b = i;
            return mo17127a(i);
        }
        throw new NoSuchElementException();
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f12032b - 1;
    }
}
