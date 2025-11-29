package p448h.p449i0.p458k.p459i;

import android.util.Log;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.logging.Level;
import java.util.logging.Logger;
import p423f.p426c0.C7096q;
import p423f.p426c0.C7101s;
import p423f.p427s.C7129c0;
import p423f.p437x.p439c.C7234l;
import p448h.C7265a0;
import p448h.p449i0.p452e.C7339e;
import p448h.p449i0.p456i.C7401e;

/* renamed from: h.i0.k.i.c */
/* loaded from: classes2.dex */
public final class C7468c {

    /* renamed from: b */
    private static final Map<String, String> f27238b;

    /* renamed from: c */
    public static final C7468c f27239c = new C7468c();

    /* renamed from: a */
    private static final CopyOnWriteArraySet<Logger> f27237a = new CopyOnWriteArraySet<>();

    static {
        Map<String, String> m30415i;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Package r1 = C7265a0.class.getPackage();
        String name = r1 != null ? r1.getName() : null;
        if (name != null) {
            linkedHashMap.put(name, "OkHttp");
        }
        String name2 = C7265a0.class.getName();
        C7234l.m30616d(name2, "OkHttpClient::class.java.name");
        linkedHashMap.put(name2, "okhttp.OkHttpClient");
        String name3 = C7401e.class.getName();
        C7234l.m30616d(name3, "Http2::class.java.name");
        linkedHashMap.put(name3, "okhttp.Http2");
        String name4 = C7339e.class.getName();
        C7234l.m30616d(name4, "TaskRunner::class.java.name");
        linkedHashMap.put(name4, "okhttp.TaskRunner");
        linkedHashMap.put("okhttp3.mockwebserver.MockWebServer", "okhttp.MockWebServer");
        m30415i = C7129c0.m30415i(linkedHashMap);
        f27238b = m30415i;
    }

    private C7468c() {
    }

    /* renamed from: c */
    private final void m31741c(String str, String str2) {
        Logger logger = Logger.getLogger(str);
        if (f27237a.add(logger)) {
            C7234l.m30616d(logger, "logger");
            logger.setUseParentHandlers(false);
            logger.setLevel(Log.isLoggable(str2, 3) ? Level.FINE : Log.isLoggable(str2, 4) ? Level.INFO : Level.WARNING);
            logger.addHandler(C7469d.f27240a);
        }
    }

    /* renamed from: d */
    private final String m31742d(String str) {
        String m30380t0;
        String str2 = f27238b.get(str);
        if (str2 != null) {
            return str2;
        }
        m30380t0 = C7101s.m30380t0(str, 23);
        return m30380t0;
    }

    /* renamed from: a */
    public final void mo25778a(String str, int i, String str2, Throwable th) {
        int m30343O;
        int min;
        C7234l.m30617e(str, "loggerName");
        C7234l.m30617e(str2, "message");
        String m31742d = m31742d(str);
        if (Log.isLoggable(m31742d, i)) {
            if (th != null) {
                str2 = str2 + "\n" + Log.getStackTraceString(th);
            }
            int i2 = 0;
            int length = str2.length();
            while (i2 < length) {
                m30343O = C7096q.m30343O(str2, '\n', i2, false, 4, null);
                if (m30343O == -1) {
                    m30343O = length;
                }
                while (true) {
                    min = Math.min(m30343O, i2 + 4000);
                    String substring = str2.substring(i2, min);
                    C7234l.m30616d(substring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                    Log.println(i, m31742d, substring);
                    if (min >= m30343O) {
                        break;
                    }
                    i2 = min;
                }
                i2 = min + 1;
            }
        }
    }

    /* renamed from: b */
    public final void mo25779b() {
        for (Map.Entry<String, String> entry : f27238b.entrySet()) {
            m31741c(entry.getKey(), entry.getValue());
        }
    }
}
