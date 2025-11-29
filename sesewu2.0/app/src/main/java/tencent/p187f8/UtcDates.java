package tencent.p187f8;

import java.util.Calendar;
import java.util.TimeZone;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: tencent.f8.a0 */
/* loaded from: classes.dex */
public class UtcDates {

    /* renamed from: a */
    public static AtomicReference<TimeSource> f9051a = new AtomicReference<>();

    /* renamed from: a */
    public static long m8654a(long j) {
        Calendar e = m8650e();
        e.setTimeInMillis(j);
        return m8653b(e).getTimeInMillis();
    }

    /* renamed from: b */
    public static Calendar m8653b(Calendar calendar) {
        Calendar f = m8649f(calendar);
        Calendar e = m8650e();
        e.set(f.get(1), f.get(2), f.get(5));
        return e;
    }

    /* renamed from: c */
    public static TimeZone m8652c() {
        return TimeZone.getTimeZone("UTC");
    }

    /* renamed from: d */
    public static Calendar m8651d() {
        TimeSource zVar = f9051a.get();
        if (zVar == null) {
            zVar = TimeSource.f9138c;
        }
        TimeZone timeZone = zVar.f9140b;
        Calendar calendar = timeZone == null ? Calendar.getInstance() : Calendar.getInstance(timeZone);
        Long l = zVar.f9139a;
        if (l != null) {
            calendar.setTimeInMillis(l.longValue());
        }
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
        calendar.setTimeZone(m8652c());
        return calendar;
    }

    /* renamed from: e */
    public static Calendar m8650e() {
        return m8649f(null);
    }

    /* renamed from: f */
    public static Calendar m8649f(Calendar calendar) {
        Calendar calendar2 = Calendar.getInstance(m8652c());
        if (calendar == null) {
            calendar2.clear();
        } else {
            calendar2.setTimeInMillis(calendar.getTimeInMillis());
        }
        return calendar2;
    }
}
