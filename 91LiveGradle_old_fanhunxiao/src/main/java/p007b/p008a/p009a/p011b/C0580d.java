package p007b.p008a.p009a.p011b;

import android.content.Context;
import com.j256.ormlite.logger.LocalLog;

/* renamed from: b.a.a.b.d */
public class C0580d extends C0585i {

    /* renamed from: c */
    public static String f137c = null;

    /* renamed from: d */
    public static int f138d = -1;

    /* renamed from: e */
    public static volatile C0580d f139e;

    public C0580d(Context context) {
        super(context, f137c, null, f138d);
        System.setProperty(LocalLog.LOCAL_LOG_LEVEL_PROPERTY, "FATAL");
    }

    /* renamed from: a */
    public static C0580d m36a(Context context) {
        if (f137c == null || f138d < 0) {
            throw new IllegalStateException("database name or database version not initialize");
        }
        C0580d dVar = f139e;
        if (dVar == null) {
            synchronized (C0580d.class) {
                dVar = f139e;
                if (dVar == null) {
                    dVar = new C0580d(context);
                    f139e = dVar;
                }
            }
        }
        return dVar;
    }

    /* renamed from: a */
    public static void m37a(int i) {
        f138d = i;
    }

    /* renamed from: a */
    public static void m38a(String str) {
        f137c = str;
    }
}
