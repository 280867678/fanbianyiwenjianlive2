package p451h.p452k0.p461k.p462i;

import android.util.Log;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.logging.Level;
import java.util.logging.Logger;
import p426f.p429c0.C7465q;
import p426f.p429c0.C7470s;
import p426f.p430s.C7498c0;
import p426f.p440x.p442c.C7603l;
import p451h.C7635a0;
import p451h.p452k0.p455e.C7713e;
import p451h.p452k0.p459i.C7776e;

/* renamed from: h.k0.k.i.c */
/* loaded from: classes2.dex */
public final class C7843c {

    /* renamed from: b */
    private static final Map<String, String> f30850b;

    /* renamed from: c */
    public static final C7843c f30851c = new C7843c();

    /* renamed from: a */
    private static final CopyOnWriteArraySet<Logger> f30849a = new CopyOnWriteArraySet<>();

    static {
        Map<String, String> m2175i;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Package r1 = C7635a0.class.getPackage();
        String name = r1 != null ? r1.getName() : null;
        if (name != null) {
            linkedHashMap.put(name, "OkHttp");
        }
        String name2 = C7635a0.class.getName();
        C7603l.m1981d(name2, "OkHttpClient::class.java.name");
        linkedHashMap.put(name2, "okhttp.OkHttpClient");
        String name3 = C7776e.class.getName();
        C7603l.m1981d(name3, "Http2::class.java.name");
        linkedHashMap.put(name3, "okhttp.Http2");
        String name4 = C7713e.class.getName();
        C7603l.m1981d(name4, "TaskRunner::class.java.name");
        linkedHashMap.put(name4, "okhttp.TaskRunner");
        linkedHashMap.put("okhttp3.mockwebserver.MockWebServer", "okhttp.MockWebServer");
        m2175i = C7498c0.m2175i(linkedHashMap);
        f30850b = m2175i;
    }

    private C7843c() {
    }

    /* renamed from: c */
    private final void m998c(String str, String str2) {
        Logger logger = Logger.getLogger(str);
        if (f30849a.add(logger)) {
            C7603l.m1981d(logger, "logger");
            logger.setUseParentHandlers(false);
            logger.setLevel(Log.isLoggable(str2, 3) ? Level.FINE : Log.isLoggable(str2, 4) ? Level.INFO : Level.WARNING);
            logger.addHandler(C7844d.f30852a);
        }
    }

    /* renamed from: d */
    private final String m997d(String str) {
        String m2207w0;
        String str2 = f30850b.get(str);
        if (str2 != null) {
            return str2;
        }
        m2207w0 = C7470s.m2207w0(str, 23);
        return m2207w0;
    }

    /* renamed from: a */
    public final void m1000a(String str, int i, String str2, Throwable th) {
        int m2243P;
        int min;
        C7603l.m1980e(str, "loggerName");
        C7603l.m1980e(str2, "message");
        String m997d = m997d(str);
        if (Log.isLoggable(m997d, i)) {
            if (th != null) {
                str2 = str2 + "\n" + Log.getStackTraceString(th);
            }
            int i2 = 0;
            int length = str2.length();
            while (i2 < length) {
                m2243P = C7465q.m2243P(str2, '\n', i2, false, 4, null);
                if (m2243P == -1) {
                    m2243P = length;
                }
                while (true) {
                    min = Math.min(m2243P, i2 + 4000);
                    String substring = str2.substring(i2, min);
                    C7603l.m1981d(substring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                    Log.println(i, m997d, substring);
                    if (min >= m2243P) {
                        break;
                    }
                    i2 = min;
                }
                i2 = min + 1;
            }
        }
    }

    /* renamed from: b */
    public final void m999b() {
        for (Map.Entry<String, String> entry : f30850b.entrySet()) {
            m998c(entry.getKey(), entry.getValue());
        }
    }
}
