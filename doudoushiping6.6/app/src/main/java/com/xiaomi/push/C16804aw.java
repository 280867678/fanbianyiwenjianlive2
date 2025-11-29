package com.xiaomi.push;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Build;
import android.text.TextUtils;
import com.xiaomi.mipush.sdk.C16737c;
import com.xiaomi.p442a.p443a.p444a.AbstractC16662c;
import com.xiaomi.p445b.p447b.C16671b;
import java.io.File;
import java.util.Arrays;
import java.util.List;

/* renamed from: com.xiaomi.push.aw */
/* loaded from: classes3.dex */
public class C16804aw {
    /* renamed from: a */
    public static String m21338a() {
        return Build.VERSION.RELEASE + C16737c.f52603s + Build.VERSION.INCREMENTAL;
    }

    /* renamed from: a */
    public static String m21337a(Context context) {
        String b = C16807az.m21329a(context).m21325b("sp_client_report_status", "sp_client_report_key", "");
        if (!TextUtils.isEmpty(b)) {
            return b;
        }
        String a = C16800as.m21355a(20);
        C16807az.m21329a(context).m21327a("sp_client_report_status", "sp_client_report_key", a);
        return a;
    }

    /* renamed from: a */
    public static void m21336a(Context context, String str) {
        Intent intent = new Intent("com.xiaomi.xmsf.push.XMSF_UPLOAD_ACTIVE");
        intent.putExtra("pkgname", context.getPackageName());
        intent.putExtra("category", "category_client_report_data");
        intent.putExtra("name", "quality_support");
        intent.putExtra("data", str);
        context.sendBroadcast(intent, "com.xiaomi.xmsf.permission.USE_XMSF_UPLOAD");
    }

    /* JADX WARN: Code restructure failed: missing block: B:55:0x00e6, code lost:
        if (r7 == null) goto L57;
     */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0104  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void m21335a(android.content.Context r11, java.lang.String r12, java.lang.String r13) {
        /*
            Method dump skipped, instructions count: 293
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xiaomi.push.C16804aw.m21335a(android.content.Context, java.lang.String, java.lang.String):void");
    }

    /* renamed from: a */
    public static void m21334a(Context context, List<String> list) {
        if (list != null && list.size() > 0 && m21332b(context)) {
            for (String str : list) {
                if (!TextUtils.isEmpty(str)) {
                    m21336a(context, str);
                }
            }
        }
    }

    @TargetApi(9)
    /* renamed from: a */
    public static byte[] m21333a(String str) {
        byte[] copyOf = Arrays.copyOf(C16797ap.m21361c(str), 16);
        copyOf[0] = 68;
        copyOf[15] = 84;
        return copyOf;
    }

    /* renamed from: b */
    public static boolean m21332b(Context context) {
        try {
            return context.getApplicationContext().getPackageManager().getPackageInfo("com.xiaomi.xmsf", 0).versionCode >= 108;
        } catch (PackageManager.NameNotFoundException e) {
            e.printStackTrace();
            return false;
        }
    }

    /* renamed from: b */
    public static boolean m21331b(Context context, String str) {
        File file = new File(str);
        long e = C16671b.m21971a(context).m21973a().m22004e();
        if (file.exists()) {
            try {
                if (file.length() > e) {
                    return false;
                }
            } catch (Exception e2) {
                AbstractC16662c.m22020a(e2);
                return false;
            }
        } else {
            C17083jk.m19618c(file);
        }
        return true;
    }

    /* renamed from: c */
    public static File[] m21330c(Context context, String str) {
        File externalFilesDir = context.getExternalFilesDir(str);
        if (externalFilesDir != null) {
            return externalFilesDir.listFiles(new C16806ay());
        }
        return null;
    }
}
