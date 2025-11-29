package com.google.android.exoplayer2.util;

import java.text.DateFormat;
import java.text.ParsePosition;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

/* loaded from: classes6.dex */
public final class f70 {
    public static final ThreadLocal<DateFormat> OooO00o = new OooO00o();
    public static final String[] OooO0O0;
    public static final DateFormat[] OooO0OO;

    /* loaded from: classes6.dex */
    public class OooO00o extends ThreadLocal<DateFormat> {
        /* renamed from: OooO00o */
        public DateFormat initialValue() {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("EEE, dd MMM yyyy HH:mm:ss 'GMT'", Locale.US);
            simpleDateFormat.setLenient(false);
            simpleDateFormat.setTimeZone(j60.OooO0oo);
            return simpleDateFormat;
        }
    }

    static {
        String[] strArr = {"EEE, dd MMM yyyy HH:mm:ss zzz", "EEEE, dd-MMM-yy HH:mm:ss zzz", "EEE MMM d HH:mm:ss yyyy", "EEE, dd-MMM-yyyy HH:mm:ss z", "EEE, dd-MMM-yyyy HH-mm-ss z", "EEE, dd MMM yy HH:mm:ss z", "EEE dd-MMM-yyyy HH:mm:ss z", "EEE dd MMM yyyy HH:mm:ss z", "EEE dd-MMM-yyyy HH-mm-ss z", "EEE dd-MMM-yy HH:mm:ss z", "EEE dd MMM yy HH:mm:ss z", "EEE,dd-MMM-yy HH:mm:ss z", "EEE,dd-MMM-yyyy HH:mm:ss z", "EEE, dd-MM-yyyy HH:mm:ss z", "EEE MMM d yyyy HH:mm:ss z"};
        OooO0O0 = strArr;
        OooO0OO = new DateFormat[strArr.length];
    }

    public static String OooO00o(Date date) {
        return OooO00o.get().format(date);
    }

    public static Date OooO0O0(String str) {
        if (str.length() == 0) {
            return null;
        }
        ParsePosition parsePosition = new ParsePosition(0);
        Date parse = OooO00o.get().parse(str, parsePosition);
        if (parsePosition.getIndex() == str.length()) {
            return parse;
        }
        synchronized (OooO0O0) {
            int length = OooO0O0.length;
            for (int i = 0; i < length; i++) {
                DateFormat dateFormat = OooO0OO[i];
                if (dateFormat == null) {
                    dateFormat = new SimpleDateFormat(OooO0O0[i], Locale.US);
                    dateFormat.setTimeZone(j60.OooO0oo);
                    OooO0OO[i] = dateFormat;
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
