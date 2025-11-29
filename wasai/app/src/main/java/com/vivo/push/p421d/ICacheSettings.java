package com.vivo.push.p421d;

import android.content.Context;
import android.text.TextUtils;
import com.vivo.push.p424g.C4598s;
import com.vivo.push.p424g.ContextDelegate;
import com.vivo.push.p424g.DebugUtil;
import com.vivo.push.p424g.SharePreferenceManager;
import com.vivo.push.p424g.SystemCache;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.vivo.push.d.d */
/* loaded from: classes2.dex */
public abstract class ICacheSettings<T> {

    /* renamed from: a */
    protected static final Object f19140a = new Object();

    /* renamed from: b */
    protected List<T> f19141b = new ArrayList();

    /* renamed from: c */
    protected Context f19142c;

    /* renamed from: d */
    private byte[] f19143d;

    /* renamed from: e */
    private byte[] f19144e;

    /* renamed from: a */
    protected abstract String mo5296a();

    /* renamed from: a */
    protected abstract List<T> mo5295a(String str);

    /* renamed from: b */
    abstract String mo5294b(String str) throws Exception;

    /* JADX INFO: Access modifiers changed from: protected */
    public ICacheSettings(Context context) {
        this.f19142c = ContextDelegate.m5205a(context);
        SharePreferenceManager b = SharePreferenceManager.m5224b();
        b.m5225a(this.f19142c);
        this.f19143d = b.m5223c();
        this.f19144e = b.m5221d();
        m5303c();
    }

    /* renamed from: c */
    public final void m5303c() {
        synchronized (f19140a) {
            DebugUtil.m5167a(mo5296a());
            this.f19141b.clear();
            m5302c(m5304b());
        }
    }

    /* renamed from: c */
    private void m5302c(String str) {
        if (TextUtils.isEmpty(str)) {
            C4598s.m5122d("CacheSettings", "ClientManager init " + mo5296a() + " strApps empty.");
        } else if (str.length() > 10000) {
            C4598s.m5122d("CacheSettings", "sync " + mo5296a() + " strApps lenght too large");
            m5301d();
        } else {
            try {
                C4598s.m5122d("CacheSettings", "ClientManager init " + mo5296a() + " strApps : " + str);
                List<T> a = mo5295a(mo5294b(str));
                if (a != null) {
                    this.f19141b.addAll(a);
                }
            } catch (Exception e) {
                m5301d();
                C4598s.m5122d("CacheSettings", C4598s.m5130a(e));
            }
        }
    }

    /* renamed from: b */
    private String m5304b() {
        return SystemCache.m5218b(this.f19142c).mo5100a(mo5296a(), null);
    }

    /* renamed from: d */
    private void m5300d(String str) {
        SystemCache.m5218b(this.f19142c).mo5099b(mo5296a(), str);
    }

    /* renamed from: d */
    public final void m5301d() {
        synchronized (f19140a) {
            this.f19141b.clear();
            m5300d("");
            C4598s.m5122d("CacheSettings", "clear " + mo5296a() + " strApps");
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: e */
    public final byte[] m5299e() {
        byte[] bArr = this.f19143d;
        return (bArr == null || bArr.length <= 0) ? SharePreferenceManager.m5224b().m5223c() : bArr;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: f */
    public final byte[] m5298f() {
        byte[] bArr = this.f19144e;
        return (bArr == null || bArr.length <= 0) ? SharePreferenceManager.m5224b().m5221d() : bArr;
    }
}
