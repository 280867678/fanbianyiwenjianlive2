package com.gg.ssp.net.x.b;

import com.gg.ssp.net.x.f.b;

/* compiled from: DbConfigs */
public enum a {
    HTTP(new b().a("ssp_http_cache.db").a(2).a(new c()).a(new b())),
    COOKIE(new b().a("ssp_http_cookie.db").a(1).a(new e()).a(new d()));
    
    private b c;

    private a(b bVar) {
        this.c = bVar;
    }

    public b a() {
        return this.c;
    }
}
