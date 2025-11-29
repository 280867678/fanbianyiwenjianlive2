package p063c.p254o.p255a.p257c;

import android.content.Context;
import android.os.Process;

/* renamed from: c.o.a.c.c */
/* loaded from: classes.dex */
final class C3166c {
    /* renamed from: a */
    public static int m14903a(Context context, String str) {
        return m14904b(context, str, Process.myPid(), Process.myUid(), context.getPackageName());
    }

    /* renamed from: b */
    public static int m14904b(Context context, String str, int i, int i2, String str2) {
        if (context.checkPermission(str, i, i2) == -1) {
            return -1;
        }
        String m14896b = C3161a.m14896b(str);
        if (m14896b == null) {
            return 0;
        }
        if (str2 == null) {
            String[] packagesForUid = context.getPackageManager().getPackagesForUid(i2);
            if (packagesForUid == null || packagesForUid.length <= 0) {
                return -1;
            }
            str2 = packagesForUid[0];
        }
        return C3161a.m14895a(context, m14896b, str2) != 0 ? -2 : 0;
    }
}
