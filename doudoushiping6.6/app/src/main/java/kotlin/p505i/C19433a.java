package kotlin.p505i;

import com.google.android.exoplayer2.text.p214f.C6639b;
import kotlin.AbstractC19741t;
import kotlin.collections.AbstractC19308t;
import kotlin.internal.C19485m;
import kotlin.jvm.internal.C19599u;
import kotlin.jvm.internal.p510a.AbstractC19550a;
import org.jetbrains.annotations.AbstractC21186d;
import org.jetbrains.annotations.AbstractC21187e;

@AbstractC19741t(m10024a = 1, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u001c\n\u0002\u0010\f\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0016\u0018\u0000 \u00192\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0019B\u001f\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0096\u0002J\b\u0010\u0013\u001a\u00020\u0006H\u0016J\b\u0010\u0014\u001a\u00020\u0010H\u0016J\t\u0010\u0015\u001a\u00020\u0016H\u0096\u0002J\b\u0010\u0017\u001a\u00020\u0018H\u0016R\u0011\u0010\b\u001a\u00020\u0002¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u000b\u001a\u00020\u0002¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u001a"}, m10020e = {"Lkotlin/ranges/CharProgression;", "", "", C6639b.f21503L, "endInclusive", "step", "", "(CCI)V", "first", "getFirst", "()C", "last", "getLast", "getStep", "()I", "equals", "", "other", "", "hashCode", "isEmpty", "iterator", "Lkotlin/collections/CharIterator;", "toString", "", "Companion", "kotlin-stdlib"})
/* renamed from: kotlin.i.a */
/* loaded from: classes.dex */
public class C19433a implements Iterable<Character>, AbstractC19550a {

    /* renamed from: a */
    public static final C19434a f59984a = new C19434a(null);

    /* renamed from: b */
    private final char f59985b;

    /* renamed from: c */
    private final char f59986c;

    /* renamed from: d */
    private final int f59987d;

    public C19433a(char c, char c2, int i) {
        if (i == 0) {
            throw new IllegalArgumentException("Step must be non-zero.");
        } else if (i != Integer.MIN_VALUE) {
            this.f59985b = c;
            this.f59986c = (char) C19485m.m10983a((int) c, (int) c2, i);
            this.f59987d = i;
        } else {
            throw new IllegalArgumentException("Step must be greater than Int.MIN_VALUE to avoid overflow on negation.");
        }
    }

    /* renamed from: a */
    public final char m11223a() {
        return this.f59985b;
    }

    /* renamed from: b */
    public final char m11222b() {
        return this.f59986c;
    }

    /* renamed from: c */
    public final int m11221c() {
        return this.f59987d;
    }

    @AbstractC21186d
    /* renamed from: d */
    public AbstractC19308t iterator() {
        return new C19435b(this.f59985b, this.f59986c, this.f59987d);
    }

    /* renamed from: e */
    public boolean mo11035e() {
        if (this.f59987d > 0) {
            if (this.f59985b > this.f59986c) {
                return true;
            }
        } else if (this.f59985b < this.f59986c) {
            return true;
        }
        return false;
    }

    public boolean equals(@AbstractC21187e Object obj) {
        if (obj instanceof C19433a) {
            if (!mo11035e() || !((C19433a) obj).mo11035e()) {
                C19433a aVar = (C19433a) obj;
                if (!(this.f59985b == aVar.f59985b && this.f59986c == aVar.f59986c && this.f59987d == aVar.f59987d)) {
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
        return (((this.f59985b * 31) + this.f59986c) * 31) + this.f59987d;
    }

    @AbstractC21186d
    public String toString() {
        int i;
        StringBuilder sb;
        if (this.f59987d > 0) {
            sb = new StringBuilder();
            sb.append(this.f59985b);
            sb.append("..");
            sb.append(this.f59986c);
            sb.append(" step ");
            i = this.f59987d;
        } else {
            sb = new StringBuilder();
            sb.append(this.f59985b);
            sb.append(" downTo ");
            sb.append(this.f59986c);
            sb.append(" step ");
            i = -this.f59987d;
        }
        sb.append(i);
        return sb.toString();
    }

    @AbstractC19741t(m10024a = 1, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\f\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\t¨\u0006\n"}, m10020e = {"Lkotlin/ranges/CharProgression$Companion;", "", "()V", "fromClosedRange", "Lkotlin/ranges/CharProgression;", "rangeStart", "", "rangeEnd", "step", "", "kotlin-stdlib"})
    /* renamed from: kotlin.i.a$a */
    /* loaded from: classes.dex */
    public static final class C19434a {
        private C19434a() {
        }

        public /* synthetic */ C19434a(C19599u uVar) {
            this();
        }

        @AbstractC21186d
        /* renamed from: a */
        public final C19433a m11219a(char c, char c2, int i) {
            return new C19433a(c, c2, i);
        }
    }
}
