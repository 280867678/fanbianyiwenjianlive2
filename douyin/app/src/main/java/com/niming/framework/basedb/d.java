package com.niming.framework.basedb;

import android.content.Context;
import android.text.TextUtils;
import com.niming.framework.b.g;
import com.niming.framework.base_app.BaseApplication;

/* compiled from: CacheUtil.java */
/* loaded from: classes2.dex */
public final class d {

    /* renamed from: b  reason: collision with root package name */
    private static volatile d f8282b;

    /* renamed from: a  reason: collision with root package name */
    private b f8283a;

    public d(Context context) {
        this.f8283a = BaseAppDatabase.a(context).a();
    }

    public static d a() {
        if (f8282b == null) {
            synchronized (d.class) {
                if (f8282b == null) {
                    f8282b = new d(BaseApplication.a());
                }
            }
        }
        return f8282b;
    }

    private a d(String str) {
        return this.f8283a.get(str);
    }

    public boolean b(String str) {
        a d2 = d(str);
        if (d2 == null) {
            return false;
        }
        return Boolean.valueOf(d2.b()).booleanValue();
    }

    public void c(String str) {
        this.f8283a.delete(str);
    }

    public void a(String str, String str2) {
        a aVar = new a();
        aVar.a(str);
        aVar.b(str2);
        this.f8283a.a(aVar);
    }

    public void a(String str, boolean z) {
        a aVar = new a();
        aVar.a(str);
        aVar.b(z + "");
        this.f8283a.a(aVar);
    }

    public void a(String str, Object obj) {
        a aVar = new a();
        aVar.a(str);
        aVar.b(g.a(obj));
        this.f8283a.a(aVar);
    }

    public String a(String str) {
        a d2 = d(str);
        return d2 == null ? "" : d2.b();
    }

    public <T> T a(String str, Class<T> cls) {
        String a2 = a(str);
        if (!TextUtils.isEmpty(a2)) {
            return (T) g.b(a2, cls);
        }
        return null;
    }
}
