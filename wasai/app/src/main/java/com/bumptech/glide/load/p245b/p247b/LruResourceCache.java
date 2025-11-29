package com.bumptech.glide.load.p245b.p247b;

import android.annotation.SuppressLint;
import com.bumptech.glide.load.Key;
import com.bumptech.glide.load.p245b.Resource;
import com.bumptech.glide.load.p245b.p247b.MemoryCache;
import com.bumptech.glide.p241g.C2724g;

/* renamed from: com.bumptech.glide.load.b.b.g */
/* loaded from: classes.dex */
public class LruResourceCache extends C2724g<Key, Resource<?>> implements MemoryCache {

    /* renamed from: a */
    private MemoryCache.AbstractC2767a f13833a;

    @Override // com.bumptech.glide.load.p245b.p247b.MemoryCache
    /* renamed from: a */
    public /* synthetic */ Resource mo10971a(Key gVar) {
        return (Resource) super.m11218c(gVar);
    }

    @Override // com.bumptech.glide.load.p245b.p247b.MemoryCache
    /* renamed from: b */
    public /* bridge */ /* synthetic */ Resource mo10970b(Key gVar, Resource vVar) {
        return (Resource) super.m11220b((LruResourceCache) gVar, (Key) vVar);
    }

    public LruResourceCache(long j) {
        super(j);
    }

    @Override // com.bumptech.glide.load.p245b.p247b.MemoryCache
    /* renamed from: a */
    public void mo10972a(MemoryCache.AbstractC2767a aVar) {
        this.f13833a = aVar;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo10739a(Key gVar, Resource<?> vVar) {
        MemoryCache.AbstractC2767a aVar = this.f13833a;
        if (aVar != null && vVar != null) {
            aVar.mo10873b(vVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a  reason: avoid collision after fix types in other method */
    public int mo10975a(Resource<?> vVar) {
        if (vVar == null) {
            return super.mo10975a((LruResourceCache) null);
        }
        return vVar.mo10528e();
    }

    @Override // com.bumptech.glide.load.p245b.p247b.MemoryCache
    @SuppressLint({"InlinedApi"})
    /* renamed from: a */
    public void mo10973a(int i) {
        if (i >= 40) {
            m11224a();
        } else if (i >= 20 || i == 15) {
            m11223a(m11222b() / 2);
        }
    }
}
