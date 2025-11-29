package kotlin.p505i;

import com.google.android.exoplayer2.text.p214f.C6639b;
import kotlin.AbstractC19741t;
import org.jetbrains.annotations.AbstractC21186d;
import org.jetbrains.annotations.AbstractC21187e;

@AbstractC19741t(m10024a = 1, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0015\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0002\u0010\u0005J\u0011\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u0002H\u0096\u0002J\u0013\u0010\u000e\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0096\u0002J\b\u0010\u0011\u001a\u00020\u0012H\u0016J\b\u0010\u0013\u001a\u00020\fH\u0016J\u0018\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u0002H\u0016J\b\u0010\u0017\u001a\u00020\u0018H\u0016R\u000e\u0010\u0006\u001a\u00020\u0002X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0002X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0004\u001a\u00020\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0014\u0010\u0003\u001a\u00020\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\t¨\u0006\u0019"}, m10020e = {"Lkotlin/ranges/ClosedDoubleRange;", "Lkotlin/ranges/ClosedFloatingPointRange;", "", C6639b.f21503L, "endInclusive", "(DD)V", "_endInclusive", "_start", "getEndInclusive", "()Ljava/lang/Double;", "getStart", "contains", "", "value", "equals", "other", "", "hashCode", "", "isEmpty", "lessThanOrEquals", "a", "b", "toString", "", "kotlin-stdlib"})
/* renamed from: kotlin.i.d */
/* loaded from: classes.dex */
final class C19438d implements AbstractC19440f<Double> {

    /* renamed from: a */
    private final double f59994a;

    /* renamed from: b */
    private final double f59995b;

    /* renamed from: a */
    public boolean m11210a(double d, double d2) {
        return d <= d2;
    }

    public C19438d(double d, double d2) {
        this.f59994a = d;
        this.f59995b = d2;
    }

    @Override // kotlin.p505i.AbstractC19440f, kotlin.p505i.AbstractC19442g
    /* renamed from: a */
    public /* synthetic */ boolean mo11036a(Comparable comparable) {
        return m11211a(((Number) comparable).doubleValue());
    }

    @Override // kotlin.p505i.AbstractC19440f
    /* renamed from: a */
    public /* synthetic */ boolean mo11204a(Double d, Double d2) {
        return m11210a(d.doubleValue(), d2.doubleValue());
    }

    @AbstractC21186d
    /* renamed from: a */
    public Double mo11033g() {
        return Double.valueOf(this.f59994a);
    }

    @AbstractC21186d
    /* renamed from: b */
    public Double mo11031i() {
        return Double.valueOf(this.f59995b);
    }

    /* renamed from: a */
    public boolean m11211a(double d) {
        return d >= this.f59994a && d <= this.f59995b;
    }

    @Override // kotlin.p505i.AbstractC19440f, kotlin.p505i.AbstractC19442g
    /* renamed from: e */
    public boolean mo11035e() {
        return this.f59994a > this.f59995b;
    }

    public boolean equals(@AbstractC21187e Object obj) {
        if (obj instanceof C19438d) {
            if (!mo11035e() || !((C19438d) obj).mo11035e()) {
                C19438d dVar = (C19438d) obj;
                if (!(this.f59994a == dVar.f59994a && this.f59995b == dVar.f59995b)) {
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
        return (Double.valueOf(this.f59994a).hashCode() * 31) + Double.valueOf(this.f59995b).hashCode();
    }

    @AbstractC21186d
    public String toString() {
        return this.f59994a + ".." + this.f59995b;
    }
}
