package e.b.a.b;

import android.annotation.SuppressLint;
import android.os.Build;
import android.provider.Settings;
import com.blankj.utilcode.util.Utils;

/* compiled from: DeviceUtils.java */
/* loaded from: classes.dex */
public final class e {
    @SuppressLint({"HardwareIds"})
    public static String a() {
        String string = Settings.Secure.getString(Utils.c().getContentResolver(), "android_id");
        return (!"9774d56d682e549c".equals(string) && string != null) ? string : "";
    }

    public static String b() {
        return Build.MANUFACTURER;
    }

    public static String c() {
        String str = Build.MODEL;
        return str != null ? str.trim().replaceAll("\\s*", "") : "";
    }

    public static String d() {
        return Build.VERSION.RELEASE;
    }
}
