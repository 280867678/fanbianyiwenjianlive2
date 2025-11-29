package com.monter.scrollpiker;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.GregorianCalendar;
import java.util.Locale;

/* compiled from: TimeUtils.java */
/* renamed from: com.monter.scrollpiker.f */
/* loaded from: classes2.dex */
class C5093f {

    /* renamed from: a */
    private static SimpleDateFormat f28594a;

    C5093f() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static GregorianCalendar m12350a() {
        return new GregorianCalendar(1, 0, 1);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public static Calendar m12345b() {
        return Calendar.getInstance();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static boolean m12349a(Calendar calendar) {
        Calendar b = m12345b();
        return b.get(1) == calendar.get(1) && b.get(6) == calendar.get(6);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public static String m12344b(Calendar calendar) {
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
    /* renamed from: c */
    public static String m12341c(Calendar calendar) {
        if (f28594a == null) {
            f28594a = new SimpleDateFormat("HH:mm", Locale.getDefault());
        }
        return f28594a.format(calendar.getTime());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static int m12347a(Calendar calendar, Calendar calendar2) {
        int i = (calendar.getTimeInMillis() > calendar2.getTimeInMillis() ? 1 : (calendar.getTimeInMillis() == calendar2.getTimeInMillis() ? 0 : -1));
        if (i == 0) {
            return 0;
        }
        return i > 0 ? 1 : -1;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public static int m12343b(Calendar calendar, Calendar calendar2) {
        long timeInMillis = calendar.getTimeInMillis();
        long timeInMillis2 = calendar2.getTimeInMillis();
        return ((int) ((timeInMillis2 - timeInMillis) / 86400000)) + (m12338e(calendar) - timeInMillis < m12338e(calendar2) - timeInMillis2 ? 1 : 0);
    }

    /* renamed from: d */
    private static long m12339d(Calendar calendar) {
        Calendar calendar2 = (Calendar) calendar.clone();
        calendar2.set(11, 0);
        calendar2.set(12, 0);
        calendar2.set(13, 0);
        calendar2.set(14, 0);
        return calendar2.getTimeInMillis();
    }

    /* renamed from: e */
    private static long m12338e(Calendar calendar) {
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

    /* renamed from: c */
    private static boolean m12340c(Calendar calendar, Calendar calendar2) {
        return calendar2.get(1) == calendar.get(1) && calendar2.get(6) == calendar.get(6);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static int m12346a(Calendar calendar, Calendar calendar2, int i) {
        int i2 = 0;
        if (!m12340c(calendar, calendar2)) {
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
    /* renamed from: a */
    public static int m12348a(Calendar calendar, int i) {
        return ((calendar.get(11) * 60) + calendar.get(12)) / i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public static int m12342b(Calendar calendar, Calendar calendar2, int i) {
        int i2;
        int i3;
        if (m12340c(calendar, calendar2)) {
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
