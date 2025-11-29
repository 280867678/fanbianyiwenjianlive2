package com.google.android.gms.internal;

import java.util.HashMap;
import java.util.Map;

public final class zzdjd {
    private zzbs zzkjc;
    private final Map<String, zzbs> zzksg;

    private zzdjd() {
        this.zzksg = new HashMap();
    }

    public final zzdjd zzb(String str, zzbs zzbs) {
        this.zzksg.put(str, zzbs);
        return this;
    }

    public final zzdjc zzbjc() {
        return new zzdjc(this.zzksg, this.zzkjc);
    }

    public final zzdjd zzl(zzbs zzbs) {
        this.zzkjc = zzbs;
        return this;
    }
}
