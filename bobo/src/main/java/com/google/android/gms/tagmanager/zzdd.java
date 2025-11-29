package com.google.android.gms.tagmanager;

import android.util.LruCache;

final class zzdd extends LruCache<K, V> {
    private /* synthetic */ zzs zzkgu;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    zzdd(zzdc zzdc, int i, zzs zzs) {
        super(i);
        this.zzkgu = zzs;
    }

    /* access modifiers changed from: protected */
    @Override // android.util.LruCache
    public final int sizeOf(K k, V v) {
        return this.zzkgu.sizeOf(k, v);
    }
}
