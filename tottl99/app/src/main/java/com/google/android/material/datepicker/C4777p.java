package com.google.android.material.datepicker;

import android.annotation.TargetApi;
import android.icu.text.DateFormat;
import java.util.Calendar;
import java.util.Locale;
import java.util.TimeZone;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: com.google.android.material.datepicker.p */
/* loaded from: classes.dex */
class C4777p {

    /* renamed from: a */
    static AtomicReference<C4776o> f18601a = new AtomicReference<>();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static long m21281a(long j) {
        Calendar m21291k = m21291k();
        m21291k.setTimeInMillis(j);
        return m21284d(m21291k).getTimeInMillis();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @TargetApi(24)
    /* renamed from: b */
    public static DateFormat m21282b(Locale locale) {
        return m21283c("MMMEd", locale);
    }

    @TargetApi(24)
    /* renamed from: c */
    private static DateFormat m21283c(String str, Locale locale) {
        DateFormat instanceForSkeleton = DateFormat.getInstanceForSkeleton(str, locale);
        instanceForSkeleton.setTimeZone(m21290j());
        return instanceForSkeleton;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public static Calendar m21284d(Calendar calendar) {
        Calendar m21292l = m21292l(calendar);
        Calendar m21291k = m21291k();
        m21291k.set(m21292l.get(1), m21292l.get(2), m21292l.get(5));
        return m21291k;
    }

    /* renamed from: e */
    private static java.text.DateFormat m21285e(int i, Locale locale) {
        java.text.DateFormat dateInstance = java.text.DateFormat.getDateInstance(i, locale);
        dateInstance.setTimeZone(m21288h());
        return dateInstance;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: f */
    public static java.text.DateFormat m21286f(Locale locale) {
        return m21285e(0, locale);
    }

    /* renamed from: g */
    static C4776o m21287g() {
        C4776o c4776o = f18601a.get();
        return c4776o == null ? C4776o.m21278c() : c4776o;
    }

    /* renamed from: h */
    private static TimeZone m21288h() {
        return TimeZone.getTimeZone("UTC");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: i */
    public static Calendar m21289i() {
        Calendar mo17156a = m21287g().mo17156a();
        mo17156a.set(11, 0);
        mo17156a.set(12, 0);
        mo17156a.set(13, 0);
        mo17156a.set(14, 0);
        mo17156a.setTimeZone(m21288h());
        return mo17156a;
    }

    @TargetApi(24)
    /* renamed from: j */
    private static android.icu.util.TimeZone m21290j() {
        return android.icu.util.TimeZone.getTimeZone("UTC");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: k */
    public static Calendar m21291k() {
        return m21292l(null);
    }

    /* renamed from: l */
    static Calendar m21292l(Calendar calendar) {
        Calendar calendar2 = Calendar.getInstance(m21288h());
        if (calendar == null) {
            calendar2.clear();
        } else {
            calendar2.setTimeInMillis(calendar.getTimeInMillis());
        }
        return calendar2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @TargetApi(24)
    /* renamed from: m */
    public static DateFormat m21293m(Locale locale) {
        return m21283c("yMMMEd", locale);
    }
}
