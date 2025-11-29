package com.umeng.commonsdk.debug;

import android.text.TextUtils;
import com.umeng.commonsdk.UMConfigure;

/* loaded from: classes2.dex */
public class UMLog {
    /* renamed from: a */
    public static void m7117a(String str, int i, String str2) {
        m7114a(null, str, i, str2);
    }

    /* renamed from: b */
    public static void m7111b(String str, int i, String str2) {
        m7110b(null, str, i, str2);
    }

    /* renamed from: a */
    public static void m7115a(String str, int i, String str2, String[] strArr, String[] strArr2, String[] strArr3, String[] strArr4) {
        m7112a(null, str, i, str2, strArr, strArr2, strArr3, strArr4);
    }

    /* renamed from: b */
    public static void m7110b(String str, String str2, int i, String str3) {
        m7113a(str, str2, i, str3, null, null);
    }

    /* renamed from: a */
    public static void m7114a(String str, String str2, int i, String str3) {
        m7112a(str, str2, i, str3, null, null, null, null);
    }

    /* renamed from: a */
    public static void m7112a(String str, String str2, int i, String str3, String[] strArr, String[] strArr2, String[] strArr3, String[] strArr4) {
        String[] split;
        try {
            if (UMConfigure.m7137a()) {
                String str4 = TextUtils.isEmpty(str) ? "UMLog" : "UMLog_" + str;
                if (!(TextUtils.isEmpty(str2) || TextUtils.isEmpty(str3) || (split = str2.split(str3)) == null || split.length < 2)) {
                    if (strArr != null && strArr.length > 0 && strArr2 != null && strArr2.length > 0) {
                        for (int i2 = 0; i2 < strArr.length && i2 < strArr2.length; i2++) {
                            split[0] = split[0].replace(strArr[i2], strArr2[i2]);
                        }
                    }
                    if (strArr3 != null && strArr3.length > 0 && strArr4 != null && strArr4.length > 0) {
                        for (int i3 = 0; i3 < strArr3.length && i3 < strArr4.length; i3++) {
                            split[1] = split[1].replace(strArr3[i3], strArr4[i3]);
                        }
                    }
                    UInterface a = m7118a(i);
                    a.mo7103a(str4, "┌───────────────────问题─────────────────────────────────────────────────────────────────────────────");
                    a.mo7103a(str4, "│     " + split[0]);
                    a.mo7103a(str4, "├───────────────────解决方案─────────────────────────────────────────────────────────────────────────────");
                    a.mo7103a(str4, "│     " + split[1]);
                    a.mo7103a(str4, "└────────────────────────────────────────────────────────────────────────────────────────────────────────────────");
                }
            }
        } catch (Exception unused) {
        }
    }

    /* renamed from: a */
    public static void m7116a(String str, int i, String str2, String[] strArr, String[] strArr2) {
        m7113a(null, str, i, str2, strArr, strArr2);
    }

    /* renamed from: a */
    public static void m7113a(String str, String str2, int i, String str3, String[] strArr, String[] strArr2) {
        try {
            if (UMConfigure.m7137a()) {
                String str4 = TextUtils.isEmpty(str) ? "UMLog" : "UMLog_" + str;
                if (!TextUtils.isEmpty(str2)) {
                    if (strArr != null && strArr.length > 0 && strArr2 != null && strArr2.length > 0) {
                        String str5 = str2;
                        for (int i2 = 0; i2 < strArr.length && i2 < strArr2.length; i2++) {
                            str5 = str5.replace(strArr[i2], strArr2[i2]);
                        }
                        str2 = str5;
                    }
                    UInterface a = m7118a(i);
                    if (TextUtils.isEmpty(str3)) {
                        a.mo7103a(str4, str2);
                        return;
                    }
                    String[] split = str2.split(str3);
                    if (split != null) {
                        a.mo7103a(str4, "┌────────────────────────────────────────────────────────────────────────────────────────────────────────────────");
                        for (int i3 = 0; i3 < split.length; i3++) {
                            a.mo7103a(str4, "│     " + split[i3]);
                            if (i3 != split.length - 1) {
                                a.mo7103a(str4, "├┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄");
                            }
                        }
                        a.mo7103a(str4, "└────────────────────────────────────────────────────────────────────────────────────────────────────────────────");
                    }
                }
            }
        } catch (Exception unused) {
        }
    }

    /* renamed from: a */
    public static UInterface m7118a(int i) {
        if (i == 0) {
            return new C5001E();
        }
        if (i == 1) {
            return new C5003W();
        }
        if (i == 2) {
            return new C5002I();
        }
        if (i != 3) {
            return new C5000D();
        }
        return new C5000D();
    }
}
