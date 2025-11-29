package com.kwad.sdk.utils;

import android.os.Build;
import android.text.TextUtils;

/* loaded from: classes6.dex */
public final class am {

    /* renamed from: a  reason: collision with root package name */
    private static String f3711a;

    /* renamed from: b  reason: collision with root package name */
    private static String f3712b;

    public static boolean a() {
        return a("EMUI");
    }

    private static boolean a(String str) {
        String upperCase;
        String str2 = f3711a;
        if (str2 != null) {
            return str2.contains(str);
        }
        String a2 = au.a("ro.build.version.opporom");
        f3712b = a2;
        if (!TextUtils.isEmpty(a2)) {
            upperCase = "OPPO";
        } else {
            String a3 = au.a("ro.vivo.os.version");
            f3712b = a3;
            if (!TextUtils.isEmpty(a3)) {
                upperCase = "VIVO";
            } else {
                String a4 = au.a("ro.build.version.emui");
                f3712b = a4;
                if (!TextUtils.isEmpty(a4)) {
                    upperCase = "EMUI";
                } else {
                    String a5 = au.a("ro.miui.ui.version.name");
                    f3712b = a5;
                    if (!TextUtils.isEmpty(a5)) {
                        upperCase = "MIUI";
                    } else {
                        String a6 = au.a("ro.product.system.manufacturer");
                        f3712b = a6;
                        if (!TextUtils.isEmpty(a6)) {
                            upperCase = "OnePlus";
                        } else {
                            String a7 = au.a("ro.smartisan.version");
                            f3712b = a7;
                            if (TextUtils.isEmpty(a7)) {
                                String str3 = "SAMSUNG";
                                if (!au.a("ro.product.manufacturer").toUpperCase().contains(str3)) {
                                    String str4 = Build.DISPLAY;
                                    f3712b = str4;
                                    str3 = "FLYME";
                                    if (!str4.toUpperCase().contains(str3)) {
                                        f3712b = "unknown";
                                        upperCase = Build.MANUFACTURER.toUpperCase();
                                    }
                                }
                                f3711a = str3;
                                return f3711a.contains(str);
                            }
                            upperCase = "SMARTISAN";
                        }
                    }
                }
            }
        }
        f3711a = upperCase;
        return f3711a.contains(str);
    }

    public static boolean b() {
        return a("MIUI");
    }

    public static boolean c() {
        return a("FLYME");
    }

    public static String d() {
        if (f3711a == null) {
            a("");
        }
        return f3711a;
    }

    public static String e() {
        if (f3712b == null) {
            a("");
        }
        return f3712b;
    }
}
