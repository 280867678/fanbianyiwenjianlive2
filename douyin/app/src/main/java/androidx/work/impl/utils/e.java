package androidx.work.impl.utils;

import android.content.ComponentName;
import android.content.Context;
import androidx.annotation.NonNull;
import androidx.work.j;

/* compiled from: PackageManagerHelper.java */
/* loaded from: classes.dex */
public class e {

    /* renamed from: a  reason: collision with root package name */
    private static final String f2364a = j.a("PackageManagerHelper");

    private e() {
    }

    public static void a(@NonNull Context context, @NonNull Class<?> cls, boolean z) {
        String str = "enabled";
        try {
            context.getPackageManager().setComponentEnabledSetting(new ComponentName(context, cls.getName()), z ? 1 : 2, 1);
            j a2 = j.a();
            String str2 = f2364a;
            Object[] objArr = new Object[2];
            objArr[0] = cls.getName();
            objArr[1] = z ? str : "disabled";
            a2.a(str2, String.format("%s %s", objArr), new Throwable[0]);
        } catch (Exception e) {
            j a3 = j.a();
            String str3 = f2364a;
            Object[] objArr2 = new Object[2];
            objArr2[0] = cls.getName();
            if (!z) {
                str = "disabled";
            }
            objArr2[1] = str;
            a3.a(str3, String.format("%s could not be %s", objArr2), e);
        }
    }

    public static boolean a(Context context, Class<?> cls) {
        return a(context, cls.getName());
    }

    public static boolean a(Context context, String str) {
        return context.getPackageManager().getComponentEnabledSetting(new ComponentName(context, str)) == 1;
    }
}
