package kotlin.p505i;

import java.util.NoSuchElementException;
import kotlin.AbstractC19741t;
import kotlin.collections.AbstractC19220ap;

@AbstractC19741t(m10024a = 1, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0002\u0010\u0006J\t\u0010\b\u001a\u00020\tH\u0096\u0002J\b\u0010\r\u001a\u00020\u0003H\u0016R\u000e\u0010\u0007\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u000e"}, m10020e = {"Lkotlin/ranges/IntProgressionIterator;", "Lkotlin/collections/IntIterator;", "first", "", "last", "step", "(III)V", "finalElement", "hasNext", "", "next", "getStep", "()I", "nextInt", "kotlin-stdlib"})
/* renamed from: kotlin.i.j */
/* loaded from: classes.dex */
public final class C19447j extends AbstractC19220ap {

    /* renamed from: a */
    private final int f60004a;

    /* renamed from: b */
    private boolean f60005b;

    /* renamed from: c */
    private int f60006c;

    /* renamed from: d */
    private final int f60007d;

    public C19447j(int i, int i2, int i3) {
        this.f60007d = i3;
        this.f60004a = i2;
        boolean z = true;
        if (this.f60007d <= 0 ? i < i2 : i > i2) {
            z = false;
        }
        this.f60005b = z;
        this.f60006c = !this.f60005b ? this.f60004a : i;
    }

    /* renamed from: c */
    public final int m11194c() {
        return this.f60007d;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f60005b;
    }

    @Override // kotlin.collections.AbstractC19220ap
    /* renamed from: b */
    public int mo10610b() {
        int i = this.f60006c;
        if (i != this.f60004a) {
            this.f60006c = this.f60007d + i;
        } else if (this.f60005b) {
            this.f60005b = false;
        } else {
            throw new NoSuchElementException();
        }
        return i;
    }
}
