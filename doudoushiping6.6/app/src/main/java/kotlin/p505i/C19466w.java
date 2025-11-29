package kotlin.p505i;

import java.util.NoSuchElementException;
import kotlin.AbstractC19148ah;
import kotlin.AbstractC19432i;
import kotlin.AbstractC19741t;
import kotlin.C19173ay;
import kotlin.C19195bk;
import kotlin.collections.AbstractC19252bs;
import kotlin.jvm.internal.C19599u;

@AbstractC19148ah(m14484a = "1.3")
@AbstractC19741t(m10024a = 1, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0003\u0018\u00002\u00020\u0001B \u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006ø\u0001\u0000¢\u0006\u0002\u0010\u0007J\t\u0010\n\u001a\u00020\u000bH\u0096\u0002J\u0010\u0010\r\u001a\u00020\u0003H\u0016ø\u0001\u0000¢\u0006\u0002\u0010\u000eR\u0013\u0010\b\u001a\u00020\u0003X\u0082\u0004ø\u0001\u0000¢\u0006\u0004\n\u0002\u0010\tR\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0013\u0010\f\u001a\u00020\u0003X\u0082\u000eø\u0001\u0000¢\u0006\u0004\n\u0002\u0010\tR\u0013\u0010\u0005\u001a\u00020\u0003X\u0082\u0004ø\u0001\u0000¢\u0006\u0004\n\u0002\u0010\t\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u000f"}, m10020e = {"Lkotlin/ranges/ULongProgressionIterator;", "Lkotlin/collections/ULongIterator;", "first", "Lkotlin/ULong;", "last", "step", "", "(JJJLkotlin/jvm/internal/DefaultConstructorMarker;)V", "finalElement", "J", "hasNext", "", "next", "nextULong", "()J", "kotlin-stdlib"})
@AbstractC19432i
/* renamed from: kotlin.i.w */
/* loaded from: classes.dex */
final class C19466w extends AbstractC19252bs {

    /* renamed from: a */
    private final long f60034a;

    /* renamed from: b */
    private boolean f60035b;

    /* renamed from: c */
    private final long f60036c;

    /* renamed from: d */
    private long f60037d;

    private C19466w(long j, long j2, long j3) {
        this.f60034a = j2;
        boolean z = true;
        if (j3 <= 0 ? C19195bk.m14081a(j, j2) < 0 : C19195bk.m14081a(j, j2) > 0) {
            z = false;
        }
        this.f60035b = z;
        this.f60036c = C19173ay.m14284b(j3);
        this.f60037d = !this.f60035b ? this.f60034a : j;
    }

    public /* synthetic */ C19466w(long j, long j2, long j3, C19599u uVar) {
        this(j, j2, j3);
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f60035b;
    }

    @Override // kotlin.collections.AbstractC19252bs
    /* renamed from: a */
    public long mo11038a() {
        long j = this.f60037d;
        if (j != this.f60034a) {
            this.f60037d = C19173ay.m14284b(this.f60036c + j);
        } else if (this.f60035b) {
            this.f60035b = false;
        } else {
            throw new NoSuchElementException();
        }
        return j;
    }
}
