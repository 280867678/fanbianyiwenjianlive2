package com.limit.cache.p339f;

import android.text.TextUtils;
import com.efs.sdk.net.OkHttpInterceptor;
import com.efs.sdk.net.OkHttpListener;
import com.limit.cache.p337d.C5354k;
import com.limit.cache.p341h.C5508k;
import java.net.Proxy;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import p063c.p089d.p090a.p093l.C1441g;
import p448h.AbstractC7530x;
import p448h.C7265a0;
import p448h.C7281c0;
import p448h.C7293e0;
import p472k.C7723u;
import p472k.p476z.p477a.C7744h;

/* renamed from: com.limit.cache.f.i */
/* loaded from: classes.dex */
public class C5456i {

    /* renamed from: a */
    private static AbstractC5444b f20964a;

    /* renamed from: b */
    private static C7265a0.C7266a f20965b;

    static {
        C7265a0.C7266a mo25126b = new C7265a0.C7266a().mo25125a(C5443a.f20946a).mo25131g(OkHttpListener.get()).mo25123N(true).mo25126b(new OkHttpInterceptor());
        TimeUnit timeUnit = TimeUnit.SECONDS;
        f20965b = mo25126b.mo25130f(15L, timeUnit).mo25122M(15L, timeUnit).mo25121L(Proxy.NO_PROXY);
    }

    /* renamed from: a */
    public static C7265a0 m24296a() {
        return f20965b.mo25127c();
    }

    /* renamed from: b */
    public static AbstractC5444b m24297b() {
        if (f20964a == null) {
            f20964a = (AbstractC5444b) new C7723u.C7725b().mo26363c(C5354k.m23868h()).mo26362b(C5451e.m24284f()).mo26361a(C7744h.m32648d()).mo26367g(m24296a()).mo26365e().mo26352b(AbstractC5444b.class);
        }
        return f20964a;
    }

    /* renamed from: c */
    public static AbstractC5444b m24298c(String str) {
        return (AbstractC5444b) new C7723u.C7725b().mo26363c(str).mo26362b(C5451e.m24284f()).mo26361a(C7744h.m32648d()).mo26367g(m24296a()).mo26365e().mo26352b(AbstractC5444b.class);
    }

    /* renamed from: d */
    public static /* synthetic */ C7293e0 m24299d(AbstractC7530x.AbstractC7531a abstractC7531a) {
        C7281c0.C7282a mo25191i = abstractC7531a.mo25528S().mo25191i();
        for (Map.Entry<String, String> entry : C5508k.m24457g().entrySet()) {
            mo25191i.mo25197c(entry.getKey(), entry.getValue());
        }
        return abstractC7531a.mo25529a(mo25191i.mo25195a());
    }

    /* renamed from: e */
    public static void m24300e(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        C1441g.m7354b("启动使用的host==", str);
        C5354k.m23878r(str);
        f20964a = (AbstractC5444b) new C7723u.C7725b().mo26363c(str).mo26362b(C5451e.m24284f()).mo26361a(C7744h.m32648d()).mo26367g(m24296a()).mo26365e().mo26352b(AbstractC5444b.class);
    }
}
