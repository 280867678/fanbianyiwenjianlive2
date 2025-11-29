package cn.jiguang.p108bn;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import android.util.Base64;
import cn.jiguang.p097bc.C1037c;
import cn.jiguang.p113d.C1170a;
import cn.jiguang.p116f.C1180a;
import cn.jiguang.p116f.C1184c;
import cn.jiguang.p116f.C1189g;
import cn.jiguang.p117g.C1192a;
import cn.jiguang.p117g.C1193b;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.UUID;

/* renamed from: cn.jiguang.bn.d */
/* loaded from: classes.dex */
public class C1133d {

    /* renamed from: a */
    private static List<String> f5961a = new ArrayList();

    static {
        f5961a.add("358673013795895");
        f5961a.add("004999010640000");
        f5961a.add("00000000000000");
        f5961a.add("000000000000000");
    }

    /* renamed from: a */
    private static String m19809a() {
        String b = C1180a.m19496b();
        if (b == null) {
            return null;
        }
        return b + ".push_udid";
    }

    /* renamed from: a */
    public static String m19808a(Context context) {
        String str = (String) C1193b.m19325a(context, C1192a.m19384G());
        if (!TextUtils.isEmpty(str)) {
            str = new String(Base64.decode(str, 2));
        }
        if (m19807a(str)) {
            return str;
        }
        String b = m19806b(context);
        if (!TextUtils.isEmpty(b)) {
            C1193b.m19321a(context, C1192a.m19384G().m19365a((C1192a<String>) Base64.encodeToString(b.getBytes(), 2)));
        }
        return b;
    }

    /* renamed from: a */
    private static boolean m19807a(String str) {
        if (!C1189g.m19411h(str) || str.length() < 10) {
            return false;
        }
        for (String str2 : f5961a) {
            if (str.startsWith(str2)) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: b */
    private static String m19806b(Context context) {
        try {
            String str = C1130a.m19827a(context).f5952p;
            if (m19807a(str)) {
                return str;
            }
            String str2 = C1130a.m19827a(context).f5945i;
            if (m19807a(str2) && !"9774d56d682e549c".equals(str2.toLowerCase(Locale.getDefault()))) {
                return str2;
            }
            String c = m19805c(context);
            return m19807a(c) ? c : "";
        } catch (Exception e) {
            C1037c.m20343c("UDIDUtils", "", e);
            String d = m19804d(context);
            return m19807a(d) ? d : "";
        }
    }

    /* renamed from: c */
    private static String m19805c(Context context) {
        String str = "";
        if (C1170a.m19581l(context)) {
            str = C1180a.m19474j(context);
        }
        if (m19807a(str)) {
            return str;
        }
        String d = m19804d(context);
        return d == null ? " " : d;
    }

    /* renamed from: d */
    private static String m19804d(Context context) {
        C1037c.m20344c("UDIDUtils", "Action:getSavedUuid");
        String str = (String) C1193b.m19318b(context, C1192a.m19369V());
        if (!C1189g.m19424a(str)) {
            return str;
        }
        if (!C1180a.m19506a()) {
            return m19802f(context);
        }
        String str2 = (String) C1193b.m19325a(context, C1192a.m19383H());
        return TextUtils.isEmpty(str2) ? (Build.VERSION.SDK_INT >= 23 && (!C1180a.m19487c(context, "android.permission.WRITE_EXTERNAL_STORAGE") || !C1180a.m19487c(context, "android.permission.READ_EXTERNAL_STORAGE"))) ? m19802f(context) : m19803e(context) : str2;
    }

    /* renamed from: e */
    private static String m19803e(Context context) {
        String a = m19809a();
        File file = !C1189g.m19424a(a) ? new File(a) : null;
        String d = C1184c.m19447d(file);
        if (!TextUtils.isEmpty(d)) {
            C1193b.m19321a(context, C1192a.m19383H().m19365a((C1192a<String>) d));
            C1037c.m20340e("UDIDUtils", "Got sdcard file saved udid - " + d);
            return d;
        }
        String k = C1189g.m19408k(UUID.nameUUIDFromBytes((System.currentTimeMillis() + "").getBytes()).toString());
        C1193b.m19321a(context, C1192a.m19383H().m19365a((C1192a<String>) k));
        C1184c.m19450b(file, k);
        return k;
    }

    /* renamed from: f */
    private static String m19802f(Context context) {
        C1192a<String> V = C1192a.m19369V();
        String str = (String) C1193b.m19318b(context, V);
        if (str != null) {
            return str;
        }
        String uuid = UUID.randomUUID().toString();
        C1193b.m19321a(context, V.m19365a((C1192a<String>) uuid));
        return uuid;
    }
}
