package tencent.p465o7;

import java.util.ListIterator;

/* compiled from: com.google.android.gms:play-services-measurement-base@@20.1.2 */
/* renamed from: tencent.o7.x9 */
/* loaded from: classes.dex */
public final class C4021x9 implements ListIterator {

    /* renamed from: a */
    public final ListIterator f16141a;

    /* renamed from: b */
    public final /* synthetic */ int f16142b;

    /* renamed from: c */
    public final /* synthetic */ C4049z9 f16143c;

    public C4021x9(C4049z9 z9Var, int i) {
        this.f16143c = z9Var;
        this.f16142b = i;
        this.f16141a = z9Var.f16180a.listIterator(i);
    }

    @Override // java.util.ListIterator
    public final /* synthetic */ void add(Object obj) {
        String str = (String) obj;
        throw new UnsupportedOperationException();
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        return this.f16141a.hasNext();
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f16141a.hasPrevious();
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        return (String) this.f16141a.next();
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f16141a.nextIndex();
    }

    @Override // java.util.ListIterator
    public final /* bridge */ /* synthetic */ Object previous() {
        return (String) this.f16141a.previous();
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f16141a.previousIndex();
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.ListIterator
    public final /* synthetic */ void set(Object obj) {
        String str = (String) obj;
        throw new UnsupportedOperationException();
    }
}
