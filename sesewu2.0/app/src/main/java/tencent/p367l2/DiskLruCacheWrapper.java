package tencent.p367l2;

import android.util.Log;
import java.io.File;
import java.io.IOException;
import tencent.p117d2.DiskLruCache;
import tencent.p212g2.Key;
import tencent.p305j2.DataCacheWriter;
import tencent.p367l2.DiskCache;
import tencent.p367l2.DiskCacheWriteLocker;

/* renamed from: tencent.l2.e */
/* loaded from: classes.dex */
public class DiskLruCacheWrapper implements DiskCache {

    /* renamed from: b */
    public final File f13056b;

    /* renamed from: c */
    public final long f13057c;

    /* renamed from: e */
    public DiskLruCache f13059e;

    /* renamed from: d */
    public final DiskCacheWriteLocker f13058d = new DiskCacheWriteLocker();

    /* renamed from: a */
    public final SafeKeyGenerator f13055a = new SafeKeyGenerator();

    @Deprecated
    public DiskLruCacheWrapper(File file, long j) {
        this.f13056b = file;
        this.f13057c = j;
    }

    @Override // tencent.p367l2.DiskCache
    /* renamed from: a */
    public void mo7255a(Key mVar, DiskCache.AbstractC3021b bVar) {
        DiskCacheWriteLocker.C3022a aVar;
        String a = this.f13055a.m7250a(mVar);
        DiskCacheWriteLocker cVar = this.f13058d;
        synchronized (cVar) {
            aVar = cVar.f13048a.get(a);
            if (aVar == null) {
                DiskCacheWriteLocker.C3023b bVar2 = cVar.f13049b;
                synchronized (bVar2.f13052a) {
                    aVar = bVar2.f13052a.poll();
                }
                if (aVar == null) {
                    aVar = new DiskCacheWriteLocker.C3022a();
                }
                cVar.f13048a.put(a, aVar);
            }
            aVar.f13051b++;
        }
        aVar.f13050a.lock();
        try {
            if (Log.isLoggable("DiskLruCacheWrapper", 2)) {
                Log.v("DiskLruCacheWrapper", "Put: Obtained: " + a + " for for Key: " + mVar);
            }
            try {
                DiskLruCache c = m7253c();
                if (c.m9285W(a) == null) {
                    DiskLruCache.C1470c S = c.m9287S(a);
                    if (S != null) {
                        try {
                            DataCacheWriter fVar = (DataCacheWriter) bVar;
                            if (fVar.f11179a.mo3147a(fVar.f11180b, S.m9272b(0), fVar.f11181c)) {
                                DiskLruCache.m9283b(DiskLruCache.this, S, true);
                                S.f7172c = true;
                            }
                        } finally {
                            if (!S.f7172c) {
                                try {
                                    S.m9273a();
                                } catch (IOException unused) {
                                }
                            }
                        }
                    } else {
                        throw new IllegalStateException("Had two simultaneous puts for: " + a);
                    }
                }
            } catch (IOException e) {
                if (Log.isLoggable("DiskLruCacheWrapper", 5)) {
                    Log.w("DiskLruCacheWrapper", "Unable to put to disk cache", e);
                }
            }
        } finally {
            this.f13058d.m7256a(a);
        }
    }

    @Override // tencent.p367l2.DiskCache
    /* renamed from: b */
    public File mo7254b(Key mVar) {
        String a = this.f13055a.m7250a(mVar);
        if (Log.isLoggable("DiskLruCacheWrapper", 2)) {
            Log.v("DiskLruCacheWrapper", "Get: Obtained: " + a + " for for Key: " + mVar);
        }
        try {
            DiskLruCache.C1472e W = m7253c().m9285W(a);
            if (W != null) {
                return W.f7180a[0];
            }
            return null;
        } catch (IOException e) {
            if (!Log.isLoggable("DiskLruCacheWrapper", 5)) {
                return null;
            }
            Log.w("DiskLruCacheWrapper", "Unable to get from disk cache", e);
            return null;
        }
    }

    /* renamed from: c */
    public final synchronized DiskLruCache m7253c() {
        if (this.f13059e == null) {
            this.f13059e = DiskLruCache.m9282d0(this.f13056b, 1, 1, this.f13057c);
        }
        return this.f13059e;
    }
}
