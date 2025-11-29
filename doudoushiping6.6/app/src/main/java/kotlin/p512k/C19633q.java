package kotlin.p512k;

import java.util.concurrent.TimeUnit;
import kotlin.AbstractC19148ah;
import kotlin.AbstractC19741t;

@AbstractC19148ah(m14484a = "1.3")
@AbstractC19629m
@AbstractC19741t(m10024a = 1, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u001a\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0002ø\u0001\u0000¢\u0006\u0004\b\t\u0010\nJ\u001b\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0086\u0002ø\u0001\u0000¢\u0006\u0004\b\f\u0010\nJ\b\u0010\r\u001a\u00020\u0004H\u0014R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u000e"}, m10020e = {"Lkotlin/time/TestClock;", "Lkotlin/time/AbstractLongClock;", "()V", "reading", "", "overflow", "", "duration", "Lkotlin/time/Duration;", "overflow-LRDsOJo", "(D)V", "plusAssign", "plusAssign-LRDsOJo", "read", "kotlin-stdlib"})
/* renamed from: kotlin.k.q */
/* loaded from: classes.dex */
public final class C19633q extends AbstractC19616b {

    /* renamed from: a */
    private long f60195a;

    public C19633q() {
        super(TimeUnit.NANOSECONDS);
    }

    @Override // kotlin.p512k.AbstractC19616b
    /* renamed from: a */
    protected long mo10424a() {
        return this.f60195a;
    }

    /* renamed from: a */
    public final void m10423a(double d) {
        long j;
        double a = C19622g.m10535a(d, m10551c());
        long j2 = (long) a;
        if (j2 == Long.MIN_VALUE || j2 == Long.MAX_VALUE) {
            double d2 = this.f60195a;
            Double.isNaN(d2);
            double d3 = d2 + a;
            if (d3 > Long.MAX_VALUE || d3 < Long.MIN_VALUE) {
                m10422b(d);
            }
            j = (long) d3;
        } else {
            long j3 = this.f60195a;
            j = j3 + j2;
            if ((j2 ^ j3) >= 0 && (j3 ^ j) < 0) {
                m10422b(d);
            }
        }
        this.f60195a = j;
    }

    /* renamed from: b */
    private final void m10422b(double d) {
        throw new IllegalStateException("TestClock will overflow if its reading " + this.f60195a + "ns is advanced by " + C19622g.m10493u(d) + '.');
    }
}
