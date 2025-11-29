package kotlin.p505i;

import com.google.android.exoplayer2.text.p214f.C6639b;
import kotlin.AbstractC19148ah;
import kotlin.AbstractC19432i;
import kotlin.AbstractC19741t;
import kotlin.C19173ay;
import kotlin.C19195bk;
import kotlin.collections.AbstractC19252bs;
import kotlin.internal.C19488p;
import kotlin.jvm.internal.C19599u;
import kotlin.jvm.internal.p510a.AbstractC19550a;
import org.jetbrains.annotations.AbstractC21186d;
import org.jetbrains.annotations.AbstractC21187e;

@AbstractC19741t(m10024a = 1, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u001c\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0017\u0018\u0000 \u001a2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u001aB\"\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0006ø\u0001\u0000¢\u0006\u0002\u0010\u0007J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0096\u0002J\b\u0010\u0013\u001a\u00020\u0014H\u0016J\b\u0010\u0015\u001a\u00020\u0010H\u0016J\t\u0010\u0016\u001a\u00020\u0017H\u0096\u0002J\b\u0010\u0018\u001a\u00020\u0019H\u0016R\u0016\u0010\b\u001a\u00020\u0002ø\u0001\u0000¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\t\u0010\nR\u0016\u0010\f\u001a\u00020\u0002ø\u0001\u0000¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\r\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\nø\u0001\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u001b"}, m10020e = {"Lkotlin/ranges/ULongProgression;", "", "Lkotlin/ULong;", C6639b.f21503L, "endInclusive", "step", "", "(JJJLkotlin/jvm/internal/DefaultConstructorMarker;)V", "first", "getFirst", "()J", "J", "last", "getLast", "getStep", "equals", "", "other", "", "hashCode", "", "isEmpty", "iterator", "Lkotlin/collections/ULongIterator;", "toString", "", "Companion", "kotlin-stdlib"})
@AbstractC19148ah(m14484a = "1.3")
@AbstractC19432i
/* renamed from: kotlin.i.v */
/* loaded from: classes.dex */
public class C19464v implements Iterable<C19173ay>, AbstractC19550a {

    /* renamed from: a */
    public static final C19465a f60030a = new C19465a(null);

    /* renamed from: b */
    private final long f60031b;

    /* renamed from: c */
    private final long f60032c;

    /* renamed from: d */
    private final long f60033d;

    public /* synthetic */ C19464v(long j, long j2, long j3, C19599u uVar) {
        this(j, j2, j3);
    }

    private C19464v(long j, long j2, long j3) {
        if (j3 == 0) {
            throw new IllegalArgumentException("Step must be non-zero.");
        } else if (j3 != Long.MIN_VALUE) {
            this.f60031b = j;
            this.f60032c = C19488p.m10972a(j, j2, j3);
            this.f60033d = j3;
        } else {
            throw new IllegalArgumentException("Step must be greater than Long.MIN_VALUE to avoid overflow on negation.");
        }
    }

    /* renamed from: a */
    public final long m11043a() {
        return this.f60031b;
    }

    /* renamed from: b */
    public final long m11042b() {
        return this.f60032c;
    }

    /* renamed from: c */
    public final long m11041c() {
        return this.f60033d;
    }

    @AbstractC21186d
    /* renamed from: d */
    public AbstractC19252bs iterator() {
        return new C19466w(this.f60031b, this.f60032c, this.f60033d, null);
    }

    /* renamed from: e */
    public boolean mo11035e() {
        if (this.f60033d > 0) {
            if (C19195bk.m14081a(this.f60031b, this.f60032c) > 0) {
                return true;
            }
        } else if (C19195bk.m14081a(this.f60031b, this.f60032c) < 0) {
            return true;
        }
        return false;
    }

    public boolean equals(@AbstractC21187e Object obj) {
        if (obj instanceof C19464v) {
            if (!mo11035e() || !((C19464v) obj).mo11035e()) {
                C19464v vVar = (C19464v) obj;
                if (!(this.f60031b == vVar.f60031b && this.f60032c == vVar.f60032c && this.f60033d == vVar.f60033d)) {
                }
            }
            return true;
        }
        return false;
    }

    public int hashCode() {
        if (mo11035e()) {
            return -1;
        }
        long j = this.f60031b;
        long j2 = this.f60032c;
        long j3 = this.f60033d;
        return ((int) (j3 ^ (j3 >>> 32))) + (((((int) C19173ay.m14284b(j ^ C19173ay.m14284b(j >>> 32))) * 31) + ((int) C19173ay.m14284b(j2 ^ C19173ay.m14284b(j2 >>> 32)))) * 31);
    }

    @AbstractC21186d
    public String toString() {
        long j;
        StringBuilder sb;
        if (this.f60033d > 0) {
            sb = new StringBuilder();
            sb.append(C19173ay.m14291a(this.f60031b));
            sb.append("..");
            sb.append(C19173ay.m14291a(this.f60032c));
            sb.append(" step ");
            j = this.f60033d;
        } else {
            sb = new StringBuilder();
            sb.append(C19173ay.m14291a(this.f60031b));
            sb.append(" downTo ");
            sb.append(C19173ay.m14291a(this.f60032c));
            sb.append(" step ");
            j = -this.f60033d;
        }
        sb.append(j);
        return sb.toString();
    }

    @AbstractC19741t(m10024a = 1, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J(\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\tø\u0001\u0000¢\u0006\u0004\b\n\u0010\u000b\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\f"}, m10020e = {"Lkotlin/ranges/ULongProgression$Companion;", "", "()V", "fromClosedRange", "Lkotlin/ranges/ULongProgression;", "rangeStart", "Lkotlin/ULong;", "rangeEnd", "step", "", "fromClosedRange-7ftBX0g", "(JJJ)Lkotlin/ranges/ULongProgression;", "kotlin-stdlib"})
    /* renamed from: kotlin.i.v$a */
    /* loaded from: classes.dex */
    public static final class C19465a {
        private C19465a() {
        }

        public /* synthetic */ C19465a(C19599u uVar) {
            this();
        }

        @AbstractC21186d
        /* renamed from: a */
        public final C19464v m11039a(long j, long j2, long j3) {
            return new C19464v(j, j2, j3, null);
        }
    }
}
