package com.google.android.gms.internal;

import java.io.IOException;

public final class zzfks extends zzfjm<zzfks> implements Cloneable {
    private int zzprf = -1;
    private int zzprg = 0;

    public zzfks() {
        this.zzpnc = null;
        this.zzpfd = -1;
    }

    /* access modifiers changed from: private */
    /* renamed from: zzas */
    public final zzfks zza(zzfjj zzfjj) throws IOException {
        while (true) {
            int zzcvt = zzfjj.zzcvt();
            if (zzcvt == 0) {
                return this;
            }
            if (zzcvt == 8) {
                zzfjj.getPosition();
                int zzcvw = zzfjj.zzcvw();
                switch (zzcvw) {
                    default:
                        StringBuilder sb = new StringBuilder(43);
                        sb.append(zzcvw);
                        sb.append(" is not a valid enum NetworkType");
                        throw new IllegalArgumentException(sb.toString());
                    case -1:
                    case 0:
                    case 1:
                    case 2:
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                    case 7:
                    case 8:
                    case 9:
                    case 10:
                    case 11:
                    case 12:
                    case 13:
                    case 14:
                    case 15:
                    case 16:
                    case 17:
                        this.zzprf = zzcvw;
                        continue;
                }
            } else if (zzcvt == 16) {
                try {
                    int zzcvw2 = zzfjj.zzcvw();
                    if (zzcvw2 != 100) {
                        switch (zzcvw2) {
                            case 0:
                            case 1:
                            case 2:
                            case 3:
                            case 4:
                            case 5:
                            case 6:
                            case 7:
                            case 8:
                            case 9:
                            case 10:
                            case 11:
                            case 12:
                            case 13:
                            case 14:
                            case 15:
                            case 16:
                                break;
                            default:
                                StringBuilder sb2 = new StringBuilder(45);
                                sb2.append(zzcvw2);
                                sb2.append(" is not a valid enum MobileSubtype");
                                throw new IllegalArgumentException(sb2.toString());
                        }
                    }
                    this.zzprg = zzcvw2;
                } catch (IllegalArgumentException unused) {
                    zzfjj.zzmg(zzfjj.getPosition());
                    zza(zzfjj, zzcvt);
                }
            } else if (!super.zza(zzfjj, zzcvt)) {
                return this;
            }
        }
    }

    /* access modifiers changed from: private */
    /* renamed from: zzdbc */
    public zzfks clone() {
        try {
            return (zzfks) super.clone();
        } catch (CloneNotSupportedException e) {
            throw new AssertionError(e);
        }
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zzfks)) {
            return false;
        }
        zzfks zzfks = (zzfks) obj;
        if (this.zzprf == zzfks.zzprf && this.zzprg == zzfks.zzprg) {
            return (this.zzpnc == null || this.zzpnc.isEmpty()) ? zzfks.zzpnc == null || zzfks.zzpnc.isEmpty() : this.zzpnc.equals(zzfks.zzpnc);
        }
        return false;
    }

    public final int hashCode() {
        return ((((((getClass().getName().hashCode() + 527) * 31) + this.zzprf) * 31) + this.zzprg) * 31) + ((this.zzpnc == null || this.zzpnc.isEmpty()) ? 0 : this.zzpnc.hashCode());
    }

    @Override // com.google.android.gms.internal.zzfjm, com.google.android.gms.internal.zzfjs
    public final void zza(zzfjk zzfjk) throws IOException {
        int i = this.zzprf;
        if (i != -1) {
            zzfjk.zzaa(1, i);
        }
        int i2 = this.zzprg;
        if (i2 != 0) {
            zzfjk.zzaa(2, i2);
        }
        super.zza(zzfjk);
    }

    /* Return type fixed from 'com.google.android.gms.internal.zzfjm' to match base method */
    @Override // com.google.android.gms.internal.zzfjm
    public final /* synthetic */ zzfks zzdaf() throws CloneNotSupportedException {
        return (zzfks) clone();
    }

    @Override // com.google.android.gms.internal.zzfjm, com.google.android.gms.internal.zzfjs
    public final /* synthetic */ zzfjs zzdag() throws CloneNotSupportedException {
        return (zzfks) clone();
    }

    /* access modifiers changed from: protected */
    @Override // com.google.android.gms.internal.zzfjm, com.google.android.gms.internal.zzfjs
    public final int zzq() {
        int zzq = super.zzq();
        int i = this.zzprf;
        if (i != -1) {
            zzq += zzfjk.zzad(1, i);
        }
        int i2 = this.zzprg;
        return i2 != 0 ? zzq + zzfjk.zzad(2, i2) : zzq;
    }
}
