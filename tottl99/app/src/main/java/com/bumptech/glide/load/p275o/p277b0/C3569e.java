package com.bumptech.glide.load.p275o.p277b0;

import android.util.Log;
import com.bumptech.glide.load.AbstractC3519g;
import com.bumptech.glide.load.p275o.p277b0.AbstractC3560a;
import com.bumptech.glide.p288n.C3860a;
import java.io.File;
import java.io.IOException;

/* renamed from: com.bumptech.glide.load.o.b0.e */
/* loaded from: classes.dex */
public class C3569e implements AbstractC3560a {

    /* renamed from: b */
    private final File f14155b;

    /* renamed from: c */
    private final long f14156c;

    /* renamed from: e */
    private C3860a f14158e;

    /* renamed from: d */
    private final C3564c f14157d = new C3564c();

    /* renamed from: a */
    private final C3579j f14154a = new C3579j();

    @Deprecated
    protected C3569e(File file, long j) {
        this.f14155b = file;
        this.f14156c = j;
    }

    /* renamed from: c */
    public static AbstractC3560a m16174c(File file, long j) {
        return new C3569e(file, j);
    }

    /* renamed from: d */
    private synchronized C3860a m16175d() {
        if (this.f14158e == null) {
            this.f14158e = C3860a.m17060Q(this.f14155b, 1, 1, this.f14156c);
        }
        return this.f14158e;
    }

    /* renamed from: e */
    private synchronized void m16176e() {
        this.f14158e = null;
    }

    @Override // com.bumptech.glide.load.p275o.p277b0.AbstractC3560a
    /* renamed from: a */
    public void mo13076a(AbstractC3519g abstractC3519g, AbstractC3560a.AbstractC3562b abstractC3562b) {
        C3860a m16175d;
        String mo13102b = this.f14154a.mo13102b(abstractC3519g);
        this.f14157d.mo13081a(mo13102b);
        try {
            if (Log.isLoggable("DiskLruCacheWrapper", 2)) {
                Log.v("DiskLruCacheWrapper", "Put: Obtained: " + mo13102b + " for for Key: " + abstractC3519g);
            }
            try {
                m16175d = m16175d();
            } catch (IOException e) {
                if (Log.isLoggable("DiskLruCacheWrapper", 5)) {
                    Log.w("DiskLruCacheWrapper", "Unable to put to disk cache", e);
                }
            }
            if (m16175d.mo13551O(mo13102b) != null) {
                return;
            }
            C3860a.C3863c mo13550L = m16175d.mo13550L(mo13102b);
            if (mo13550L == null) {
                throw new IllegalStateException("Had two simultaneous puts for: " + mo13102b);
            }
            try {
                if (abstractC3562b.mo13080a(mo13550L.mo13560f(0))) {
                    mo13550L.mo13559e();
                }
                mo13550L.mo13558b();
            } catch (Throwable th) {
                mo13550L.mo13558b();
                throw th;
            }
        } finally {
            this.f14157d.mo13082b(mo13102b);
        }
    }

    @Override // com.bumptech.glide.load.p275o.p277b0.AbstractC3560a
    /* renamed from: b */
    public File mo13077b(AbstractC3519g abstractC3519g) {
        String mo13102b = this.f14154a.mo13102b(abstractC3519g);
        if (Log.isLoggable("DiskLruCacheWrapper", 2)) {
            Log.v("DiskLruCacheWrapper", "Get: Obtained: " + mo13102b + " for for Key: " + abstractC3519g);
        }
        try {
            C3860a.C3865e mo13551O = m16175d().mo13551O(mo13102b);
            if (mo13551O == null) {
                return null;
            }
            return mo13551O.mo13564a(0);
        } catch (IOException e) {
            if (!Log.isLoggable("DiskLruCacheWrapper", 5)) {
                return null;
            }
            Log.w("DiskLruCacheWrapper", "Unable to get from disk cache", e);
            return null;
        }
    }

    @Override // com.bumptech.glide.load.p275o.p277b0.AbstractC3560a
    public synchronized void clear() {
        try {
            m16175d().mo13549J();
        } catch (IOException e) {
            if (Log.isLoggable("DiskLruCacheWrapper", 5)) {
                Log.w("DiskLruCacheWrapper", "Unable to clear disk cache or disk cache cleared externally", e);
            }
        }
        m16176e();
    }
}
