package kotlin.p512k;

import kotlin.AbstractC19148ah;
import kotlin.AbstractC19741t;
import org.jetbrains.annotations.AbstractC21186d;

@AbstractC19148ah(m14484a = "1.3")
@AbstractC19629m
@AbstractC19741t(m10024a = 1, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\b'\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u0004H&ø\u0001\u0000¢\u0006\u0002\u0010\u0005J\u0006\u0010\u0006\u001a\u00020\u0007J\u0006\u0010\b\u001a\u00020\u0007J\u001b\u0010\t\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\u0004H\u0096\u0002ø\u0001\u0000¢\u0006\u0004\b\u000b\u0010\fJ\u001b\u0010\r\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\u0004H\u0096\u0002ø\u0001\u0000¢\u0006\u0004\b\u000e\u0010\f\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u000f"}, m10020e = {"Lkotlin/time/ClockMark;", "", "()V", "elapsedNow", "Lkotlin/time/Duration;", "()D", "hasNotPassedNow", "", "hasPassedNow", "minus", "duration", "minus-LRDsOJo", "(D)Lkotlin/time/ClockMark;", "plus", "plus-LRDsOJo", "kotlin-stdlib"})
/* renamed from: kotlin.k.f */
/* loaded from: classes.dex */
public abstract class AbstractC19621f {
    /* renamed from: a */
    public abstract double mo10545a();

    @AbstractC21186d
    /* renamed from: a */
    public AbstractC19621f mo10544a(double d) {
        return new C19618c(this, d, null);
    }

    @AbstractC21186d
    /* renamed from: b */
    public AbstractC19621f m10543b(double d) {
        return mo10544a(C19622g.m10527b(d));
    }

    /* renamed from: d */
    public final boolean m10542d() {
        return !C19622g.m10522c(mo10545a());
    }

    /* renamed from: e */
    public final boolean m10541e() {
        return C19622g.m10522c(mo10545a());
    }
}
