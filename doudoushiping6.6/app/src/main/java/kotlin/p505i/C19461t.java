package kotlin.p505i;

import java.util.NoSuchElementException;
import kotlin.AbstractC19148ah;
import kotlin.AbstractC19432i;
import kotlin.AbstractC19741t;
import kotlin.C19167au;
import kotlin.C19195bk;
import kotlin.collections.AbstractC19251br;
import kotlin.jvm.internal.C19599u;

@AbstractC19148ah(m14484a = "1.3")
@AbstractC19741t(m10024a = 1, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0003\u0018\u00002\u00020\u0001B \u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006ø\u0001\u0000¢\u0006\u0002\u0010\u0007J\t\u0010\n\u001a\u00020\u000bH\u0096\u0002J\u0010\u0010\r\u001a\u00020\u0003H\u0016ø\u0001\u0000¢\u0006\u0002\u0010\u000eR\u0013\u0010\b\u001a\u00020\u0003X\u0082\u0004ø\u0001\u0000¢\u0006\u0004\n\u0002\u0010\tR\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0013\u0010\f\u001a\u00020\u0003X\u0082\u000eø\u0001\u0000¢\u0006\u0004\n\u0002\u0010\tR\u0013\u0010\u0005\u001a\u00020\u0003X\u0082\u0004ø\u0001\u0000¢\u0006\u0004\n\u0002\u0010\t\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u000f"}, m10020e = {"Lkotlin/ranges/UIntProgressionIterator;", "Lkotlin/collections/UIntIterator;", "first", "Lkotlin/UInt;", "last", "step", "", "(IIILkotlin/jvm/internal/DefaultConstructorMarker;)V", "finalElement", "I", "hasNext", "", "next", "nextUInt", "()I", "kotlin-stdlib"})
@AbstractC19432i
/* renamed from: kotlin.i.t */
/* loaded from: classes.dex */
final class C19461t extends AbstractC19251br {

    /* renamed from: a */
    private final int f60024a;

    /* renamed from: b */
    private boolean f60025b;

    /* renamed from: c */
    private final int f60026c;

    /* renamed from: d */
    private int f60027d;

    private C19461t(int i, int i2, int i3) {
        this.f60024a = i2;
        boolean z = true;
        if (i3 <= 0 ? C19195bk.m14084a(i, i2) < 0 : C19195bk.m14084a(i, i2) > 0) {
            z = false;
        }
        this.f60025b = z;
        this.f60026c = C19167au.m14364b(i3);
        this.f60027d = !this.f60025b ? this.f60024a : i;
    }

    public /* synthetic */ C19461t(int i, int i2, int i3, C19599u uVar) {
        this(i, i2, i3);
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f60025b;
    }

    @Override // kotlin.collections.AbstractC19251br
    /* renamed from: a */
    public int mo11049a() {
        int i = this.f60027d;
        if (i != this.f60024a) {
            this.f60027d = C19167au.m14364b(this.f60026c + i);
        } else if (this.f60025b) {
            this.f60025b = false;
        } else {
            throw new NoSuchElementException();
        }
        return i;
    }
}
