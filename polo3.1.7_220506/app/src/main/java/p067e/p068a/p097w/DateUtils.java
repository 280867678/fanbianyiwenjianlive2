package p067e.p068a.p097w;

import com.tencent.qcloud.core.http.HttpConfiguration;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;

/* renamed from: e.a.w.f */
/* loaded from: classes.dex */
public class DateUtils {

    /* renamed from: a */
    public static final TimeZone f12084a = TimeZone.getTimeZone("GMT");

    /* renamed from: b */
    public static final Map<String, ThreadLocal<SimpleDateFormat>> f12085b = new HashMap();

    /* compiled from: DateUtils.java */
    /* renamed from: e.a.w.f$a */
    /* loaded from: classes.dex */
    public static class C3952a extends ThreadLocal<SimpleDateFormat> {

        /* renamed from: a */
        public final /* synthetic */ String f12086a;

        public C3952a(String str) {
            this.f12086a = str;
        }

        @Override // java.lang.ThreadLocal
        public SimpleDateFormat initialValue() {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat(this.f12086a, Locale.US);
            simpleDateFormat.setTimeZone(DateUtils.f12084a);
            simpleDateFormat.setLenient(false);
            return simpleDateFormat;
        }
    }

    /* renamed from: b */
    public static String m10487b(Date date) {
        return m10490a(HttpConfiguration.RFC822_DATE_PATTERN, date);
    }

    /* renamed from: c */
    public static Date m10486c(String str) {
        return m10491a(HttpConfiguration.RFC822_DATE_PATTERN, str);
    }

    /* renamed from: a */
    public static ThreadLocal<SimpleDateFormat> m10492a(String str) {
        ThreadLocal<SimpleDateFormat> threadLocal = f12085b.get(str);
        if (threadLocal == null) {
            synchronized (f12085b) {
                threadLocal = f12085b.get(str);
                if (threadLocal == null) {
                    threadLocal = new C3952a(str);
                    f12085b.put(str, threadLocal);
                }
            }
        }
        return threadLocal;
    }

    /* renamed from: b */
    public static Date m10488b(String str) {
        return m10491a("yyyyMMdd'T'HHmmss'Z'", str);
    }

    /* renamed from: a */
    public static Date m10491a(String str, String str2) {
        try {
            return m10492a(str).get().parse(str2);
        } catch (ParseException e) {
            throw new IllegalArgumentException(e);
        }
    }

    /* renamed from: a */
    public static String m10490a(String str, Date date) {
        return m10492a(str).get().format(date);
    }

    /* renamed from: a */
    public static Date m10489a(Date date) {
        if (date == null) {
            return null;
        }
        return new Date(date.getTime());
    }
}
