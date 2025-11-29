package com.gg.ssp.net.x.d.e;

import android.text.TextUtils;
import com.gg.ssp.net.x.a.b.d;
import com.gg.ssp.net.x.d.f.e;
import com.gg.ssp.net.x.d.m;
import com.gg.ssp.net.x.n.cache.DiskCacheEntity;
import org.json.JSONObject;

/* compiled from: JSONObjectLoader */
class g extends h<JSONObject> {
    private String b = "UTF-8";
    private String c = null;

    g() {
    }

    @Override // com.gg.ssp.net.x.d.e.h
    public h<JSONObject> a() {
        return new g();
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
    public JSONObject c(e eVar) {
        eVar.c();
        this.c = d.a(eVar.a(), this.b);
        return new JSONObject(this.c);
    }

    /* renamed from: a */
    public JSONObject b(DiskCacheEntity diskCacheEntity) {
        if (diskCacheEntity == null) {
            return null;
        }
        String textContent = diskCacheEntity.getTextContent();
        if (!TextUtils.isEmpty(textContent)) {
            return new JSONObject(textContent);
        }
        return null;
    }

    @Override // com.gg.ssp.net.x.d.e.h
    public void b(e eVar) {
        a(eVar, this.c);
    }
}
