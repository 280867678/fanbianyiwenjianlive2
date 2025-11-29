package com;

import java.text.DateFormat;
import java.text.ParsePosition;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

/* compiled from: ۢۢۢۖۢۢۢۢۖۢۢۖۖۢۢۢۢۢۢۖۖۢۢۖۖۖۢۢۢۖ */
/* renamed from: com.gJ */
/* loaded from: classes6.dex */
public final class C5179gJ {

    /* renamed from: a */
    public static final ThreadLocal<DateFormat> f15415a = new C5178gI();

    /* renamed from: b */
    public static final String[] f15416b;

    /* renamed from: c */
    public static final DateFormat[] f15417c;

    static {
        String[] strArr = {"EEE, dd MMM yyyy HH:mm:ss zzz", "EEEE, dd-MMM-yy HH:mm:ss zzz", "EEE MMM d HH:mm:ss yyyy", "EEE, dd-MMM-yyyy HH:mm:ss z", "EEE, dd-MMM-yyyy HH-mm-ss z", "EEE, dd MMM yy HH:mm:ss z", "EEE dd-MMM-yyyy HH:mm:ss z", "EEE dd MMM yyyy HH:mm:ss z", "EEE dd-MMM-yyyy HH-mm-ss z", "EEE dd-MMM-yy HH:mm:ss z", "EEE dd MMM yy HH:mm:ss z", "EEE,dd-MMM-yy HH:mm:ss z", "EEE,dd-MMM-yyyy HH:mm:ss z", "EEE, dd-MM-yyyy HH:mm:ss z", "EEE MMM d yyyy HH:mm:ss z"};
        f15416b = strArr;
        f15417c = new DateFormat[strArr.length];
    }

    /* renamed from: a */
    public static Date m52381a(String str) {
        if (str.length() == 0) {
            return null;
        }
        ParsePosition parsePosition = new ParsePosition(0);
        Date parse = f15415a.get().parse(str, parsePosition);
        if (parsePosition.getIndex() == str.length()) {
            return parse;
        }
        synchronized (f15416b) {
            int length = f15416b.length;
            for (int i = 0; i < length; i++) {
                DateFormat dateFormat = f15417c[i];
                if (dateFormat == null) {
                    dateFormat = new SimpleDateFormat(f15416b[i], Locale.US);
                    dateFormat.setTimeZone(C8600oh.f27723e);
                    f15417c[i] = dateFormat;
                }
                parsePosition.setIndex(0);
                Date parse2 = dateFormat.parse(str, parsePosition);
                if (parsePosition.getIndex() != 0) {
                    return parse2;
                }
            }
            return null;
        }
    }
}
