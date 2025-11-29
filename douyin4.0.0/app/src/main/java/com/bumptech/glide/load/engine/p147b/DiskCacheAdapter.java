package com.bumptech.glide.load.engine.p147b;

import com.bumptech.glide.load.AbstractC2119c;
import com.bumptech.glide.load.engine.p147b.DiskCache;
import java.io.File;

/* renamed from: com.bumptech.glide.load.engine.b.b */
/* loaded from: classes.dex */
public class DiskCacheAdapter implements DiskCache {
    @Override // com.bumptech.glide.load.engine.p147b.DiskCache
    /* renamed from: a */
    public File mo28156a(AbstractC2119c cVar) {
        return null;
    }

    @Override // com.bumptech.glide.load.engine.p147b.DiskCache
    /* renamed from: a */
    public void mo28157a() {
    }

    @Override // com.bumptech.glide.load.engine.p147b.DiskCache
    /* renamed from: a */
    public void mo28155a(AbstractC2119c cVar, DiskCache.AbstractC2142b bVar) {
    }

    @Override // com.bumptech.glide.load.engine.p147b.DiskCache
    /* renamed from: b */
    public void mo28152b(AbstractC2119c cVar) {
    }

    /* compiled from: DiskCacheAdapter.java */
    /* renamed from: com.bumptech.glide.load.engine.b.b$a */
    /* loaded from: classes.dex */
    public static final class C2143a implements DiskCache.AbstractC2141a {
        @Override // com.bumptech.glide.load.engine.p147b.DiskCache.AbstractC2141a
        /* renamed from: a */
        public DiskCache mo28158a() {
            return new DiskCacheAdapter();
        }
    }
}
