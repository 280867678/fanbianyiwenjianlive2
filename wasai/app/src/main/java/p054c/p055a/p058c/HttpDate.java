package p054c.p055a.p058c;

import java.text.DateFormat;
import java.text.ParsePosition;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import p054c.p055a.Util;

/* renamed from: c.a.c.d */
/* loaded from: classes.dex */
public final class HttpDate {

    /* renamed from: a */
    private static final ThreadLocal<DateFormat> f4537a = new ThreadLocal<DateFormat>() { // from class: c.a.c.d.1
        /* JADX INFO: Access modifiers changed from: protected */
        /* renamed from: a */
        public DateFormat initialValue() {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("EEE, dd MMM yyyy HH:mm:ss 'GMT'", Locale.US);
            simpleDateFormat.setLenient(false);
            simpleDateFormat.setTimeZone(Util.f4521f);
            return simpleDateFormat;
        }
    };

    /* renamed from: b */
    private static final String[] f4538b = {"EEE, dd MMM yyyy HH:mm:ss zzz", "EEEE, dd-MMM-yy HH:mm:ss zzz", "EEE MMM d HH:mm:ss yyyy", "EEE, dd-MMM-yyyy HH:mm:ss z", "EEE, dd-MMM-yyyy HH-mm-ss z", "EEE, dd MMM yy HH:mm:ss z", "EEE dd-MMM-yyyy HH:mm:ss z", "EEE dd MMM yyyy HH:mm:ss z", "EEE dd-MMM-yyyy HH-mm-ss z", "EEE dd-MMM-yy HH:mm:ss z", "EEE dd MMM yy HH:mm:ss z", "EEE,dd-MMM-yy HH:mm:ss z", "EEE,dd-MMM-yyyy HH:mm:ss z", "EEE, dd-MM-yyyy HH:mm:ss z", "EEE MMM d yyyy HH:mm:ss z"};

    /* renamed from: c */
    private static final DateFormat[] f4539c = new DateFormat[f4538b.length];

    /* renamed from: a */
    public static Date m21455a(String str) {
        if (str.length() == 0) {
            return null;
        }
        ParsePosition parsePosition = new ParsePosition(0);
        Date parse = f4537a.get().parse(str, parsePosition);
        if (parsePosition.getIndex() == str.length()) {
            return parse;
        }
        synchronized (f4538b) {
            int length = f4538b.length;
            for (int i = 0; i < length; i++) {
                DateFormat dateFormat = f4539c[i];
                if (dateFormat == null) {
                    dateFormat = new SimpleDateFormat(f4538b[i], Locale.US);
                    dateFormat.setTimeZone(Util.f4521f);
                    f4539c[i] = dateFormat;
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

    /* renamed from: a */
    public static String m21454a(Date date) {
        return f4537a.get().format(date);
    }
}
