package com.amazonaws.util;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import java.util.concurrent.TimeUnit;

/* loaded from: classes2.dex */
public class DateUtils {

    /* renamed from: a */
    public static final String f9162a = "yyyy-MM-dd'T'HH:mm:ss.SSS'Z'";

    /* renamed from: b */
    public static final String f9163b = "yyyy-MM-dd'T'HH:mm:ss'Z'";

    /* renamed from: c */
    public static final String f9164c = "EEE, dd MMM yyyy HH:mm:ss z";

    /* renamed from: d */
    public static final String f9165d = "yyyyMMdd'T'HHmmss'Z'";

    /* renamed from: e */
    private static final TimeZone f9166e = TimeZone.getTimeZone("GMT");

    /* renamed from: f */
    private static final Map<String, ThreadLocal<SimpleDateFormat>> f9167f = new HashMap();

    /* renamed from: d */
    private static ThreadLocal<SimpleDateFormat> m61948d(final String str) {
        ThreadLocal<SimpleDateFormat> threadLocal = f9167f.get(str);
        if (threadLocal == null) {
            synchronized (f9167f) {
                threadLocal = f9167f.get(str);
                if (threadLocal == null) {
                    threadLocal = new ThreadLocal<SimpleDateFormat>() { // from class: com.amazonaws.util.DateUtils.1
                        /* JADX INFO: Access modifiers changed from: protected */
                        /* renamed from: a */
                        public SimpleDateFormat initialValue() {
                            SimpleDateFormat simpleDateFormat = new SimpleDateFormat(str, Locale.US);
                            simpleDateFormat.setTimeZone(DateUtils.f9166e);
                            simpleDateFormat.setLenient(false);
                            return simpleDateFormat;
                        }
                    };
                    f9167f.put(str, threadLocal);
                }
            }
        }
        return threadLocal;
    }

    /* renamed from: a */
    public static Date m61955a(String str, String str2) {
        try {
            return m61948d(str).get().parse(str2);
        } catch (ParseException e) {
            throw new IllegalArgumentException(e);
        }
    }

    /* renamed from: a */
    public static String m61954a(String str, Date date) {
        return m61948d(str).get().format(date);
    }

    /* renamed from: a */
    public static Date m61956a(String str) {
        try {
            return m61955a(f9162a, str);
        } catch (IllegalArgumentException unused) {
            return m61955a(f9163b, str);
        }
    }

    /* renamed from: a */
    public static String m61953a(Date date) {
        return m61954a(f9162a, date);
    }

    /* renamed from: b */
    public static Date m61952b(String str) {
        return m61955a(f9164c, str);
    }

    /* renamed from: b */
    public static String m61951b(Date date) {
        return m61954a(f9164c, date);
    }

    /* renamed from: c */
    public static Date m61950c(String str) {
        return m61955a(f9165d, str);
    }

    /* renamed from: c */
    public static Date m61949c(Date date) {
        if (date == null) {
            return null;
        }
        return new Date(date.getTime());
    }

    /* renamed from: a */
    public static long m61957a(long j) {
        return TimeUnit.MILLISECONDS.toDays(j);
    }
}
