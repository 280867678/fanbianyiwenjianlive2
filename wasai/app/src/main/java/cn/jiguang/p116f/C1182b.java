package cn.jiguang.p116f;

import cn.jiguang.p097bc.C1037c;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: cn.jiguang.f.b */
/* loaded from: classes.dex */
public class C1182b {

    /* renamed from: b */
    private static final Object f6122b = new Object();

    /* renamed from: c */
    private static ConcurrentHashMap<String, ThreadLocal<SimpleDateFormat>> f6123c = new ConcurrentHashMap<>();

    /* renamed from: a */
    public static String f6121a = "yyyyMMdd_HHmm";

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: cn.jiguang.f.b$a */
    /* loaded from: classes.dex */
    public static class C1183a extends ThreadLocal<SimpleDateFormat> {

        /* renamed from: a */
        private String f6124a;

        C1183a(String str) {
            this.f6124a = str;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* renamed from: a */
        public SimpleDateFormat initialValue() {
            return new SimpleDateFormat(this.f6124a, Locale.ENGLISH);
        }
    }

    /* renamed from: a */
    public static String m19466a() {
        return m19465a("yyyy-MM-dd_HH:mm:ss").format(new Date());
    }

    /* renamed from: a */
    public static SimpleDateFormat m19465a(String str) {
        ThreadLocal<SimpleDateFormat> threadLocal = f6123c.get(str);
        if (threadLocal == null) {
            synchronized (f6122b) {
                threadLocal = f6123c.get(str);
                if (threadLocal == null) {
                    threadLocal = new C1183a(str);
                    f6123c.put(str, threadLocal);
                }
            }
        }
        return threadLocal.get();
    }

    /* renamed from: a */
    public static boolean m19464a(Date date, int i) {
        if (date == null) {
            return false;
        }
        Calendar instance = Calendar.getInstance();
        Calendar instance2 = Calendar.getInstance();
        instance2.setTimeInMillis(date.getTime());
        instance.roll(6, -i);
        return instance.after(instance2);
    }

    /* renamed from: b */
    public static String m19463b() {
        return m19465a(f6121a).format(new Date());
    }

    /* renamed from: b */
    public static Date m19462b(String str) {
        try {
            return m19465a(f6121a).parse(str);
        } catch (ParseException e) {
            C1037c.m20343c("DateUtil", "parse filename datetime error - " + str, e);
            return null;
        }
    }
}
