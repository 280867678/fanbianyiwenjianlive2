package com.bumptech.glide.load.engine.p140b;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.load.Key;
import com.bumptech.glide.load.engine.Resource;
import com.bumptech.glide.load.engine.p140b.MemoryCache;

/* renamed from: com.bumptech.glide.load.engine.b.k */
/* loaded from: classes.dex */
public class MemoryCacheAdapter implements MemoryCache {

    /* renamed from: a */
    private MemoryCache.AbstractC1867a f11772a;

    @Override // com.bumptech.glide.load.engine.p140b.MemoryCache
    /* renamed from: a */
    public long mo25012a() {
        return 0L;
    }

    @Override // com.bumptech.glide.load.engine.p140b.MemoryCache
    @Nullable
    /* renamed from: a */
    public Resource<?> mo25009a(@NonNull Key cVar) {
        return null;
    }

    @Override // com.bumptech.glide.load.engine.p140b.MemoryCache
    /* renamed from: a */
    public void mo25011a(float f) {
    }

    @Override // com.bumptech.glide.load.engine.p140b.MemoryCache
    /* renamed from: a */
    public void mo25010a(int i) {
    }

    @Override // com.bumptech.glide.load.engine.p140b.MemoryCache
    /* renamed from: b */
    public long mo25007b() {
        return 0L;
    }

    @Override // com.bumptech.glide.load.engine.p140b.MemoryCache
    /* renamed from: c */
    public void mo25005c() {
    }

    @Override // com.bumptech.glide.load.engine.p140b.MemoryCache
    @Nullable
    /* renamed from: b */
    public Resource<?> mo25006b(@NonNull Key cVar, @Nullable Resource<?> uVar) {
        if (uVar == null) {
            return null;
        }
        this.f11772a.mo24866b(uVar);
        return null;
    }

    @Override // com.bumptech.glide.load.engine.p140b.MemoryCache
    /* renamed from: a */
    public void mo25008a(@NonNull MemoryCache.AbstractC1867a aVar) {
        this.f11772a = aVar;
    }
}
