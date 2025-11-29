package com.gg.ssp.net;

import com.gg.ssp.ggs.entity.SspEntity;

/* access modifiers changed from: package-private */
/* compiled from: SspNetUtils */
public class g {
    private String a;
    private String b;
    private SspEntity.BidsBean c;

    public g(String str, String str2, SspEntity.BidsBean bidsBean) {
        this.a = str;
        this.b = str2;
        this.c = bidsBean;
    }

    public String a() {
        String str = this.a;
        return str == null ? "" : str;
    }

    public String b() {
        String str = this.b;
        return str == null ? "" : str;
    }

    public SspEntity.BidsBean c() {
        return this.c;
    }
}
