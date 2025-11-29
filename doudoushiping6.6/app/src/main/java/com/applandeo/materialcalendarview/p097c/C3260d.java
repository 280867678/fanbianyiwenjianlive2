package com.applandeo.materialcalendarview.p097c;

import android.content.Context;
import com.applandeo.materialcalendarview.C3232R;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.concurrent.TimeUnit;

/* renamed from: com.applandeo.materialcalendarview.c.d */
/* loaded from: classes2.dex */
public class C3260d {
    /* renamed from: a */
    public static Calendar m61148a() {
        Calendar calendar = Calendar.getInstance();
        m61146a(calendar);
        return calendar;
    }

    /* renamed from: a */
    public static void m61146a(Calendar calendar) {
        if (calendar != null) {
            calendar.set(11, 0);
            calendar.set(12, 0);
            calendar.set(13, 0);
            calendar.set(14, 0);
        }
    }

    /* renamed from: a */
    public static boolean m61145a(Calendar calendar, Calendar calendar2) {
        if (calendar == null) {
            return false;
        }
        Calendar calendar3 = (Calendar) calendar.clone();
        m61146a(calendar3);
        calendar3.set(5, 1);
        Calendar calendar4 = (Calendar) calendar2.clone();
        m61146a(calendar4);
        calendar4.set(5, 1);
        return calendar4.before(calendar3);
    }

    /* renamed from: b */
    public static boolean m61143b(Calendar calendar, Calendar calendar2) {
        if (calendar == null) {
            return false;
        }
        Calendar calendar3 = (Calendar) calendar.clone();
        m61146a(calendar3);
        calendar3.set(5, 1);
        Calendar calendar4 = (Calendar) calendar2.clone();
        m61146a(calendar4);
        calendar4.set(5, 1);
        return calendar4.after(calendar3);
    }

    /* renamed from: a */
    public static String m61147a(Context context, Calendar calendar) {
        return String.format("%s  %s", context.getResources().getStringArray(C3232R.array.material_calendar_months_array)[calendar.get(2)], Integer.valueOf(calendar.get(1)));
    }

    /* renamed from: c */
    public static ArrayList<Calendar> m61142c(Calendar calendar, Calendar calendar2) {
        if (calendar2.before(calendar)) {
            return m61144a(calendar2.getTime(), calendar.getTime());
        }
        return m61144a(calendar.getTime(), calendar2.getTime());
    }

    /* renamed from: a */
    private static ArrayList<Calendar> m61144a(Date date, Date date2) {
        ArrayList<Calendar> arrayList = new ArrayList<>();
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        Calendar calendar2 = Calendar.getInstance();
        calendar2.setTime(date2);
        long days = TimeUnit.MILLISECONDS.toDays(calendar2.getTimeInMillis() - calendar.getTimeInMillis());
        for (int i = 1; i < days; i++) {
            Calendar calendar3 = (Calendar) calendar.clone();
            arrayList.add(calendar3);
            calendar3.add(5, i);
        }
        return arrayList;
    }

    /* renamed from: d */
    public static int m61141d(Calendar calendar, Calendar calendar2) {
        return (((calendar2.get(1) - calendar.get(1)) * 12) + calendar2.get(2)) - calendar.get(2);
    }
}
