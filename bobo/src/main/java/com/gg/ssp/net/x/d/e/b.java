package com.gg.ssp.net.x.d.e;

import com.gg.ssp.net.x.a.b.d;
import com.gg.ssp.net.x.d.f.e;
import com.gg.ssp.net.x.n.cache.DiskCacheEntity;

/* compiled from: ByteArrayLoader */
class b extends h<byte[]> {
    private byte[] b;

    b() {
    }

    @Override // com.gg.ssp.net.x.d.e.h
    public h<byte[]> a() {
        return new b();
    }

    /* renamed from: a */
    public byte[] c(e eVar) {
        eVar.c();
        this.b = d.a(eVar.a());
        return this.b;
    }

    /* renamed from: a */
    public byte[] b(DiskCacheEntity diskCacheEntity) {
        byte[] bytesContent;
        if (diskCacheEntity == null || (bytesContent = diskCacheEntity.getBytesContent()) == null || bytesContent.length <= 0) {
            return null;
        }
        return bytesContent;
    }

    @Override // com.gg.ssp.net.x.d.e.h
    public void b(e eVar) {
        a(eVar, this.b);
    }
}
