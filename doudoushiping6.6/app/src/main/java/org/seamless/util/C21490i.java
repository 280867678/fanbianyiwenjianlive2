package org.seamless.util;

import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.TimeZone;

/* renamed from: org.seamless.util.i */
/* loaded from: classes.dex */
public class C21490i {

    /* renamed from: a */
    public static final String f66369a = "yyyy-MM-dd'T'HH:mm:ssz";

    /* renamed from: a */
    public static String m1231a(String str) {
        return str.replaceAll("(?s)^\\s+", "");
    }

    /* renamed from: b */
    public static String m1226b(String str) {
        return str.replaceAll("(?s)\\s+$", "");
    }

    /* renamed from: a */
    public static String m1232a(long j) {
        if (j >= 1073741824) {
            return new BigDecimal(((j / 1024) / 1024) / 1024) + " GiB";
        } else if (j >= 1048576) {
            return new BigDecimal((j / 1024) / 1024) + " MiB";
        } else if (j >= 1024) {
            return new BigDecimal(j / 1024) + " KiB";
        } else {
            return new BigDecimal(j) + " bytes";
        }
    }

    /* renamed from: a */
    public static Calendar m1229a(TimeZone timeZone, String str) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(f66369a);
        simpleDateFormat.setTimeZone(timeZone);
        try {
            GregorianCalendar gregorianCalendar = new GregorianCalendar();
            gregorianCalendar.setTime(simpleDateFormat.parse(str));
            return gregorianCalendar;
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    /* renamed from: a */
    public static String m1227a(TimeZone timeZone, Date date) {
        GregorianCalendar gregorianCalendar = new GregorianCalendar();
        gregorianCalendar.setTime(date);
        return m1228a(timeZone, gregorianCalendar);
    }

    /* renamed from: a */
    public static String m1230a(TimeZone timeZone, long j) {
        GregorianCalendar gregorianCalendar = new GregorianCalendar();
        gregorianCalendar.setTimeInMillis(j);
        return m1228a(timeZone, gregorianCalendar);
    }

    /* renamed from: a */
    public static String m1228a(TimeZone timeZone, Calendar calendar) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(f66369a);
        simpleDateFormat.setTimeZone(timeZone);
        try {
            return simpleDateFormat.format(calendar.getTime());
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
