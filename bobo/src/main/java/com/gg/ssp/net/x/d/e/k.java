package com.gg.ssp.net.x.d.e;

import android.text.TextUtils;
import com.gg.ssp.net.x.a.b.d;
import com.gg.ssp.net.x.d.f.e;
import com.gg.ssp.net.x.d.m;
import com.gg.ssp.net.x.n.cache.DiskCacheEntity;

/* compiled from: StringLoader */
class k extends h<String> {
    private String b = "UTF-8";
    private String c = null;

    k() {
    }

    @Override // com.gg.ssp.net.x.d.e.h
    public h<String> a() {
        return new k();
    }

    @Override // com.gg.ssp.net.x.d.e.h
    public void a(m mVar) {
        if (mVar != null) {
            String a = mVar.a();
            if (!TextUtils.isEmpty(a)) {
                this.b = a;
            }
        }
    }

    /* renamed from: a */
    public String c(e eVar) {
        eVar.c();
        this.c = d.a(eVar.a(), this.b);
        return this.c;
    }

    /* renamed from: a */
    public String b(DiskCacheEntity diskCacheEntity) {
        if (diskCacheEntity != null) {
            return diskCacheEntity.getTextContent();
        }
        return null;
    }

    @Override // com.gg.ssp.net.x.d.e.h
    public void b(e eVar) {
        a(eVar, this.c);
    }
}
