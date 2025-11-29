package b.b.a.a.n;

import java.util.Calendar;
import java.util.TimeZone;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public class w {

    /* renamed from: a  reason: collision with root package name */
    public static AtomicReference<v> f2202a = new AtomicReference<>();

    public static Calendar a(Calendar calendar) {
        Calendar e2 = e(calendar);
        Calendar d2 = d();
        d2.set(e2.get(1), e2.get(2), e2.get(5));
        return d2;
    }

    public static TimeZone b() {
        return TimeZone.getTimeZone("UTC");
    }

    public static Calendar c() {
        v vVar = f2202a.get();
        if (vVar == null) {
            vVar = v.f2199c;
        }
        TimeZone timeZone = vVar.f2201b;
        Calendar instance = timeZone == null ? Calendar.getInstance() : Calendar.getInstance(timeZone);
        Long l = vVar.f2200a;
        if (l != null) {
            instance.setTimeInMillis(l.longValue());
        }
        instance.set(11, 0);
        instance.set(12, 0);
        instance.set(13, 0);
        instance.set(14, 0);
        instance.setTimeZone(b());
        return instance;
    }

    public static Calendar d() {
        return e(null);
    }

    public static Calendar e(Calendar calendar) {
        Calendar instance = Calendar.getInstance(b());
        if (calendar == null) {
            instance.clear();
        } else {
            instance.setTimeInMillis(calendar.getTimeInMillis());
        }
        return instance;
    }
}
