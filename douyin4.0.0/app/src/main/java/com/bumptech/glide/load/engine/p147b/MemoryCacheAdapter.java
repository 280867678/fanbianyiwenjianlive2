package com.bumptech.glide.load.engine.p147b;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.load.AbstractC2119c;
import com.bumptech.glide.load.engine.Resource;
import com.bumptech.glide.load.engine.p147b.MemoryCache;

/* renamed from: com.bumptech.glide.load.engine.b.k */
/* loaded from: classes.dex */
public class MemoryCacheAdapter implements MemoryCache {

    /* renamed from: a */
    private MemoryCache.AbstractC2152a f13516a;

    @Override // com.bumptech.glide.load.engine.p147b.MemoryCache
    /* renamed from: a */
    public long mo28145a() {
        return 0L;
    }

    @Override // com.bumptech.glide.load.engine.p147b.MemoryCache
    @Nullable
    /* renamed from: a */
    public Resource<?> mo28142a(@NonNull AbstractC2119c cVar) {
        return null;
    }

    @Override // com.bumptech.glide.load.engine.p147b.MemoryCache
    /* renamed from: a */
    public void mo28144a(float f) {
    }

    @Override // com.bumptech.glide.load.engine.p147b.MemoryCache
    /* renamed from: a */
    public void mo28143a(int i) {
    }

    @Override // com.bumptech.glide.load.engine.p147b.MemoryCache
    /* renamed from: b */
    public long mo28140b() {
        return 0L;
    }

    @Override // com.bumptech.glide.load.engine.p147b.MemoryCache
    /* renamed from: c */
    public void mo28138c() {
    }

    @Override // com.bumptech.glide.load.engine.p147b.MemoryCache
    @Nullable
    /* renamed from: b */
    public Resource<?> mo28139b(@NonNull AbstractC2119c cVar, @Nullable Resource<?> uVar) {
        if (uVar == null) {
            return null;
        }
        this.f13516a.mo27999b(uVar);
        return null;
    }

    @Override // com.bumptech.glide.load.engine.p147b.MemoryCache
    /* renamed from: a */
    public void mo28141a(@NonNull MemoryCache.AbstractC2152a aVar) {
        this.f13516a = aVar;
    }
}
