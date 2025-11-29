package com.google.android.material.datepicker;

import android.annotation.TargetApi;
import android.icu.text.DateFormat;
import java.util.Calendar;
import java.util.Locale;
import java.util.TimeZone;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: com.google.android.material.datepicker.p */
/* loaded from: classes.dex */
class C4800p {

    /* renamed from: a */
    static AtomicReference<C4799o> f18614a = new AtomicReference<>();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static long m9680a(long j) {
        Calendar m9670k = m9670k();
        m9670k.setTimeInMillis(j);
        return m9677d(m9670k).getTimeInMillis();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @TargetApi(24)
    /* renamed from: b */
    public static DateFormat m9679b(Locale locale) {
        return m9678c("MMMEd", locale);
    }

    @TargetApi(24)
    /* renamed from: c */
    private static DateFormat m9678c(String str, Locale locale) {
        DateFormat instanceForSkeleton = DateFormat.getInstanceForSkeleton(str, locale);
        instanceForSkeleton.setTimeZone(m9671j());
        return instanceForSkeleton;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public static Calendar m9677d(Calendar calendar) {
        Calendar m9669l = m9669l(calendar);
        Calendar m9670k = m9670k();
        m9670k.set(m9669l.get(1), m9669l.get(2), m9669l.get(5));
        return m9670k;
    }

    /* renamed from: e */
    private static java.text.DateFormat m9676e(int i, Locale locale) {
        java.text.DateFormat dateInstance = java.text.DateFormat.getDateInstance(i, locale);
        dateInstance.setTimeZone(m9673h());
        return dateInstance;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: f */
    public static java.text.DateFormat m9675f(Locale locale) {
        return m9676e(0, locale);
    }

    /* renamed from: g */
    static C4799o m9674g() {
        C4799o c4799o = f18614a.get();
        return c4799o == null ? C4799o.m9681c() : c4799o;
    }

    /* renamed from: h */
    private static TimeZone m9673h() {
        return TimeZone.getTimeZone("UTC");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: i */
    public static Calendar m9672i() {
        Calendar m9683a = m9674g().m9683a();
        m9683a.set(11, 0);
        m9683a.set(12, 0);
        m9683a.set(13, 0);
        m9683a.set(14, 0);
        m9683a.setTimeZone(m9673h());
        return m9683a;
    }

    @TargetApi(24)
    /* renamed from: j */
    private static android.icu.util.TimeZone m9671j() {
        return android.icu.util.TimeZone.getTimeZone("UTC");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: k */
    public static Calendar m9670k() {
        return m9669l(null);
    }

    /* renamed from: l */
    static Calendar m9669l(Calendar calendar) {
        Calendar calendar2 = Calendar.getInstance(m9673h());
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
    public static DateFormat m9668m(Locale locale) {
        return m9678c("yMMMEd", locale);
    }
}
