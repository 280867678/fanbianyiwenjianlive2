package tencent.p092c9;

/* compiled from: Iterators.java */
/* renamed from: tencent.c9.y */
/* loaded from: classes.dex */
public final class C1336y<T> extends AbstractIndexedListIterator<T> {

    /* renamed from: e */
    public static final AbstractIndexedListIterator<Object> f6770e = new C1336y(new Object[0], 0, 0, 0);

    /* renamed from: c */
    public final T[] f6771c;

    /* renamed from: d */
    public final int f6772d;

    public C1336y(T[] tArr, int i, int i2, int i3) {
        super(i2, i3);
        this.f6771c = tArr;
        this.f6772d = i;
    }

    @Override // tencent.p092c9.AbstractIndexedListIterator
    /* renamed from: a */
    public T mo9385a(int i) {
        return this.f6771c[this.f6772d + i];
    }
}
