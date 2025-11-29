package tencent.p367l2;

import tencent.p118d3.LruCache;
import tencent.p212g2.Key;
import tencent.p305j2.Engine;
import tencent.p305j2.Resource;
import tencent.p367l2.MemoryCache;

/* renamed from: tencent.l2.h */
/* loaded from: classes.dex */
public class LruResourceCache extends LruCache<Key, Resource<?>> implements MemoryCache {

    /* renamed from: d */
    public MemoryCache.AbstractC3026a f13062d;

    public LruResourceCache(long j) {
        super(j);
    }

    @Override // tencent.p118d3.LruCache
    /* renamed from: b */
    public int mo7252b(Resource<?> wVar) {
        Resource<?> wVar2 = wVar;
        if (wVar2 == null) {
            return 1;
        }
        return wVar2.getSize();
    }

    @Override // tencent.p118d3.LruCache
    /* renamed from: c */
    public void mo6889c(Key mVar, Resource<?> wVar) {
        Resource<?> wVar2 = wVar;
        MemoryCache.AbstractC3026a aVar = this.f13062d;
        if (aVar != null && wVar2 != null) {
            ((Engine) aVar).f11264e.m7889a(wVar2, true);
        }
    }
}
