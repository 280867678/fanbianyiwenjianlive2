package com.limit.cache.cache;

import android.content.Context;
import com.basics.frame.bean.ImageModel;
import com.bumptech.glide.C3511d;
import com.bumptech.glide.C3557j;
import com.bumptech.glide.ComponentCallbacks2C3509c;
import com.bumptech.glide.load.EnumC3569b;
import com.bumptech.glide.load.p279o.p280a0.C3641k;
import com.bumptech.glide.load.p279o.p281b0.C3663g;
import com.bumptech.glide.load.p279o.p281b0.C3666i;
import com.bumptech.glide.load.p279o.p282c0.ExecutorServiceC3674a;
import com.bumptech.glide.p294p.AbstractC3966a;
import com.bumptech.glide.p296r.C3985f;
import com.efs.sdk.net.OkHttpInterceptor;
import com.efs.sdk.net.OkHttpListener;
import com.limit.cache.cache.C5459f;
import java.io.File;
import java.io.InputStream;
import java.net.Proxy;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import p451h.C7635a0;
import p451h.C7643c;

/* loaded from: classes.dex */
public class CustomGlideModule extends AbstractC3966a {
    /* renamed from: d */
    private C7635a0 m8463d(Context context) {
        File externalCacheDir = context.getExternalCacheDir();
        Objects.requireNonNull(externalCacheDir);
        C7635a0.C7636a m1841d = new C7635a0.C7636a().m1843b(C5454d.f23145a).m1844a(C5454d.f23147c).m1841d(new C7643c(externalCacheDir, 524288000L));
        TimeUnit timeUnit = TimeUnit.SECONDS;
        return m1841d.m1839f(1800L, timeUnit).m1847O(1800L, timeUnit).m1840e(600L, timeUnit).m1837h(OkHttpListener.get()).m1843b(new OkHttpInterceptor()).m1848N(Proxy.NO_PROXY).m1846P(true).m1842c();
    }

    @Override // com.bumptech.glide.p294p.AbstractC3968c
    /* renamed from: a */
    public void mo8466a(Context context, ComponentCallbacks2C3509c componentCallbacks2C3509c, C3557j c3557j) {
        c3557j.m14936q(ImageModel.class, InputStream.class, new C5459f.C5460a(m8463d(context)));
    }

    @Override // com.bumptech.glide.p294p.AbstractC3966a
    /* renamed from: b */
    public void mo8465b(Context context, C3511d c3511d) {
        C3666i m14725a = new C3666i.C3667a(context).m14725a();
        c3511d.m15075f(new C3663g((int) (m14725a.m14728d() * 1.3d)));
        c3511d.m15078c(new C3641k((int) (m14725a.m14730b() * 1.3d)));
        c3511d.m15076e(new C3985f().mo8443k(EnumC3569b.PREFER_RGB_565));
        c3511d.m15079b(ExecutorServiceC3674a.m14713f().m14708c(4).m14709b("animation").m14707d(ExecutorServiceC3674a.AbstractC3678c.f14386d).m14710a());
        super.mo8465b(context, c3511d);
    }

    @Override // com.bumptech.glide.p294p.AbstractC3966a
    /* renamed from: c */
    public boolean mo8464c() {
        return false;
    }
}
