package com.amazonaws.logging;

import android.util.Log;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public class LogFactory {
    private static Map<String, Log> a = new HashMap();

    public static synchronized Log a(Class cls) {
        Log log;
        synchronized (LogFactory.class) {
            log = a.get(cls.getSimpleName());
            if (log == null) {
                if (a()) {
                    log = new ApacheCommonsLogging(cls);
                    a.put(cls.getSimpleName(), log);
                } else {
                    log = new AndroidLog(cls.getSimpleName());
                    a.put(cls.getSimpleName(), log);
                }
            }
        }
        return log;
    }

    public static synchronized Log a(String str) {
        Log log;
        synchronized (LogFactory.class) {
            log = a.get(str);
            if (log == null) {
                if (a()) {
                    log = new ApacheCommonsLogging(str);
                    a.put(str, log);
                } else {
                    log = new AndroidLog(str);
                    a.put(str, log);
                }
            }
        }
        return log;
    }

    private static boolean a() {
        try {
            Class.forName("org.apache.commons.logging.LogFactory");
            return true;
        } catch (ClassNotFoundException unused) {
            return false;
        } catch (Exception e) {
            Log.e(LogFactory.class.getSimpleName(), e.getMessage());
            return false;
        }
    }
}
