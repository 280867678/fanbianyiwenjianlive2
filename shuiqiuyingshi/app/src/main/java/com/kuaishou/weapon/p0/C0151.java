package com.kuaishou.weapon.p0;

import android.accessibilityservice.AccessibilityServiceInfo;
import android.content.Context;
import android.content.res.Configuration;
import android.provider.Settings;
import android.text.TextUtils;
import android.view.accessibility.AccessibilityManager;
import android.view.inputmethod.InputMethodInfo;
import android.view.inputmethod.InputMethodManager;
import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.text.SimpleDateFormat;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import org.json.JSONArray;

/* renamed from: com.kuaishou.weapon.p0.ʽᵔ  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class C0151 {
    /* renamed from: ʻ  reason: contains not printable characters */
    public static int m1761() {
        BufferedReader bufferedReader = null;
        try {
            FileInputStream fileInputStream = (FileInputStream) Class.forName("java.io.FileInputStream").getConstructor(String.class).newInstance("/sys/class/power_supply/usb/online");
            if (fileInputStream != null) {
                BufferedReader bufferedReader2 = new BufferedReader(new InputStreamReader(fileInputStream), 1000);
                try {
                    String readLine = bufferedReader2.readLine();
                    if (!TextUtils.isEmpty(readLine)) {
                        if (TextUtils.equals(readLine, "1")) {
                            try {
                                bufferedReader2.close();
                            } catch (Throwable unused) {
                            }
                            return 1;
                        }
                    }
                    bufferedReader = bufferedReader2;
                } catch (Throwable unused2) {
                    bufferedReader = bufferedReader2;
                    if (bufferedReader != null) {
                        try {
                            bufferedReader.close();
                        } catch (Throwable unused3) {
                        }
                    }
                    return 0;
                }
            }
            if (bufferedReader != null) {
                try {
                    bufferedReader.close();
                } catch (Throwable unused4) {
                }
            }
            return 0;
        } catch (Throwable unused5) {
        }
    }

    /* renamed from: ʻ  reason: contains not printable characters */
    public static int m1762(Context context, String str) {
        try {
            return Settings.System.getInt(context.getContentResolver(), str, 0);
        } catch (Exception unused) {
            return 0;
        }
    }

    /* renamed from: ʻ  reason: contains not printable characters */
    public static String m1763(long j) {
        try {
            return new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(Long.valueOf(j));
        } catch (Exception unused) {
            return "";
        }
    }

    /* renamed from: ʻ  reason: contains not printable characters */
    public static String m1764(String str) {
        if (str.contains("http")) {
            str = str.replace("https://", "").replace("http://", "");
        }
        return str.contains("/") ? str.substring(0, str.indexOf("/")) : str;
    }

    /* renamed from: ʻ  reason: contains not printable characters */
    public static Set m1765(Context context) {
        try {
            List<AccessibilityServiceInfo> installedAccessibilityServiceList = ((AccessibilityManager) context.getSystemService("accessibility")).getInstalledAccessibilityServiceList();
            HashSet hashSet = new HashSet();
            for (AccessibilityServiceInfo accessibilityServiceInfo : installedAccessibilityServiceList) {
                if (accessibilityServiceInfo != null && !TextUtils.isEmpty(accessibilityServiceInfo.getId())) {
                    hashSet.add(accessibilityServiceInfo.getId());
                }
            }
            if (hashSet.size() <= 0) {
                return null;
            }
            return hashSet;
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: ʻ  reason: contains not printable characters */
    public static Set m1766(JSONArray jSONArray) {
        if (jSONArray != null) {
            try {
                if (jSONArray.length() <= 0) {
                    return null;
                }
                HashSet hashSet = new HashSet();
                for (int i = 0; i < jSONArray.length(); i++) {
                    hashSet.add(jSONArray.get(i));
                }
                return hashSet;
            } catch (Exception unused) {
                return null;
            }
        }
        return null;
    }

    /* renamed from: ʼ  reason: contains not printable characters */
    public static Set m1767(Context context) {
        try {
            List<InputMethodInfo> inputMethodList = ((InputMethodManager) context.getSystemService("input_method")).getInputMethodList();
            HashSet hashSet = new HashSet();
            for (InputMethodInfo inputMethodInfo : inputMethodList) {
                hashSet.add(inputMethodInfo.getId().split("/")[0]);
            }
            if (hashSet.size() > 0) {
                return hashSet;
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: ʽ  reason: contains not printable characters */
    public static int m1768(Context context) {
        int i;
        try {
            Configuration configuration = context.getResources().getConfiguration();
            if (configuration.keyboard != 1) {
                if (configuration.hardKeyboardHidden != 2) {
                    i = 0;
                    return i ^ 1;
                }
            }
            i = 1;
            return i ^ 1;
        } catch (Throwable unused) {
            return -1;
        }
    }

    /* renamed from: ʾ  reason: contains not printable characters */
    public static int m1769(Context context) {
        try {
            return m1762(context, "pointer_location");
        } catch (Exception unused) {
            return 0;
        }
    }

    /* renamed from: ʿ  reason: contains not printable characters */
    public static int m1770(Context context) {
        try {
            return m1762(context, "show_touches");
        } catch (Exception unused) {
            return 0;
        }
    }
}
