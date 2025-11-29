package com.xiaomi.push.service;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.p117c.p118a.p119a.C3858bk;
import com.umeng.commonsdk.proguard.C16041ao;
import com.xiaomi.p442a.p443a.p444a.AbstractC16662c;
import com.xiaomi.push.C16915e;
import com.xiaomi.push.C16938eq;
import com.xiaomi.push.C17000go;
import com.xiaomi.push.EnumC17092o;

/* renamed from: com.xiaomi.push.service.bq */
/* loaded from: classes5.dex */
public class C17180bq {

    /* renamed from: a */
    private static C17179bp f54714a;

    /* renamed from: b */
    private static AbstractC17181a f54715b;

    /* renamed from: com.xiaomi.push.service.bq$a */
    /* loaded from: classes5.dex */
    public interface AbstractC17181a {
        /* renamed from: a */
        void mo19296a();
    }

    /* renamed from: a */
    public static synchronized C17179bp m19303a(Context context) {
        synchronized (C17180bq.class) {
            if (f54714a != null) {
                return f54714a;
            }
            SharedPreferences sharedPreferences = context.getSharedPreferences("mipush_account", 0);
            String string = sharedPreferences.getString(C3858bk.f11338b, null);
            String string2 = sharedPreferences.getString("token", null);
            String string3 = sharedPreferences.getString("security", null);
            String string4 = sharedPreferences.getString("app_id", null);
            String string5 = sharedPreferences.getString("app_token", null);
            String string6 = sharedPreferences.getString("package_name", null);
            String string7 = sharedPreferences.getString(C16041ao.f49822B, null);
            int i = sharedPreferences.getInt("env_type", 1);
            if (!TextUtils.isEmpty(string7) && C17000go.m20372a(string7)) {
                string7 = C17000go.m20351k(context);
                sharedPreferences.edit().putString(C16041ao.f49822B, string7).commit();
            }
            if (TextUtils.isEmpty(string) || TextUtils.isEmpty(string2) || TextUtils.isEmpty(string3)) {
                return null;
            }
            String k = C17000go.m20351k(context);
            if (!"com.xiaomi.xmsf".equals(context.getPackageName()) && !TextUtils.isEmpty(k) && !TextUtils.isEmpty(string7) && !string7.equals(k)) {
                AbstractC16662c.m22023a("read_phone_state permission changes.");
            }
            f54714a = new C17179bp(string, string2, string3, string4, string5, string6, i);
            return f54714a;
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(29:69|4|(2:8|(26:10|12|(1:14)|15|(1:17)|18|(1:20)|21|(1:23)|24|(1:26)|27|70|28|31|(1:33)(1:34)|35|(6:37|(1:39)|40|(1:44)|45|(1:47))|48|(1:50)|51|(1:53)|54|(2:56|(5:58|(1:60)|61|62|63)(1:64))|65|66))|11|12|(0)|15|(0)|18|(0)|21|(0)|24|(0)|27|70|28|31|(0)(0)|35|(0)|48|(0)|51|(0)|54|(0)|65|66) */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x00bc, code lost:
        r10 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00bd, code lost:
        com.xiaomi.p442a.p443a.p444a.AbstractC16662c.m22020a(r10);
        r10 = null;
     */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0078 A[Catch: all -> 0x0232, TryCatch #0 {, blocks: (B:4:0x0003, B:6:0x003b, B:8:0x0045, B:10:0x005b, B:12:0x0067, B:14:0x0078, B:15:0x007d, B:17:0x0087, B:18:0x008c, B:21:0x0094, B:24:0x009d, B:27:0x00a6, B:28:0x00b1, B:30:0x00bd, B:33:0x00c5, B:35:0x00ce, B:37:0x00f5, B:39:0x0101, B:40:0x0114, B:42:0x011e, B:44:0x0124, B:45:0x0138, B:47:0x013e, B:48:0x0143, B:50:0x0166, B:51:0x016f, B:53:0x01a5, B:54:0x01a9, B:56:0x01af, B:58:0x01bc, B:60:0x01da, B:61:0x01f0, B:64:0x021e), top: B:69:0x0003, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0087 A[Catch: all -> 0x0232, TryCatch #0 {, blocks: (B:4:0x0003, B:6:0x003b, B:8:0x0045, B:10:0x005b, B:12:0x0067, B:14:0x0078, B:15:0x007d, B:17:0x0087, B:18:0x008c, B:21:0x0094, B:24:0x009d, B:27:0x00a6, B:28:0x00b1, B:30:0x00bd, B:33:0x00c5, B:35:0x00ce, B:37:0x00f5, B:39:0x0101, B:40:0x0114, B:42:0x011e, B:44:0x0124, B:45:0x0138, B:47:0x013e, B:48:0x0143, B:50:0x0166, B:51:0x016f, B:53:0x01a5, B:54:0x01a9, B:56:0x01af, B:58:0x01bc, B:60:0x01da, B:61:0x01f0, B:64:0x021e), top: B:69:0x0003, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00c5 A[Catch: all -> 0x0232, TryCatch #0 {, blocks: (B:4:0x0003, B:6:0x003b, B:8:0x0045, B:10:0x005b, B:12:0x0067, B:14:0x0078, B:15:0x007d, B:17:0x0087, B:18:0x008c, B:21:0x0094, B:24:0x009d, B:27:0x00a6, B:28:0x00b1, B:30:0x00bd, B:33:0x00c5, B:35:0x00ce, B:37:0x00f5, B:39:0x0101, B:40:0x0114, B:42:0x011e, B:44:0x0124, B:45:0x0138, B:47:0x013e, B:48:0x0143, B:50:0x0166, B:51:0x016f, B:53:0x01a5, B:54:0x01a9, B:56:0x01af, B:58:0x01bc, B:60:0x01da, B:61:0x01f0, B:64:0x021e), top: B:69:0x0003, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00f5 A[Catch: all -> 0x0232, TryCatch #0 {, blocks: (B:4:0x0003, B:6:0x003b, B:8:0x0045, B:10:0x005b, B:12:0x0067, B:14:0x0078, B:15:0x007d, B:17:0x0087, B:18:0x008c, B:21:0x0094, B:24:0x009d, B:27:0x00a6, B:28:0x00b1, B:30:0x00bd, B:33:0x00c5, B:35:0x00ce, B:37:0x00f5, B:39:0x0101, B:40:0x0114, B:42:0x011e, B:44:0x0124, B:45:0x0138, B:47:0x013e, B:48:0x0143, B:50:0x0166, B:51:0x016f, B:53:0x01a5, B:54:0x01a9, B:56:0x01af, B:58:0x01bc, B:60:0x01da, B:61:0x01f0, B:64:0x021e), top: B:69:0x0003, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0166 A[Catch: all -> 0x0232, TryCatch #0 {, blocks: (B:4:0x0003, B:6:0x003b, B:8:0x0045, B:10:0x005b, B:12:0x0067, B:14:0x0078, B:15:0x007d, B:17:0x0087, B:18:0x008c, B:21:0x0094, B:24:0x009d, B:27:0x00a6, B:28:0x00b1, B:30:0x00bd, B:33:0x00c5, B:35:0x00ce, B:37:0x00f5, B:39:0x0101, B:40:0x0114, B:42:0x011e, B:44:0x0124, B:45:0x0138, B:47:0x013e, B:48:0x0143, B:50:0x0166, B:51:0x016f, B:53:0x01a5, B:54:0x01a9, B:56:0x01af, B:58:0x01bc, B:60:0x01da, B:61:0x01f0, B:64:0x021e), top: B:69:0x0003, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x01a5 A[Catch: all -> 0x0232, TryCatch #0 {, blocks: (B:4:0x0003, B:6:0x003b, B:8:0x0045, B:10:0x005b, B:12:0x0067, B:14:0x0078, B:15:0x007d, B:17:0x0087, B:18:0x008c, B:21:0x0094, B:24:0x009d, B:27:0x00a6, B:28:0x00b1, B:30:0x00bd, B:33:0x00c5, B:35:0x00ce, B:37:0x00f5, B:39:0x0101, B:40:0x0114, B:42:0x011e, B:44:0x0124, B:45:0x0138, B:47:0x013e, B:48:0x0143, B:50:0x0166, B:51:0x016f, B:53:0x01a5, B:54:0x01a9, B:56:0x01af, B:58:0x01bc, B:60:0x01da, B:61:0x01f0, B:64:0x021e), top: B:69:0x0003, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x01af A[Catch: all -> 0x0232, TryCatch #0 {, blocks: (B:4:0x0003, B:6:0x003b, B:8:0x0045, B:10:0x005b, B:12:0x0067, B:14:0x0078, B:15:0x007d, B:17:0x0087, B:18:0x008c, B:21:0x0094, B:24:0x009d, B:27:0x00a6, B:28:0x00b1, B:30:0x00bd, B:33:0x00c5, B:35:0x00ce, B:37:0x00f5, B:39:0x0101, B:40:0x0114, B:42:0x011e, B:44:0x0124, B:45:0x0138, B:47:0x013e, B:48:0x0143, B:50:0x0166, B:51:0x016f, B:53:0x01a5, B:54:0x01a9, B:56:0x01af, B:58:0x01bc, B:60:0x01da, B:61:0x01f0, B:64:0x021e), top: B:69:0x0003, inners: #1 }] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static synchronized com.xiaomi.push.service.C17179bp m19301a(android.content.Context r9, java.lang.String r10, java.lang.String r11, java.lang.String r12) {
        /*
            Method dump skipped, instructions count: 565
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xiaomi.push.service.C17180bq.m19301a(android.content.Context, java.lang.String, java.lang.String, java.lang.String):com.xiaomi.push.service.bp");
    }

    /* renamed from: a */
    public static void m19304a() {
        AbstractC17181a aVar = f54715b;
        if (aVar != null) {
            aVar.mo19296a();
        }
    }

    /* renamed from: a */
    public static void m19302a(Context context, C17179bp bpVar) {
        SharedPreferences.Editor edit = context.getSharedPreferences("mipush_account", 0).edit();
        edit.putString(C3858bk.f11338b, bpVar.f54707a);
        edit.putString("security", bpVar.f54709c);
        edit.putString("token", bpVar.f54708b);
        edit.putString("app_id", bpVar.f54710d);
        edit.putString("package_name", bpVar.f54712f);
        edit.putString("app_token", bpVar.f54711e);
        edit.putString(C16041ao.f49822B, C17000go.m20351k(context));
        edit.putInt("env_type", bpVar.f54713g);
        edit.commit();
        m19304a();
    }

    /* renamed from: a */
    public static void m19300a(AbstractC17181a aVar) {
        f54715b = aVar;
    }

    /* renamed from: b */
    public static String m19299b(Context context) {
        StringBuilder sb;
        String str;
        String a = C17156b.m19375a(context).m19376a();
        if (C16915e.m20735b()) {
            sb = new StringBuilder();
            sb.append("http://");
            sb.append(C16938eq.f53212b);
            str = ":9085";
        } else if (EnumC17092o.China.name().equals(a)) {
            sb = new StringBuilder();
            str = "https://cn.register.xmpush.xiaomi.com";
        } else if (EnumC17092o.Global.name().equals(a)) {
            sb = new StringBuilder();
            str = "https://register.xmpush.global.xiaomi.com";
        } else if (EnumC17092o.Europe.name().equals(a)) {
            sb = new StringBuilder();
            str = "https://fr.register.xmpush.global.xiaomi.com";
        } else if (EnumC17092o.Russia.name().equals(a)) {
            sb = new StringBuilder();
            str = "https://ru.register.xmpush.global.xiaomi.com";
        } else if (EnumC17092o.India.name().equals(a)) {
            sb = new StringBuilder();
            str = "https://idmb.register.xmpush.global.xiaomi.com";
        } else {
            sb = new StringBuilder();
            sb.append("https://");
            str = C16915e.m20737a() ? "sandbox.xmpush.xiaomi.com" : "register.xmpush.xiaomi.com";
        }
        sb.append(str);
        sb.append("/pass/v2/register");
        return sb.toString();
    }

    /* renamed from: c */
    public static void m19298c(Context context) {
        context.getSharedPreferences("mipush_account", 0).edit().clear().commit();
        f54714a = null;
        m19304a();
    }

    /* renamed from: d */
    private static boolean m19297d(Context context) {
        return context.getPackageName().equals("com.xiaomi.xmsf");
    }
}
