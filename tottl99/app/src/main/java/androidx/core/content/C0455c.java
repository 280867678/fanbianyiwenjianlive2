package androidx.core.content;

import android.content.Context;
import android.os.Process;
import androidx.core.app.C0434d;

/* renamed from: androidx.core.content.c */
/* loaded from: classes.dex */
public final class C0455c {
    /* renamed from: a */
    public static int m2475a(Context context, String str, int i, int i2, String str2) {
        if (context.checkPermission(str, i, i2) == -1) {
            return -1;
        }
        String m2399c = C0434d.m2399c(str);
        if (m2399c == null) {
            return 0;
        }
        if (str2 == null) {
            String[] packagesForUid = context.getPackageManager().getPackagesForUid(i2);
            if (packagesForUid == null || packagesForUid.length <= 0) {
                return -1;
            }
            str2 = packagesForUid[0];
        }
        return C0434d.m2398b(context, m2399c, str2) != 0 ? -2 : 0;
    }

    /* renamed from: b */
    public static int m2476b(Context context, String str) {
        return m2475a(context, str, Process.myPid(), Process.myUid(), context.getPackageName());
    }
}
