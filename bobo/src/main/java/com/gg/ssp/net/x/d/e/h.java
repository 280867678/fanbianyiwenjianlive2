package com.gg.ssp.net.x.d.e;

import android.text.TextUtils;
import com.gg.ssp.net.x.d.f.e;
import com.gg.ssp.net.x.d.l;
import com.gg.ssp.net.x.d.m;
import com.gg.ssp.net.x.n.cache.DiskCacheEntity;
import com.gg.ssp.net.x.n.cache.LruDiskCache;
import java.util.Date;

/* compiled from: Loader */
public abstract class h<T> {
    protected l a;

    public abstract h<T> a();

    public void a(m mVar) {
    }

    public abstract T b(DiskCacheEntity diskCacheEntity);

    public abstract void b(e eVar);

    public abstract T c(e eVar);

    public void a(l lVar) {
        this.a = lVar;
    }

    /* access modifiers changed from: protected */
    public void a(e eVar, String str) {
        a(eVar, str, null);
    }

    /* access modifiers changed from: protected */
    public void a(e eVar, byte[] bArr) {
        a(eVar, null, bArr);
    }

    private void a(e eVar, String str, byte[] bArr) {
        if (!TextUtils.isEmpty(str) || (bArr != null && bArr.length > 0)) {
            DiskCacheEntity diskCacheEntity = new DiskCacheEntity();
            diskCacheEntity.setKey(eVar.e());
            diskCacheEntity.setLastAccess(System.currentTimeMillis());
            diskCacheEntity.setEtag(eVar.n());
            diskCacheEntity.setExpires(eVar.l());
            diskCacheEntity.setLastModify(new Date(eVar.m()));
            diskCacheEntity.setTextContent(str);
            diskCacheEntity.setBytesContent(bArr);
            LruDiskCache.getDiskCache(eVar.o().r()).put(diskCacheEntity);
        }
    }
}
