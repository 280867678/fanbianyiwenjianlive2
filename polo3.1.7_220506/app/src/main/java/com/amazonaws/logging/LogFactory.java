package com.amazonaws.logging;

import java.util.HashMap;
import java.util.Map;
import p067e.p068a.p075o.AndroidLog;
import p067e.p068a.p075o.ApacheCommonsLogging;
import p067e.p068a.p075o.Log;

/* loaded from: classes.dex */
public class LogFactory {

    /* renamed from: a */
    public static final String f249a = "LogFactory";

    /* renamed from: b */
    public static Level f250b;

    /* renamed from: c */
    public static Map<String, Log> f251c = new HashMap();

    /* loaded from: classes.dex */
    public enum Level {
        ALL(Integer.MIN_VALUE),
        TRACE(0),
        DEBUG(1),
        INFO(2),
        WARN(3),
        ERROR(4),
        OFF(Integer.MAX_VALUE);
        
        public int value;

        Level(int i) {
            this.value = i;
        }

        public int getValue() {
            return this.value;
        }
    }

    /* renamed from: a */
    public static synchronized Log m21444a(Class cls) {
        Log a;
        synchronized (LogFactory.class) {
            a = m21443a(m21441b(cls.getSimpleName()));
        }
        return a;
    }

    /* renamed from: b */
    public static Level m21442b() {
        return f250b;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0033 A[Catch: all -> 0x003f, TRY_LEAVE, TryCatch #2 {, blocks: (B:4:0x0003, B:6:0x0011, B:8:0x0017, B:9:0x001c, B:14:0x0029, B:16:0x0033), top: B:25:0x0003 }] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static synchronized Log m21443a(String str) {
        Log cVar;
        Exception e;
        synchronized (LogFactory.class) {
            String b = m21441b(str);
            cVar = f251c.get(b);
            if (cVar == null) {
                if (m21445a()) {
                    try {
                        cVar = new ApacheCommonsLogging(b);
                    } catch (Exception e2) {
                        e = e2;
                        cVar = cVar;
                    }
                    try {
                        f251c.put(b, cVar);
                    } catch (Exception e3) {
                        e = e3;
                        android.util.Log.w(f249a, "Could not create log from org.apache.commons.logging.LogFactory", e);
                        if (cVar == null) {
                        }
                        return cVar;
                    }
                }
                if (cVar == null) {
                    cVar = new AndroidLog(b);
                    f251c.put(b, cVar);
                }
            }
        }
        return cVar;
    }

    /* renamed from: b */
    public static String m21441b(String str) {
        if (str.length() <= 23) {
            return str;
        }
        if (m21445a()) {
            new ApacheCommonsLogging(f249a).mo10786c("Truncating log tag length as it exceed 23, the limit imposed by Android on certain API Levels");
        } else {
            android.util.Log.w(f249a, "Truncating log tag length as it exceed 23, the limit imposed by Android on certain API Levels");
        }
        return str.substring(0, 23);
    }

    /* renamed from: a */
    public static boolean m21445a() {
        try {
            Class.forName("org.apache.commons.logging.LogFactory");
            return true;
        } catch (ClassNotFoundException unused) {
            return false;
        } catch (Exception e) {
            android.util.Log.e(f249a, e.getMessage());
            return false;
        }
    }
}
