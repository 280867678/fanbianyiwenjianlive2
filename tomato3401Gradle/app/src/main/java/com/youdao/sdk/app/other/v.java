package com.youdao.sdk.app.other;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.TimeZone;

/* loaded from: classes4.dex */
public class v {

    /* renamed from: a  reason: collision with root package name */
    protected static v f2024a = new v();

    public static TimeZone a() {
        return f2024a.d();
    }

    public static Date b() {
        return f2024a.e();
    }

    public static String c() {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("Z");
        simpleDateFormat.setTimeZone(a());
        return simpleDateFormat.format(b());
    }

    public TimeZone d() {
        return TimeZone.getDefault();
    }

    public Date e() {
        return new Date();
    }
}
