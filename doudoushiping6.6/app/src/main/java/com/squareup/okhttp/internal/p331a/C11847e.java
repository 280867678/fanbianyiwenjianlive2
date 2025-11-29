package com.squareup.okhttp.internal.p331a;

import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;

/* renamed from: com.squareup.okhttp.internal.a.e */
/* loaded from: classes5.dex */
public final class C11847e {

    /* renamed from: a */
    private static final ThreadLocal<DateFormat> f40229a = new ThreadLocal<DateFormat>() { // from class: com.squareup.okhttp.internal.a.e.1
        /* JADX INFO: Access modifiers changed from: protected */
        /* renamed from: a */
        public DateFormat initialValue() {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("EEE, dd MMM yyyy HH:mm:ss zzz", Locale.US);
            simpleDateFormat.setTimeZone(TimeZone.getTimeZone("GMT"));
            return simpleDateFormat;
        }
    };

    /* renamed from: b */
    private static final String[] f40230b = {"EEEE, dd-MMM-yy HH:mm:ss zzz", "EEE MMM d HH:mm:ss yyyy", "EEE, dd-MMM-yyyy HH:mm:ss z", "EEE, dd-MMM-yyyy HH-mm-ss z", "EEE, dd MMM yy HH:mm:ss z", "EEE dd-MMM-yyyy HH:mm:ss z", "EEE dd MMM yyyy HH:mm:ss z", "EEE dd-MMM-yyyy HH-mm-ss z", "EEE dd-MMM-yy HH:mm:ss z", "EEE dd MMM yy HH:mm:ss z", "EEE,dd-MMM-yy HH:mm:ss z", "EEE,dd-MMM-yyyy HH:mm:ss z", "EEE, dd-MM-yyyy HH:mm:ss z", "EEE MMM d yyyy HH:mm:ss z"};

    /* renamed from: c */
    private static final DateFormat[] f40231c = new DateFormat[f40230b.length];

    /* renamed from: a */
    public static Date m32592a(String str) {
        try {
            return f40229a.get().parse(str);
        } catch (ParseException unused) {
            synchronized (f40230b) {
                int length = f40230b.length;
                for (int i = 0; i < length; i++) {
                    DateFormat dateFormat = f40231c[i];
                    if (dateFormat == null) {
                        dateFormat = new SimpleDateFormat(f40230b[i], Locale.US);
                        f40231c[i] = dateFormat;
                    }
                    try {
                        continue;
                        return dateFormat.parse(str);
                    } catch (ParseException unused2) {
                    }
                }
                return null;
            }
        }
    }

    /* renamed from: a */
    public static String m32591a(Date date) {
        return f40229a.get().format(date);
    }

    private C11847e() {
    }
}
