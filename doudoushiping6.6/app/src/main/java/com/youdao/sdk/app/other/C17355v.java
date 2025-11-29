package com.youdao.sdk.app.other;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.TimeZone;

/* renamed from: com.youdao.sdk.app.other.v */
/* loaded from: classes5.dex */
public class C17355v {

    /* renamed from: a */
    protected static C17355v f55162a = new C17355v();

    /* renamed from: a */
    public static TimeZone m18624a() {
        return f55162a.m18621d();
    }

    /* renamed from: b */
    public static Date m18623b() {
        return f55162a.m18620e();
    }

    /* renamed from: c */
    public static String m18622c() {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("Z");
        simpleDateFormat.setTimeZone(m18624a());
        return simpleDateFormat.format(m18623b());
    }

    /* renamed from: d */
    public TimeZone m18621d() {
        return TimeZone.getDefault();
    }

    /* renamed from: e */
    public Date m18620e() {
        return new Date();
    }
}
