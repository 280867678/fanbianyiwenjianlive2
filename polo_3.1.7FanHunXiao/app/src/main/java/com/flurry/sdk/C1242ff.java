package com.flurry.sdk;

import android.text.TextUtils;
import java.io.File;

/* renamed from: com.flurry.sdk.ff */
/* loaded from: classes.dex */
public final class C1242ff {
    /* renamed from: a */
    public static boolean m19447a(String str) {
        File file = new File(str);
        if (file.exists()) {
            return file.delete();
        }
        return true;
    }

    /* renamed from: b */
    public static boolean m19445b(String str) {
        return !TextUtils.isEmpty(str) && new File(str).exists();
    }

    /* renamed from: c */
    public static String m19444c() {
        return m19443d() + File.separator + "fInProgress";
    }

    /* renamed from: d */
    public static String m19443d() {
        return C1198dy.m19520a().toString() + File.separator + ".fstreaming";
    }

    /* renamed from: a */
    public static boolean m19448a() {
        File file = new File(m19443d());
        if (!file.exists()) {
            return file.mkdirs();
        }
        return true;
    }

    /* renamed from: b */
    public static String m19446b() {
        return m19443d() + File.separator + "fCompleted";
    }
}
