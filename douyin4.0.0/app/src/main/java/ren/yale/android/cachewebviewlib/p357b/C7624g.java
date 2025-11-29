package ren.yale.android.cachewebviewlib.p357b;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

/* compiled from: TimeUtils.java */
/* renamed from: ren.yale.android.cachewebviewlib.b.g */
/* loaded from: classes2.dex */
public class C7624g {

    /* renamed from: a */
    private static final String f37556a = "yyyy-MM-dd HH:mm:ss";

    /* renamed from: a */
    public static Date m549a(String str) {
        if (str.indexOf("GMT") < 0) {
            try {
                return new Date(Long.valueOf(str).longValue() * 1000);
            } catch (Exception unused) {
                return null;
            }
        } else {
            try {
                return new SimpleDateFormat("EEE, dd MMM yyyy HH:mm:ss 'GMT'", Locale.US).parse(str.trim());
            } catch (ParseException e) {
                e.printStackTrace();
                return null;
            }
        }
    }

    /* renamed from: a */
    public static boolean m548a(Date date, Date date2) {
        return (date == null || date2 == null || date.getTime() - date2.getTime() <= 0) ? false : true;
    }

    /* renamed from: b */
    public static Date m547b(String str) {
        try {
            return new SimpleDateFormat(f37556a).parse(str);
        } catch (ParseException e) {
            e.printStackTrace();
            return null;
        }
    }

    /* renamed from: a */
    public static Date m550a(Long l) {
        try {
            return new Date(l.longValue() * 1000);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    /* renamed from: a */
    public static String m551a() {
        return new SimpleDateFormat(f37556a).format(new Date());
    }
}
