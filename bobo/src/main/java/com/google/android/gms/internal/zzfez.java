package com.google.android.gms.internal;

import java.io.IOException;

/* access modifiers changed from: package-private */
public class zzfez extends zzfey {
    protected final byte[] zzjng;

    zzfez(byte[] bArr) {
        this.zzjng = bArr;
    }

    @Override // com.google.android.gms.internal.zzfes
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zzfes) || size() != ((zzfes) obj).size()) {
            return false;
        }
        if (size() == 0) {
            return true;
        }
        if (!(obj instanceof zzfez)) {
            return obj.equals(this);
        }
        zzfez zzfez = (zzfez) obj;
        int zzcvp = zzcvp();
        int zzcvp2 = zzfez.zzcvp();
        if (zzcvp == 0 || zzcvp2 == 0 || zzcvp == zzcvp2) {
            return zza(zzfez, 0, size());
        }
        return false;
    }

    @Override // com.google.android.gms.internal.zzfes
    public int size() {
        return this.zzjng.length;
    }

    /* access modifiers changed from: package-private */
    @Override // com.google.android.gms.internal.zzfes
    public final void zza(zzfer zzfer) throws IOException {
        zzfer.zzd(this.zzjng, zzcvq(), size());
    }

    /* access modifiers changed from: package-private */
    @Override // com.google.android.gms.internal.zzfey
    public final boolean zza(zzfes zzfes, int i, int i2) {
        if (i2 <= zzfes.size()) {
            int i3 = i + i2;
            if (i3 > zzfes.size()) {
                int size = zzfes.size();
                StringBuilder sb = new StringBuilder(59);
                sb.append("Ran off end of other: ");
                sb.append(i);
                sb.append(", ");
                sb.append(i2);
                sb.append(", ");
                sb.append(size);
                throw new IllegalArgumentException(sb.toString());
            } else if (!(zzfes instanceof zzfez)) {
                return zzfes.zzx(i, i3).equals(zzx(0, i2));
            } else {
                zzfez zzfez = (zzfez) zzfes;
                byte[] bArr = this.zzjng;
                byte[] bArr2 = zzfez.zzjng;
                int zzcvq = zzcvq() + i2;
                int zzcvq2 = zzcvq();
                int zzcvq3 = zzfez.zzcvq() + i;
                while (zzcvq2 < zzcvq) {
                    if (bArr[zzcvq2] != bArr2[zzcvq3]) {
                        return false;
                    }
                    zzcvq2++;
                    zzcvq3++;
                }
                return true;
            }
        } else {
            int size2 = size();
            StringBuilder sb2 = new StringBuilder(40);
            sb2.append("Length too large: ");
            sb2.append(i2);
            sb2.append(size2);
            throw new IllegalArgumentException(sb2.toString());
        }
    }

    /* access modifiers changed from: protected */
    @Override // com.google.android.gms.internal.zzfes
    public void zzb(byte[] bArr, int i, int i2, int i3) {
        System.arraycopy(this.zzjng, i, bArr, i2, i3);
    }

    @Override // com.google.android.gms.internal.zzfes
    public final zzffb zzcvm() {
        return zzffb.zzb(this.zzjng, zzcvq(), size(), true);
    }

    /* access modifiers changed from: protected */
    public int zzcvq() {
        return 0;
    }

    /* access modifiers changed from: protected */
    @Override // com.google.android.gms.internal.zzfes
    public final int zzg(int i, int i2, int i3) {
        return zzffz.zza(i, this.zzjng, zzcvq() + i2, i3);
    }

    @Override // com.google.android.gms.internal.zzfes
    public byte zzkn(int i) {
        return this.zzjng[i];
    }

    @Override // com.google.android.gms.internal.zzfes
    public final zzfes zzx(int i, int i2) {
        int zzh = zzh(i, i2, size());
        return zzh == 0 ? zzfes.zzpfg : new zzfev(this.zzjng, zzcvq() + i, zzh);
    }
}
