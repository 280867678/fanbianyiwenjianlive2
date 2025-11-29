package cn.jpush.android.p141ad;

import android.text.TextUtils;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: cn.jpush.android.ad.b */
/* loaded from: classes.dex */
public class C1322b {

    /* renamed from: a */
    private static final Object f6522a = new Object();

    /* renamed from: b */
    private static ConcurrentHashMap<String, ThreadLocal<SimpleDateFormat>> f6523b = new ConcurrentHashMap<>();

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: cn.jpush.android.ad.b$a */
    /* loaded from: classes.dex */
    public static class C1323a extends ThreadLocal<SimpleDateFormat> {

        /* renamed from: a */
        private String f6524a;

        C1323a(String str) {
            this.f6524a = str;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* renamed from: a */
        public SimpleDateFormat initialValue() {
            return new SimpleDateFormat(this.f6524a, Locale.ENGLISH);
        }
    }

    /* renamed from: a */
    public static SimpleDateFormat m18621a(String str) {
        ThreadLocal<SimpleDateFormat> threadLocal = f6523b.get(str);
        if (threadLocal == null) {
            synchronized (f6522a) {
                threadLocal = f6523b.get(str);
                if (threadLocal == null) {
                    threadLocal = new C1323a(str);
                    f6523b.put(str, threadLocal);
                }
            }
        }
        return threadLocal.get();
    }

    /* renamed from: a */
    public static boolean m18622a(long j, long j2) {
        try {
            Calendar instance = Calendar.getInstance();
            Calendar instance2 = Calendar.getInstance();
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd  HH:mm:ss");
            SimpleDateFormat simpleDateFormat2 = new SimpleDateFormat("yyyy-MM-dd  HH:mm:ss");
            Long valueOf = Long.valueOf(j);
            Long valueOf2 = Long.valueOf(j2);
            String format = simpleDateFormat.format(valueOf);
            String format2 = simpleDateFormat2.format(valueOf2);
            Date parse = simpleDateFormat.parse(format);
            Date parse2 = simpleDateFormat2.parse(format2);
            instance.setTime(parse);
            instance2.setTime(parse2);
            if (instance.get(0) == instance2.get(0) && instance.get(1) == instance2.get(1)) {
                if (instance.get(6) == instance2.get(6)) {
                    return true;
                }
            }
            return false;
        } catch (Throwable unused) {
            return false;
        }
    }

    /* renamed from: b */
    public static long m18620b(String str) {
        if (TextUtils.isEmpty(str)) {
            return -1L;
        }
        try {
            return m18621a("yyyy-MM-dd HH:mm:ss").parse(str).getTime();
        } catch (ParseException unused) {
            return -1L;
        }
    }
}
