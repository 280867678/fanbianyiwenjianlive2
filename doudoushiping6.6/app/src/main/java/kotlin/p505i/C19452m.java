package kotlin.p505i;

import java.util.NoSuchElementException;
import kotlin.AbstractC19741t;
import kotlin.collections.AbstractC19221aq;

@AbstractC19741t(m10024a = 1, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0002\u0010\u0006J\t\u0010\b\u001a\u00020\tH\u0096\u0002J\b\u0010\r\u001a\u00020\u0003H\u0016R\u000e\u0010\u0007\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u000e"}, m10020e = {"Lkotlin/ranges/LongProgressionIterator;", "Lkotlin/collections/LongIterator;", "first", "", "last", "step", "(JJJ)V", "finalElement", "hasNext", "", "next", "getStep", "()J", "nextLong", "kotlin-stdlib"})
/* renamed from: kotlin.i.m */
/* loaded from: classes.dex */
public final class C19452m extends AbstractC19221aq {

    /* renamed from: a */
    private final long f60014a;

    /* renamed from: b */
    private boolean f60015b;

    /* renamed from: c */
    private long f60016c;

    /* renamed from: d */
    private final long f60017d;

    public C19452m(long j, long j2, long j3) {
        this.f60017d = j3;
        this.f60014a = j2;
        boolean z = true;
        if (this.f60017d <= 0 ? j < j2 : j > j2) {
            z = false;
        }
        this.f60015b = z;
        this.f60016c = !this.f60015b ? this.f60014a : j;
    }

    /* renamed from: c */
    public final long m11183c() {
        return this.f60017d;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f60015b;
    }

    @Override // kotlin.collections.AbstractC19221aq
    /* renamed from: b */
    public long mo10599b() {
        long j = this.f60016c;
        if (j != this.f60014a) {
            this.f60016c = this.f60017d + j;
        } else if (this.f60015b) {
            this.f60015b = false;
        } else {
            throw new NoSuchElementException();
        }
        return j;
    }
}
