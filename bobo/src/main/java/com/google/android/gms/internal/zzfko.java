package com.google.android.gms.internal;

import java.io.IOException;

public final class zzfko extends zzfjm<zzfko> implements Cloneable {
    private String version = "";
    private int zziyd = 0;
    private String zzpqg = "";

    public zzfko() {
        this.zzpnc = null;
        this.zzpfd = -1;
    }

    /* access modifiers changed from: private */
    /* renamed from: zzdax */
    public zzfko clone() {
        try {
            return (zzfko) super.clone();
        } catch (CloneNotSupportedException e) {
            throw new AssertionError(e);
        }
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zzfko)) {
            return false;
        }
        zzfko zzfko = (zzfko) obj;
        if (this.zziyd != zzfko.zziyd) {
            return false;
        }
        String str = this.zzpqg;
        if (str == null) {
            if (zzfko.zzpqg != null) {
                return false;
            }
        } else if (!str.equals(zzfko.zzpqg)) {
            return false;
        }
        String str2 = this.version;
        if (str2 == null) {
            if (zzfko.version != null) {
                return false;
            }
        } else if (!str2.equals(zzfko.version)) {
            return false;
        }
        return (this.zzpnc == null || this.zzpnc.isEmpty()) ? zzfko.zzpnc == null || zzfko.zzpnc.isEmpty() : this.zzpnc.equals(zzfko.zzpnc);
    }

    public final int hashCode() {
        int hashCode = (((getClass().getName().hashCode() + 527) * 31) + this.zziyd) * 31;
        String str = this.zzpqg;
        int i = 0;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.version;
        int hashCode3 = (hashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        if (this.zzpnc != null && !this.zzpnc.isEmpty()) {
            i = this.zzpnc.hashCode();
        }
        return hashCode3 + i;
    }

    @Override // com.google.android.gms.internal.zzfjs
    public final /* synthetic */ zzfjs zza(zzfjj zzfjj) throws IOException {
        while (true) {
            int zzcvt = zzfjj.zzcvt();
            if (zzcvt == 0) {
                return this;
            }
            if (zzcvt == 8) {
                this.zziyd = zzfjj.zzcvw();
            } else if (zzcvt == 18) {
                this.zzpqg = zzfjj.readString();
            } else if (zzcvt == 26) {
                this.version = zzfjj.readString();
            } else if (!super.zza(zzfjj, zzcvt)) {
                return this;
            }
        }
    }

    @Override // com.google.android.gms.internal.zzfjm, com.google.android.gms.internal.zzfjs
    public final void zza(zzfjk zzfjk) throws IOException {
        int i = this.zziyd;
        if (i != 0) {
            zzfjk.zzaa(1, i);
        }
        String str = this.zzpqg;
        if (str != null && !str.equals("")) {
            zzfjk.zzn(2, this.zzpqg);
        }
        String str2 = this.version;
        if (str2 != null && !str2.equals("")) {
            zzfjk.zzn(3, this.version);
        }
        super.zza(zzfjk);
    }

    /* Return type fixed from 'com.google.android.gms.internal.zzfjm' to match base method */
    @Override // com.google.android.gms.internal.zzfjm
    public final /* synthetic */ zzfko zzdaf() throws CloneNotSupportedException {
        return (zzfko) clone();
    }

    @Override // com.google.android.gms.internal.zzfjm, com.google.android.gms.internal.zzfjs
    public final /* synthetic */ zzfjs zzdag() throws CloneNotSupportedException {
        return (zzfko) clone();
    }

    /* access modifiers changed from: protected */
    @Override // com.google.android.gms.internal.zzfjm, com.google.android.gms.internal.zzfjs
    public final int zzq() {
        int zzq = super.zzq();
        int i = this.zziyd;
        if (i != 0) {
            zzq += zzfjk.zzad(1, i);
        }
        String str = this.zzpqg;
        if (str != null && !str.equals("")) {
            zzq += zzfjk.zzo(2, this.zzpqg);
        }
        String str2 = this.version;
        return (str2 == null || str2.equals("")) ? zzq : zzq + zzfjk.zzo(3, this.version);
    }
}
