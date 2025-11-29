package com.google.android.material.datepicker;

import android.annotation.TargetApi;
import android.icu.text.DateFormat;
import java.util.Calendar;
import java.util.Locale;
import java.util.TimeZone;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: com.google.android.material.datepicker.p */
/* loaded from: classes.dex */
class C4873p {

    /* renamed from: a */
    static AtomicReference<C4872o> f18787a = new AtomicReference<>();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static long m10590a(long j) {
        Calendar m10580k = m10580k();
        m10580k.setTimeInMillis(j);
        return m10587d(m10580k).getTimeInMillis();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @TargetApi(24)
    /* renamed from: b */
    public static DateFormat m10589b(Locale locale) {
        return m10588c("MMMEd", locale);
    }

    @TargetApi(24)
    /* renamed from: c */
    private static DateFormat m10588c(String str, Locale locale) {
        DateFormat instanceForSkeleton = DateFormat.getInstanceForSkeleton(str, locale);
        instanceForSkeleton.setTimeZone(m10581j());
        return instanceForSkeleton;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public static Calendar m10587d(Calendar calendar) {
        Calendar m10579l = m10579l(calendar);
        Calendar m10580k = m10580k();
        m10580k.set(m10579l.get(1), m10579l.get(2), m10579l.get(5));
        return m10580k;
    }

    /* renamed from: e */
    private static java.text.DateFormat m10586e(int i, Locale locale) {
        java.text.DateFormat dateInstance = java.text.DateFormat.getDateInstance(i, locale);
        dateInstance.setTimeZone(m10583h());
        return dateInstance;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: f */
    public static java.text.DateFormat m10585f(Locale locale) {
        return m10586e(0, locale);
    }

    /* renamed from: g */
    static C4872o m10584g() {
        C4872o c4872o = f18787a.get();
        return c4872o == null ? C4872o.m10591c() : c4872o;
    }

    /* renamed from: h */
    private static TimeZone m10583h() {
        return TimeZone.getTimeZone("UTC");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: i */
    public static Calendar m10582i() {
        Calendar m10593a = m10584g().m10593a();
        m10593a.set(11, 0);
        m10593a.set(12, 0);
        m10593a.set(13, 0);
        m10593a.set(14, 0);
        m10593a.setTimeZone(m10583h());
        return m10593a;
    }

    @TargetApi(24)
    /* renamed from: j */
    private static android.icu.util.TimeZone m10581j() {
        return android.icu.util.TimeZone.getTimeZone("UTC");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: k */
    public static Calendar m10580k() {
        return m10579l(null);
    }

    /* renamed from: l */
    static Calendar m10579l(Calendar calendar) {
        Calendar calendar2 = Calendar.getInstance(m10583h());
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
    public static DateFormat m10578m(Locale locale) {
        return m10588c("yMMMEd", locale);
    }
}
