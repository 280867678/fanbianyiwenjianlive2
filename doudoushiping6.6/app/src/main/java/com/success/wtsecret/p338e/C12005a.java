package com.success.wtsecret.p338e;

import android.content.Context;
import android.content.SharedPreferences;
import com.success.wtsecret.wtsecret.C12034g;

/* renamed from: com.success.wtsecret.e.a */
/* loaded from: classes3.dex */
public class C12005a {

    /* renamed from: a */
    private static final String f40770a = "LYWGdgDW";

    /* renamed from: b */
    private static final String f40771b = "KHkLqOlSW";

    /* renamed from: c */
    private static final String f40772c = "LDWHkLdwHhw";

    /* renamed from: a */
    private static SharedPreferences m31819a(Context context) {
        return context.getSharedPreferences(f40770a, 0);
    }

    /* renamed from: a */
    public static void m31818a(String str) {
        SharedPreferences.Editor edit = m31819a(C12034g.m31585a().m31575j()).edit();
        edit.putString(f40771b, str);
        edit.apply();
    }

    /* renamed from: a */
    public static String m31820a() {
        return m31819a(C12034g.m31585a().m31575j()).getString(f40771b, "");
    }

    /* renamed from: b */
    public static String m31817b() {
        return m31819a(C12034g.m31585a().m31575j()).getString(f40772c, "");
    }

    /* renamed from: b */
    public static void m31816b(String str) {
        SharedPreferences.Editor edit = m31819a(C12034g.m31585a().m31575j()).edit();
        edit.putString(f40772c, str);
        edit.apply();
    }
}
