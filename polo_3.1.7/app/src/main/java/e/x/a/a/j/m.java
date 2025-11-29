package e.x.a.a.j;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.TimeZone;

/* loaded from: classes2.dex */
public class m {

    /* renamed from: a  reason: collision with root package name */
    public static m f14250a = new m();

    public static TimeZone c() {
        return f14250a.a();
    }

    public static Date d() {
        return f14250a.b();
    }

    public static String e() {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("Z");
        simpleDateFormat.setTimeZone(c());
        return simpleDateFormat.format(d());
    }

    public TimeZone a() {
        return TimeZone.getDefault();
    }

    public Date b() {
        return new Date();
    }
}
