package com.bumptech.glide.load.p279o.p281b0;

import android.util.Log;
import com.bumptech.glide.load.AbstractC3610g;
import com.bumptech.glide.load.p279o.p281b0.AbstractC3651a;
import com.bumptech.glide.p292n.C3951a;
import java.io.File;
import java.io.IOException;

/* renamed from: com.bumptech.glide.load.o.b0.e */
/* loaded from: classes.dex */
public class C3660e implements AbstractC3651a {

    /* renamed from: b */
    private final File f14334b;

    /* renamed from: c */
    private final long f14335c;

    /* renamed from: e */
    private C3951a f14337e;

    /* renamed from: d */
    private final C3655c f14336d = new C3655c();

    /* renamed from: a */
    private final C3670j f14333a = new C3670j();

    @Deprecated
    protected C3660e(File file, long j) {
        this.f14334b = file;
        this.f14335c = j;
    }

    /* renamed from: c */
    public static AbstractC3651a m14742c(File file, long j) {
        return new C3660e(file, j);
    }

    /* renamed from: d */
    private synchronized C3951a m14741d() {
        if (this.f14337e == null) {
            this.f14337e = C3951a.m14151S(this.f14334b, 1, 1, this.f14335c);
        }
        return this.f14337e;
    }

    /* renamed from: e */
    private synchronized void m14740e() {
        this.f14337e = null;
    }

    @Override // com.bumptech.glide.load.p279o.p281b0.AbstractC3651a
    /* renamed from: a */
    public void mo14744a(AbstractC3610g abstractC3610g, AbstractC3651a.AbstractC3653b abstractC3653b) {
        C3951a m14741d;
        String m14721b = this.f14333a.m14721b(abstractC3610g);
        this.f14336d.m14749a(m14721b);
        try {
            if (Log.isLoggable("DiskLruCacheWrapper", 2)) {
                Log.v("DiskLruCacheWrapper", "Put: Obtained: " + m14721b + " for for Key: " + abstractC3610g);
            }
            try {
                m14741d = m14741d();
            } catch (IOException e) {
                if (Log.isLoggable("DiskLruCacheWrapper", 5)) {
                    Log.w("DiskLruCacheWrapper", "Unable to put to disk cache", e);
                }
            }
            if (m14741d.m14153Q(m14721b) != null) {
                return;
            }
            C3951a.C3954c m14156N = m14741d.m14156N(m14721b);
            if (m14156N == null) {
                throw new IllegalStateException("Had two simultaneous puts for: " + m14721b);
            }
            try {
                if (abstractC3653b.mo14703a(m14156N.m14134f(0))) {
                    m14156N.m14135e();
                }
                m14156N.m14138b();
            } catch (Throwable th) {
                m14156N.m14138b();
                throw th;
            }
        } finally {
            this.f14336d.m14748b(m14721b);
        }
    }

    @Override // com.bumptech.glide.load.p279o.p281b0.AbstractC3651a
    /* renamed from: b */
    public File mo14743b(AbstractC3610g abstractC3610g) {
        String m14721b = this.f14333a.m14721b(abstractC3610g);
        if (Log.isLoggable("DiskLruCacheWrapper", 2)) {
            Log.v("DiskLruCacheWrapper", "Get: Obtained: " + m14721b + " for for Key: " + abstractC3610g);
        }
        try {
            C3951a.C3956e m14153Q = m14741d().m14153Q(m14721b);
            if (m14153Q == null) {
                return null;
            }
            return m14153Q.m14119a(0);
        } catch (IOException e) {
            if (!Log.isLoggable("DiskLruCacheWrapper", 5)) {
                return null;
            }
            Log.w("DiskLruCacheWrapper", "Unable to get from disk cache", e);
            return null;
        }
    }

    @Override // com.bumptech.glide.load.p279o.p281b0.AbstractC3651a
    public synchronized void clear() {
        try {
            m14741d().m14158L();
        } catch (IOException e) {
            if (Log.isLoggable("DiskLruCacheWrapper", 5)) {
                Log.w("DiskLruCacheWrapper", "Unable to clear disk cache or disk cache cleared externally", e);
            }
        }
        m14740e();
    }
}
