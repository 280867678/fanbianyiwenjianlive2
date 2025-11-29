package com.huawei.hms.framework.network.grs.p322a;

import android.content.Context;
import android.content.pm.PackageManager;
import com.huawei.hms.framework.common.Logger;
import com.huawei.hms.framework.common.PLSharedPreferences;
import java.util.Map;

/* renamed from: com.huawei.hms.framework.network.grs.a.c */
/* loaded from: classes.dex */
public class C3282c {

    /* renamed from: a */
    private static final String f15667a = "c";

    /* renamed from: b */
    private PLSharedPreferences f15668b;

    public C3282c() {
        this.f15668b = null;
    }

    public C3282c(Context context) {
        this.f15668b = null;
        String packageName = context.getPackageName();
        Logger.m8960d(f15667a, "get pkgname from context is{%s}", packageName);
        this.f15668b = new PLSharedPreferences(context, "share_pre_grs_conf_" + packageName);
        m8926a(context);
    }

    /* renamed from: a */
    private void m8926a(Context context) {
        try {
            String l = Long.toString(context.getPackageManager().getPackageInfo(context.getPackageName(), 16384).versionCode);
            String a = m8924a("version", "");
            if (!l.equals(a)) {
                Logger.m8955i(f15667a, "app version changed! old version{%s} and new version{%s}", a, l);
                m8923b();
                m8922b("version", l);
            }
        } catch (PackageManager.NameNotFoundException unused) {
            Logger.m8952w(f15667a, "get app version failed and catch NameNotFoundException");
        }
    }

    /* renamed from: a */
    public String m8927a() {
        return m8924a("cp", "");
    }

    /* renamed from: a */
    public String m8924a(String str, String str2) {
        return this.f15668b.getString(str, str2);
    }

    /* renamed from: a */
    public void m8925a(String str) {
        this.f15668b.remove(str);
    }

    /* renamed from: b */
    public void m8923b() {
        this.f15668b.clear();
    }

    /* renamed from: b */
    public void m8922b(String str, String str2) {
        this.f15668b.putString(str, str2);
    }

    /* renamed from: c */
    public Map<String, ?> m8921c() {
        return this.f15668b.getAll();
    }
}
