package com.niming.framework.basedb;

import android.content.Context;
import android.text.TextUtils;
import com.niming.framework.base_app.BaseApplication;
import com.niming.framework.p291a.JSONUtil;

/* renamed from: com.niming.framework.basedb.h */
/* loaded from: classes2.dex */
public final class ConfigUtil {

    /* renamed from: b */
    private static volatile ConfigUtil f28768b;

    /* renamed from: a */
    private ConfigDao f28769a;

    /* renamed from: a */
    public static ConfigUtil m12047a() {
        if (f28768b == null) {
            synchronized (ConfigUtil.class) {
                if (f28768b == null) {
                    f28768b = new ConfigUtil(BaseApplication.m12094a());
                }
            }
        }
        return f28768b;
    }

    public ConfigUtil(Context context) {
        this.f28769a = BaseAppDatabase.m12086a(context).mo12085a();
    }

    /* renamed from: a */
    public void m12043a(String str, String str2) {
        C5152e eVar = new C5152e();
        eVar.m12054a(str);
        eVar.m12052b(str2);
        this.f28769a.mo12051a(eVar);
    }

    /* renamed from: a */
    public void m12042a(String str, boolean z) {
        C5152e eVar = new C5152e();
        eVar.m12054a(str);
        eVar.m12052b(z + "");
        this.f28769a.mo12051a(eVar);
    }

    /* renamed from: a */
    public void m12044a(String str, Object obj) {
        C5152e eVar = new C5152e();
        eVar.m12054a(str);
        eVar.m12052b(JSONUtil.m12170a(obj));
        this.f28769a.mo12051a(eVar);
    }

    /* renamed from: a */
    public boolean m12046a(String str) {
        C5152e c = m12040c(str);
        if (c == null) {
            return false;
        }
        return Boolean.valueOf(c.m12053b()).booleanValue();
    }

    /* renamed from: b */
    public void m12041b(String str) {
        this.f28769a.mo12049b(str);
    }

    /* renamed from: c */
    public C5152e m12040c(String str) {
        return this.f28769a.mo12050a(str);
    }

    /* renamed from: d */
    public String m12039d(String str) {
        C5152e c = m12040c(str);
        return c == null ? "" : c.m12053b();
    }

    /* renamed from: a */
    public <T> T m12045a(String str, Class<T> cls) {
        String d = m12039d(str);
        if (!TextUtils.isEmpty(d)) {
            return (T) JSONUtil.m12169a(d, cls);
        }
        return null;
    }
}
