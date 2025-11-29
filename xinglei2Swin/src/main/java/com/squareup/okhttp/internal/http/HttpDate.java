package com.squareup.okhttp.internal.http;

import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;

public final class HttpDate {
    private static final DateFormat[] BROWSER_COMPATIBLE_DATE_FORMATS = new DateFormat[BROWSER_COMPATIBLE_DATE_FORMAT_STRINGS.length];
    private static final String[] BROWSER_COMPATIBLE_DATE_FORMAT_STRINGS = new String[]{"EEEE, dd-MMM-yy HH:mm:ss zzz", "EEE MMM d HH:mm:ss yyyy", "EEE, dd-MMM-yyyy HH:mm:ss z", "EEE, dd-MMM-yyyy HH-mm-ss z", "EEE, dd MMM yy HH:mm:ss z", "EEE dd-MMM-yyyy HH:mm:ss z", "EEE dd MMM yyyy HH:mm:ss z", "EEE dd-MMM-yyyy HH-mm-ss z", "EEE dd-MMM-yy HH:mm:ss z", "EEE dd MMM yy HH:mm:ss z", "EEE,dd-MMM-yy HH:mm:ss z", "EEE,dd-MMM-yyyy HH:mm:ss z", "EEE, dd-MM-yyyy HH:mm:ss z", "EEE MMM d yyyy HH:mm:ss z"};
    private static final ThreadLocal<DateFormat> STANDARD_DATE_FORMAT = new ThreadLocal<DateFormat>() {
        protected DateFormat initialValue() {
            DateFormat simpleDateFormat = new SimpleDateFormat("EEE, dd MMM yyyy HH:mm:ss zzz", Locale.US);
            simpleDateFormat.setTimeZone(TimeZone.getTimeZone("GMT"));
            return simpleDateFormat;
        }
    };

    public static java.util.Date parse(java.lang.String r6) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = STANDARD_DATE_FORMAT;	 Catch:{ ParseException -> 0x000d }
        r0 = r0.get();	 Catch:{ ParseException -> 0x000d }
        r0 = (java.text.DateFormat) r0;	 Catch:{ ParseException -> 0x000d }
        r6 = r0.parse(r6);	 Catch:{ ParseException -> 0x000d }
        return r6;
    L_0x000d:
        r0 = BROWSER_COMPATIBLE_DATE_FORMAT_STRINGS;
        monitor-enter(r0);
        r1 = 0;
        r2 = BROWSER_COMPATIBLE_DATE_FORMAT_STRINGS;	 Catch:{ all -> 0x0037 }
        r2 = r2.length;	 Catch:{ all -> 0x0037 }
    L_0x0014:
        if (r1 >= r2) goto L_0x0034;	 Catch:{ all -> 0x0037 }
    L_0x0016:
        r3 = BROWSER_COMPATIBLE_DATE_FORMATS;	 Catch:{ all -> 0x0037 }
        r3 = r3[r1];	 Catch:{ all -> 0x0037 }
        if (r3 != 0) goto L_0x002b;	 Catch:{ all -> 0x0037 }
    L_0x001c:
        r3 = new java.text.SimpleDateFormat;	 Catch:{ all -> 0x0037 }
        r4 = BROWSER_COMPATIBLE_DATE_FORMAT_STRINGS;	 Catch:{ all -> 0x0037 }
        r4 = r4[r1];	 Catch:{ all -> 0x0037 }
        r5 = java.util.Locale.US;	 Catch:{ all -> 0x0037 }
        r3.<init>(r4, r5);	 Catch:{ all -> 0x0037 }
        r4 = BROWSER_COMPATIBLE_DATE_FORMATS;	 Catch:{ all -> 0x0037 }
        r4[r1] = r3;	 Catch:{ all -> 0x0037 }
    L_0x002b:
        r6 = r3.parse(r6);	 Catch:{ ParseException -> 0x0031 }
        monitor-exit(r0);	 Catch:{ all -> 0x0037 }
        return r6;	 Catch:{ all -> 0x0037 }
    L_0x0031:
        r1 = r1 + 1;	 Catch:{ all -> 0x0037 }
        goto L_0x0014;	 Catch:{ all -> 0x0037 }
    L_0x0034:
        monitor-exit(r0);	 Catch:{ all -> 0x0037 }
        r6 = 0;	 Catch:{ all -> 0x0037 }
        return r6;	 Catch:{ all -> 0x0037 }
    L_0x0037:
        r6 = move-exception;	 Catch:{ all -> 0x0037 }
        monitor-exit(r0);	 Catch:{ all -> 0x0037 }
        goto L_0x003b;
    L_0x003a:
        throw r6;
    L_0x003b:
        goto L_0x003a;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.squareup.okhttp.internal.http.HttpDate.parse(java.lang.String):java.util.Date");
    }

    public static String format(Date date) {
        return ((DateFormat) STANDARD_DATE_FORMAT.get()).format(date);
    }

    private HttpDate() {
    }
}
