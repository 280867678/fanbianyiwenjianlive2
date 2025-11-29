package com.youdao.sdk.app.other;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.TimeZone;

/* renamed from: com.youdao.sdk.app.other.v */
/* loaded from: classes10.dex */
public class C8955v {

    /* renamed from: a */
    protected static C8955v f4219a = new C8955v();

    /* renamed from: a */
    public static TimeZone m172a() {
        return f4219a.m169d();
    }

    /* renamed from: b */
    public static Date m171b() {
        return f4219a.m168e();
    }

    /* renamed from: c */
    public static String m170c() {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("Z");
        simpleDateFormat.setTimeZone(m172a());
        return simpleDateFormat.format(m171b());
    }

    /* renamed from: d */
    public TimeZone m169d() {
        return TimeZone.getDefault();
    }

    /* renamed from: e */
    public Date m168e() {
        return new Date();
    }
}
