package com.niming.framework.basedb;

import android.content.Context;
import android.text.TextUtils;
import com.niming.framework.base_app.BaseApplication;
import com.niming.framework.p291a.JSONUtil;

/* compiled from: CacheUtil.java */
/* renamed from: com.niming.framework.basedb.d */
/* loaded from: classes2.dex */
public final class C5151d {

    /* renamed from: b */
    private static volatile C5151d f28759b;

    /* renamed from: a */
    private CacheDao f28760a;

    /* renamed from: a */
    public static C5151d m12064a() {
        if (f28759b == null) {
            synchronized (C5151d.class) {
                if (f28759b == null) {
                    f28759b = new C5151d(BaseApplication.m12094a());
                }
            }
        }
        return f28759b;
    }

    public C5151d(Context context) {
        this.f28760a = BaseAppDatabase.m12086a(context).mo12082b();
    }

    /* renamed from: a */
    public void m12060a(String str, String str2) {
        C5148a aVar = new C5148a();
        aVar.m12071a(str);
        aVar.m12069b(str2);
        this.f28760a.mo12068a(aVar);
    }

    /* renamed from: a */
    public void m12059a(String str, boolean z) {
        C5148a aVar = new C5148a();
        aVar.m12071a(str);
        aVar.m12069b(z + "");
        this.f28760a.mo12068a(aVar);
    }

    /* renamed from: a */
    public void m12061a(String str, Object obj) {
        C5148a aVar = new C5148a();
        aVar.m12071a(str);
        aVar.m12069b(JSONUtil.m12170a(obj));
        this.f28760a.mo12068a(aVar);
    }

    /* renamed from: a */
    public boolean m12063a(String str) {
        C5148a d = m12056d(str);
        if (d == null) {
            return false;
        }
        return Boolean.valueOf(d.m12070b()).booleanValue();
    }

    /* renamed from: b */
    public void m12058b(String str) {
        this.f28760a.mo12066b(str);
    }

    /* renamed from: d */
    private C5148a m12056d(String str) {
        return this.f28760a.mo12067a(str);
    }

    /* renamed from: c */
    public String m12057c(String str) {
        C5148a d = m12056d(str);
        return d == null ? "" : d.m12070b();
    }

    /* renamed from: a */
    public <T> T m12062a(String str, Class<T> cls) {
        String c = m12057c(str);
        if (!TextUtils.isEmpty(c)) {
            return (T) JSONUtil.m12169a(c, cls);
        }
        return null;
    }
}
