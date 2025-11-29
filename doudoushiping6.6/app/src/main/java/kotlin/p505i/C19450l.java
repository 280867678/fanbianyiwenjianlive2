package kotlin.p505i;

import com.google.android.exoplayer2.text.p214f.C6639b;
import kotlin.AbstractC19741t;
import kotlin.collections.AbstractC19221aq;
import kotlin.internal.C19485m;
import kotlin.jvm.internal.C19599u;
import kotlin.jvm.internal.p510a.AbstractC19550a;
import org.jetbrains.annotations.AbstractC21186d;
import org.jetbrains.annotations.AbstractC21187e;

@AbstractC19741t(m10024a = 1, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u001c\n\u0002\u0010\t\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0016\u0018\u0000 \u00182\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0018B\u001f\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0002\u0010\u0006J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0096\u0002J\b\u0010\u0011\u001a\u00020\u0012H\u0016J\b\u0010\u0013\u001a\u00020\u000eH\u0016J\t\u0010\u0014\u001a\u00020\u0015H\u0096\u0002J\b\u0010\u0016\u001a\u00020\u0017H\u0016R\u0011\u0010\u0007\u001a\u00020\u0002¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\n\u001a\u00020\u0002¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0002¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\t¨\u0006\u0019"}, m10020e = {"Lkotlin/ranges/LongProgression;", "", "", C6639b.f21503L, "endInclusive", "step", "(JJJ)V", "first", "getFirst", "()J", "last", "getLast", "getStep", "equals", "", "other", "", "hashCode", "", "isEmpty", "iterator", "Lkotlin/collections/LongIterator;", "toString", "", "Companion", "kotlin-stdlib"})
/* renamed from: kotlin.i.l */
/* loaded from: classes.dex */
public class C19450l implements Iterable<Long>, AbstractC19550a {

    /* renamed from: a */
    public static final C19451a f60010a = new C19451a(null);

    /* renamed from: b */
    private final long f60011b;

    /* renamed from: c */
    private final long f60012c;

    /* renamed from: d */
    private final long f60013d;

    public C19450l(long j, long j2, long j3) {
        if (j3 == 0) {
            throw new IllegalArgumentException("Step must be non-zero.");
        } else if (j3 != Long.MIN_VALUE) {
            this.f60011b = j;
            this.f60012c = C19485m.m10981a(j, j2, j3);
            this.f60013d = j3;
        } else {
            throw new IllegalArgumentException("Step must be greater than Long.MIN_VALUE to avoid overflow on negation.");
        }
    }

    /* renamed from: a */
    public final long m11188a() {
        return this.f60011b;
    }

    /* renamed from: b */
    public final long m11187b() {
        return this.f60012c;
    }

    /* renamed from: c */
    public final long m11186c() {
        return this.f60013d;
    }

    @AbstractC21186d
    /* renamed from: d */
    public AbstractC19221aq iterator() {
        return new C19452m(this.f60011b, this.f60012c, this.f60013d);
    }

    /* renamed from: e */
    public boolean mo11035e() {
        if (this.f60013d > 0) {
            if (this.f60011b > this.f60012c) {
                return true;
            }
        } else if (this.f60011b < this.f60012c) {
            return true;
        }
        return false;
    }

    public boolean equals(@AbstractC21187e Object obj) {
        if (obj instanceof C19450l) {
            if (!mo11035e() || !((C19450l) obj).mo11035e()) {
                C19450l lVar = (C19450l) obj;
                if (!(this.f60011b == lVar.f60011b && this.f60012c == lVar.f60012c && this.f60013d == lVar.f60013d)) {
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
        long j = 31;
        long j2 = this.f60011b;
        long j3 = this.f60012c;
        long j4 = j * (((j2 ^ (j2 >>> 32)) * j) + (j3 ^ (j3 >>> 32)));
        long j5 = this.f60013d;
        return (int) (j4 + (j5 ^ (j5 >>> 32)));
    }

    @AbstractC21186d
    public String toString() {
        long j;
        StringBuilder sb;
        if (this.f60013d > 0) {
            sb = new StringBuilder();
            sb.append(this.f60011b);
            sb.append("..");
            sb.append(this.f60012c);
            sb.append(" step ");
            j = this.f60013d;
        } else {
            sb = new StringBuilder();
            sb.append(this.f60011b);
            sb.append(" downTo ");
            sb.append(this.f60012c);
            sb.append(" step ");
            j = -this.f60013d;
        }
        sb.append(j);
        return sb.toString();
    }

    @AbstractC19741t(m10024a = 1, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006¨\u0006\t"}, m10020e = {"Lkotlin/ranges/LongProgression$Companion;", "", "()V", "fromClosedRange", "Lkotlin/ranges/LongProgression;", "rangeStart", "", "rangeEnd", "step", "kotlin-stdlib"})
    /* renamed from: kotlin.i.l$a */
    /* loaded from: classes.dex */
    public static final class C19451a {
        private C19451a() {
        }

        public /* synthetic */ C19451a(C19599u uVar) {
            this();
        }

        @AbstractC21186d
        /* renamed from: a */
        public final C19450l m11184a(long j, long j2, long j3) {
            return new C19450l(j, j2, j3);
        }
    }
}
