package jonathanfinerty.once;

import android.content.Context;
import android.content.pm.PackageManager;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Date;
import java.util.List;

/* loaded from: classes2.dex */
public class Once {

    /* renamed from: a */
    public static long f40147a = -1;

    /* renamed from: b */
    public static PersistedMap f40148b;

    /* renamed from: c */
    public static PersistedSet f40149c;

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes2.dex */
    public @interface Scope {
    }

    /* renamed from: a */
    public static void m4444a(Context context) {
        if (f40148b == null) {
            f40148b = new PersistedMap(context, "TagLastSeenMap");
        }
        if (f40149c == null) {
            f40149c = new PersistedSet(context, "ToDoSet");
        }
        try {
            f40147a = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).lastUpdateTime;
        } catch (PackageManager.NameNotFoundException unused) {
        }
    }

    /* renamed from: b */
    public static void m4442b(String str) {
        f40148b.m4439a(str, new Date().getTime());
        f40149c.m4431b(str);
    }

    /* renamed from: a */
    public static boolean m4443a(String str) {
        return m4445a(0, str, Amount.m4450a(0));
    }

    /* renamed from: a */
    public static boolean m4445a(int i, String str, CountChecker countChecker) {
        List<Long> a = f40148b.m4440a(str);
        int i2 = 0;
        if (a.isEmpty()) {
            return false;
        }
        if (i == 0) {
            return countChecker.mo4446a(a.size());
        }
        for (Long l : a) {
            if (l.longValue() > f40147a) {
                i2++;
            }
        }
        return countChecker.mo4446a(i2);
    }
}
