package com.youdao.sdk.app.other;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.TimeZone;

/* renamed from: com.youdao.sdk.app.other.v */
public class C4835v {

    /* renamed from: a */
    protected static C4835v f2935a = new C4835v();

    /* renamed from: a */
    public static TimeZone m3199a() {
        return f2935a.mo53253d();
    }

    /* renamed from: b */
    public static Date m3200b() {
        return f2935a.mo53254e();
    }

    /* renamed from: c */
    public static String m3201c() {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("Z");
        simpleDateFormat.setTimeZone(m3199a());
        return simpleDateFormat.format(m3200b());
    }

    /* renamed from: d */
    public TimeZone mo53253d() {
        return TimeZone.getDefault();
    }

    /* renamed from: e */
    public Date mo53254e() {
        return new Date();
    }
}
