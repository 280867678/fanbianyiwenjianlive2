package androidx.core.content;

import android.content.Context;
import android.os.Process;
import androidx.core.app.C0445d;

/* renamed from: androidx.core.content.c */
/* loaded from: classes.dex */
public final class C0466c {
    /* renamed from: a */
    public static int m25673a(Context context, String str, int i, int i2, String str2) {
        if (context.checkPermission(str, i, i2) == -1) {
            return -1;
        }
        String m25747c = C0445d.m25747c(str);
        if (m25747c == null) {
            return 0;
        }
        if (str2 == null) {
            String[] packagesForUid = context.getPackageManager().getPackagesForUid(i2);
            if (packagesForUid == null || packagesForUid.length <= 0) {
                return -1;
            }
            str2 = packagesForUid[0];
        }
        return C0445d.m25748b(context, m25747c, str2) != 0 ? -2 : 0;
    }

    /* renamed from: b */
    public static int m25672b(Context context, String str) {
        return m25673a(context, str, Process.myPid(), Process.myUid(), context.getPackageName());
    }
}
