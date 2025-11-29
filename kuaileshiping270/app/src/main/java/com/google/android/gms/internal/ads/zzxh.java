package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.io.EOFException;
import java.io.IOException;

/* loaded from: classes6.dex */
public final class zzxh {
    public final zzfd zza = new zzfd(10);

    @Nullable
    public final zzdd zza(zzwq zzwqVar, @Nullable zzzr zzzrVar) throws IOException {
        zzdd zzddVar = null;
        int i = 0;
        while (true) {
            try {
                ((zzwk) zzwqVar).zzm(this.zza.zzH(), 0, 10, false);
                this.zza.zzF(0);
                if (this.zza.zzm() != 4801587) {
                    break;
                }
                this.zza.zzG(3);
                int zzj = this.zza.zzj();
                int i2 = zzj + 10;
                if (zzddVar == null) {
                    byte[] bArr = new byte[i2];
                    System.arraycopy(this.zza.zzH(), 0, bArr, 0, 10);
                    ((zzwk) zzwqVar).zzm(bArr, 10, zzj, false);
                    zzddVar = zzzt.zza(bArr, i2, zzzrVar, new zzde());
                } else {
                    ((zzwk) zzwqVar).zzl(zzj, false);
                }
                i += i2;
            } catch (EOFException unused) {
            }
        }
        zzwqVar.zzj();
        ((zzwk) zzwqVar).zzl(i, false);
        return zzddVar;
    }
}
