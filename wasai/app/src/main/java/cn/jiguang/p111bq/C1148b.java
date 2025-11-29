package cn.jiguang.p111bq;

import android.content.Context;
import android.os.Build;
import android.provider.Settings;
import android.text.TextUtils;
import cn.jiguang.internal.JConstants;
import cn.jiguang.p097bc.C1037c;
import cn.jiguang.p116f.C1180a;
import cn.jiguang.p116f.C1184c;
import cn.jiguang.p116f.C1189g;
import cn.jiguang.p117g.C1192a;
import cn.jiguang.p117g.C1193b;
import com.tencent.qcloud.core.util.IOUtils;
import java.io.File;
import java.util.UUID;

/* renamed from: cn.jiguang.bq.b */
/* loaded from: classes.dex */
public class C1148b {

    /* renamed from: a */
    public static int f5993a = 1;

    /* renamed from: a */
    public static String m19761a(Context context) {
        String str = (String) C1193b.m19325a(context, C1192a.m19366a());
        if (C1189g.m19411h(str)) {
            f5993a = 3;
            return str;
        }
        String b = m19758b(context, str);
        if (C1189g.m19411h(b)) {
            f5993a = 1;
            m19756d(context, b);
            C1193b.m19321a(context, C1192a.m19366a().m19365a((C1192a<String>) b));
            return b;
        }
        String b2 = m19759b(context);
        if (C1189g.m19411h(b2)) {
            f5993a = 2;
            m19757c(context, b2);
            C1193b.m19321a(context, C1192a.m19366a().m19365a((C1192a<String>) b2));
            return b2;
        }
        String str2 = "";
        if (Build.VERSION.SDK_INT < 23) {
            str2 = C1180a.m19483e(context, b2);
        }
        String i = C1180a.m19476i(context);
        String g = C1180a.m19479g(context, "");
        String uuid = UUID.randomUUID().toString();
        String d = C1189g.m19415d(str2 + i + g + uuid);
        if (TextUtils.isEmpty(d)) {
            d = uuid;
        }
        C1193b.m19321a(context, C1192a.m19366a().m19365a((C1192a<String>) d));
        f5993a = 0;
        m19757c(context, d);
        m19756d(context, d);
        return d;
    }

    /* renamed from: a */
    public static void m19760a(Context context, String str) {
        if (!TextUtils.isEmpty(str)) {
            m19757c(context, str);
            m19756d(context, str);
            C1193b.m19321a(context, C1192a.m19366a().m19365a((C1192a<String>) str));
        }
    }

    /* renamed from: b */
    private static String m19759b(Context context) {
        if (!JConstants.isAndroidQ(context, true, "do not get deviceId from SD") && C1180a.m19487c(context, "android.permission.READ_EXTERNAL_STORAGE")) {
            String b = C1180a.m19496b();
            if (!TextUtils.isEmpty(b)) {
                String d = C1184c.m19447d(new File(b + ".push_deviceid"));
                if (d != null) {
                    int indexOf = d.indexOf(IOUtils.LINE_SEPARATOR_UNIX);
                    return indexOf < 0 ? d.trim() : d.substring(0, indexOf).trim();
                }
            } else {
                C1037c.m20335i("DeviceIdUtils", "can't get sdcard data path");
            }
        }
        return null;
    }

    /* renamed from: b */
    private static String m19758b(Context context, String str) {
        if (!C1180a.m19487c(context, "android.permission.WRITE_SETTINGS")) {
            return str;
        }
        try {
            return Settings.System.getString(context.getContentResolver(), "dig");
        } catch (Throwable unused) {
            C1037c.m20335i("DeviceIdUtils", "Can not read from settings");
            return str;
        }
    }

    /* renamed from: c */
    private static String m19757c(Context context, String str) {
        if (!C1180a.m19487c(context, "android.permission.WRITE_SETTINGS")) {
            return null;
        }
        try {
            if (Settings.System.putString(context.getContentResolver(), "dig", str)) {
                return str;
            }
            return null;
        } catch (Throwable unused) {
            C1037c.m20335i("DeviceIdUtils", "Can not write settings");
            return null;
        }
    }

    /* renamed from: d */
    private static String m19756d(Context context, String str) {
        if (JConstants.isAndroidQ(context, true, "not write deviceId to SD")) {
            return str;
        }
        if (!C1180a.m19487c(context, "android.permission.WRITE_EXTERNAL_STORAGE")) {
            return null;
        }
        try {
            String b = C1180a.m19496b();
            if (!TextUtils.isEmpty(b)) {
                C1184c.m19450b(new File(b + ".push_deviceid"), str);
                return str;
            }
            C1037c.m20335i("DeviceIdUtils", "can't get sdcard data path");
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }
}
