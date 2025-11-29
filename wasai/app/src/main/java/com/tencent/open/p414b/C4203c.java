package com.tencent.open.p414b;

import android.content.Context;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.os.Environment;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.WindowManager;
import com.huawei.hms.framework.common.ContainerUtils;
import com.tencent.open.p413a.C4195f;
import com.tencent.open.utils.C4234e;
import java.util.Locale;

/* compiled from: ProGuard */
/* renamed from: com.tencent.open.b.c */
/* loaded from: classes.dex */
public class C4203c {

    /* renamed from: a */
    static String f18912a;

    /* renamed from: b */
    static String f18913b;

    /* renamed from: c */
    static String f18914c;

    /* renamed from: d */
    private static String f18915d;

    /* renamed from: e */
    private static String f18916e;

    /* renamed from: a */
    public static String m5569a() {
        WifiManager wifiManager;
        WifiInfo connectionInfo;
        try {
            Context a = C4234e.m5503a();
            return (a == null || (wifiManager = (WifiManager) a.getSystemService("wifi")) == null || (connectionInfo = wifiManager.getConnectionInfo()) == null) ? "" : connectionInfo.getMacAddress();
        } catch (SecurityException e) {
            C4195f.m5593b("openSDK_LOG.MobileInfoUtil", "getLocalMacAddress>>>", e);
            return "";
        }
    }

    /* renamed from: a */
    public static String m5568a(Context context) {
        if (!TextUtils.isEmpty(f18915d)) {
            return f18915d;
        }
        if (context == null) {
            return "";
        }
        f18915d = "";
        WindowManager windowManager = (WindowManager) context.getSystemService("window");
        if (windowManager != null) {
            int width = windowManager.getDefaultDisplay().getWidth();
            int height = windowManager.getDefaultDisplay().getHeight();
            f18915d = width + "x" + height;
        }
        return f18915d;
    }

    /* renamed from: b */
    public static String m5567b() {
        return Locale.getDefault().getLanguage();
    }

    /* renamed from: b */
    public static String m5566b(Context context) {
        String str = f18912a;
        if (str != null && str.length() > 0) {
            return f18912a;
        }
        if (context == null) {
            return "";
        }
        try {
            f18912a = ((TelephonyManager) context.getSystemService("phone")).getDeviceId();
            return f18912a;
        } catch (Exception unused) {
            return "";
        }
    }

    /* renamed from: c */
    public static String m5565c(Context context) {
        String str = f18913b;
        if (str != null && str.length() > 0) {
            return f18913b;
        }
        if (context == null) {
            return "";
        }
        try {
            f18913b = ((TelephonyManager) context.getSystemService("phone")).getSimSerialNumber();
            return f18913b;
        } catch (Exception unused) {
            return "";
        }
    }

    /* renamed from: d */
    public static String m5564d(Context context) {
        String str = f18914c;
        if (str != null && str.length() > 0) {
            return f18914c;
        }
        if (context == null) {
            return "";
        }
        try {
            f18914c = Settings.Secure.getString(context.getContentResolver(), "android_id");
            return f18914c;
        } catch (Exception unused) {
            return "";
        }
    }

    /* renamed from: e */
    public static String m5563e(Context context) {
        try {
            if (f18916e == null) {
                DisplayMetrics displayMetrics = new DisplayMetrics();
                ((WindowManager) context.getSystemService("window")).getDefaultDisplay().getMetrics(displayMetrics);
                StringBuilder sb = new StringBuilder();
                sb.append("imei=");
                sb.append(m5566b(context));
                sb.append('&');
                sb.append("model=");
                sb.append(Build.MODEL);
                sb.append('&');
                sb.append("os=");
                sb.append(Build.VERSION.RELEASE);
                sb.append('&');
                sb.append("apilevel=");
                sb.append(Build.VERSION.SDK_INT);
                sb.append('&');
                String b = C4201a.m5573b(context);
                if (b == null) {
                    b = "";
                }
                sb.append("network=");
                sb.append(b);
                sb.append('&');
                sb.append("sdcard=");
                sb.append(Environment.getExternalStorageState().equals("mounted") ? 1 : 0);
                sb.append('&');
                sb.append("display=");
                sb.append(displayMetrics.widthPixels);
                sb.append('*');
                sb.append(displayMetrics.heightPixels);
                sb.append('&');
                sb.append("manu=");
                sb.append(Build.MANUFACTURER);
                sb.append(ContainerUtils.FIELD_DELIMITER);
                sb.append("wifi=");
                sb.append(C4201a.m5570e(context));
                f18916e = sb.toString();
            }
            return f18916e;
        } catch (Exception unused) {
            return null;
        }
    }
}
