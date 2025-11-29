package com.bumptech.glide.load.engine.p140b;

import android.annotation.SuppressLint;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.load.Key;
import com.bumptech.glide.load.engine.Resource;
import com.bumptech.glide.load.engine.p140b.MemoryCache;
import com.bumptech.glide.util.C1994h;

/* renamed from: com.bumptech.glide.load.engine.b.i */
/* loaded from: classes.dex */
public class LruResourceCache extends C1994h<Key, Resource<?>> implements MemoryCache {

    /* renamed from: a */
    private MemoryCache.AbstractC1867a f11771a;

    @Override // com.bumptech.glide.load.engine.p140b.MemoryCache
    @Nullable
    /* renamed from: a */
    public /* synthetic */ Resource mo25009a(@NonNull Key cVar) {
        return (Resource) super.m24195d(cVar);
    }

    @Override // com.bumptech.glide.load.engine.p140b.MemoryCache
    @Nullable
    /* renamed from: b */
    public /* bridge */ /* synthetic */ Resource mo25006b(@NonNull Key cVar, @Nullable Resource uVar) {
        return (Resource) super.m24199b((LruResourceCache) cVar, (Key) uVar);
    }

    public LruResourceCache(long j) {
        super(j);
    }

    @Override // com.bumptech.glide.load.engine.p140b.MemoryCache
    /* renamed from: a */
    public void mo25008a(@NonNull MemoryCache.AbstractC1867a aVar) {
        this.f11771a = aVar;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo24202a(@NonNull Key cVar, @Nullable Resource<?> uVar) {
        MemoryCache.AbstractC1867a aVar = this.f11771a;
        if (aVar != null && uVar != null) {
            aVar.mo24866b(uVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a  reason: avoid collision after fix types in other method */
    public int mo24203a(@Nullable Resource<?> uVar) {
        if (uVar == null) {
            return super.mo24203a((LruResourceCache) null);
        }
        return uVar.mo24567e();
    }

    @Override // com.bumptech.glide.load.engine.p140b.MemoryCache
    @SuppressLint({"InlinedApi"})
    /* renamed from: a */
    public void mo25010a(int i) {
        if (i >= 40) {
            m24198c();
        } else if (i >= 20 || i == 15) {
            m24204a(m24201b() / 2);
        }
    }
}
