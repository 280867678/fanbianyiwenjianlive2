package com.gg.ssp.net.x.d.f;

import android.text.TextUtils;
import com.gg.ssp.net.x.a.b.f;
import com.gg.ssp.net.x.d.m;
import com.gg.ssp.net.x.n.cache.DiskCacheEntity;
import com.gg.ssp.net.x.n.cache.LruDiskCache;
import java.io.Closeable;
import java.io.File;
import java.io.InputStream;
import java.lang.reflect.Type;
import java.util.Date;

/* compiled from: ResRequest */
public class d extends e {
    private static long i;
    protected long a = 0;
    protected InputStream b;

    @Override // com.gg.ssp.net.x.d.f.e
    public String a(String str) {
        return null;
    }

    @Override // com.gg.ssp.net.x.d.f.e
    public void c() {
    }

    @Override // com.gg.ssp.net.x.d.f.e
    public boolean d() {
        return true;
    }

    @Override // com.gg.ssp.net.x.d.f.e
    public void h() {
    }

    @Override // com.gg.ssp.net.x.d.f.e
    public long l() {
        return Long.MAX_VALUE;
    }

    @Override // com.gg.ssp.net.x.d.f.e
    public String n() {
        return null;
    }

    public d(m mVar, Type type) {
        super(mVar, type);
    }

    @Override // com.gg.ssp.net.x.d.f.e
    public String e() {
        return this.c;
    }

    @Override // com.gg.ssp.net.x.d.f.e
    public Object f() {
        return this.e.c(this);
    }

    @Override // com.gg.ssp.net.x.d.f.e
    public Object g() {
        Date lastModify;
        DiskCacheEntity diskCacheEntity = LruDiskCache.getDiskCache(this.d.r()).setMaxSize(this.d.s()).get(e());
        if (diskCacheEntity == null || (lastModify = diskCacheEntity.getLastModify()) == null || lastModify.getTime() < m()) {
            return null;
        }
        return this.e.b(diskCacheEntity);
    }

    private int p() {
        String replace = this.c.substring(4).replace("/", "");
        int parseInt = TextUtils.isDigitsOnly(replace) ? Integer.parseInt(replace) : 0;
        if (parseInt > 0) {
            return parseInt;
        }
        throw new IllegalArgumentException("resId not found in url:" + this.c);
    }

    @Override // com.gg.ssp.net.x.d.f.e
    public InputStream a() {
        if (this.b == null) {
            this.b = this.d.m().getResources().openRawResource(p());
            this.a = (long) this.b.available();
        }
        return this.b;
    }

    @Override // com.gg.ssp.net.x.d.f.e, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        com.gg.ssp.net.x.a.b.d.a((Closeable) this.b);
        this.b = null;
    }

    @Override // com.gg.ssp.net.x.d.f.e
    public long i() {
        try {
            a();
            return this.a;
        } catch (Throwable th) {
            f.b(th.getMessage(), th);
            return -1;
        }
    }

    @Override // com.gg.ssp.net.x.d.f.e
    public int j() {
        return a() != null ? 200 : 404;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:13:0x003c, code lost:
        if (com.gg.ssp.net.x.d.f.d.i != 0) goto L_0x0052;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:14:0x003e, code lost:
        com.gg.ssp.net.x.d.f.d.i = java.lang.System.currentTimeMillis();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:7:0x0029, code lost:
        if (com.gg.ssp.net.x.d.f.d.i == 0) goto L_0x003e;
     */
    @Override // com.gg.ssp.net.x.d.f.e
    public long m() {
        if (i == 0) {
            try {
                File file = new File(this.d.m().getApplicationInfo().sourceDir);
                if (file.exists()) {
                    i = file.lastModified();
                }
            } catch (Throwable th) {
                if (i == 0) {
                    i = System.currentTimeMillis();
                }
                throw th;
            }
        }
        return i;
    }
}
