package kotlin.p505i;

import java.util.NoSuchElementException;
import kotlin.AbstractC19741t;
import kotlin.collections.AbstractC19308t;

@AbstractC19741t(m10024a = 1, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\f\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\t\u0010\t\u001a\u00020\nH\u0096\u0002J\b\u0010\u000e\u001a\u00020\u0003H\u0016R\u000e\u0010\b\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u000f"}, m10020e = {"Lkotlin/ranges/CharProgressionIterator;", "Lkotlin/collections/CharIterator;", "first", "", "last", "step", "", "(CCI)V", "finalElement", "hasNext", "", "next", "getStep", "()I", "nextChar", "kotlin-stdlib"})
/* renamed from: kotlin.i.b */
/* loaded from: classes.dex */
public final class C19435b extends AbstractC19308t {

    /* renamed from: a */
    private final int f59988a;

    /* renamed from: b */
    private boolean f59989b;

    /* renamed from: c */
    private int f59990c;

    /* renamed from: d */
    private final int f59991d;

    public C19435b(char c, char c2, int i) {
        this.f59991d = i;
        this.f59988a = c2;
        boolean z = true;
        if (this.f59991d <= 0 ? c < c2 : c > c2) {
            z = false;
        }
        this.f59989b = z;
        this.f59990c = !this.f59989b ? this.f59988a : c;
    }

    /* renamed from: c */
    public final int m11218c() {
        return this.f59991d;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f59989b;
    }

    @Override // kotlin.collections.AbstractC19308t
    /* renamed from: b */
    public char mo9579b() {
        int i = this.f59990c;
        if (i != this.f59988a) {
            this.f59990c = this.f59991d + i;
        } else if (this.f59989b) {
            this.f59989b = false;
        } else {
            throw new NoSuchElementException();
        }
        return (char) i;
    }
}
