package com.bumptech.glide.load.p245b.p247b;

import com.bumptech.glide.load.p245b.p247b.DiskCache;
import java.io.File;

/* renamed from: com.bumptech.glide.load.b.b.d */
/* loaded from: classes.dex */
public class DiskLruCacheFactory implements DiskCache.AbstractC2761a {

    /* renamed from: a */
    private final long f13824a;

    /* renamed from: b */
    private final AbstractC2765a f13825b;

    /* compiled from: DiskLruCacheFactory.java */
    /* renamed from: com.bumptech.glide.load.b.b.d$a */
    /* loaded from: classes.dex */
    public interface AbstractC2765a {
        /* renamed from: a */
        File mo10978a();
    }

    public DiskLruCacheFactory(AbstractC2765a aVar, long j) {
        this.f13824a = j;
        this.f13825b = aVar;
    }

    @Override // com.bumptech.glide.load.p245b.p247b.DiskCache.AbstractC2761a
    /* renamed from: a */
    public DiskCache mo10983a() {
        File a = this.f13825b.mo10978a();
        if (a == null) {
            return null;
        }
        if (a.mkdirs() || (a.exists() && a.isDirectory())) {
            return DiskLruCacheWrapper.m10979a(a, this.f13824a);
        }
        return null;
    }
}
