package cn.jiguang.p095ba;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.os.Bundle;
import android.text.TextUtils;
import cn.jiguang.p093az.C1001b;
import java.util.Locale;

/* renamed from: cn.jiguang.ba.h */
/* loaded from: classes.dex */
public class C1023h {

    /* renamed from: a */
    private static String f5550a = "";

    /* renamed from: b */
    private static String f5551b;

    /* renamed from: a */
    public static String m20434a(Context context) {
        if (TextUtils.isEmpty(f5550a)) {
            try {
                if (context != null) {
                    ApplicationInfo applicationInfo = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128);
                    if (!(applicationInfo == null || applicationInfo.metaData == null)) {
                        f5550a = m20433a(applicationInfo.metaData, "JPUSH_APPKEY");
                        if (!TextUtils.isEmpty(f5550a)) {
                            f5550a = f5550a.toLowerCase(Locale.getDefault());
                        }
                    }
                } else {
                    C1001b.m20547b("MetaInfoFetcher", "[getAppKey] context is null");
                }
            } catch (Throwable unused) {
            }
        }
        return f5550a;
    }

    /* renamed from: a */
    public static String m20433a(Bundle bundle, String str) {
        Object obj;
        if (bundle == null || (obj = bundle.get(str)) == null) {
            return null;
        }
        return obj.toString();
    }

    /* renamed from: b */
    public static String m20432b(Context context) {
        String str;
        StringBuilder sb;
        if (f5551b == null && context != null) {
            try {
                f5551b = C1021f.m20445b(context);
                if (f5551b != null) {
                    str = "MetaInfoFetcher";
                    sb = new StringBuilder();
                    sb.append("get option channel - ");
                    sb.append(f5551b);
                } else {
                    ApplicationInfo applicationInfo = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128);
                    if (!(applicationInfo == null || applicationInfo.metaData == null)) {
                        f5551b = m20433a(applicationInfo.metaData, "JPUSH_CHANNEL");
                        if (!TextUtils.isEmpty(f5551b)) {
                            f5551b = C1025j.m20421b(f5551b);
                        }
                    }
                    str = "MetaInfoFetcher";
                    sb = new StringBuilder();
                    sb.append("manifest:channel - ");
                    sb.append(f5551b);
                }
                C1001b.m20546c(str, sb.toString());
            } catch (Throwable unused) {
            }
        }
        return f5551b;
    }
}
