package com.prolificinteractive.materialcalendarview;

import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0209ag;
import java.util.Calendar;
import java.util.Date;

/* renamed from: com.prolificinteractive.materialcalendarview.d */
/* loaded from: classes4.dex */
public class C11344d {
    /* renamed from: a */
    public static Calendar m33794a(@AbstractC0209ag Date date) {
        Calendar calendar = Calendar.getInstance();
        if (date != null) {
            calendar.setTime(date);
        }
        m33795a(calendar, calendar);
        return calendar;
    }

    @AbstractC0208af
    /* renamed from: a */
    public static Calendar m33797a() {
        Calendar calendar = Calendar.getInstance();
        m33795a(calendar, calendar);
        return calendar;
    }

    /* renamed from: a */
    public static void m33796a(Calendar calendar) {
        int b = m33793b(calendar);
        int c = m33792c(calendar);
        calendar.clear();
        calendar.set(b, c, 1);
    }

    /* renamed from: a */
    public static void m33795a(Calendar calendar, Calendar calendar2) {
        int b = m33793b(calendar);
        int c = m33792c(calendar);
        int d = m33791d(calendar);
        calendar2.clear();
        calendar2.set(b, c, d);
    }

    /* renamed from: b */
    public static int m33793b(Calendar calendar) {
        return calendar.get(1);
    }

    /* renamed from: c */
    public static int m33792c(Calendar calendar) {
        return calendar.get(2);
    }

    /* renamed from: d */
    public static int m33791d(Calendar calendar) {
        return calendar.get(5);
    }

    /* renamed from: e */
    public static int m33790e(Calendar calendar) {
        return calendar.get(7);
    }
}
