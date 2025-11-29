package com.xiaomi.push;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Build;
import android.text.TextUtils;
import com.xiaomi.p446a.p447a.p448a.AbstractC6188c;
import com.xiaomi.p449b.p451b.C6197b;
import java.io.File;
import java.util.Arrays;
import java.util.List;

/* renamed from: com.xiaomi.push.bq */
/* loaded from: classes2.dex */
public class C6351bq {
    /* renamed from: a */
    public static String m2505a() {
        return Build.VERSION.RELEASE + "-" + Build.VERSION.INCREMENTAL;
    }

    /* renamed from: a */
    public static String m2504a(Context context) {
        String a = C6354bt.m2496a(context).m2493a("sp_client_report_status", "sp_client_report_key", "");
        if (!TextUtils.isEmpty(a)) {
            return a;
        }
        String a2 = C6347bm.m2522a(20);
        C6354bt.m2496a(context).m2492a("sp_client_report_status", "sp_client_report_key", a2);
        return a2;
    }

    /* renamed from: a */
    public static void m2502a(Context context, String str) {
        Intent intent = new Intent("com.xiaomi.xmsf.push.XMSF_UPLOAD_ACTIVE");
        intent.putExtra("pkgname", context.getPackageName());
        intent.putExtra("category", "category_client_report_data");
        intent.putExtra("name", "quality_support");
        intent.putExtra("data", str);
        context.sendBroadcast(intent, "com.xiaomi.xmsf.permission.USE_XMSF_UPLOAD");
    }

    /* JADX WARN: Code restructure failed: missing block: B:55:0x00e6, code lost:
        if (r7 == null) goto L_0x00eb;
     */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0104  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void m2499a(android.content.Context r11, java.lang.String r12, java.lang.String r13) {
        /*
            Method dump skipped, instructions count: 293
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xiaomi.push.C6351bq.m2499a(android.content.Context, java.lang.String, java.lang.String):void");
    }

    /* renamed from: a */
    public static void m2498a(Context context, List<String> list) {
        if (list != null && list.size() > 0 && m2503a(context)) {
            for (String str : list) {
                if (!TextUtils.isEmpty(str)) {
                    m2502a(context, str);
                }
            }
        }
    }

    /* renamed from: a */
    public static boolean m2503a(Context context) {
        try {
            return context.getApplicationContext().getPackageManager().getPackageInfo("com.xiaomi.xmsf", 0).versionCode >= 108;
        } catch (PackageManager.NameNotFoundException e) {
            e.printStackTrace();
            return false;
        }
    }

    /* renamed from: a */
    public static boolean m2501a(Context context, String str) {
        File file = new File(str);
        long e = C6197b.m3125a(context).m3127a().m3154e();
        if (file.exists()) {
            try {
                if (file.length() > e) {
                    return false;
                }
            } catch (Exception e2) {
                AbstractC6188c.m3170a(e2);
                return false;
            }
        } else {
            C6754y.m404a(file);
        }
        return true;
    }

    @TargetApi(9)
    /* renamed from: a */
    public static byte[] m2497a(String str) {
        byte[] copyOf = Arrays.copyOf(C6344bj.m2533a(str), 16);
        copyOf[0] = 68;
        copyOf[15] = 84;
        return copyOf;
    }

    /* renamed from: a */
    public static File[] m2500a(Context context, String str) {
        File externalFilesDir = context.getExternalFilesDir(str);
        if (externalFilesDir != null) {
            return externalFilesDir.listFiles(new C6353bs());
        }
        return null;
    }
}
