package kotlin.p505i;

import com.google.android.exoplayer2.text.p214f.C6639b;
import kotlin.AbstractC19148ah;
import kotlin.AbstractC19432i;
import kotlin.AbstractC19741t;
import kotlin.C19167au;
import kotlin.C19195bk;
import kotlin.collections.AbstractC19251br;
import kotlin.internal.C19488p;
import kotlin.jvm.internal.C19599u;
import kotlin.jvm.internal.p510a.AbstractC19550a;
import org.jetbrains.annotations.AbstractC21186d;
import org.jetbrains.annotations.AbstractC21187e;

@AbstractC19741t(m10024a = 1, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u001c\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0017\u0018\u0000 \u00192\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0019B\"\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0006ø\u0001\u0000¢\u0006\u0002\u0010\u0007J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0096\u0002J\b\u0010\u0013\u001a\u00020\u0006H\u0016J\b\u0010\u0014\u001a\u00020\u0010H\u0016J\t\u0010\u0015\u001a\u00020\u0016H\u0096\u0002J\b\u0010\u0017\u001a\u00020\u0018H\u0016R\u0016\u0010\b\u001a\u00020\u0002ø\u0001\u0000¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\t\u0010\nR\u0016\u0010\f\u001a\u00020\u0002ø\u0001\u0000¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\r\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\nø\u0001\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u001a"}, m10020e = {"Lkotlin/ranges/UIntProgression;", "", "Lkotlin/UInt;", C6639b.f21503L, "endInclusive", "step", "", "(IIILkotlin/jvm/internal/DefaultConstructorMarker;)V", "first", "getFirst", "()I", "I", "last", "getLast", "getStep", "equals", "", "other", "", "hashCode", "isEmpty", "iterator", "Lkotlin/collections/UIntIterator;", "toString", "", "Companion", "kotlin-stdlib"})
@AbstractC19148ah(m14484a = "1.3")
@AbstractC19432i
/* renamed from: kotlin.i.s */
/* loaded from: classes.dex */
public class C19459s implements Iterable<C19167au>, AbstractC19550a {

    /* renamed from: a */
    public static final C19460a f60020a = new C19460a(null);

    /* renamed from: b */
    private final int f60021b;

    /* renamed from: c */
    private final int f60022c;

    /* renamed from: d */
    private final int f60023d;

    public /* synthetic */ C19459s(int i, int i2, int i3, C19599u uVar) {
        this(i, i2, i3);
    }

    private C19459s(int i, int i2, int i3) {
        if (i3 == 0) {
            throw new IllegalArgumentException("Step must be non-zero.");
        } else if (i3 != Integer.MIN_VALUE) {
            this.f60021b = i;
            this.f60022c = C19488p.m10973a(i, i2, i3);
            this.f60023d = i3;
        } else {
            throw new IllegalArgumentException("Step must be greater than Int.MIN_VALUE to avoid overflow on negation.");
        }
    }

    /* renamed from: a */
    public final int m11054a() {
        return this.f60021b;
    }

    /* renamed from: b */
    public final int m11053b() {
        return this.f60022c;
    }

    /* renamed from: c */
    public final int m11052c() {
        return this.f60023d;
    }

    @AbstractC21186d
    /* renamed from: d */
    public AbstractC19251br iterator() {
        return new C19461t(this.f60021b, this.f60022c, this.f60023d, null);
    }

    /* renamed from: e */
    public boolean mo11035e() {
        if (this.f60023d > 0) {
            if (C19195bk.m14084a(this.f60021b, this.f60022c) > 0) {
                return true;
            }
        } else if (C19195bk.m14084a(this.f60021b, this.f60022c) < 0) {
            return true;
        }
        return false;
    }

    public boolean equals(@AbstractC21187e Object obj) {
        if (obj instanceof C19459s) {
            if (!mo11035e() || !((C19459s) obj).mo11035e()) {
                C19459s sVar = (C19459s) obj;
                if (!(this.f60021b == sVar.f60021b && this.f60022c == sVar.f60022c && this.f60023d == sVar.f60023d)) {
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
        return (((this.f60021b * 31) + this.f60022c) * 31) + this.f60023d;
    }

    @AbstractC21186d
    public String toString() {
        int i;
        StringBuilder sb;
        if (this.f60023d > 0) {
            sb = new StringBuilder();
            sb.append(C19167au.m14371a(this.f60021b));
            sb.append("..");
            sb.append(C19167au.m14371a(this.f60022c));
            sb.append(" step ");
            i = this.f60023d;
        } else {
            sb = new StringBuilder();
            sb.append(C19167au.m14371a(this.f60021b));
            sb.append(" downTo ");
            sb.append(C19167au.m14371a(this.f60022c));
            sb.append(" step ");
            i = -this.f60023d;
        }
        sb.append(i);
        return sb.toString();
    }

    @AbstractC19741t(m10024a = 1, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J(\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\tø\u0001\u0000¢\u0006\u0004\b\n\u0010\u000b\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\f"}, m10020e = {"Lkotlin/ranges/UIntProgression$Companion;", "", "()V", "fromClosedRange", "Lkotlin/ranges/UIntProgression;", "rangeStart", "Lkotlin/UInt;", "rangeEnd", "step", "", "fromClosedRange-Nkh28Cs", "(III)Lkotlin/ranges/UIntProgression;", "kotlin-stdlib"})
    /* renamed from: kotlin.i.s$a */
    /* loaded from: classes.dex */
    public static final class C19460a {
        private C19460a() {
        }

        public /* synthetic */ C19460a(C19599u uVar) {
            this();
        }

        @AbstractC21186d
        /* renamed from: a */
        public final C19459s m11050a(int i, int i2, int i3) {
            return new C19459s(i, i2, i3, null);
        }
    }
}
