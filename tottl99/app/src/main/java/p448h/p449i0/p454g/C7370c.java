package p448h.p449i0.p454g;

import java.text.DateFormat;
import java.text.ParsePosition;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import p423f.C7118r;
import p423f.p437x.p439c.C7234l;
import p448h.p449i0.C7313b;

/* renamed from: h.i0.g.c */
/* loaded from: classes2.dex */
public final class C7370c {

    /* renamed from: a */
    private static final C7371a f26929a = new C7371a();

    /* renamed from: b */
    private static final String[] f26930b;

    /* renamed from: c */
    private static final DateFormat[] f26931c;

    /* renamed from: h.i0.g.c$a */
    /* loaded from: classes2.dex */
    public static final class C7371a extends ThreadLocal<DateFormat> {
        C7371a() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // java.lang.ThreadLocal
        /* renamed from: a */
        public DateFormat initialValue() {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("EEE, dd MMM yyyy HH:mm:ss 'GMT'", Locale.US);
            simpleDateFormat.setLenient(false);
            simpleDateFormat.setTimeZone(C7313b.f26709f);
            return simpleDateFormat;
        }
    }

    static {
        String[] strArr = {"EEE, dd MMM yyyy HH:mm:ss zzz", "EEEE, dd-MMM-yy HH:mm:ss zzz", "EEE MMM d HH:mm:ss yyyy", "EEE, dd-MMM-yyyy HH:mm:ss z", "EEE, dd-MMM-yyyy HH-mm-ss z", "EEE, dd MMM yy HH:mm:ss z", "EEE dd-MMM-yyyy HH:mm:ss z", "EEE dd MMM yyyy HH:mm:ss z", "EEE dd-MMM-yyyy HH-mm-ss z", "EEE dd-MMM-yy HH:mm:ss z", "EEE dd MMM yy HH:mm:ss z", "EEE,dd-MMM-yy HH:mm:ss z", "EEE,dd-MMM-yyyy HH:mm:ss z", "EEE, dd-MM-yyyy HH:mm:ss z", "EEE MMM d yyyy HH:mm:ss z"};
        f26930b = strArr;
        f26931c = new DateFormat[strArr.length];
    }

    /* renamed from: a */
    public static final Date m31287a(String str) {
        C7234l.m30617e(str, "$this$toHttpDateOrNull");
        if (str.length() == 0) {
            return null;
        }
        ParsePosition parsePosition = new ParsePosition(0);
        Date parse = f26929a.get().parse(str, parsePosition);
        if (parsePosition.getIndex() == str.length()) {
            return parse;
        }
        String[] strArr = f26930b;
        synchronized (strArr) {
            int length = strArr.length;
            for (int i = 0; i < length; i++) {
                DateFormat[] dateFormatArr = f26931c;
                DateFormat dateFormat = dateFormatArr[i];
                SimpleDateFormat simpleDateFormat = dateFormat;
                if (dateFormat == null) {
                    SimpleDateFormat simpleDateFormat2 = new SimpleDateFormat(f26930b[i], Locale.US);
                    simpleDateFormat2.setTimeZone(C7313b.f26709f);
                    dateFormatArr[i] = simpleDateFormat2;
                    simpleDateFormat = simpleDateFormat2;
                }
                parsePosition.setIndex(0);
                Date parse2 = simpleDateFormat.parse(str, parsePosition);
                if (parsePosition.getIndex() != 0) {
                    return parse2;
                }
            }
            C7118r c7118r = C7118r.f26294a;
            return null;
        }
    }

    /* renamed from: b */
    public static final String m31288b(Date date) {
        C7234l.m30617e(date, "$this$toHttpDateString");
        String format = f26929a.get().format(date);
        C7234l.m30616d(format, "STANDARD_DATE_FORMAT.get().format(this)");
        return format;
    }
}
