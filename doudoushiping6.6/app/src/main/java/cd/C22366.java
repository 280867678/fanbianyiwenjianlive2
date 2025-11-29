package cd;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Build;
import android.provider.Settings;
import com.cloudinject.feature.ann.Dex2C;
import java.util.Locale;
import java.util.UUID;
import rxc.internal.operators.CryptoBox;

@Dex2C
/* renamed from: cd.̖̖̗̗̖̖  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class C22366 {
    /* renamed from: ̗̗̗̙̗̙  reason: not valid java name and contains not printable characters */
    public static String m72659() {
        return Locale.getDefault().getLanguage();
    }

    /* renamed from: ̗̗̗̖̖̗  reason: not valid java name and contains not printable characters */
    public static Locale[] m72656() {
        return Locale.getAvailableLocales();
    }

    /* renamed from: ̗̗̗̖̖̖  reason: not valid java name and contains not printable characters */
    public static String m72655() {
        return Build.VERSION.RELEASE;
    }

    /* renamed from: ̗̗̗̙̗̗  reason: not valid java name and contains not printable characters */
    public static String m72658() {
        return Build.MODEL;
    }

    /* renamed from: ̗̗̗̙̗̖  reason: not valid java name and contains not printable characters */
    public static String m72657() {
        return Build.BRAND;
    }

    @SuppressLint({"MissingPermission"})
    /* renamed from: ̙̙̖  reason: not valid java name and contains not printable characters */
    public static String m72660(Context context) {
        String str;
        String imei;
        try {
            imei = C22489.getImei();
        } catch (Throwable unused) {
            str = "";
        }
        if (C22415.m72736(imei)) {
            return imei;
        }
        str = Settings.System.getString(context.getContentResolver(), CryptoBox.decrypt("28D7F4F0938ED7088292ADB7DD3F6BCA"));
        if (!C22415.m69520(str)) {
            return str;
        }
        if (C22415.m69520(C22489.getImei())) {
            return C22489.m72882(UUID.randomUUID().toString());
        }
        return C22489.getImei();
    }
}
