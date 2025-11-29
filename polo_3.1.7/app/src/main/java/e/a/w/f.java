package e.a.w;

import com.tencent.qcloud.core.http.HttpConfiguration;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;

/* compiled from: DateUtils.java */
/* loaded from: classes.dex */
public class f {

    /* renamed from: a  reason: collision with root package name */
    public static final TimeZone f7842a = TimeZone.getTimeZone("GMT");

    /* renamed from: b  reason: collision with root package name */
    public static final Map<String, ThreadLocal<SimpleDateFormat>> f7843b = new HashMap();

    /* compiled from: DateUtils.java */
    /* loaded from: classes.dex */
    public static class a extends ThreadLocal<SimpleDateFormat> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ String f7844a;

        public a(String str) {
            this.f7844a = str;
        }

        @Override // java.lang.ThreadLocal
        public SimpleDateFormat initialValue() {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat(this.f7844a, Locale.US);
            simpleDateFormat.setTimeZone(f.f7842a);
            simpleDateFormat.setLenient(false);
            return simpleDateFormat;
        }
    }

    public static String b(Date date) {
        return a(HttpConfiguration.RFC822_DATE_PATTERN, date);
    }

    public static Date c(String str) {
        return a(HttpConfiguration.RFC822_DATE_PATTERN, str);
    }

    public static ThreadLocal<SimpleDateFormat> a(String str) {
        ThreadLocal<SimpleDateFormat> threadLocal = f7843b.get(str);
        if (threadLocal == null) {
            synchronized (f7843b) {
                threadLocal = f7843b.get(str);
                if (threadLocal == null) {
                    threadLocal = new a(str);
                    f7843b.put(str, threadLocal);
                }
            }
        }
        return threadLocal;
    }

    public static Date b(String str) {
        return a("yyyyMMdd'T'HHmmss'Z'", str);
    }

    public static Date a(String str, String str2) {
        try {
            return a(str).get().parse(str2);
        } catch (ParseException e2) {
            throw new IllegalArgumentException(e2);
        }
    }

    public static String a(String str, Date date) {
        return a(str).get().format(date);
    }

    public static Date a(Date date) {
        if (date == null) {
            return null;
        }
        return new Date(date.getTime());
    }
}
