package p451h.p452k0.p457g;

import java.text.DateFormat;
import java.text.ParsePosition;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import p426f.C7487r;
import p426f.p440x.p442c.C7603l;
import p451h.p452k0.C7687b;

/* renamed from: h.k0.g.c */
/* loaded from: classes2.dex */
public final class C7745c {

    /* renamed from: a */
    private static final C7746a f30541a = new C7746a();

    /* renamed from: b */
    private static final String[] f30542b;

    /* renamed from: c */
    private static final DateFormat[] f30543c;

    /* renamed from: h.k0.g.c$a */
    /* loaded from: classes2.dex */
    public static final class C7746a extends ThreadLocal<DateFormat> {
        C7746a() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // java.lang.ThreadLocal
        /* renamed from: a */
        public DateFormat initialValue() {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("EEE, dd MMM yyyy HH:mm:ss 'GMT'", Locale.US);
            simpleDateFormat.setLenient(false);
            simpleDateFormat.setTimeZone(C7687b.f30318f);
            return simpleDateFormat;
        }
    }

    static {
        String[] strArr = {"EEE, dd MMM yyyy HH:mm:ss zzz", "EEEE, dd-MMM-yy HH:mm:ss zzz", "EEE MMM d HH:mm:ss yyyy", "EEE, dd-MMM-yyyy HH:mm:ss z", "EEE, dd-MMM-yyyy HH-mm-ss z", "EEE, dd MMM yy HH:mm:ss z", "EEE dd-MMM-yyyy HH:mm:ss z", "EEE dd MMM yyyy HH:mm:ss z", "EEE dd-MMM-yyyy HH-mm-ss z", "EEE dd-MMM-yy HH:mm:ss z", "EEE dd MMM yy HH:mm:ss z", "EEE,dd-MMM-yy HH:mm:ss z", "EEE,dd-MMM-yyyy HH:mm:ss z", "EEE, dd-MM-yyyy HH:mm:ss z", "EEE MMM d yyyy HH:mm:ss z"};
        f30542b = strArr;
        f30543c = new DateFormat[strArr.length];
    }

    /* renamed from: a */
    public static final Date m1346a(String str) {
        C7603l.m1980e(str, "$this$toHttpDateOrNull");
        if (str.length() == 0) {
            return null;
        }
        ParsePosition parsePosition = new ParsePosition(0);
        Date parse = f30541a.get().parse(str, parsePosition);
        if (parsePosition.getIndex() == str.length()) {
            return parse;
        }
        String[] strArr = f30542b;
        synchronized (strArr) {
            int length = strArr.length;
            for (int i = 0; i < length; i++) {
                DateFormat[] dateFormatArr = f30543c;
                DateFormat dateFormat = dateFormatArr[i];
                SimpleDateFormat simpleDateFormat = dateFormat;
                if (dateFormat == null) {
                    SimpleDateFormat simpleDateFormat2 = new SimpleDateFormat(f30542b[i], Locale.US);
                    simpleDateFormat2.setTimeZone(C7687b.f30318f);
                    dateFormatArr[i] = simpleDateFormat2;
                    simpleDateFormat = simpleDateFormat2;
                }
                parsePosition.setIndex(0);
                Date parse2 = simpleDateFormat.parse(str, parsePosition);
                if (parsePosition.getIndex() != 0) {
                    return parse2;
                }
            }
            C7487r c7487r = C7487r.f29901a;
            return null;
        }
    }

    /* renamed from: b */
    public static final String m1345b(Date date) {
        C7603l.m1980e(date, "$this$toHttpDateString");
        String format = f30541a.get().format(date);
        C7603l.m1981d(format, "STANDARD_DATE_FORMAT.get().format(this)");
        return format;
    }
}
