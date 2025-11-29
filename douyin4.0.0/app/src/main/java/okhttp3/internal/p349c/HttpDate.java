package okhttp3.internal.p349c;

import java.text.DateFormat;
import java.text.ParsePosition;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import okhttp3.internal.C7516c;

/* renamed from: okhttp3.internal.c.d */
/* loaded from: classes2.dex */
public final class HttpDate {

    /* renamed from: a */
    public static final long f36770a = 253402300799999L;

    /* renamed from: b */
    private static final ThreadLocal<DateFormat> f36771b = new ThreadLocal<DateFormat>() { // from class: okhttp3.internal.c.d.1
        /* JADX INFO: Access modifiers changed from: protected */
        /* renamed from: a */
        public DateFormat initialValue() {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("EEE, dd MMM yyyy HH:mm:ss 'GMT'", Locale.US);
            simpleDateFormat.setLenient(false);
            simpleDateFormat.setTimeZone(C7516c.f36751g);
            return simpleDateFormat;
        }
    };

    /* renamed from: c */
    private static final String[] f36772c = {"EEE, dd MMM yyyy HH:mm:ss zzz", "EEEE, dd-MMM-yy HH:mm:ss zzz", "EEE MMM d HH:mm:ss yyyy", "EEE, dd-MMM-yyyy HH:mm:ss z", "EEE, dd-MMM-yyyy HH-mm-ss z", "EEE, dd MMM yy HH:mm:ss z", "EEE dd-MMM-yyyy HH:mm:ss z", "EEE dd MMM yyyy HH:mm:ss z", "EEE dd-MMM-yyyy HH-mm-ss z", "EEE dd-MMM-yy HH:mm:ss z", "EEE dd MMM yy HH:mm:ss z", "EEE,dd-MMM-yy HH:mm:ss z", "EEE,dd-MMM-yyyy HH:mm:ss z", "EEE, dd-MM-yyyy HH:mm:ss z", "EEE MMM d yyyy HH:mm:ss z"};

    /* renamed from: d */
    private static final DateFormat[] f36773d = new DateFormat[f36772c.length];

    /* renamed from: a */
    public static Date m1605a(String str) {
        if (str.length() == 0) {
            return null;
        }
        ParsePosition parsePosition = new ParsePosition(0);
        Date parse = f36771b.get().parse(str, parsePosition);
        if (parsePosition.getIndex() == str.length()) {
            return parse;
        }
        synchronized (f36772c) {
            int length = f36772c.length;
            for (int i = 0; i < length; i++) {
                DateFormat dateFormat = f36773d[i];
                if (dateFormat == null) {
                    dateFormat = new SimpleDateFormat(f36772c[i], Locale.US);
                    dateFormat.setTimeZone(C7516c.f36751g);
                    f36773d[i] = dateFormat;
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
    public static String m1604a(Date date) {
        return f36771b.get().format(date);
    }

    private HttpDate() {
    }
}
