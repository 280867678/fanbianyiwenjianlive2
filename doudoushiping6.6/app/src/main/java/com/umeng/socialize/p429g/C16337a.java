package com.umeng.socialize.p429g;

import android.content.SharedPreferences;
import android.os.Bundle;
import com.umeng.socialize.Config;
import com.umeng.socialize.p418c.C16310c;
import com.umeng.socialize.utils.C16502a;

/* renamed from: com.umeng.socialize.g.a */
/* loaded from: classes5.dex */
public class C16337a {

    /* renamed from: a */
    private static boolean f51022a;

    /* renamed from: b */
    private static boolean f51023b;

    /* renamed from: a */
    public static void m23174a() {
        if (C16502a.m22599a() != null && !f51023b) {
            SharedPreferences.Editor edit = C16502a.m22599a().getSharedPreferences(C16310c.f50887a, 0).edit();
            edit.putBoolean("share", true);
            edit.putBoolean("isjump", Config.isJumptoAppStore);
            edit.commit();
            f51023b = true;
        }
    }

    /* renamed from: b */
    public static void m23172b() {
        if (C16502a.m22599a() != null && !f51022a) {
            SharedPreferences.Editor edit = C16502a.m22599a().getSharedPreferences(C16310c.f50887a, 0).edit();
            edit.putBoolean("auth", true);
            edit.putBoolean("isjump", Config.isJumptoAppStore);
            edit.commit();
            f51023b = true;
        }
    }

    /* renamed from: c */
    public static Bundle m23171c() {
        Bundle bundle = new Bundle();
        if (C16502a.m22599a() != null) {
            SharedPreferences sharedPreferences = C16502a.m22599a().getSharedPreferences(C16310c.f50887a, 0);
            bundle.putBoolean("share", sharedPreferences.getBoolean("share", false));
            bundle.putBoolean("auth", sharedPreferences.getBoolean("auth", false));
            bundle.putBoolean("isjump", sharedPreferences.getBoolean("isjump", false));
        } else {
            bundle.putBoolean("share", false);
            bundle.putBoolean("auth", false);
            bundle.putBoolean("isjump", false);
        }
        return bundle;
    }

    /* renamed from: d */
    public static boolean m23170d() {
        if (C16502a.m22599a() != null) {
            return C16502a.m22599a().getSharedPreferences(C16310c.f50887a, 0).getBoolean(C16310c.f50889c, true);
        }
        return true;
    }

    /* renamed from: a */
    public static void m23173a(boolean z) {
        if (C16502a.m22599a() != null) {
            C16502a.m22599a().getSharedPreferences(C16310c.f50887a, 0).edit().putBoolean(C16310c.f50889c, z).apply();
        }
    }
}
