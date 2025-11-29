package android.support.p025v4.app;

import android.app.AppOpsManager;
import android.app.NotificationManager;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.os.Build;
import java.lang.reflect.InvocationTargetException;
import java.util.HashSet;
import java.util.Set;

/* renamed from: android.support.v4.app.aa */
/* loaded from: classes.dex */
public final class NotificationManagerCompat {

    /* renamed from: a */
    private static final Object f1581a = new Object();

    /* renamed from: b */
    private static Set<String> f1582b = new HashSet();

    /* renamed from: e */
    private static final Object f1583e = new Object();

    /* renamed from: c */
    private final Context f1584c;

    /* renamed from: d */
    private final NotificationManager f1585d;

    /* renamed from: a */
    public static NotificationManagerCompat m24849a(Context context) {
        return new NotificationManagerCompat(context);
    }

    private NotificationManagerCompat(Context context) {
        this.f1584c = context;
        this.f1585d = (NotificationManager) this.f1584c.getSystemService("notification");
    }

    /* renamed from: a */
    public boolean m24850a() {
        if (Build.VERSION.SDK_INT >= 24) {
            return this.f1585d.areNotificationsEnabled();
        }
        if (Build.VERSION.SDK_INT < 19) {
            return true;
        }
        AppOpsManager appOpsManager = (AppOpsManager) this.f1584c.getSystemService("appops");
        ApplicationInfo applicationInfo = this.f1584c.getApplicationInfo();
        String packageName = this.f1584c.getApplicationContext().getPackageName();
        int i = applicationInfo.uid;
        try {
            Class<?> cls = Class.forName(AppOpsManager.class.getName());
            return ((Integer) cls.getMethod("checkOpNoThrow", Integer.TYPE, Integer.TYPE, String.class).invoke(appOpsManager, Integer.valueOf(((Integer) cls.getDeclaredField("OP_POST_NOTIFICATION").get(Integer.class)).intValue()), Integer.valueOf(i), packageName)).intValue() == 0;
        } catch (ClassNotFoundException | IllegalAccessException | NoSuchFieldException | NoSuchMethodException | RuntimeException | InvocationTargetException unused) {
            return true;
        }
    }
}
