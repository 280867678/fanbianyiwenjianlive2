package com.tencent.wxop.stat.common;

import android.content.Context;
import android.os.Build;
import android.provider.Settings;
import java.lang.reflect.Method;

/* renamed from: com.tencent.wxop.stat.common.g */
/* loaded from: classes5.dex */
public class C13399g {

    /* renamed from: c */
    private static volatile C13399g f46879c;

    /* renamed from: a */
    private int f46880a = 10;

    /* renamed from: b */
    private int f46881b;

    /* renamed from: d */
    private Context f46882d;

    /* renamed from: e */
    private boolean f46883e;

    private C13399g(Context context) {
        this.f46881b = 0;
        this.f46882d = null;
        this.f46883e = false;
        this.f46882d = context.getApplicationContext();
        try {
            this.f46883e = C13410r.m26197a(this.f46882d, "android.permission.WRITE_SETTINGS");
            if (this.f46883e && Build.VERSION.SDK_INT >= 23) {
                Method declaredMethod = Settings.System.class.getDeclaredMethod("canWrite", Context.class);
                declaredMethod.setAccessible(true);
                this.f46883e = ((Boolean) declaredMethod.invoke(null, this.f46882d)).booleanValue();
            }
        } catch (Throwable th) {
            int i = this.f46881b;
            this.f46881b = i + 1;
            if (i < this.f46880a) {
                th.printStackTrace();
            }
        }
    }

    /* renamed from: a */
    public static C13399g m26267a(Context context) {
        if (f46879c == null) {
            synchronized (C13399g.class) {
                if (f46879c == null) {
                    f46879c = new C13399g(context);
                }
            }
        }
        return f46879c;
    }

    /* renamed from: a */
    public String m26266a(String str) {
        try {
            return Settings.System.getString(this.f46882d.getContentResolver(), str);
        } catch (Throwable th) {
            int i = this.f46881b;
            this.f46881b = i + 1;
            if (i >= this.f46880a) {
                return null;
            }
            th.printStackTrace();
            return null;
        }
    }

    /* renamed from: a */
    public boolean m26265a(String str, String str2) {
        if (!this.f46883e) {
            return false;
        }
        try {
            return Settings.System.putString(this.f46882d.getContentResolver(), str, str2);
        } catch (Throwable th) {
            int i = this.f46881b;
            this.f46881b = i + 1;
            if (i >= this.f46880a) {
                return false;
            }
            th.printStackTrace();
            return false;
        }
    }
}
