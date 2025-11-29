package com.bumptech.glide.load.p274o.p276b0;

import android.util.Log;
import com.bumptech.glide.load.AbstractC3537g;
import com.bumptech.glide.load.p274o.p276b0.AbstractC3578a;
import com.bumptech.glide.p287n.C3878a;
import java.io.File;
import java.io.IOException;

/* renamed from: com.bumptech.glide.load.o.b0.e */
/* loaded from: classes.dex */
public class C3587e implements AbstractC3578a {

    /* renamed from: b */
    private final File f14161b;

    /* renamed from: c */
    private final long f14162c;

    /* renamed from: e */
    private C3878a f14164e;

    /* renamed from: d */
    private final C3582c f14163d = new C3582c();

    /* renamed from: a */
    private final C3597j f14160a = new C3597j();

    @Deprecated
    protected C3587e(File file, long j) {
        this.f14161b = file;
        this.f14162c = j;
    }

    /* renamed from: c */
    public static AbstractC3578a m13831c(File file, long j) {
        return new C3587e(file, j);
    }

    /* renamed from: d */
    private synchronized C3878a m13830d() {
        if (this.f14164e == null) {
            this.f14164e = C3878a.m13240Q(this.f14161b, 1, 1, this.f14162c);
        }
        return this.f14164e;
    }

    /* renamed from: e */
    private synchronized void m13829e() {
        this.f14164e = null;
    }

    @Override // com.bumptech.glide.load.p274o.p276b0.AbstractC3578a
    /* renamed from: a */
    public void mo13833a(AbstractC3537g abstractC3537g, AbstractC3578a.AbstractC3580b abstractC3580b) {
        C3878a m13830d;
        String m13810b = this.f14160a.m13810b(abstractC3537g);
        this.f14163d.m13838a(m13810b);
        try {
            if (Log.isLoggable("DiskLruCacheWrapper", 2)) {
                Log.v("DiskLruCacheWrapper", "Put: Obtained: " + m13810b + " for for Key: " + abstractC3537g);
            }
            try {
                m13830d = m13830d();
            } catch (IOException e) {
                if (Log.isLoggable("DiskLruCacheWrapper", 5)) {
                    Log.w("DiskLruCacheWrapper", "Unable to put to disk cache", e);
                }
            }
            if (m13830d.m13242O(m13810b) != null) {
                return;
            }
            C3878a.C3881c m13245L = m13830d.m13245L(m13810b);
            if (m13245L == null) {
                throw new IllegalStateException("Had two simultaneous puts for: " + m13810b);
            }
            try {
                if (abstractC3580b.mo13792a(m13245L.m13223f(0))) {
                    m13245L.m13224e();
                }
                m13245L.m13227b();
            } catch (Throwable th) {
                m13245L.m13227b();
                throw th;
            }
        } finally {
            this.f14163d.m13837b(m13810b);
        }
    }

    @Override // com.bumptech.glide.load.p274o.p276b0.AbstractC3578a
    /* renamed from: b */
    public File mo13832b(AbstractC3537g abstractC3537g) {
        String m13810b = this.f14160a.m13810b(abstractC3537g);
        if (Log.isLoggable("DiskLruCacheWrapper", 2)) {
            Log.v("DiskLruCacheWrapper", "Get: Obtained: " + m13810b + " for for Key: " + abstractC3537g);
        }
        try {
            C3878a.C3883e m13242O = m13830d().m13242O(m13810b);
            if (m13242O == null) {
                return null;
            }
            return m13242O.m13208a(0);
        } catch (IOException e) {
            if (!Log.isLoggable("DiskLruCacheWrapper", 5)) {
                return null;
            }
            Log.w("DiskLruCacheWrapper", "Unable to get from disk cache", e);
            return null;
        }
    }

    @Override // com.bumptech.glide.load.p274o.p276b0.AbstractC3578a
    public synchronized void clear() {
        try {
            m13830d().m13247J();
        } catch (IOException e) {
            if (Log.isLoggable("DiskLruCacheWrapper", 5)) {
                Log.w("DiskLruCacheWrapper", "Unable to clear disk cache or disk cache cleared externally", e);
            }
        }
        m13829e();
    }
}
