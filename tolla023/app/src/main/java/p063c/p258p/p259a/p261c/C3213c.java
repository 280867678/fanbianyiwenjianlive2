package p063c.p258p.p259a.p261c;

import android.content.Context;
import android.os.Process;

/* renamed from: c.p.a.c.c */
/* loaded from: classes.dex */
final class C3213c {
    /* renamed from: a */
    public static int m15864a(Context context, String str) {
        return m15863b(context, str, Process.myPid(), Process.myUid(), context.getPackageName());
    }

    /* renamed from: b */
    public static int m15863b(Context context, String str, int i, int i2, String str2) {
        if (context.checkPermission(str, i, i2) == -1) {
            return -1;
        }
        String m15869b = C3208a.m15869b(str);
        if (m15869b == null) {
            return 0;
        }
        if (str2 == null) {
            String[] packagesForUid = context.getPackageManager().getPackagesForUid(i2);
            if (packagesForUid == null || packagesForUid.length <= 0) {
                return -1;
            }
            str2 = packagesForUid[0];
        }
        return C3208a.m15870a(context, m15869b, str2) != 0 ? -2 : 0;
    }
}
