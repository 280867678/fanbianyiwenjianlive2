package com.google.android.gms.internal;

import java.io.IOException;

public final class zzfkr extends zzfjm<zzfkr> implements Cloneable {
    private static volatile zzfkr[] zzpre;
    private String key = "";
    private String value = "";

    public zzfkr() {
        this.zzpnc = null;
        this.zzpfd = -1;
    }

    public static zzfkr[] zzdba() {
        if (zzpre == null) {
            synchronized (zzfjq.zzpnk) {
                if (zzpre == null) {
                    zzpre = new zzfkr[0];
                }
            }
        }
        return zzpre;
    }

    /* access modifiers changed from: private */
    /* renamed from: zzdbb */
    public zzfkr clone() {
        try {
            return (zzfkr) super.clone();
        } catch (CloneNotSupportedException e) {
            throw new AssertionError(e);
        }
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zzfkr)) {
            return false;
        }
        zzfkr zzfkr = (zzfkr) obj;
        String str = this.key;
        if (str == null) {
            if (zzfkr.key != null) {
                return false;
            }
        } else if (!str.equals(zzfkr.key)) {
            return false;
        }
        String str2 = this.value;
        if (str2 == null) {
            if (zzfkr.value != null) {
                return false;
            }
        } else if (!str2.equals(zzfkr.value)) {
            return false;
        }
        return (this.zzpnc == null || this.zzpnc.isEmpty()) ? zzfkr.zzpnc == null || zzfkr.zzpnc.isEmpty() : this.zzpnc.equals(zzfkr.zzpnc);
    }

    public final int hashCode() {
        int hashCode = (getClass().getName().hashCode() + 527) * 31;
        String str = this.key;
        int i = 0;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.value;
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
            if (zzcvt == 10) {
                this.key = zzfjj.readString();
            } else if (zzcvt == 18) {
                this.value = zzfjj.readString();
            } else if (!super.zza(zzfjj, zzcvt)) {
                return this;
            }
        }
    }

    @Override // com.google.android.gms.internal.zzfjm, com.google.android.gms.internal.zzfjs
    public final void zza(zzfjk zzfjk) throws IOException {
        String str = this.key;
        if (str != null && !str.equals("")) {
            zzfjk.zzn(1, this.key);
        }
        String str2 = this.value;
        if (str2 != null && !str2.equals("")) {
            zzfjk.zzn(2, this.value);
        }
        super.zza(zzfjk);
    }

    /* Return type fixed from 'com.google.android.gms.internal.zzfjm' to match base method */
    @Override // com.google.android.gms.internal.zzfjm
    public final /* synthetic */ zzfkr zzdaf() throws CloneNotSupportedException {
        return (zzfkr) clone();
    }

    @Override // com.google.android.gms.internal.zzfjm, com.google.android.gms.internal.zzfjs
    public final /* synthetic */ zzfjs zzdag() throws CloneNotSupportedException {
        return (zzfkr) clone();
    }

    /* access modifiers changed from: protected */
    @Override // com.google.android.gms.internal.zzfjm, com.google.android.gms.internal.zzfjs
    public final int zzq() {
        int zzq = super.zzq();
        String str = this.key;
        if (str != null && !str.equals("")) {
            zzq += zzfjk.zzo(1, this.key);
        }
        String str2 = this.value;
        return (str2 == null || str2.equals("")) ? zzq : zzq + zzfjk.zzo(2, this.value);
    }
}
