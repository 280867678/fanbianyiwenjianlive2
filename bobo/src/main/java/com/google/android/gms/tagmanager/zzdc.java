package com.google.android.gms.tagmanager;

import android.annotation.TargetApi;
import android.util.LruCache;

/* access modifiers changed from: package-private */
@TargetApi(12)
public final class zzdc<K, V> implements zzp<K, V> {
    private LruCache<K, V> zzkgt;

    zzdc(int i, zzs<K, V> zzs) {
        this.zzkgt = new zzdd(this, 1048576, zzs);
    }

    @Override // com.google.android.gms.tagmanager.zzp
    public final V get(K k) {
        return this.zzkgt.get(k);
    }

    @Override // com.google.android.gms.tagmanager.zzp
    public final void zzf(K k, V v) {
        this.zzkgt.put(k, v);
    }
}
