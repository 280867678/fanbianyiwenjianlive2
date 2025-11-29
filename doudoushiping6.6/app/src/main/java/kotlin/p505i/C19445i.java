package kotlin.p505i;

import com.google.android.exoplayer2.text.p214f.C6639b;
import kotlin.AbstractC19741t;
import kotlin.collections.AbstractC19220ap;
import kotlin.internal.C19485m;
import kotlin.jvm.internal.C19599u;
import kotlin.jvm.internal.p510a.AbstractC19550a;
import org.jetbrains.annotations.AbstractC21186d;
import org.jetbrains.annotations.AbstractC21187e;

@AbstractC19741t(m10024a = 1, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u001c\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0016\u0018\u0000 \u00172\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0017B\u001f\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0002\u0010\u0006J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0096\u0002J\b\u0010\u0011\u001a\u00020\u0002H\u0016J\b\u0010\u0012\u001a\u00020\u000eH\u0016J\t\u0010\u0013\u001a\u00020\u0014H\u0096\u0002J\b\u0010\u0015\u001a\u00020\u0016H\u0016R\u0011\u0010\u0007\u001a\u00020\u0002¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\n\u001a\u00020\u0002¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0002¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\t¨\u0006\u0018"}, m10020e = {"Lkotlin/ranges/IntProgression;", "", "", C6639b.f21503L, "endInclusive", "step", "(III)V", "first", "getFirst", "()I", "last", "getLast", "getStep", "equals", "", "other", "", "hashCode", "isEmpty", "iterator", "Lkotlin/collections/IntIterator;", "toString", "", "Companion", "kotlin-stdlib"})
/* renamed from: kotlin.i.i */
/* loaded from: classes.dex */
public class C19445i implements Iterable<Integer>, AbstractC19550a {

    /* renamed from: a */
    public static final C19446a f60000a = new C19446a(null);

    /* renamed from: b */
    private final int f60001b;

    /* renamed from: c */
    private final int f60002c;

    /* renamed from: d */
    private final int f60003d;

    public C19445i(int i, int i2, int i3) {
        if (i3 == 0) {
            throw new IllegalArgumentException("Step must be non-zero.");
        } else if (i3 != Integer.MIN_VALUE) {
            this.f60001b = i;
            this.f60002c = C19485m.m10983a(i, i2, i3);
            this.f60003d = i3;
        } else {
            throw new IllegalArgumentException("Step must be greater than Int.MIN_VALUE to avoid overflow on negation.");
        }
    }

    /* renamed from: a */
    public final int m11199a() {
        return this.f60001b;
    }

    /* renamed from: b */
    public final int m11198b() {
        return this.f60002c;
    }

    /* renamed from: c */
    public final int m11197c() {
        return this.f60003d;
    }

    @AbstractC21186d
    /* renamed from: d */
    public AbstractC19220ap iterator() {
        return new C19447j(this.f60001b, this.f60002c, this.f60003d);
    }

    /* renamed from: e */
    public boolean mo11035e() {
        if (this.f60003d > 0) {
            if (this.f60001b > this.f60002c) {
                return true;
            }
        } else if (this.f60001b < this.f60002c) {
            return true;
        }
        return false;
    }

    public boolean equals(@AbstractC21187e Object obj) {
        if (obj instanceof C19445i) {
            if (!mo11035e() || !((C19445i) obj).mo11035e()) {
                C19445i iVar = (C19445i) obj;
                if (!(this.f60001b == iVar.f60001b && this.f60002c == iVar.f60002c && this.f60003d == iVar.f60003d)) {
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
        return (((this.f60001b * 31) + this.f60002c) * 31) + this.f60003d;
    }

    @AbstractC21186d
    public String toString() {
        int i;
        StringBuilder sb;
        if (this.f60003d > 0) {
            sb = new StringBuilder();
            sb.append(this.f60001b);
            sb.append("..");
            sb.append(this.f60002c);
            sb.append(" step ");
            i = this.f60003d;
        } else {
            sb = new StringBuilder();
            sb.append(this.f60001b);
            sb.append(" downTo ");
            sb.append(this.f60002c);
            sb.append(" step ");
            i = -this.f60003d;
        }
        sb.append(i);
        return sb.toString();
    }

    @AbstractC19741t(m10024a = 1, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006¨\u0006\t"}, m10020e = {"Lkotlin/ranges/IntProgression$Companion;", "", "()V", "fromClosedRange", "Lkotlin/ranges/IntProgression;", "rangeStart", "", "rangeEnd", "step", "kotlin-stdlib"})
    /* renamed from: kotlin.i.i$a */
    /* loaded from: classes.dex */
    public static final class C19446a {
        private C19446a() {
        }

        public /* synthetic */ C19446a(C19599u uVar) {
            this();
        }

        @AbstractC21186d
        /* renamed from: a */
        public final C19445i m11195a(int i, int i2, int i3) {
            return new C19445i(i, i2, i3);
        }
    }
}
