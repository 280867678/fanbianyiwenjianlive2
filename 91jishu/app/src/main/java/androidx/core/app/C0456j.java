package androidx.core.app;

import android.app.AppOpsManager;
import android.app.NotificationManager;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.os.Build;
import java.lang.reflect.InvocationTargetException;
import java.util.HashSet;
import java.util.Set;

/* renamed from: androidx.core.app.j */
/* loaded from: classes.dex */
public final class C0456j {

    /* renamed from: a */
    private static final Object f2777a = new Object();

    /* renamed from: b */
    private static Set<String> f2778b = new HashSet();

    /* renamed from: c */
    private static final Object f2779c = new Object();

    /* renamed from: d */
    private final Context f2780d;

    /* renamed from: e */
    private final NotificationManager f2781e;

    private C0456j(Context context) {
        this.f2780d = context;
        this.f2781e = (NotificationManager) context.getSystemService("notification");
    }

    /* renamed from: b */
    public static C0456j m24662b(Context context) {
        return new C0456j(context);
    }

    /* renamed from: a */
    public boolean m24663a() {
        int i = Build.VERSION.SDK_INT;
        if (i >= 24) {
            return this.f2781e.areNotificationsEnabled();
        }
        if (i < 19) {
            return true;
        }
        AppOpsManager appOpsManager = (AppOpsManager) this.f2780d.getSystemService("appops");
        ApplicationInfo applicationInfo = this.f2780d.getApplicationInfo();
        String packageName = this.f2780d.getApplicationContext().getPackageName();
        int i2 = applicationInfo.uid;
        try {
            Class<?> cls = Class.forName(AppOpsManager.class.getName());
            Class<?> cls2 = Integer.TYPE;
            return ((Integer) cls.getMethod("checkOpNoThrow", cls2, cls2, String.class).invoke(appOpsManager, Integer.valueOf(((Integer) cls.getDeclaredField("OP_POST_NOTIFICATION").get(Integer.class)).intValue()), Integer.valueOf(i2), packageName)).intValue() == 0;
        } catch (ClassNotFoundException | IllegalAccessException | NoSuchFieldException | NoSuchMethodException | RuntimeException | InvocationTargetException unused) {
            return true;
        }
    }
}
