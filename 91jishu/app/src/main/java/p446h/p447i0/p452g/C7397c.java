package p446h.p447i0.p452g;

import java.text.DateFormat;
import java.text.ParsePosition;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import p421f.C7145r;
import p421f.p435x.p437c.C7261l;
import p446h.p447i0.C7340b;

/* renamed from: h.i0.g.c */
/* loaded from: classes2.dex */
public final class C7397c {

    /* renamed from: a */
    private static final C7398a f29778a = new C7398a();

    /* renamed from: b */
    private static final String[] f29779b;

    /* renamed from: c */
    private static final DateFormat[] f29780c;

    /* renamed from: h.i0.g.c$a */
    /* loaded from: classes2.dex */
    public static final class C7398a extends ThreadLocal<DateFormat> {
        C7398a() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // java.lang.ThreadLocal
        /* renamed from: a */
        public DateFormat initialValue() {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("EEE, dd MMM yyyy HH:mm:ss 'GMT'", Locale.US);
            simpleDateFormat.setLenient(false);
            simpleDateFormat.setTimeZone(C7340b.f29558f);
            return simpleDateFormat;
        }
    }

    static {
        String[] strArr = {"EEE, dd MMM yyyy HH:mm:ss zzz", "EEEE, dd-MMM-yy HH:mm:ss zzz", "EEE MMM d HH:mm:ss yyyy", "EEE, dd-MMM-yyyy HH:mm:ss z", "EEE, dd-MMM-yyyy HH-mm-ss z", "EEE, dd MMM yy HH:mm:ss z", "EEE dd-MMM-yyyy HH:mm:ss z", "EEE dd MMM yyyy HH:mm:ss z", "EEE dd-MMM-yyyy HH-mm-ss z", "EEE dd-MMM-yy HH:mm:ss z", "EEE dd MMM yy HH:mm:ss z", "EEE,dd-MMM-yy HH:mm:ss z", "EEE,dd-MMM-yyyy HH:mm:ss z", "EEE, dd-MM-yyyy HH:mm:ss z", "EEE MMM d yyyy HH:mm:ss z"};
        f29779b = strArr;
        f29780c = new DateFormat[strArr.length];
    }

    /* renamed from: a */
    public static final Date m1247a(String str) {
        C7261l.m1863e(str, "$this$toHttpDateOrNull");
        if (str.length() == 0) {
            return null;
        }
        ParsePosition parsePosition = new ParsePosition(0);
        Date parse = f29778a.get().parse(str, parsePosition);
        if (parsePosition.getIndex() == str.length()) {
            return parse;
        }
        String[] strArr = f29779b;
        synchronized (strArr) {
            int length = strArr.length;
            for (int i = 0; i < length; i++) {
                DateFormat[] dateFormatArr = f29780c;
                DateFormat dateFormat = dateFormatArr[i];
                SimpleDateFormat simpleDateFormat = dateFormat;
                if (dateFormat == null) {
                    SimpleDateFormat simpleDateFormat2 = new SimpleDateFormat(f29779b[i], Locale.US);
                    simpleDateFormat2.setTimeZone(C7340b.f29558f);
                    dateFormatArr[i] = simpleDateFormat2;
                    simpleDateFormat = simpleDateFormat2;
                }
                parsePosition.setIndex(0);
                Date parse2 = simpleDateFormat.parse(str, parsePosition);
                if (parsePosition.getIndex() != 0) {
                    return parse2;
                }
            }
            C7145r c7145r = C7145r.f29143a;
            return null;
        }
    }

    /* renamed from: b */
    public static final String m1246b(Date date) {
        C7261l.m1863e(date, "$this$toHttpDateString");
        String format = f29778a.get().format(date);
        C7261l.m1864d(format, "STANDARD_DATE_FORMAT.get().format(this)");
        return format;
    }
}
