package com.bumptech.glide.load.engine.p147b;

import com.bumptech.glide.load.engine.p147b.DiskCache;
import java.io.File;

/* renamed from: com.bumptech.glide.load.engine.b.d */
/* loaded from: classes.dex */
public class DiskLruCacheFactory implements DiskCache.AbstractC2141a {

    /* renamed from: c */
    private final long f13495c;

    /* renamed from: d */
    private final AbstractC2148a f13496d;

    /* compiled from: DiskLruCacheFactory.java */
    /* renamed from: com.bumptech.glide.load.engine.b.d$a */
    /* loaded from: classes.dex */
    public interface AbstractC2148a {
        /* renamed from: a */
        File mo28148a();
    }

    public DiskLruCacheFactory(final String str, long j) {
        this(new AbstractC2148a() { // from class: com.bumptech.glide.load.engine.b.d.1
            @Override // com.bumptech.glide.load.engine.p147b.DiskLruCacheFactory.AbstractC2148a
            /* renamed from: a */
            public File mo28148a() {
                return new File(str);
            }
        }, j);
    }

    public DiskLruCacheFactory(final String str, final String str2, long j) {
        this(new AbstractC2148a() { // from class: com.bumptech.glide.load.engine.b.d.2
            @Override // com.bumptech.glide.load.engine.p147b.DiskLruCacheFactory.AbstractC2148a
            /* renamed from: a */
            public File mo28148a() {
                return new File(str, str2);
            }
        }, j);
    }

    public DiskLruCacheFactory(AbstractC2148a aVar, long j) {
        this.f13495c = j;
        this.f13496d = aVar;
    }

    @Override // com.bumptech.glide.load.engine.p147b.DiskCache.AbstractC2141a
    /* renamed from: a */
    public DiskCache mo28158a() {
        File a = this.f13496d.mo28148a();
        if (a == null) {
            return null;
        }
        if (a.mkdirs() || (a.exists() && a.isDirectory())) {
            return DiskLruCacheWrapper.m28151b(a, this.f13495c);
        }
        return null;
    }
}
