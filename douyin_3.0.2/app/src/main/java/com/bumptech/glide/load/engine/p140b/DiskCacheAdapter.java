package com.bumptech.glide.load.engine.p140b;

import com.bumptech.glide.load.Key;
import com.bumptech.glide.load.engine.p140b.DiskCache;
import java.io.File;

/* renamed from: com.bumptech.glide.load.engine.b.b */
/* loaded from: classes.dex */
public class DiskCacheAdapter implements DiskCache {
    @Override // com.bumptech.glide.load.engine.p140b.DiskCache
    /* renamed from: a */
    public File mo25023a(Key cVar) {
        return null;
    }

    @Override // com.bumptech.glide.load.engine.p140b.DiskCache
    /* renamed from: a */
    public void mo25024a() {
    }

    @Override // com.bumptech.glide.load.engine.p140b.DiskCache
    /* renamed from: a */
    public void mo25022a(Key cVar, DiskCache.AbstractC1857b bVar) {
    }

    @Override // com.bumptech.glide.load.engine.p140b.DiskCache
    /* renamed from: b */
    public void mo25019b(Key cVar) {
    }

    /* compiled from: DiskCacheAdapter.java */
    /* renamed from: com.bumptech.glide.load.engine.b.b$a */
    /* loaded from: classes.dex */
    public static final class C1858a implements DiskCache.AbstractC1856a {
        @Override // com.bumptech.glide.load.engine.p140b.DiskCache.AbstractC1856a
        /* renamed from: a */
        public DiskCache mo25025a() {
            return new DiskCacheAdapter();
        }
    }
}
