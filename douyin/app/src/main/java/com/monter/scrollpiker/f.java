package com.monter.scrollpiker;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.GregorianCalendar;
import java.util.Locale;

/* compiled from: TimeUtils.java */
/* loaded from: classes2.dex */
class f {

    /* renamed from: a  reason: collision with root package name */
    private static SimpleDateFormat f8213a;

    f() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static GregorianCalendar a() {
        return new GregorianCalendar(1, 0, 1);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Calendar b() {
        return Calendar.getInstance();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static String c(Calendar calendar) {
        if (f8213a == null) {
            f8213a = new SimpleDateFormat("HH:mm", Locale.getDefault());
        }
        return f8213a.format(calendar.getTime());
    }

    private static long d(Calendar calendar) {
        Calendar calendar2 = (Calendar) calendar.clone();
        calendar2.set(11, 0);
        calendar2.set(12, 0);
        calendar2.set(13, 0);
        calendar2.set(14, 0);
        return calendar2.getTimeInMillis();
    }

    private static long e(Calendar calendar) {
        Calendar calendar2 = (Calendar) calendar.clone();
        calendar2.set(11, 0);
        calendar2.set(12, 0);
        calendar2.set(13, 0);
        calendar2.set(14, 0);
        if (calendar2.getTimeInMillis() < calendar.getTimeInMillis()) {
            calendar2.add(6, 1);
        }
        return calendar2.getTimeInMillis();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static String a(Calendar calendar) {
        StringBuilder sb = new StringBuilder(calendar.getDisplayName(2, 1, Locale.getDefault()));
        if (Locale.getDefault().equals(Locale.CHINA)) {
            sb.append(calendar.get(5));
            sb.append("日");
        } else {
            sb.append(" ");
            sb.append(calendar.get(5));
        }
        sb.append(" ");
        sb.append(calendar.getDisplayName(7, 1, Locale.getDefault()));
        return sb.toString();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean b(Calendar calendar) {
        Calendar b2 = b();
        return b2.get(1) == calendar.get(1) && b2.get(6) == calendar.get(6);
    }

    private static boolean c(Calendar calendar, Calendar calendar2) {
        return calendar2.get(1) == calendar.get(1) && calendar2.get(6) == calendar.get(6);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int b(Calendar calendar, Calendar calendar2) {
        long timeInMillis = calendar.getTimeInMillis();
        long timeInMillis2 = calendar2.getTimeInMillis();
        return ((int) ((timeInMillis2 - timeInMillis) / 86400000)) + (e(calendar) - timeInMillis < e(calendar2) - timeInMillis2 ? 1 : 0);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int a(Calendar calendar, Calendar calendar2) {
        int i = (calendar.getTimeInMillis() > calendar2.getTimeInMillis() ? 1 : (calendar.getTimeInMillis() == calendar2.getTimeInMillis() ? 0 : -1));
        if (i == 0) {
            return 0;
        }
        return i > 0 ? 1 : -1;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int b(Calendar calendar, Calendar calendar2, int i) {
        int i2 = 0;
        if (!c(calendar, calendar2)) {
            return 0;
        }
        int i3 = calendar.get(11);
        int i4 = calendar.get(12);
        int i5 = (i3 * (60 / i)) + 0;
        if (i4 % i > 0) {
            i2 = 1;
        }
        return i5 + ((((i4 / i) + i2) * i) / i);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int a(Calendar calendar, int i) {
        return ((calendar.get(11) * 60) + calendar.get(12)) / i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int a(Calendar calendar, Calendar calendar2, int i) {
        int i2;
        int i3;
        if (c(calendar, calendar2)) {
            i3 = calendar2.get(11) - calendar.get(11);
            if (i3 == 0) {
                i2 = calendar2.get(12) - calendar.get(12);
            } else {
                i2 = calendar2.get(12);
            }
        } else {
            i3 = calendar2.get(11);
            i2 = calendar2.get(12);
        }
        return ((i3 * 60) + i2) / i;
    }
}
