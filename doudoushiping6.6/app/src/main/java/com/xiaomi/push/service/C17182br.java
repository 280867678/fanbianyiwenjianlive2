package com.xiaomi.push.service;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.xiaomi.mipush.sdk.C16737c;
import com.xiaomi.push.C16800as;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.xiaomi.push.service.br */
/* loaded from: classes5.dex */
public class C17182br {

    /* renamed from: a */
    private static C17182br f54716a;

    /* renamed from: b */
    private Context f54717b;

    /* renamed from: c */
    private List<String> f54718c = new ArrayList();

    /* renamed from: d */
    private final List<String> f54719d = new ArrayList();

    /* renamed from: e */
    private final List<String> f54720e = new ArrayList();

    private C17182br(Context context) {
        String[] split;
        String[] split2;
        String[] split3;
        this.f54717b = context.getApplicationContext();
        if (this.f54717b == null) {
            this.f54717b = context;
        }
        SharedPreferences sharedPreferences = this.f54717b.getSharedPreferences("mipush_app_info", 0);
        for (String str : sharedPreferences.getString("unregistered_pkg_names", "").split(C16737c.f52602r)) {
            if (TextUtils.isEmpty(str)) {
                this.f54718c.add(str);
            }
        }
        for (String str2 : sharedPreferences.getString("disable_push_pkg_names", "").split(C16737c.f52602r)) {
            if (!TextUtils.isEmpty(str2)) {
                this.f54719d.add(str2);
            }
        }
        for (String str3 : sharedPreferences.getString("disable_push_pkg_names_cache", "").split(C16737c.f52602r)) {
            if (!TextUtils.isEmpty(str3)) {
                this.f54720e.add(str3);
            }
        }
    }

    /* renamed from: a */
    public static C17182br m19295a(Context context) {
        if (f54716a == null) {
            f54716a = new C17182br(context);
        }
        return f54716a;
    }

    /* renamed from: a */
    public boolean m19294a(String str) {
        boolean contains;
        synchronized (this.f54718c) {
            contains = this.f54718c.contains(str);
        }
        return contains;
    }

    /* renamed from: b */
    public boolean m19293b(String str) {
        boolean contains;
        synchronized (this.f54719d) {
            contains = this.f54719d.contains(str);
        }
        return contains;
    }

    /* renamed from: c */
    public boolean m19292c(String str) {
        boolean contains;
        synchronized (this.f54720e) {
            contains = this.f54720e.contains(str);
        }
        return contains;
    }

    /* renamed from: d */
    public void m19291d(String str) {
        synchronized (this.f54718c) {
            if (!this.f54718c.contains(str)) {
                this.f54718c.add(str);
                this.f54717b.getSharedPreferences("mipush_app_info", 0).edit().putString("unregistered_pkg_names", C16800as.m21352a(this.f54718c, C16737c.f52602r)).commit();
            }
        }
    }

    /* renamed from: e */
    public void m19290e(String str) {
        synchronized (this.f54719d) {
            if (!this.f54719d.contains(str)) {
                this.f54719d.add(str);
                this.f54717b.getSharedPreferences("mipush_app_info", 0).edit().putString("disable_push_pkg_names", C16800as.m21352a(this.f54719d, C16737c.f52602r)).commit();
            }
        }
    }

    /* renamed from: f */
    public void m19289f(String str) {
        synchronized (this.f54720e) {
            if (!this.f54720e.contains(str)) {
                this.f54720e.add(str);
                this.f54717b.getSharedPreferences("mipush_app_info", 0).edit().putString("disable_push_pkg_names_cache", C16800as.m21352a(this.f54720e, C16737c.f52602r)).commit();
            }
        }
    }

    /* renamed from: g */
    public void m19288g(String str) {
        synchronized (this.f54718c) {
            if (this.f54718c.contains(str)) {
                this.f54718c.remove(str);
                this.f54717b.getSharedPreferences("mipush_app_info", 0).edit().putString("unregistered_pkg_names", C16800as.m21352a(this.f54718c, C16737c.f52602r)).commit();
            }
        }
    }

    /* renamed from: h */
    public void m19287h(String str) {
        synchronized (this.f54719d) {
            if (this.f54719d.contains(str)) {
                this.f54719d.remove(str);
                this.f54717b.getSharedPreferences("mipush_app_info", 0).edit().putString("disable_push_pkg_names", C16800as.m21352a(this.f54719d, C16737c.f52602r)).commit();
            }
        }
    }

    /* renamed from: i */
    public void m19286i(String str) {
        synchronized (this.f54720e) {
            if (this.f54720e.contains(str)) {
                this.f54720e.remove(str);
                this.f54717b.getSharedPreferences("mipush_app_info", 0).edit().putString("disable_push_pkg_names_cache", C16800as.m21352a(this.f54720e, C16737c.f52602r)).commit();
            }
        }
    }
}
