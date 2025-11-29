package cn.jiguang.p096bb;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Pair;
import cn.jiguang.internal.JConstants;
import cn.jiguang.p067a.C0909a;
import cn.jiguang.p097bc.C1037c;
import cn.jiguang.p113d.C1170a;
import cn.jiguang.p116f.C1180a;
import cn.jiguang.p116f.C1189g;
import cn.jiguang.p117g.C1192a;
import cn.jiguang.p117g.C1193b;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Locale;

/* renamed from: cn.jiguang.bb.a */
/* loaded from: classes.dex */
public class C1026a {

    /* renamed from: a */
    private static String f5553a = "";

    /* renamed from: b */
    private static String f5554b;

    /* renamed from: c */
    private static Boolean f5555c;

    /* renamed from: d */
    private static Pair<String, Integer> f5556d;

    /* renamed from: e */
    private static final ArrayList<String> f5557e = new ArrayList<>();

    /* renamed from: f */
    private static final ArrayList<String> f5558f = new ArrayList<>();

    /* renamed from: g */
    private static final ArrayList<String> f5559g = new ArrayList<>();

    static {
        f5557e.add("android.permission.INTERNET");
        f5557e.add("android.permission.ACCESS_NETWORK_STATE");
        f5558f.add("android.permission.WAKE_LOCK");
        f5558f.add("android.permission.VIBRATE");
        f5558f.add("android.permission.CHANGE_WIFI_STATE");
        f5558f.add("android.permission.WRITE_EXTERNAL_STORAGE");
        f5559g.add("android.permission.ACCESS_FINE_LOCATION");
        f5559g.add("android.permission.ACCESS_COARSE_LOCATION");
        f5559g.add("android.permission.ACCESS_LOCATION_EXTRA_COMMANDS");
        f5559g.add("android.permission.ACCESS_WIFI_STATE");
    }

    /* renamed from: a */
    public static String m20418a(Context context) {
        try {
            if (f5555c == null && !TextUtils.isEmpty(JConstants.APP_KEY)) {
                return JConstants.APP_KEY;
            }
        } catch (Throwable unused) {
            f5555c = false;
        }
        m20415b(context);
        return f5553a;
    }

    /* renamed from: a */
    public static String m20416a(Bundle bundle, String str) {
        Object obj;
        if (bundle == null || (obj = bundle.get(str)) == null) {
            return null;
        }
        return obj.toString();
    }

    /* renamed from: a */
    public static void m20417a(Context context, String str) {
        f5554b = str;
        C1193b.m19321a(context, C1192a.m19338o().m19365a((C1192a<String>) str));
        m20414c(context);
    }

    /* renamed from: b */
    public static String m20415b(Context context) {
        if (!TextUtils.isEmpty(f5553a)) {
            return f5553a;
        }
        if (TextUtils.isEmpty(f5553a)) {
            try {
                if (context != null) {
                    ApplicationInfo applicationInfo = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128);
                    if (!(applicationInfo == null || applicationInfo.metaData == null)) {
                        f5553a = m20416a(applicationInfo.metaData, "JPUSH_APPKEY");
                        if (!TextUtils.isEmpty(f5553a)) {
                            f5553a = f5553a.toLowerCase(Locale.getDefault());
                        }
                    }
                } else {
                    C1037c.m20344c("CheckManifestHelper", "[getAppKey] context is null");
                }
            } catch (Throwable unused) {
            }
        }
        return f5553a;
    }

    /* renamed from: c */
    public static String m20414c(Context context) {
        String str;
        StringBuilder sb;
        if (f5554b == null && context != null) {
            try {
                f5554b = C1170a.m19590c(context);
                if (f5554b != null) {
                    str = "CheckManifestHelper";
                    sb = new StringBuilder();
                    sb.append("get option channel - ");
                    sb.append(f5554b);
                } else {
                    ApplicationInfo applicationInfo = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128);
                    if (!(applicationInfo == null || applicationInfo.metaData == null)) {
                        f5554b = m20416a(applicationInfo.metaData, "JPUSH_CHANNEL");
                        if (!TextUtils.isEmpty(f5554b)) {
                            f5554b = C1189g.m19418b(f5554b);
                        }
                    }
                    str = "CheckManifestHelper";
                    sb = new StringBuilder();
                    sb.append("manifest:channel - ");
                    sb.append(f5554b);
                }
                C1037c.m20342d(str, sb.toString());
            } catch (Throwable unused) {
            }
        }
        return f5554b;
    }

    /* renamed from: d */
    public static Pair<String, Integer> m20413d(Context context) {
        if (f5556d == null) {
            try {
                PackageInfo packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 0);
                String str = packageInfo.versionName;
                if (str != null && str.length() > 30) {
                    str = str.substring(0, 30);
                }
                f5556d = new Pair<>(str, Integer.valueOf(packageInfo.versionCode));
            } catch (Throwable unused) {
                C1037c.m20342d("CheckManifestHelper", "NO versionCode or versionName defined in manifest.");
            }
        }
        return f5556d;
    }

    /* renamed from: e */
    public static boolean m20412e(Context context) {
        String str;
        String a = m20418a(context);
        if (TextUtils.isEmpty(a)) {
            C1037c.m20334j("CheckManifestHelper", "errorcode:10001,metadata: JCore appKey - not defined in manifest");
            str = " 未在manifest中配置AppKey";
        } else if (a.length() == 24) {
            return true;
        } else {
            C1037c.m20334j("CheckManifestHelper", "errorcode:1008,Invalid appKey : " + a + ", Please get your Appkey from JIGUANG web console!");
            str = " AppKey:" + a + " 是无效的AppKey,请确认与JIGUANG web端的AppKey一致";
        }
        C1180a.m19500a(context, str, -1);
        return false;
    }

    /* renamed from: f */
    public static boolean m20411f(Context context) {
        String str;
        String str2;
        m20414c(context);
        if (C1029c.m20392a().m20389c() || C1029c.m20392a().m20390b()) {
            String str3 = context.getPackageName() + C0909a.f5191a;
            if (!C1180a.m19475i(context, str3)) {
                str = "CheckManifestHelper";
                str2 = "The permission should be defined - " + str3;
                C1037c.m20334j(str, str2);
                return false;
            }
            f5557e.add(str3);
        }
        Iterator<String> it2 = f5557e.iterator();
        while (it2.hasNext()) {
            String next = it2.next();
            if (!C1180a.m19487c(context, next)) {
                str = "CheckManifestHelper";
                str2 = "The permissoin is required - " + next;
                C1037c.m20334j(str, str2);
                return false;
            }
        }
        Iterator<String> it3 = f5558f.iterator();
        while (it3.hasNext()) {
            String next2 = it3.next();
            if (!C1180a.m19475i(context, next2)) {
                C1037c.m20337g("CheckManifestHelper", "We recommend you add the permission - " + next2);
            }
        }
        Iterator<String> it4 = f5559g.iterator();
        while (it4.hasNext()) {
            String next3 = it4.next();
            if (!C1180a.m19475i(context, next3)) {
                C1037c.m20337g("CheckManifestHelper", "We recommend you add the permission - " + next3 + ", otherwise you can not locate the devices.");
            }
        }
        return true;
    }
}
