package b.a.a.b;

import android.content.Context;
import com.j256.ormlite.logger.LocalLog;

/* loaded from: classes2.dex */
public class d extends i {
    public static String c = null;
    public static int d = -1;
    public static volatile d e;

    public d(Context context) {
        super(context, c, null, d);
        System.setProperty(LocalLog.LOCAL_LOG_LEVEL_PROPERTY, "FATAL");
    }

    public static d a(Context context) {
        if (c == null || d < 0) {
            throw new IllegalStateException("database name or database version not initialize");
        }
        d dVar = e;
        if (dVar == null) {
            synchronized (d.class) {
                dVar = e;
                if (dVar == null) {
                    dVar = new d(context);
                    e = dVar;
                }
            }
        }
        return dVar;
    }

    public static void a(int i) {
        d = i;
    }

    public static void a(String str) {
        c = str;
    }
}
