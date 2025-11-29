package com.gg.ssp.net.x.b;

import com.gg.ssp.net.x.a.b.f;
import com.gg.ssp.net.x.f.a;
import com.gg.ssp.net.x.f.d;

/* compiled from: DbConfigs */
final class b implements d {
    b() {
    }

    @Override // com.gg.ssp.net.x.f.d
    public void a(a aVar, int i, int i2) {
        try {
            aVar.dropDb();
        } catch (com.gg.ssp.net.x.c.b e) {
            f.b(e.getMessage(), e);
        }
    }
}
