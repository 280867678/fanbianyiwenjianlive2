package com.tencent.qcloud.tim.uikit.utils;

import com.tencent.imsdk.log.QLog;

/* loaded from: classes2.dex */
public class TUIKitLog extends QLog {
    private static final String PRE = "TUIKit-";

    private static String mixTag(String str) {
        return PRE + str;
    }

    /* renamed from: v */
    public static void m5411v(String str, String str2) {
        QLog.m5691v(mixTag(str), str2);
    }

    /* renamed from: d */
    public static void m5414d(String str, String str2) {
        QLog.m5694d(mixTag(str), str2);
    }

    /* renamed from: i */
    public static void m5412i(String str, String str2) {
        QLog.m5692i(mixTag(str), str2);
    }

    /* renamed from: w */
    public static void m5410w(String str, String str2) {
        QLog.m5690w(mixTag(str), str2);
    }

    /* renamed from: w */
    public static void m5409w(String str, String str2, Throwable th) {
        String mixTag = mixTag(str);
        QLog.m5690w(mixTag, str2 + th.getMessage());
    }

    /* renamed from: e */
    public static void m5413e(String str, String str2) {
        QLog.m5693e(mixTag(str), str2);
    }
}
