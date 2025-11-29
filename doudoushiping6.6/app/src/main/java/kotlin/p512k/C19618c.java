package kotlin.p512k;

import com.tencent.rtmp.sharp.jni.QLog;
import kotlin.AbstractC19741t;
import kotlin.jvm.internal.C19599u;
import org.jetbrains.annotations.AbstractC21186d;

@AbstractC19629m
@AbstractC19741t(m10024a = 1, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\b\u0003\u0018\u00002\u00020\u0001B\u0018\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0004ø\u0001\u0000¢\u0006\u0002\u0010\u0005J\u0010\u0010\u000b\u001a\u00020\u0004H\u0016ø\u0001\u0000¢\u0006\u0002\u0010\u0007J\u001b\u0010\f\u001a\u00020\u00012\u0006\u0010\r\u001a\u00020\u0004H\u0096\u0002ø\u0001\u0000¢\u0006\u0004\b\u000e\u0010\u000fR\u0016\u0010\u0003\u001a\u00020\u0004ø\u0001\u0000¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0010"}, m10020e = {"Lkotlin/time/AdjustedClockMark;", "Lkotlin/time/ClockMark;", "mark", "adjustment", "Lkotlin/time/Duration;", "(Lkotlin/time/ClockMark;DLkotlin/jvm/internal/DefaultConstructorMarker;)V", "getAdjustment", "()D", QLog.TAG_REPORTLEVEL_DEVELOPER, "getMark", "()Lkotlin/time/ClockMark;", "elapsedNow", "plus", "duration", "plus-LRDsOJo", "(D)Lkotlin/time/ClockMark;", "kotlin-stdlib"})
/* renamed from: kotlin.k.c */
/* loaded from: classes.dex */
final class C19618c extends AbstractC19621f {
    @AbstractC21186d

    /* renamed from: a */
    private final AbstractC19621f f60183a;

    /* renamed from: b */
    private final double f60184b;

    private C19618c(AbstractC19621f fVar, double d) {
        this.f60183a = fVar;
        this.f60184b = d;
    }

    public /* synthetic */ C19618c(AbstractC19621f fVar, double d, C19599u uVar) {
        this(fVar, d);
    }

    @AbstractC21186d
    /* renamed from: b */
    public final AbstractC19621f m10550b() {
        return this.f60183a;
    }

    /* renamed from: c */
    public final double m10549c() {
        return this.f60184b;
    }

    @Override // kotlin.p512k.AbstractC19621f
    /* renamed from: a */
    public double mo10545a() {
        return C19622g.m10526b(this.f60183a.mo10545a(), this.f60184b);
    }

    @Override // kotlin.p512k.AbstractC19621f
    @AbstractC21186d
    /* renamed from: a */
    public AbstractC19621f mo10544a(double d) {
        return new C19618c(this.f60183a, C19622g.m10538a(this.f60184b, d), null);
    }
}
