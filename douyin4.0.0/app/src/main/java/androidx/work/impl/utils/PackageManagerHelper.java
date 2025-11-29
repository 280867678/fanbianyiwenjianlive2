package androidx.work.impl.utils;

import android.content.ComponentName;
import android.content.Context;
import androidx.annotation.NonNull;
import androidx.work.Logger;

/* renamed from: androidx.work.impl.utils.e */
/* loaded from: classes.dex */
public class PackageManagerHelper {

    /* renamed from: a */
    private static final String f9975a = Logger.m34417a("PackageManagerHelper");

    private PackageManagerHelper() {
    }

    /* renamed from: a */
    public static void m34470a(@NonNull Context context, @NonNull Class<?> cls, boolean z) {
        try {
            context.getPackageManager().setComponentEnabledSetting(new ComponentName(context, cls.getName()), z ? 1 : 2, 1);
            Logger a = Logger.m34419a();
            String str = f9975a;
            Object[] objArr = new Object[2];
            objArr[0] = cls.getName();
            objArr[1] = z ? "enabled" : "disabled";
            a.mo34415b(str, String.format("%s %s", objArr), new Throwable[0]);
        } catch (Exception e) {
            Logger a2 = Logger.m34419a();
            String str2 = f9975a;
            Object[] objArr2 = new Object[2];
            objArr2[0] = cls.getName();
            objArr2[1] = z ? "enabled" : "disabled";
            a2.mo34415b(str2, String.format("%s could not be %s", objArr2), e);
        }
    }

    /* renamed from: a */
    public static boolean m34471a(Context context, Class<?> cls) {
        return m34469a(context, cls.getName());
    }

    /* renamed from: a */
    public static boolean m34469a(Context context, String str) {
        return context.getPackageManager().getComponentEnabledSetting(new ComponentName(context, str)) == 1;
    }
}
