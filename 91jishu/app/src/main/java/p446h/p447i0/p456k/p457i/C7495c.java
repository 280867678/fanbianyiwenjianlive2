package p446h.p447i0.p456k.p457i;

import android.util.Log;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.logging.Level;
import java.util.logging.Logger;
import p421f.p424c0.C7123q;
import p421f.p424c0.C7128s;
import p421f.p425s.C7156c0;
import p421f.p435x.p437c.C7261l;
import p446h.C7292a0;
import p446h.p447i0.p450e.C7366e;
import p446h.p447i0.p454i.C7428e;

/* renamed from: h.i0.k.i.c */
/* loaded from: classes2.dex */
public final class C7495c {

    /* renamed from: b */
    private static final Map<String, String> f30087b;

    /* renamed from: c */
    public static final C7495c f30088c = new C7495c();

    /* renamed from: a */
    private static final CopyOnWriteArraySet<Logger> f30086a = new CopyOnWriteArraySet<>();

    static {
        Map<String, String> m2051i;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Package r1 = C7292a0.class.getPackage();
        String name = r1 != null ? r1.getName() : null;
        if (name != null) {
            linkedHashMap.put(name, "OkHttp");
        }
        String name2 = C7292a0.class.getName();
        C7261l.m1864d(name2, "OkHttpClient::class.java.name");
        linkedHashMap.put(name2, "okhttp.OkHttpClient");
        String name3 = C7428e.class.getName();
        C7261l.m1864d(name3, "Http2::class.java.name");
        linkedHashMap.put(name3, "okhttp.Http2");
        String name4 = C7366e.class.getName();
        C7261l.m1864d(name4, "TaskRunner::class.java.name");
        linkedHashMap.put(name4, "okhttp.TaskRunner");
        linkedHashMap.put("okhttp3.mockwebserver.MockWebServer", "okhttp.MockWebServer");
        m2051i = C7156c0.m2051i(linkedHashMap);
        f30087b = m2051i;
    }

    private C7495c() {
    }

    /* renamed from: c */
    private final void m898c(String str, String str2) {
        Logger logger = Logger.getLogger(str);
        if (f30086a.add(logger)) {
            C7261l.m1864d(logger, "logger");
            logger.setUseParentHandlers(false);
            logger.setLevel(Log.isLoggable(str2, 3) ? Level.FINE : Log.isLoggable(str2, 4) ? Level.INFO : Level.WARNING);
            logger.addHandler(C7496d.f30089a);
        }
    }

    /* renamed from: d */
    private final String m897d(String str) {
        String m2083t0;
        String str2 = f30087b.get(str);
        if (str2 != null) {
            return str2;
        }
        m2083t0 = C7128s.m2083t0(str, 23);
        return m2083t0;
    }

    /* renamed from: a */
    public final void m900a(String str, int i, String str2, Throwable th) {
        int m2117O;
        int min;
        C7261l.m1863e(str, "loggerName");
        C7261l.m1863e(str2, "message");
        String m897d = m897d(str);
        if (Log.isLoggable(m897d, i)) {
            if (th != null) {
                str2 = str2 + "\n" + Log.getStackTraceString(th);
            }
            int i2 = 0;
            int length = str2.length();
            while (i2 < length) {
                m2117O = C7123q.m2117O(str2, '\n', i2, false, 4, null);
                if (m2117O == -1) {
                    m2117O = length;
                }
                while (true) {
                    min = Math.min(m2117O, i2 + 4000);
                    String substring = str2.substring(i2, min);
                    C7261l.m1864d(substring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                    Log.println(i, m897d, substring);
                    if (min >= m2117O) {
                        break;
                    }
                    i2 = min;
                }
                i2 = min + 1;
            }
        }
    }

    /* renamed from: b */
    public final void m899b() {
        for (Map.Entry<String, String> entry : f30087b.entrySet()) {
            m898c(entry.getKey(), entry.getValue());
        }
    }
}
