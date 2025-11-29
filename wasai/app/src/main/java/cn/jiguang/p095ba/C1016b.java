package cn.jiguang.p095ba;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: cn.jiguang.ba.b */
/* loaded from: classes.dex */
public class C1016b {

    /* renamed from: a */
    private static final Object f5534a = new Object();

    /* renamed from: b */
    private static ConcurrentHashMap<String, ThreadLocal<SimpleDateFormat>> f5535b = new ConcurrentHashMap<>();

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: cn.jiguang.ba.b$a */
    /* loaded from: classes.dex */
    public static class C1017a extends ThreadLocal<SimpleDateFormat> {

        /* renamed from: a */
        private String f5536a;

        C1017a(String str) {
            this.f5536a = str;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* renamed from: a */
        public SimpleDateFormat initialValue() {
            return new SimpleDateFormat(this.f5536a, Locale.ENGLISH);
        }
    }

    /* renamed from: a */
    public static String m20467a(long j) {
        return m20466a("yyyyMMdd HH:mm:ss.SSS").format(new Date(j));
    }

    /* renamed from: a */
    public static SimpleDateFormat m20466a(String str) {
        ThreadLocal<SimpleDateFormat> threadLocal = f5535b.get(str);
        if (threadLocal == null) {
            synchronized (f5534a) {
                threadLocal = f5535b.get(str);
                if (threadLocal == null) {
                    threadLocal = new C1017a(str);
                    f5535b.put(str, threadLocal);
                }
            }
        }
        return threadLocal.get();
    }
}
