package com.danikula.videocache.p155g;

import cd.AbstractC23039;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import okhttp3.AbstractC20158w;
import okhttp3.C19971ab;
import okhttp3.C19977ad;

/* renamed from: com.danikula.videocache.g.a */
/* loaded from: classes2.dex */
public class C4449a implements AbstractC20158w {

    /* renamed from: a */
    private Map<String, String> f12973a = new HashMap();

    public C4449a() {
        this.f12973a.put("User-Agent", "Lavf/57.83.100");
        this.f12973a.put("Accept", AbstractC23039.f69749);
        this.f12973a.put("Range", "bytes=0-");
        this.f12973a.put("Icy-MetaData", "1");
        this.f12973a.put("Host", "172.16.10.25:9427");
    }

    @Override // okhttp3.AbstractC20158w
    public C19977ad intercept(AbstractC20158w.AbstractC20159a aVar) throws IOException {
        C19971ab.C19972a f = aVar.mo7636a().m8564f();
        for (String str : this.f12973a.keySet()) {
            f.m8548b(str, this.f12973a.get(str));
        }
        return aVar.mo7634a(f.m8544d());
    }
}
