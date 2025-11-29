package com.google.android.gms.internal;

public final class zzaqn extends zzaqa {
    private final zzapd zzdpz = new zzapd();

    zzaqn(zzaqc zzaqc) {
        super(zzaqc);
    }

    /* access modifiers changed from: protected */
    @Override // com.google.android.gms.internal.zzaqa
    public final void zzvf() {
        zzwv().zzvc().zzb(this.zzdpz);
        zzasm zzwz = zzwz();
        String zzvi = zzwz.zzvi();
        if (zzvi != null) {
            this.zzdpz.setAppName(zzvi);
        }
        String zzvj = zzwz.zzvj();
        if (zzvj != null) {
            this.zzdpz.setAppVersion(zzvj);
        }
    }

    public final zzapd zzxy() {
        zzxf();
        return this.zzdpz;
    }
}
