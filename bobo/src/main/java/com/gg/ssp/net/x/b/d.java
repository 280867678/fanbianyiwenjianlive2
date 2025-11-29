package com.gg.ssp.net.x.b;

import com.gg.ssp.net.x.a.b.f;
import com.gg.ssp.net.x.c.b;
import com.gg.ssp.net.x.f.a;

/* compiled from: DbConfigs */
final class d implements com.gg.ssp.net.x.f.d {
    d() {
    }

    @Override // com.gg.ssp.net.x.f.d
    public void a(a aVar, int i, int i2) {
        try {
            aVar.dropDb();
        } catch (b e) {
            f.b(e.getMessage(), e);
        }
    }
}
