package com.bumptech.glide.load.engine.p140b;

import com.bumptech.glide.load.engine.p140b.DiskCache;
import java.io.File;

/* renamed from: com.bumptech.glide.load.engine.b.d */
/* loaded from: classes.dex */
public class DiskLruCacheFactory implements DiskCache.AbstractC1856a {

    /* renamed from: c */
    private final long f11751c;

    /* renamed from: d */
    private final AbstractC1863a f11752d;

    /* compiled from: DiskLruCacheFactory.java */
    /* renamed from: com.bumptech.glide.load.engine.b.d$a */
    /* loaded from: classes.dex */
    public interface AbstractC1863a {
        /* renamed from: a */
        File mo25015a();
    }

    public DiskLruCacheFactory(final String str, long j) {
        this(new AbstractC1863a() { // from class: com.bumptech.glide.load.engine.b.d.1
            @Override // com.bumptech.glide.load.engine.p140b.DiskLruCacheFactory.AbstractC1863a
            /* renamed from: a */
            public File mo25015a() {
                return new File(str);
            }
        }, j);
    }

    public DiskLruCacheFactory(final String str, final String str2, long j) {
        this(new AbstractC1863a() { // from class: com.bumptech.glide.load.engine.b.d.2
            @Override // com.bumptech.glide.load.engine.p140b.DiskLruCacheFactory.AbstractC1863a
            /* renamed from: a */
            public File mo25015a() {
                return new File(str, str2);
            }
        }, j);
    }

    public DiskLruCacheFactory(AbstractC1863a aVar, long j) {
        this.f11751c = j;
        this.f11752d = aVar;
    }

    @Override // com.bumptech.glide.load.engine.p140b.DiskCache.AbstractC1856a
    /* renamed from: a */
    public DiskCache mo25025a() {
        File a = this.f11752d.mo25015a();
        if (a == null) {
            return null;
        }
        if (a.mkdirs() || (a.exists() && a.isDirectory())) {
            return DiskLruCacheWrapper.m25018b(a, this.f11751c);
        }
        return null;
    }
}
