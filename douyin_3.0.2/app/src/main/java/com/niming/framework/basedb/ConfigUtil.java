package com.niming.framework.basedb;

import android.content.Context;
import android.text.TextUtils;
import com.niming.framework.base_app.BaseApplication;
import com.niming.framework.p267a.JSONUtil;

/* renamed from: com.niming.framework.basedb.h */
/* loaded from: classes2.dex */
public final class ConfigUtil {

    /* renamed from: b */
    private static volatile ConfigUtil f26558b;

    /* renamed from: a */
    private ConfigDao f26559a;

    /* renamed from: a */
    public static ConfigUtil m9667a() {
        if (f26558b == null) {
            synchronized (ConfigUtil.class) {
                if (f26558b == null) {
                    f26558b = new ConfigUtil(BaseApplication.m9711a());
                }
            }
        }
        return f26558b;
    }

    public ConfigUtil(Context context) {
        this.f26559a = BaseAppDatabase.m9703a(context).mo9702a();
    }

    /* renamed from: a */
    public void m9663a(String str, String str2) {
        C4754e eVar = new C4754e();
        eVar.m9674a(str);
        eVar.m9672b(str2);
        this.f26559a.mo9671a(eVar);
    }

    /* renamed from: a */
    public void m9662a(String str, boolean z) {
        C4754e eVar = new C4754e();
        eVar.m9674a(str);
        eVar.m9672b(z + "");
        this.f26559a.mo9671a(eVar);
    }

    /* renamed from: a */
    public void m9664a(String str, Object obj) {
        C4754e eVar = new C4754e();
        eVar.m9674a(str);
        eVar.m9672b(JSONUtil.m9780a(obj));
        this.f26559a.mo9671a(eVar);
    }

    /* renamed from: a */
    public boolean m9666a(String str) {
        C4754e c = m9660c(str);
        if (c == null) {
            return false;
        }
        return Boolean.valueOf(c.m9673b()).booleanValue();
    }

    /* renamed from: b */
    public void m9661b(String str) {
        this.f26559a.mo9669b(str);
    }

    /* renamed from: c */
    public C4754e m9660c(String str) {
        return this.f26559a.mo9670a(str);
    }

    /* renamed from: d */
    public String m9659d(String str) {
        C4754e c = m9660c(str);
        return c == null ? "" : c.m9673b();
    }

    /* renamed from: a */
    public <T> T m9665a(String str, Class<T> cls) {
        String d = m9659d(str);
        if (!TextUtils.isEmpty(d)) {
            return (T) JSONUtil.m9779a(d, cls);
        }
        return null;
    }
}
