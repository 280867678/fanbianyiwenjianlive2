package p067e.blankj.utilcode.util;

import android.annotation.SuppressLint;
import android.os.Build;
import android.provider.Settings;
import com.blankj.utilcode.util.Utils;

/* renamed from: e.b.a.b.e */
/* loaded from: classes.dex */
public final class DeviceUtils {
    @SuppressLint({"HardwareIds"})
    /* renamed from: a */
    public static String m10353a() {
        String string = Settings.Secure.getString(Utils.m21318c().getContentResolver(), "android_id");
        return (!"9774d56d682e549c".equals(string) && string != null) ? string : "";
    }

    /* renamed from: b */
    public static String m10352b() {
        return Build.MANUFACTURER;
    }

    /* renamed from: c */
    public static String m10351c() {
        String str = Build.MODEL;
        return str != null ? str.trim().replaceAll("\\s*", "") : "";
    }

    /* renamed from: d */
    public static String m10350d() {
        return Build.VERSION.RELEASE;
    }
}
