package com.xiaomi.push.service;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.xiaomi.push.C6347bm;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.xiaomi.push.service.n */
/* loaded from: classes2.dex */
public class C6735n {

    /* renamed from: a */
    private static C6735n f26070a;

    /* renamed from: a */
    private Context f26071a;

    /* renamed from: a */
    private List<String> f26072a = new ArrayList();

    /* renamed from: b */
    private final List<String> f26073b = new ArrayList();

    /* renamed from: c */
    private final List<String> f26074c = new ArrayList();

    private C6735n(Context context) {
        String[] split;
        String[] split2;
        String[] split3;
        this.f26071a = context.getApplicationContext();
        if (this.f26071a == null) {
            this.f26071a = context;
        }
        SharedPreferences sharedPreferences = this.f26071a.getSharedPreferences("mipush_app_info", 0);
        for (String str : sharedPreferences.getString("unregistered_pkg_names", "").split(",")) {
            if (TextUtils.isEmpty(str)) {
                this.f26072a.add(str);
            }
        }
        for (String str2 : sharedPreferences.getString("disable_push_pkg_names", "").split(",")) {
            if (!TextUtils.isEmpty(str2)) {
                this.f26073b.add(str2);
            }
        }
        for (String str3 : sharedPreferences.getString("disable_push_pkg_names_cache", "").split(",")) {
            if (!TextUtils.isEmpty(str3)) {
                this.f26074c.add(str3);
            }
        }
    }

    /* renamed from: a */
    public static C6735n m479a(Context context) {
        if (f26070a == null) {
            f26070a = new C6735n(context);
        }
        return f26070a;
    }

    /* renamed from: a */
    public void m478a(String str) {
        synchronized (this.f26072a) {
            if (!this.f26072a.contains(str)) {
                this.f26072a.add(str);
                this.f26071a.getSharedPreferences("mipush_app_info", 0).edit().putString("unregistered_pkg_names", C6347bm.m2517a(this.f26072a, ",")).commit();
            }
        }
    }

    /* renamed from: a */
    public boolean m477a(String str) {
        boolean contains;
        synchronized (this.f26072a) {
            contains = this.f26072a.contains(str);
        }
        return contains;
    }

    /* renamed from: b */
    public void m476b(String str) {
        synchronized (this.f26073b) {
            if (!this.f26073b.contains(str)) {
                this.f26073b.add(str);
                this.f26071a.getSharedPreferences("mipush_app_info", 0).edit().putString("disable_push_pkg_names", C6347bm.m2517a(this.f26073b, ",")).commit();
            }
        }
    }

    /* renamed from: b */
    public boolean m475b(String str) {
        boolean contains;
        synchronized (this.f26073b) {
            contains = this.f26073b.contains(str);
        }
        return contains;
    }

    /* renamed from: c */
    public void m474c(String str) {
        synchronized (this.f26074c) {
            if (!this.f26074c.contains(str)) {
                this.f26074c.add(str);
                this.f26071a.getSharedPreferences("mipush_app_info", 0).edit().putString("disable_push_pkg_names_cache", C6347bm.m2517a(this.f26074c, ",")).commit();
            }
        }
    }

    /* renamed from: c */
    public boolean m473c(String str) {
        boolean contains;
        synchronized (this.f26074c) {
            contains = this.f26074c.contains(str);
        }
        return contains;
    }

    /* renamed from: d */
    public void m472d(String str) {
        synchronized (this.f26072a) {
            if (this.f26072a.contains(str)) {
                this.f26072a.remove(str);
                this.f26071a.getSharedPreferences("mipush_app_info", 0).edit().putString("unregistered_pkg_names", C6347bm.m2517a(this.f26072a, ",")).commit();
            }
        }
    }

    /* renamed from: e */
    public void m471e(String str) {
        synchronized (this.f26073b) {
            if (this.f26073b.contains(str)) {
                this.f26073b.remove(str);
                this.f26071a.getSharedPreferences("mipush_app_info", 0).edit().putString("disable_push_pkg_names", C6347bm.m2517a(this.f26073b, ",")).commit();
            }
        }
    }

    /* renamed from: f */
    public void m470f(String str) {
        synchronized (this.f26074c) {
            if (this.f26074c.contains(str)) {
                this.f26074c.remove(str);
                this.f26071a.getSharedPreferences("mipush_app_info", 0).edit().putString("disable_push_pkg_names_cache", C6347bm.m2517a(this.f26074c, ",")).commit();
            }
        }
    }
}
