package kotlin.p512k;

import com.tencent.rtmp.sharp.jni.QLog;
import java.util.concurrent.TimeUnit;
import kotlin.AbstractC19148ah;
import kotlin.AbstractC19741t;
import kotlin.jvm.internal.C19563ae;
import kotlin.jvm.internal.C19599u;
import org.jetbrains.annotations.AbstractC21186d;

@AbstractC19148ah(m14484a = "1.3")
@AbstractC19629m
@AbstractC19741t(m10024a = 1, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\b'\u0018\u00002\u00020\u0001:\u0001\fB\u0011\u0012\n\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004¢\u0006\u0002\u0010\u0005J\b\u0010\b\u001a\u00020\tH\u0016J\b\u0010\n\u001a\u00020\u000bH$R\u0018\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004X\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\r"}, m10020e = {"Lkotlin/time/AbstractLongClock;", "Lkotlin/time/Clock;", "unit", "Ljava/util/concurrent/TimeUnit;", "Lkotlin/time/DurationUnit;", "(Ljava/util/concurrent/TimeUnit;)V", "getUnit", "()Ljava/util/concurrent/TimeUnit;", "markNow", "Lkotlin/time/ClockMark;", "read", "", "LongClockMark", "kotlin-stdlib"})
/* renamed from: kotlin.k.b */
/* loaded from: classes.dex */
public abstract class AbstractC19616b implements AbstractC19619d {
    @AbstractC21186d

    /* renamed from: a */
    private final TimeUnit f60179a;

    /* renamed from: a */
    protected abstract long mo10424a();

    public AbstractC19616b(@AbstractC21186d TimeUnit unit) {
        C19563ae.m10736f(unit, "unit");
        this.f60179a = unit;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @AbstractC21186d
    /* renamed from: c */
    public final TimeUnit m10551c() {
        return this.f60179a;
    }

    @AbstractC19741t(m10024a = 1, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\b\u0002\u0018\u00002\u00020\u0001B \u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007ø\u0001\u0000¢\u0006\u0002\u0010\bJ\u0010\u0010\n\u001a\u00020\u0007H\u0016ø\u0001\u0000¢\u0006\u0002\u0010\u000bJ\u001b\u0010\f\u001a\u00020\u00012\u0006\u0010\r\u001a\u00020\u0007H\u0096\u0002ø\u0001\u0000¢\u0006\u0004\b\u000e\u0010\u000fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0013\u0010\u0006\u001a\u00020\u0007X\u0082\u0004ø\u0001\u0000¢\u0006\u0004\n\u0002\u0010\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0010"}, m10020e = {"Lkotlin/time/AbstractLongClock$LongClockMark;", "Lkotlin/time/ClockMark;", "startedAt", "", "clock", "Lkotlin/time/AbstractLongClock;", "offset", "Lkotlin/time/Duration;", "(JLkotlin/time/AbstractLongClock;DLkotlin/jvm/internal/DefaultConstructorMarker;)V", QLog.TAG_REPORTLEVEL_DEVELOPER, "elapsedNow", "()D", "plus", "duration", "plus-LRDsOJo", "(D)Lkotlin/time/ClockMark;", "kotlin-stdlib"})
    /* renamed from: kotlin.k.b$a */
    /* loaded from: classes.dex */
    private static final class C19617a extends AbstractC19621f {

        /* renamed from: a */
        private final long f60180a;

        /* renamed from: b */
        private final AbstractC19616b f60181b;

        /* renamed from: c */
        private final double f60182c;

        private C19617a(long j, AbstractC19616b bVar, double d) {
            this.f60180a = j;
            this.f60181b = bVar;
            this.f60182c = d;
        }

        public /* synthetic */ C19617a(long j, AbstractC19616b bVar, double d, C19599u uVar) {
            this(j, bVar, d);
        }

        @Override // kotlin.p512k.AbstractC19621f
        /* renamed from: a */
        public double mo10545a() {
            return C19622g.m10526b(C19624h.m10477a(this.f60181b.mo10424a() - this.f60180a, this.f60181b.m10551c()), this.f60182c);
        }

        @Override // kotlin.p512k.AbstractC19621f
        @AbstractC21186d
        /* renamed from: a */
        public AbstractC19621f mo10544a(double d) {
            return new C19617a(this.f60180a, this.f60181b, C19622g.m10538a(this.f60182c, d), null);
        }
    }

    @Override // kotlin.p512k.AbstractC19619d
    @AbstractC21186d
    /* renamed from: b */
    public AbstractC19621f mo10548b() {
        return new C19617a(mo10424a(), this, C19622g.f60185a.m10488a(), null);
    }
}
