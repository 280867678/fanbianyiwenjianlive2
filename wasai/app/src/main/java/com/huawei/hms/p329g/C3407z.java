package com.huawei.hms.p329g;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import java.io.File;

/* renamed from: com.huawei.hms.g.z */
/* loaded from: classes.dex */
public class C3407z {
    /* renamed from: a */
    public static boolean m8339a(Context context) {
        return System.currentTimeMillis() - C3397q.m8361b(context, "Privacy_MY", "flashKeyTime", -1L) > 43200000;
    }

    /* renamed from: a */
    public static boolean m8338a(Context context, String str) {
        if (context == null) {
            return true;
        }
        if (Build.VERSION.SDK_INT < 23) {
            if (context.getPackageManager().checkPermission(str, context.getPackageName()) == 0) {
                return false;
            }
        } else if (context.checkSelfPermission(str) == 0) {
            return false;
        }
        C3385g.m8413c("hmsSdk", "not have read phone permission!");
        return true;
    }

    @SuppressLint({"DefaultLocale"})
    /* renamed from: a */
    public static boolean m8337a(Context context, String str, int i) {
        String str2 = C3397q.m8366a(context, str) + ".xml";
        long length = new File(context.getFilesDir(), "../shared_prefs/" + str2).length();
        if (length <= i) {
            return false;
        }
        C3385g.m8415b("hmsSdk", String.format("reach local file limited size - file len: %d limitedSize: %d", Long.valueOf(length), Integer.valueOf(i)));
        return true;
    }

    /* renamed from: a */
    public static boolean m8336a(String str, long j, long j2) {
        if (TextUtils.isEmpty(str)) {
            return true;
        }
        try {
            return j - Long.parseLong(str) > j2;
        } catch (NumberFormatException unused) {
            C3385g.m8413c("TaskAssistant", "isTimeExpired(): Data type conversion error : number format !");
            return true;
        }
    }
}
