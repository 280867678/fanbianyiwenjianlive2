package p067e.p475x.p476a.p477a.p478j;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.TimeZone;

/* renamed from: e.x.a.a.j.m */
/* loaded from: classes2.dex */
public class C6128m {

    /* renamed from: a */
    public static C6128m f20513a = new C6128m();

    /* renamed from: c */
    public static TimeZone m743c() {
        return f20513a.m745a();
    }

    /* renamed from: d */
    public static Date m742d() {
        return f20513a.m744b();
    }

    /* renamed from: e */
    public static String m741e() {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("Z");
        simpleDateFormat.setTimeZone(m743c());
        return simpleDateFormat.format(m742d());
    }

    /* renamed from: a */
    public TimeZone m745a() {
        return TimeZone.getDefault();
    }

    /* renamed from: b */
    public Date m744b() {
        return new Date();
    }
}
