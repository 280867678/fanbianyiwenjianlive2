package com.limit.cache.cache;

import android.content.Context;
import com.basics.frame.bean.ImageModel;
import com.bumptech.glide.C3438d;
import com.bumptech.glide.C3484j;
import com.bumptech.glide.ComponentCallbacks2C3436c;
import com.bumptech.glide.load.EnumC3496b;
import com.bumptech.glide.load.p274o.p275a0.C3568k;
import com.bumptech.glide.load.p274o.p276b0.C3590g;
import com.bumptech.glide.load.p274o.p276b0.C3593i;
import com.bumptech.glide.load.p274o.p277c0.ExecutorServiceC3601a;
import com.bumptech.glide.p289p.AbstractC3893a;
import com.bumptech.glide.p291r.C3912f;
import com.efs.sdk.net.OkHttpInterceptor;
import com.efs.sdk.net.OkHttpListener;
import com.limit.cache.cache.C5366f;
import java.io.File;
import java.io.InputStream;
import java.net.Proxy;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import p446h.C7292a0;
import p446h.C7300c;

/* loaded from: classes.dex */
public class CustomGlideModule extends AbstractC3893a {
    /* renamed from: d */
    private C7292a0 m7647d(Context context) {
        File externalCacheDir = context.getExternalCacheDir();
        Objects.requireNonNull(externalCacheDir);
        C7292a0.C7293a m1727d = new C7292a0.C7293a().m1729b(C5361d.f22870a).m1730a(C5361d.f22872c).m1727d(new C7300c(externalCacheDir, 524288000L));
        TimeUnit timeUnit = TimeUnit.SECONDS;
        return m1727d.m1725f(1800L, timeUnit).m1733M(1800L, timeUnit).m1726e(600L, timeUnit).m1724g(OkHttpListener.get()).m1729b(new OkHttpInterceptor()).m1734L(Proxy.NO_PROXY).m1732N(true).m1728c();
    }

    @Override // com.bumptech.glide.p289p.AbstractC3895c
    /* renamed from: a */
    public void mo7650a(Context context, ComponentCallbacks2C3436c componentCallbacks2C3436c, C3484j c3484j) {
        c3484j.m14025q(ImageModel.class, InputStream.class, new C5366f.C5367a(m7647d(context)));
    }

    @Override // com.bumptech.glide.p289p.AbstractC3893a
    /* renamed from: b */
    public void mo7649b(Context context, C3438d c3438d) {
        C3593i m13814a = new C3593i.C3594a(context).m13814a();
        c3438d.m14164f(new C3590g((int) (m13814a.m13817d() * 1.3d)));
        c3438d.m14167c(new C3568k((int) (m13814a.m13819b() * 1.3d)));
        c3438d.m14165e(new C3912f().mo7631j(EnumC3496b.PREFER_RGB_565));
        c3438d.m14168b(ExecutorServiceC3601a.m13802f().m13797c(4).m13798b("animation").m13796d(ExecutorServiceC3601a.AbstractC3605c.f14213d).m13799a());
        super.mo7649b(context, c3438d);
    }

    @Override // com.bumptech.glide.p289p.AbstractC3893a
    /* renamed from: c */
    public boolean mo7648c() {
        return false;
    }
}
