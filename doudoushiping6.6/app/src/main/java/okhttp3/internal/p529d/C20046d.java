package okhttp3.internal.p529d;

import java.text.DateFormat;
import java.text.ParsePosition;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import okhttp3.internal.C20026c;

/* renamed from: okhttp3.internal.d.d */
/* loaded from: classes.dex */
public final class C20046d {

    /* renamed from: a */
    public static final long f61769a = 253402300799999L;

    /* renamed from: b */
    private static final ThreadLocal<DateFormat> f61770b = new ThreadLocal<DateFormat>() { // from class: okhttp3.internal.d.d.1
        /* JADX INFO: Access modifiers changed from: protected */
        /* renamed from: a */
        public DateFormat initialValue() {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("EEE, dd MMM yyyy HH:mm:ss 'GMT'", Locale.US);
            simpleDateFormat.setLenient(false);
            simpleDateFormat.setTimeZone(C20026c.f61680g);
            return simpleDateFormat;
        }
    };

    /* renamed from: c */
    private static final String[] f61771c = {"EEE, dd MMM yyyy HH:mm:ss zzz", "EEEE, dd-MMM-yy HH:mm:ss zzz", "EEE MMM d HH:mm:ss yyyy", "EEE, dd-MMM-yyyy HH:mm:ss z", "EEE, dd-MMM-yyyy HH-mm-ss z", "EEE, dd MMM yy HH:mm:ss z", "EEE dd-MMM-yyyy HH:mm:ss z", "EEE dd MMM yyyy HH:mm:ss z", "EEE dd-MMM-yyyy HH-mm-ss z", "EEE dd-MMM-yy HH:mm:ss z", "EEE dd MMM yy HH:mm:ss z", "EEE,dd-MMM-yy HH:mm:ss z", "EEE,dd-MMM-yyyy HH:mm:ss z", "EEE, dd-MM-yyyy HH:mm:ss z", "EEE MMM d yyyy HH:mm:ss z"};

    /* renamed from: d */
    private static final DateFormat[] f61772d = new DateFormat[f61771c.length];

    /* renamed from: a */
    public static Date m8238a(String str) {
        if (str.length() == 0) {
            return null;
        }
        ParsePosition parsePosition = new ParsePosition(0);
        Date parse = f61770b.get().parse(str, parsePosition);
        if (parsePosition.getIndex() == str.length()) {
            return parse;
        }
        synchronized (f61771c) {
            int length = f61771c.length;
            for (int i = 0; i < length; i++) {
                DateFormat dateFormat = f61772d[i];
                if (dateFormat == null) {
                    dateFormat = new SimpleDateFormat(f61771c[i], Locale.US);
                    dateFormat.setTimeZone(C20026c.f61680g);
                    f61772d[i] = dateFormat;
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
    public static String m8237a(Date date) {
        return f61770b.get().format(date);
    }

    private C20046d() {
    }
}
