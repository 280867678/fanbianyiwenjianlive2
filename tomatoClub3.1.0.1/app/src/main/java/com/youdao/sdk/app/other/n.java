package com.youdao.sdk.app.other;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.TimeZone;

/* loaded from: classes2.dex */
public class n {
    protected static n a = new n();

    public static TimeZone c() {
        return a.a();
    }

    public static Date d() {
        return a.b();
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
