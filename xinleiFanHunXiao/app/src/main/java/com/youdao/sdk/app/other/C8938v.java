package com.youdao.sdk.app.other;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.TimeZone;

/* renamed from: com.youdao.sdk.app.other.v */
/* loaded from: classes14.dex */
public class C8938v {

    /* renamed from: a */
    protected static C8938v f4216a = new C8938v();

    /* renamed from: a */
    public static TimeZone m299a() {
        return f4216a.m296d();
    }

    /* renamed from: b */
    public static Date m298b() {
        return f4216a.m295e();
    }

    /* renamed from: c */
    public static String m297c() {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("Z");
        simpleDateFormat.setTimeZone(m299a());
        return simpleDateFormat.format(m298b());
    }

    /* renamed from: d */
    public TimeZone m296d() {
        return TimeZone.getDefault();
    }

    /* renamed from: e */
    public Date m295e() {
        return new Date();
    }
}
