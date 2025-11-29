package com.umeng.p412qq.p413a;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.util.DisplayMetrics;
import com.alipay.sdk.p086g.C2773a;
import com.alipay.sdk.util.C2794j;
import com.tencent.bugly.Bugly;
import com.tencent.smtt.sdk.TbsConfig;
import com.umeng.socialize.utils.C16503b;
import java.io.File;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.umeng.qq.a.f */
/* loaded from: classes5.dex */
public class C16237f {
    /* renamed from: a */
    public static Bundle m23513a(String str) {
        Bundle bundle = new Bundle();
        if (str == null) {
            return bundle;
        }
        try {
            for (String str2 : str.split(C2773a.f5664b)) {
                String[] split = str2.split("=");
                if (split.length == 2) {
                    bundle.putString(URLDecoder.decode(split[0]), URLDecoder.decode(split[1]));
                }
            }
            return bundle;
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: b */
    public static JSONObject m23511b(String str) throws JSONException {
        if (str.equals(Bugly.SDK_IS_DEV)) {
            str = "{value : false}";
        }
        if (str.equals("true")) {
            str = "{value : true}";
        }
        if (str.contains("allback(")) {
            str = str.replaceFirst("[\\s\\S]*allback\\(([\\s\\S]*)\\);[^\\)]*\\z", "$1").trim();
        }
        if (str.contains("online[0]=")) {
            str = "{online:" + str.charAt(str.length() - 2) + C2794j.f5766d;
        }
        return new JSONObject(str);
    }

    /* renamed from: c */
    public static boolean m23509c(String str) {
        return str == null || str.length() == 0;
    }

    /* renamed from: a */
    public static boolean m23515a(Context context) {
        PackageManager packageManager = context.getPackageManager();
        if (m23510c(context)) {
            try {
                packageManager.getPackageInfo("com.tencent.minihd.qq", 0);
                return true;
            } catch (PackageManager.NameNotFoundException unused) {
            }
        }
        try {
            return C16245m.m23468a(packageManager.getPackageInfo(TbsConfig.APP_QQ, 0).versionName, "4.1") >= 0;
        } catch (PackageManager.NameNotFoundException unused2) {
            return false;
        }
    }

    /* renamed from: b */
    public static final String m23512b(Context context) {
        CharSequence applicationLabel;
        if (context == null || (applicationLabel = context.getPackageManager().getApplicationLabel(context.getApplicationInfo())) == null) {
            return null;
        }
        return applicationLabel.toString();
    }

    /* renamed from: d */
    public static boolean m23508d(String str) {
        return str != null && new File(str).exists();
    }

    /* renamed from: e */
    public static byte[] m23507e(String str) {
        try {
            return str.getBytes("UTF-8");
        } catch (UnsupportedEncodingException unused) {
            return null;
        }
    }

    /* renamed from: c */
    public static boolean m23510c(Context context) {
        double d;
        try {
            DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
            d = Math.sqrt(Math.pow(displayMetrics.widthPixels / displayMetrics.xdpi, 2.0d) + Math.pow(displayMetrics.heightPixels / displayMetrics.ydpi, 2.0d));
        } catch (Throwable unused) {
            d = 0.0d;
        }
        return d > 6.5d;
    }

    /* renamed from: a */
    public static boolean m23514a(Context context, String str) {
        if (m23510c(context)) {
            if (C16503b.m22590b("com.tencent.minihd.qq", context) == null && C16245m.m23470a(context, str) < 0) {
                return true;
            }
        } else if (C16245m.m23470a(context, str) < 0) {
            return true;
        }
        return false;
    }
}
