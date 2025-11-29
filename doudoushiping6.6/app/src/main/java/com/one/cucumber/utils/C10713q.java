package com.one.cucumber.utils;

import java.util.Calendar;
import java.util.Date;

/* renamed from: com.one.cucumber.utils.q */
/* loaded from: classes3.dex */
public class C10713q {
    /* renamed from: a */
    public static int m36118a(Date date) {
        try {
            Calendar calendar = Calendar.getInstance();
            calendar.setTime(new Date());
            Calendar calendar2 = Calendar.getInstance();
            calendar2.setTime(date);
            if (calendar2.after(calendar)) {
                return 0;
            }
            return calendar.get(1) - calendar2.get(1);
        } catch (Exception unused) {
            return 0;
        }
    }

    /* renamed from: a */
    public static long m36117a(Date date, Date date2) {
        return Math.abs((date2.getTime() - date.getTime()) / 1000);
    }

    /* renamed from: a */
    public static Date m36119a(long j) {
        Date date = new Date();
        date.setTime(j);
        return date;
    }

    /* renamed from: b */
    public static Date m36116b(Date date) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        calendar.set(5, calendar.get(5) + 1);
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        return calendar.getTime();
    }
}
