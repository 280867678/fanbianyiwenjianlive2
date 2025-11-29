package com.niming.framework.basedb;

import android.content.Context;
import android.text.TextUtils;
import com.niming.framework.b.g;
import com.niming.framework.base_app.BaseApplication;

/* compiled from: ConfigUtil.java */
/* loaded from: classes2.dex */
public final class h {

    /* renamed from: b  reason: collision with root package name */
    private static volatile h f8291b;

    /* renamed from: a  reason: collision with root package name */
    private f f8292a;

    public h(Context context) {
        this.f8292a = BaseAppDatabase.a(context).b();
    }

    public static h a() {
        if (f8291b == null) {
            synchronized (h.class) {
                if (f8291b == null) {
                    f8291b = new h(BaseApplication.a());
                }
            }
        }
        return f8291b;
    }

    public e b(String str) {
        return this.f8292a.get(str);
    }

    public String c(String str) {
        e b2 = b(str);
        return b2 == null ? "" : b2.b();
    }

    public void d(String str) {
        this.f8292a.delete(str);
    }

    public void a(String str, String str2) {
        e eVar = new e();
        eVar.a(str);
        eVar.b(str2);
        this.f8292a.a(eVar);
    }

    public void a(String str, boolean z) {
        e eVar = new e();
        eVar.a(str);
        eVar.b(z + "");
        this.f8292a.a(eVar);
    }

    public void a(String str, Object obj) {
        e eVar = new e();
        eVar.a(str);
        eVar.b(g.a(obj));
        this.f8292a.a(eVar);
    }

    public boolean a(String str) {
        e b2 = b(str);
        if (b2 == null) {
            return false;
        }
        return Boolean.valueOf(b2.b()).booleanValue();
    }

    public <T> T a(String str, Class<T> cls) {
        String c2 = c(str);
        if (!TextUtils.isEmpty(c2)) {
            return (T) g.b(c2, cls);
        }
        return null;
    }
}
