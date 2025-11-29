package com.limit.cache.cache;

import android.content.Context;
import com.basics.frame.bean.ImageModel;
import com.bumptech.glide.C3420d;
import com.bumptech.glide.C3466j;
import com.bumptech.glide.ComponentCallbacks2C3418c;
import com.bumptech.glide.load.EnumC3478b;
import com.bumptech.glide.load.p275o.p276a0.C3550k;
import com.bumptech.glide.load.p275o.p277b0.C3572g;
import com.bumptech.glide.load.p275o.p277b0.C3575i;
import com.bumptech.glide.load.p275o.p278c0.ExecutorServiceC3583a;
import com.bumptech.glide.p290p.AbstractC3875a;
import com.bumptech.glide.p292r.C3894f;
import com.efs.sdk.net.OkHttpInterceptor;
import com.efs.sdk.net.OkHttpListener;
import com.limit.cache.cache.C5341f;
import java.io.File;
import java.io.InputStream;
import java.net.Proxy;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import p448h.C7265a0;
import p448h.C7273c;

/* loaded from: classes.dex */
public class CustomGlideModule extends AbstractC3875a {
    /* renamed from: d */
    private C7265a0 m23659d(Context context) {
        File externalCacheDir = context.getExternalCacheDir();
        Objects.requireNonNull(externalCacheDir);
        C7265a0.C7266a mo25128d = new C7265a0.C7266a().mo25126b(C5336d.f20717a).mo25125a(C5336d.f20719c).mo25128d(new C7273c(externalCacheDir, 524288000L));
        TimeUnit timeUnit = TimeUnit.SECONDS;
        return mo25128d.mo25130f(1800L, timeUnit).mo25122M(1800L, timeUnit).mo25129e(600L, timeUnit).mo25131g(OkHttpListener.get()).mo25126b(new OkHttpInterceptor()).mo25121L(Proxy.NO_PROXY).mo25123N(true).mo25127c();
    }

    @Override // com.bumptech.glide.p290p.AbstractC3877c
    /* renamed from: a */
    public void mo6936a(Context context, ComponentCallbacks2C3418c componentCallbacks2C3418c, C3466j c3466j) {
        c3466j.mo12885q(ImageModel.class, InputStream.class, new C5341f.C5342a(m23659d(context)));
    }

    @Override // com.bumptech.glide.p290p.AbstractC3875a
    /* renamed from: b */
    public void mo12708b(Context context, C3420d c3420d) {
        C3575i mo13099a = new C3575i.C3576a(context).mo13099a();
        c3420d.mo12734f(new C3572g((int) (mo13099a.mo13098d() * 1.3d)));
        c3420d.mo12731c(new C3550k((int) (mo13099a.mo13097b() * 1.3d)));
        c3420d.mo12733e(new C3894f().mo13633j(EnumC3478b.PREFER_RGB_565));
        c3420d.mo12730b(ExecutorServiceC3583a.m16218f().mo13124c(4).mo13123b("animation").mo13125d(ExecutorServiceC3583a.AbstractC3587c.f14207d).mo13122a());
        super.mo12708b(context, c3420d);
    }

    @Override // com.bumptech.glide.p290p.AbstractC3875a
    /* renamed from: c */
    public boolean mo12709c() {
        return false;
    }
}
