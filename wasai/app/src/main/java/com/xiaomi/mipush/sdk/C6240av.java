package com.xiaomi.mipush.sdk;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.text.TextUtils;
import cn.jpush.android.api.JThirdPlatFormInterface;
import com.xiaomi.p446a.p447a.p448a.AbstractC6188c;
import com.xiaomi.push.C6302ai;
import com.xiaomi.push.C6620r;
import com.xiaomi.push.service.C6665aq;
import java.util.HashMap;

/* renamed from: com.xiaomi.mipush.sdk.av */
/* loaded from: classes2.dex */
public class C6240av {

    /* renamed from: a */
    private static HashMap<String, String> f23876a = new HashMap<>();

    /* renamed from: a */
    protected static synchronized String m2915a(Context context, String str) {
        String str2;
        synchronized (C6240av.class) {
            str2 = f23876a.get(str);
            if (TextUtils.isEmpty(str2)) {
                str2 = "";
            }
        }
        return str2;
    }

    /* renamed from: a */
    public static String m2914a(EnumC6236ar arVar) {
        switch (C6242ax.f23880a[arVar.ordinal()]) {
            case 1:
                return "hms_push_token";
            case 2:
                return "fcm_push_token";
            case 3:
                return "cos_push_token";
            case 4:
                return "ftos_push_token";
            default:
                return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m2918a(Context context) {
        boolean z = false;
        SharedPreferences sharedPreferences = context.getSharedPreferences("mipush_extra", 0);
        String a = m2914a(EnumC6236ar.ASSEMBLE_PUSH_HUAWEI);
        String a2 = m2914a(EnumC6236ar.ASSEMBLE_PUSH_FCM);
        if (!TextUtils.isEmpty(sharedPreferences.getString(a, "")) && TextUtils.isEmpty(sharedPreferences.getString(a2, ""))) {
            z = true;
        }
        if (z) {
            C6222af.m3023a(context).m3024a(2, a);
        }
    }

    /* renamed from: a */
    public static void m2916a(Context context, EnumC6236ar arVar, String str) {
        C6302ai.m2687a(context).m2678a(new RunnableC6241aw(str, context, arVar));
    }

    /* renamed from: a */
    public static boolean m2917a(Context context, EnumC6236ar arVar) {
        if (C6243ay.m2906b(arVar) != null) {
            return C6665aq.m676a(context).m677a(C6243ay.m2906b(arVar).m1596a(), true);
        }
        return false;
    }

    /* renamed from: b */
    public static HashMap<String, String> m2912b(Context context, EnumC6236ar arVar) {
        StringBuilder sb;
        EnumC6291y yVar;
        HashMap<String, String> hashMap = new HashMap<>();
        String a = m2914a(arVar);
        if (TextUtils.isEmpty(a)) {
            return hashMap;
        }
        String str = null;
        ApplicationInfo applicationInfo = null;
        switch (C6242ax.f23880a[arVar.ordinal()]) {
            case 1:
                try {
                    applicationInfo = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128);
                } catch (Exception e) {
                    AbstractC6188c.m3163d(e.toString());
                }
                int i = -1;
                if (applicationInfo != null) {
                    i = applicationInfo.metaData.getInt("com.huawei.hms.client.appid");
                }
                str = "brand:" + C6247ba.m2900a(context).name() + "~" + JThirdPlatFormInterface.KEY_TOKEN + ":" + m2915a(context, a) + "~package_name:" + context.getPackageName() + "~app_id:" + i;
                break;
            case 2:
                sb = new StringBuilder();
                sb.append("brand:");
                yVar = EnumC6291y.FCM;
                sb.append(yVar.name());
                sb.append("~");
                sb.append(JThirdPlatFormInterface.KEY_TOKEN);
                sb.append(":");
                sb.append(m2915a(context, a));
                sb.append("~");
                sb.append("package_name");
                sb.append(":");
                sb.append(context.getPackageName());
                str = sb.toString();
                break;
            case 3:
                sb = new StringBuilder();
                sb.append("brand:");
                yVar = EnumC6291y.OPPO;
                sb.append(yVar.name());
                sb.append("~");
                sb.append(JThirdPlatFormInterface.KEY_TOKEN);
                sb.append(":");
                sb.append(m2915a(context, a));
                sb.append("~");
                sb.append("package_name");
                sb.append(":");
                sb.append(context.getPackageName());
                str = sb.toString();
                break;
            case 4:
                sb = new StringBuilder();
                sb.append("brand:");
                yVar = EnumC6291y.VIVO;
                sb.append(yVar.name());
                sb.append("~");
                sb.append(JThirdPlatFormInterface.KEY_TOKEN);
                sb.append(":");
                sb.append(m2915a(context, a));
                sb.append("~");
                sb.append("package_name");
                sb.append(":");
                sb.append(context.getPackageName());
                str = sb.toString();
                break;
        }
        hashMap.put("RegInfo", str);
        return hashMap;
    }

    /* renamed from: b */
    public static void m2913b(Context context) {
        C6237as.m2930a(context).mo2931a();
    }

    /* renamed from: c */
    public static void m2910c(Context context) {
        C6237as.m2930a(context).mo2924b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public static synchronized void m2909c(Context context, EnumC6236ar arVar, String str) {
        synchronized (C6240av.class) {
            String a = m2914a(arVar);
            if (TextUtils.isEmpty(a)) {
                AbstractC6188c.m3173a("ASSEMBLE_PUSH : can not find the key of token used in sp file");
                return;
            }
            C6620r.m912a(context.getSharedPreferences("mipush_extra", 0).edit().putString(a, str));
            AbstractC6188c.m3173a("ASSEMBLE_PUSH : update sp file success!  " + str);
        }
    }
}
