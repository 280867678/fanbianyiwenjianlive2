package com.kuaishou.weapon.p0;

import android.text.TextUtils;
import java.io.File;

/* renamed from: com.kuaishou.weapon.p0.ʽⁱ  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class C0154 {
    /* renamed from: ʻ  reason: contains not printable characters */
    public static void m1774(String str, Boolean bool) {
        if (bool.booleanValue()) {
            m1777("771", new File(str).getParentFile().getAbsolutePath());
        }
    }

    /* renamed from: ʻ  reason: contains not printable characters */
    public static boolean m1775(File file) {
        return file != null && file.exists() && file.isFile() && file.canRead() && file.length() > 0;
    }

    /* renamed from: ʻ  reason: contains not printable characters */
    public static boolean m1776(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return m1775(new File(str));
    }

    /* renamed from: ʻ  reason: contains not printable characters */
    public static boolean m1777(String str, String str2) {
        if (str == null || TextUtils.isEmpty(str) || str2 == null || TextUtils.isEmpty(str2) || !m1776(str)) {
            return false;
        }
        try {
            Runtime runtime = Runtime.getRuntime();
            runtime.exec("chmod " + str2 + " " + str + "\n").waitFor();
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    /* renamed from: ʼ  reason: contains not printable characters */
    public static void m1778(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        File file = new File(str);
        if (!file.exists()) {
            return;
        }
        File[] listFiles = file.listFiles();
        if (listFiles != null && listFiles.length > 0) {
            for (File file2 : listFiles) {
                if (file2.isDirectory()) {
                    m1778(file2.getAbsolutePath());
                } else {
                    file2.delete();
                }
            }
        }
        file.delete();
    }

    /* renamed from: ʼ  reason: contains not printable characters */
    public static boolean m1779(String str, String str2) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            try {
                String[] split = str.split("\\.");
                String[] split2 = str2.split("\\.");
                for (int i = 0; i < split.length && i < split2.length; i++) {
                    int intValue = Integer.valueOf(split[i]).intValue() - Integer.valueOf(split2[i]).intValue();
                    if (intValue != 0) {
                        return intValue > 0;
                    }
                }
                if (split.length > split2.length) {
                    return true;
                }
            } catch (Throwable unused) {
            }
        }
        return false;
    }

    /* renamed from: ʽ  reason: contains not printable characters */
    public static void m1780(String str) {
        File[] listFiles;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        File file = new File(str);
        if (!file.exists() || (listFiles = file.listFiles()) == null || listFiles.length <= 0) {
            return;
        }
        for (File file2 : listFiles) {
            if (!file2.isDirectory()) {
                file2.delete();
            }
        }
    }
}
