package com.niming.framework.basedb;

import android.content.Context;
import android.text.TextUtils;
import com.niming.framework.base_app.BaseApplication;
import com.niming.framework.p267a.JSONUtil;

/* compiled from: CacheUtil.java */
/* renamed from: com.niming.framework.basedb.d */
/* loaded from: classes2.dex */
public final class C4753d {

    /* renamed from: b */
    private static volatile C4753d f26549b;

    /* renamed from: a */
    private CacheDao f26550a;

    /* renamed from: a */
    public static C4753d m9684a() {
        if (f26549b == null) {
            synchronized (C4753d.class) {
                if (f26549b == null) {
                    f26549b = new C4753d(BaseApplication.m9711a());
                }
            }
        }
        return f26549b;
    }

    public C4753d(Context context) {
        this.f26550a = BaseAppDatabase.m9703a(context).mo9699b();
    }

    /* renamed from: a */
    public void m9680a(String str, String str2) {
        C4750a aVar = new C4750a();
        aVar.m9691a(str);
        aVar.m9689b(str2);
        this.f26550a.mo9688a(aVar);
    }

    /* renamed from: a */
    public void m9679a(String str, boolean z) {
        C4750a aVar = new C4750a();
        aVar.m9691a(str);
        aVar.m9689b(z + "");
        this.f26550a.mo9688a(aVar);
    }

    /* renamed from: a */
    public void m9681a(String str, Object obj) {
        C4750a aVar = new C4750a();
        aVar.m9691a(str);
        aVar.m9689b(JSONUtil.m9780a(obj));
        this.f26550a.mo9688a(aVar);
    }

    /* renamed from: a */
    public boolean m9683a(String str) {
        C4750a d = m9676d(str);
        if (d == null) {
            return false;
        }
        return Boolean.valueOf(d.m9690b()).booleanValue();
    }

    /* renamed from: b */
    public void m9678b(String str) {
        this.f26550a.mo9686b(str);
    }

    /* renamed from: d */
    private C4750a m9676d(String str) {
        return this.f26550a.mo9687a(str);
    }

    /* renamed from: c */
    public String m9677c(String str) {
        C4750a d = m9676d(str);
        return d == null ? "" : d.m9690b();
    }

    /* renamed from: a */
    public <T> T m9682a(String str, Class<T> cls) {
        String c = m9677c(str);
        if (!TextUtils.isEmpty(c)) {
            return (T) JSONUtil.m9779a(c, cls);
        }
        return null;
    }
}
