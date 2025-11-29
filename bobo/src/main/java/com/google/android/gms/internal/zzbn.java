package com.google.android.gms.internal;

import java.io.IOException;

public final class zzbn extends zzfjm<zzbn> {
    private static volatile zzbn[] zzwt;
    public int key = 0;
    public int value = 0;

    public zzbn() {
        this.zzpnc = null;
        this.zzpfd = -1;
    }

    public static zzbn[] zzu() {
        if (zzwt == null) {
            synchronized (zzfjq.zzpnk) {
                if (zzwt == null) {
                    zzwt = new zzbn[0];
                }
            }
        }
        return zzwt;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zzbn)) {
            return false;
        }
        zzbn zzbn = (zzbn) obj;
        if (this.key == zzbn.key && this.value == zzbn.value) {
            return (this.zzpnc == null || this.zzpnc.isEmpty()) ? zzbn.zzpnc == null || zzbn.zzpnc.isEmpty() : this.zzpnc.equals(zzbn.zzpnc);
        }
        return false;
    }

    public final int hashCode() {
        return ((((((getClass().getName().hashCode() + 527) * 31) + this.key) * 31) + this.value) * 31) + ((this.zzpnc == null || this.zzpnc.isEmpty()) ? 0 : this.zzpnc.hashCode());
    }

    @Override // com.google.android.gms.internal.zzfjs
    public final /* synthetic */ zzfjs zza(zzfjj zzfjj) throws IOException {
        while (true) {
            int zzcvt = zzfjj.zzcvt();
            if (zzcvt == 0) {
                return this;
            }
            if (zzcvt == 8) {
                this.key = zzfjj.zzcwi();
            } else if (zzcvt == 16) {
                this.value = zzfjj.zzcwi();
            } else if (!super.zza(zzfjj, zzcvt)) {
                return this;
            }
        }
    }

    @Override // com.google.android.gms.internal.zzfjm, com.google.android.gms.internal.zzfjs
    public final void zza(zzfjk zzfjk) throws IOException {
        zzfjk.zzaa(1, this.key);
        zzfjk.zzaa(2, this.value);
        super.zza(zzfjk);
    }

    /* access modifiers changed from: protected */
    @Override // com.google.android.gms.internal.zzfjm, com.google.android.gms.internal.zzfjs
    public final int zzq() {
        return super.zzq() + zzfjk.zzad(1, this.key) + zzfjk.zzad(2, this.value);
    }
}
