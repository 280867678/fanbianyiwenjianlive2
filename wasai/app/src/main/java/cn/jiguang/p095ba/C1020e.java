package cn.jiguang.p095ba;

import android.content.Context;
import android.content.SharedPreferences;
import cn.jiguang.p091ax.C0995c;
import cn.jiguang.p092ay.C0997a;
import cn.jiguang.p093az.C1001b;
import cn.jiguang.p114dy.C1175c;

/* renamed from: cn.jiguang.ba.e */
/* loaded from: classes.dex */
public class C1020e {

    /* renamed from: d */
    private static SharedPreferences f5542d;

    /* renamed from: b */
    private static final String f5540b = C1025j.m20424a("LmV4dENvbmZpZw==");

    /* renamed from: c */
    private static final String f5541c = C1025j.m20424a("ZXh0LQ==");

    /* renamed from: e */
    private static final String f5543e = C1025j.m20424a("MTJlNDU2N2c5MWszNHI2Nw==");

    /* renamed from: a */
    public static final String f5539a = C1025j.m20424a("MDEwMjAzMDQwNTA2MDcwOA");

    /* renamed from: a */
    public static String m20451a(Context context, int i, String str) {
        if (f5542d == null) {
            f5542d = context.getSharedPreferences(f5540b, 0);
        }
        SharedPreferences sharedPreferences = f5542d;
        String string = sharedPreferences.getString(f5541c + str + "-" + i, "");
        StringBuilder sb = new StringBuilder();
        sb.append("g1:");
        sb.append(string);
        C1001b.m20547b("JC", sb.toString());
        if (!"".equals(string)) {
            try {
                string = new String(C1024i.m20428a(string, f5543e, f5539a));
            } catch (Exception unused) {
                C1001b.m20547b("JC", "decrypt plugin failed");
            }
        }
        C1001b.m20547b("JC", "g2:" + string);
        return string;
    }

    /* renamed from: a */
    public static void m20450a(Context context, int i, String str, String str2, boolean z) {
        int i2;
        if (z) {
            i2 = C0995c.m20580a().m20579a(context, i);
            C1175c.m19563a().m19561a(context, i, i2, C0997a.f5465j, 0, null);
        } else {
            i2 = -1;
        }
        if (f5542d == null) {
            f5542d = context.getSharedPreferences(f5540b, 0);
        }
        try {
            C1001b.m20547b("JC", "s1:" + str2);
            str2 = C1024i.m20426a(str2.getBytes(), f5543e, f5539a);
            C1001b.m20547b("JC", "s2:" + str2);
        } catch (Throwable th) {
            C1001b.m20542g("JC", "aesEncrypt error , msg :" + th.getMessage());
            if (z) {
                C1175c.m19563a().m19561a(context, i, i2, C0997a.f5465j, 2, th.getMessage());
            }
        }
        SharedPreferences.Editor edit = f5542d.edit();
        edit.putString(f5541c + str + "-" + i, str2);
        edit.commit();
        if (z) {
            C1175c.m19563a().m19561a(context, i, i2, C0997a.f5465j, 1, null);
            C1175c.m19563a().m19561a(context, i, i2, C0997a.f5461f, 1, null);
        }
    }
}
