package com.amazonaws.util;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;

/* loaded from: classes.dex */
public class DateUtils {
    private static final TimeZone a = TimeZone.getTimeZone("GMT");
    private static final Map<String, ThreadLocal<SimpleDateFormat>> b = new HashMap();

    public static String b(Date date) {
        return a("EEE, dd MMM yyyy HH:mm:ss z", date);
    }

    public static Date c(String str) {
        try {
            return a("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'", str);
        } catch (IllegalArgumentException unused) {
            return a("yyyy-MM-dd'T'HH:mm:ss'Z'", str);
        }
    }

    public static Date d(String str) {
        return a("EEE, dd MMM yyyy HH:mm:ss z", str);
    }

    private static ThreadLocal<SimpleDateFormat> a(final String str) {
        ThreadLocal<SimpleDateFormat> threadLocal = b.get(str);
        if (threadLocal == null) {
            synchronized (b) {
                threadLocal = b.get(str);
                if (threadLocal == null) {
                    threadLocal = new ThreadLocal<SimpleDateFormat>() { // from class: com.amazonaws.util.DateUtils.1
                        /* JADX INFO: Access modifiers changed from: protected */
                        @Override // java.lang.ThreadLocal
                        public SimpleDateFormat initialValue() {
                            SimpleDateFormat simpleDateFormat = new SimpleDateFormat(str, Locale.US);
                            simpleDateFormat.setTimeZone(DateUtils.a);
                            simpleDateFormat.setLenient(false);
                            return simpleDateFormat;
                        }
                    };
                    b.put(str, threadLocal);
                }
            }
        }
        return threadLocal;
    }

    public static Date b(String str) {
        return a("yyyyMMdd'T'HHmmss'Z'", str);
    }

    public static Date a(String str, String str2) {
        try {
            return a(str).get().parse(str2);
        } catch (ParseException e) {
            throw new IllegalArgumentException(e);
        }
    }

    public static String a(String str, Date date) {
        return a(str).get().format(date);
    }

    public static Date a(Date date) {
        if (date == null) {
            return null;
        }
        return new Date(date.getTime());
    }
}
