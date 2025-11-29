package kotlin.p512k;

import java.util.concurrent.TimeUnit;
import kotlin.AbstractC19148ah;
import kotlin.AbstractC19741t;
import kotlin.internal.AbstractC19477f;
import kotlin.jvm.internal.C19563ae;
import org.jetbrains.annotations.AbstractC21186d;

@AbstractC19741t(m10024a = 2, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000.\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u001c\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u001f\u0010%\u001a\u00020\u0007*\u00020\b2\u0006\u0010&\u001a\u00020\u0007H\u0087\nø\u0001\u0000¢\u0006\u0004\b'\u0010(\u001a\u001f\u0010%\u001a\u00020\u0007*\u00020\r2\u0006\u0010&\u001a\u00020\u0007H\u0087\nø\u0001\u0000¢\u0006\u0004\b)\u0010*\u001a \u0010+\u001a\u00020\u0007*\u00020\b2\n\u0010,\u001a\u00060\u0001j\u0002`-H\u0007ø\u0001\u0000¢\u0006\u0002\u0010.\u001a \u0010+\u001a\u00020\u0007*\u00020\r2\n\u0010,\u001a\u00060\u0001j\u0002`-H\u0007ø\u0001\u0000¢\u0006\u0002\u0010/\u001a \u0010+\u001a\u00020\u0007*\u00020\u00102\n\u0010,\u001a\u00060\u0001j\u0002`-H\u0007ø\u0001\u0000¢\u0006\u0002\u00100\"\u001b\u0010\u0000\u001a\u00020\u00018Â\u0002X\u0082\u0004¢\u0006\f\u0012\u0004\b\u0002\u0010\u0003\u001a\u0004\b\u0004\u0010\u0005\"!\u0010\u0006\u001a\u00020\u0007*\u00020\b8FX\u0087\u0004ø\u0001\u0000¢\u0006\f\u0012\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f\"!\u0010\u0006\u001a\u00020\u0007*\u00020\r8FX\u0087\u0004ø\u0001\u0000¢\u0006\f\u0012\u0004\b\t\u0010\u000e\u001a\u0004\b\u000b\u0010\u000f\"!\u0010\u0006\u001a\u00020\u0007*\u00020\u00108FX\u0087\u0004ø\u0001\u0000¢\u0006\f\u0012\u0004\b\t\u0010\u0011\u001a\u0004\b\u000b\u0010\u0012\"!\u0010\u0013\u001a\u00020\u0007*\u00020\b8FX\u0087\u0004ø\u0001\u0000¢\u0006\f\u0012\u0004\b\u0014\u0010\n\u001a\u0004\b\u0015\u0010\f\"!\u0010\u0013\u001a\u00020\u0007*\u00020\r8FX\u0087\u0004ø\u0001\u0000¢\u0006\f\u0012\u0004\b\u0014\u0010\u000e\u001a\u0004\b\u0015\u0010\u000f\"!\u0010\u0013\u001a\u00020\u0007*\u00020\u00108FX\u0087\u0004ø\u0001\u0000¢\u0006\f\u0012\u0004\b\u0014\u0010\u0011\u001a\u0004\b\u0015\u0010\u0012\"!\u0010\u0016\u001a\u00020\u0007*\u00020\b8FX\u0087\u0004ø\u0001\u0000¢\u0006\f\u0012\u0004\b\u0017\u0010\n\u001a\u0004\b\u0018\u0010\f\"!\u0010\u0016\u001a\u00020\u0007*\u00020\r8FX\u0087\u0004ø\u0001\u0000¢\u0006\f\u0012\u0004\b\u0017\u0010\u000e\u001a\u0004\b\u0018\u0010\u000f\"!\u0010\u0016\u001a\u00020\u0007*\u00020\u00108FX\u0087\u0004ø\u0001\u0000¢\u0006\f\u0012\u0004\b\u0017\u0010\u0011\u001a\u0004\b\u0018\u0010\u0012\"!\u0010\u0019\u001a\u00020\u0007*\u00020\b8FX\u0087\u0004ø\u0001\u0000¢\u0006\f\u0012\u0004\b\u001a\u0010\n\u001a\u0004\b\u001b\u0010\f\"!\u0010\u0019\u001a\u00020\u0007*\u00020\r8FX\u0087\u0004ø\u0001\u0000¢\u0006\f\u0012\u0004\b\u001a\u0010\u000e\u001a\u0004\b\u001b\u0010\u000f\"!\u0010\u0019\u001a\u00020\u0007*\u00020\u00108FX\u0087\u0004ø\u0001\u0000¢\u0006\f\u0012\u0004\b\u001a\u0010\u0011\u001a\u0004\b\u001b\u0010\u0012\"!\u0010\u001c\u001a\u00020\u0007*\u00020\b8FX\u0087\u0004ø\u0001\u0000¢\u0006\f\u0012\u0004\b\u001d\u0010\n\u001a\u0004\b\u001e\u0010\f\"!\u0010\u001c\u001a\u00020\u0007*\u00020\r8FX\u0087\u0004ø\u0001\u0000¢\u0006\f\u0012\u0004\b\u001d\u0010\u000e\u001a\u0004\b\u001e\u0010\u000f\"!\u0010\u001c\u001a\u00020\u0007*\u00020\u00108FX\u0087\u0004ø\u0001\u0000¢\u0006\f\u0012\u0004\b\u001d\u0010\u0011\u001a\u0004\b\u001e\u0010\u0012\"!\u0010\u001f\u001a\u00020\u0007*\u00020\b8FX\u0087\u0004ø\u0001\u0000¢\u0006\f\u0012\u0004\b \u0010\n\u001a\u0004\b!\u0010\f\"!\u0010\u001f\u001a\u00020\u0007*\u00020\r8FX\u0087\u0004ø\u0001\u0000¢\u0006\f\u0012\u0004\b \u0010\u000e\u001a\u0004\b!\u0010\u000f\"!\u0010\u001f\u001a\u00020\u0007*\u00020\u00108FX\u0087\u0004ø\u0001\u0000¢\u0006\f\u0012\u0004\b \u0010\u0011\u001a\u0004\b!\u0010\u0012\"!\u0010\"\u001a\u00020\u0007*\u00020\b8FX\u0087\u0004ø\u0001\u0000¢\u0006\f\u0012\u0004\b#\u0010\n\u001a\u0004\b$\u0010\f\"!\u0010\"\u001a\u00020\u0007*\u00020\r8FX\u0087\u0004ø\u0001\u0000¢\u0006\f\u0012\u0004\b#\u0010\u000e\u001a\u0004\b$\u0010\u000f\"!\u0010\"\u001a\u00020\u0007*\u00020\u00108FX\u0087\u0004ø\u0001\u0000¢\u0006\f\u0012\u0004\b#\u0010\u0011\u001a\u0004\b$\u0010\u0012\u0082\u0002\u0004\n\u0002\b\u0019¨\u00061"}, m10020e = {"storageUnit", "Ljava/util/concurrent/TimeUnit;", "storageUnit$annotations", "()V", "getStorageUnit", "()Ljava/util/concurrent/TimeUnit;", "days", "Lkotlin/time/Duration;", "", "days$annotations", "(D)V", "getDays", "(D)D", "", "(I)V", "(I)D", "", "(J)V", "(J)D", "hours", "hours$annotations", "getHours", "microseconds", "microseconds$annotations", "getMicroseconds", "milliseconds", "milliseconds$annotations", "getMilliseconds", "minutes", "minutes$annotations", "getMinutes", "nanoseconds", "nanoseconds$annotations", "getNanoseconds", "seconds", "seconds$annotations", "getSeconds", "times", "duration", "times-kIfJnKk", "(DD)D", "times-mvk6XK0", "(ID)D", "toDuration", "unit", "Lkotlin/time/DurationUnit;", "(DLjava/util/concurrent/TimeUnit;)D", "(ILjava/util/concurrent/TimeUnit;)D", "(JLjava/util/concurrent/TimeUnit;)D", "kotlin-stdlib"})
/* renamed from: kotlin.k.h */
/* loaded from: classes.dex */
public final class C19624h {
    @AbstractC19148ah(m14484a = "1.3")
    @AbstractC19629m
    /* renamed from: a */
    public static /* synthetic */ void m10484a(double d) {
    }

    @AbstractC19148ah(m14484a = "1.3")
    @AbstractC19629m
    /* renamed from: a */
    public static /* synthetic */ void m10481a(int i) {
    }

    @AbstractC19148ah(m14484a = "1.3")
    @AbstractC19629m
    /* renamed from: a */
    public static /* synthetic */ void m10478a(long j) {
    }

    /* renamed from: b */
    private static /* synthetic */ void m10476b() {
    }

    @AbstractC19148ah(m14484a = "1.3")
    @AbstractC19629m
    /* renamed from: c */
    public static /* synthetic */ void m10471c(double d) {
    }

    @AbstractC19148ah(m14484a = "1.3")
    @AbstractC19629m
    /* renamed from: c */
    public static /* synthetic */ void m10470c(int i) {
    }

    @AbstractC19148ah(m14484a = "1.3")
    @AbstractC19629m
    /* renamed from: c */
    public static /* synthetic */ void m10469c(long j) {
    }

    @AbstractC19148ah(m14484a = "1.3")
    @AbstractC19629m
    /* renamed from: e */
    public static /* synthetic */ void m10465e(double d) {
    }

    @AbstractC19148ah(m14484a = "1.3")
    @AbstractC19629m
    /* renamed from: e */
    public static /* synthetic */ void m10464e(int i) {
    }

    @AbstractC19148ah(m14484a = "1.3")
    @AbstractC19629m
    /* renamed from: e */
    public static /* synthetic */ void m10463e(long j) {
    }

    @AbstractC19148ah(m14484a = "1.3")
    @AbstractC19629m
    /* renamed from: g */
    public static /* synthetic */ void m10459g(double d) {
    }

    @AbstractC19148ah(m14484a = "1.3")
    @AbstractC19629m
    /* renamed from: g */
    public static /* synthetic */ void m10458g(int i) {
    }

    @AbstractC19148ah(m14484a = "1.3")
    @AbstractC19629m
    /* renamed from: g */
    public static /* synthetic */ void m10457g(long j) {
    }

    @AbstractC19148ah(m14484a = "1.3")
    @AbstractC19629m
    /* renamed from: i */
    public static /* synthetic */ void m10453i(double d) {
    }

    @AbstractC19148ah(m14484a = "1.3")
    @AbstractC19629m
    /* renamed from: i */
    public static /* synthetic */ void m10452i(int i) {
    }

    @AbstractC19148ah(m14484a = "1.3")
    @AbstractC19629m
    /* renamed from: i */
    public static /* synthetic */ void m10451i(long j) {
    }

    @AbstractC19148ah(m14484a = "1.3")
    @AbstractC19629m
    /* renamed from: k */
    public static /* synthetic */ void m10447k(double d) {
    }

    @AbstractC19148ah(m14484a = "1.3")
    @AbstractC19629m
    /* renamed from: k */
    public static /* synthetic */ void m10446k(int i) {
    }

    @AbstractC19148ah(m14484a = "1.3")
    @AbstractC19629m
    /* renamed from: k */
    public static /* synthetic */ void m10445k(long j) {
    }

    @AbstractC19148ah(m14484a = "1.3")
    @AbstractC19629m
    /* renamed from: m */
    public static /* synthetic */ void m10441m(double d) {
    }

    @AbstractC19148ah(m14484a = "1.3")
    @AbstractC19629m
    /* renamed from: m */
    public static /* synthetic */ void m10440m(int i) {
    }

    @AbstractC19148ah(m14484a = "1.3")
    @AbstractC19629m
    /* renamed from: m */
    public static /* synthetic */ void m10439m(long j) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public static final TimeUnit m10472c() {
        return TimeUnit.NANOSECONDS;
    }

    @AbstractC19148ah(m14484a = "1.3")
    @AbstractC19629m
    /* renamed from: a */
    public static final double m10479a(int i, @AbstractC21186d TimeUnit unit) {
        C19563ae.m10736f(unit, "unit");
        return m10482a(i, unit);
    }

    @AbstractC19148ah(m14484a = "1.3")
    @AbstractC19629m
    /* renamed from: a */
    public static final double m10477a(long j, @AbstractC21186d TimeUnit unit) {
        C19563ae.m10736f(unit, "unit");
        return m10482a(j, unit);
    }

    /* renamed from: b */
    public static final double m10474b(int i) {
        return m10479a(i, TimeUnit.NANOSECONDS);
    }

    /* renamed from: b */
    public static final double m10473b(long j) {
        return m10477a(j, TimeUnit.NANOSECONDS);
    }

    /* renamed from: b */
    public static final double m10475b(double d) {
        return m10482a(d, TimeUnit.NANOSECONDS);
    }

    /* renamed from: d */
    public static final double m10467d(int i) {
        return m10479a(i, TimeUnit.MICROSECONDS);
    }

    /* renamed from: d */
    public static final double m10466d(long j) {
        return m10477a(j, TimeUnit.MICROSECONDS);
    }

    /* renamed from: d */
    public static final double m10468d(double d) {
        return m10482a(d, TimeUnit.MICROSECONDS);
    }

    /* renamed from: f */
    public static final double m10461f(int i) {
        return m10479a(i, TimeUnit.MILLISECONDS);
    }

    /* renamed from: f */
    public static final double m10460f(long j) {
        return m10477a(j, TimeUnit.MILLISECONDS);
    }

    /* renamed from: f */
    public static final double m10462f(double d) {
        return m10482a(d, TimeUnit.MILLISECONDS);
    }

    /* renamed from: h */
    public static final double m10455h(int i) {
        return m10479a(i, TimeUnit.SECONDS);
    }

    /* renamed from: h */
    public static final double m10454h(long j) {
        return m10477a(j, TimeUnit.SECONDS);
    }

    /* renamed from: h */
    public static final double m10456h(double d) {
        return m10482a(d, TimeUnit.SECONDS);
    }

    /* renamed from: j */
    public static final double m10449j(int i) {
        return m10479a(i, TimeUnit.MINUTES);
    }

    /* renamed from: j */
    public static final double m10448j(long j) {
        return m10477a(j, TimeUnit.MINUTES);
    }

    /* renamed from: j */
    public static final double m10450j(double d) {
        return m10482a(d, TimeUnit.MINUTES);
    }

    /* renamed from: l */
    public static final double m10443l(int i) {
        return m10479a(i, TimeUnit.HOURS);
    }

    /* renamed from: l */
    public static final double m10442l(long j) {
        return m10477a(j, TimeUnit.HOURS);
    }

    /* renamed from: l */
    public static final double m10444l(double d) {
        return m10482a(d, TimeUnit.HOURS);
    }

    /* renamed from: n */
    public static final double m10437n(int i) {
        return m10479a(i, TimeUnit.DAYS);
    }

    /* renamed from: n */
    public static final double m10436n(long j) {
        return m10477a(j, TimeUnit.DAYS);
    }

    /* renamed from: n */
    public static final double m10438n(double d) {
        return m10482a(d, TimeUnit.DAYS);
    }

    @AbstractC19148ah(m14484a = "1.3")
    @AbstractC19629m
    @AbstractC19477f
    /* renamed from: a */
    private static final double m10480a(int i, double d) {
        return C19622g.m10537a(d, i);
    }

    @AbstractC19148ah(m14484a = "1.3")
    @AbstractC19629m
    @AbstractC19477f
    /* renamed from: a */
    private static final double m10483a(double d, double d2) {
        return C19622g.m10521c(d2, d);
    }

    @AbstractC19148ah(m14484a = "1.3")
    @AbstractC19629m
    /* renamed from: a */
    public static final double m10482a(double d, @AbstractC21186d TimeUnit unit) {
        C19563ae.m10736f(unit, "unit");
        return C19622g.m10491w(C19625i.m10434a(d, unit, TimeUnit.NANOSECONDS));
    }
}
