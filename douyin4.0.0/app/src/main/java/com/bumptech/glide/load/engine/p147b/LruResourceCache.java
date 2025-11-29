package com.bumptech.glide.load.engine.p147b;

import android.annotation.SuppressLint;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.load.AbstractC2119c;
import com.bumptech.glide.load.engine.Resource;
import com.bumptech.glide.load.engine.p147b.MemoryCache;
import com.bumptech.glide.util.C2279h;

/* renamed from: com.bumptech.glide.load.engine.b.i */
/* loaded from: classes.dex */
public class LruResourceCache extends C2279h<AbstractC2119c, Resource<?>> implements MemoryCache {

    /* renamed from: a */
    private MemoryCache.AbstractC2152a f13515a;

    @Override // com.bumptech.glide.load.engine.p147b.MemoryCache
    @Nullable
    /* renamed from: a */
    public /* synthetic */ Resource mo28142a(@NonNull AbstractC2119c cVar) {
        return (Resource) super.m27328d(cVar);
    }

    @Override // com.bumptech.glide.load.engine.p147b.MemoryCache
    @Nullable
    /* renamed from: b */
    public /* bridge */ /* synthetic */ Resource mo28139b(@NonNull AbstractC2119c cVar, @Nullable Resource uVar) {
        return (Resource) super.m27332b((LruResourceCache) cVar, (AbstractC2119c) uVar);
    }

    public LruResourceCache(long j) {
        super(j);
    }

    @Override // com.bumptech.glide.load.engine.p147b.MemoryCache
    /* renamed from: a */
    public void mo28141a(@NonNull MemoryCache.AbstractC2152a aVar) {
        this.f13515a = aVar;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo27335a(@NonNull AbstractC2119c cVar, @Nullable Resource<?> uVar) {
        MemoryCache.AbstractC2152a aVar = this.f13515a;
        if (aVar != null && uVar != null) {
            aVar.mo27999b(uVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a  reason: avoid collision after fix types in other method */
    public int mo27336a(@Nullable Resource<?> uVar) {
        if (uVar == null) {
            return super.mo27336a((LruResourceCache) null);
        }
        return uVar.mo27700e();
    }

    @Override // com.bumptech.glide.load.engine.p147b.MemoryCache
    @SuppressLint({"InlinedApi"})
    /* renamed from: a */
    public void mo28143a(int i) {
        if (i >= 40) {
            m27331c();
        } else if (i >= 20 || i == 15) {
            m27337a(m27334b() / 2);
        }
    }
}
