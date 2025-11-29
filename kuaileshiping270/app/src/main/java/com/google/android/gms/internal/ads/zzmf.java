package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.nio.ByteBuffer;

/* loaded from: classes6.dex */
public final class zzmf extends zzme {
    @Nullable
    public int[] zzd;
    @Nullable
    public int[] zze;

    @Override // com.google.android.gms.internal.ads.zzlh
    public final void zze(ByteBuffer byteBuffer) {
        int[] iArr = this.zze;
        if (iArr != null) {
            int position = byteBuffer.position();
            int limit = byteBuffer.limit();
            ByteBuffer zzj = zzj(((limit - position) / this.zzb.zze) * this.zzc.zze);
            while (position < limit) {
                for (int i : iArr) {
                    zzj.putShort(byteBuffer.getShort(i + i + position));
                }
                position += this.zzb.zze;
            }
            byteBuffer.position(limit);
            zzj.flip();
            return;
        }
        throw null;
    }

    @Override // com.google.android.gms.internal.ads.zzme
    public final zzlf zzi(zzlf zzlfVar) throws zzlg {
        int[] iArr = this.zzd;
        if (iArr == null) {
            return zzlf.zza;
        }
        if (zzlfVar.zzd == 2) {
            boolean z = zzlfVar.zzc != iArr.length;
            int i = 0;
            while (true) {
                int length = iArr.length;
                if (i >= length) {
                    return z ? new zzlf(zzlfVar.zzb, length, 2) : zzlf.zza;
                }
                int i2 = iArr[i];
                if (i2 < zzlfVar.zzc) {
                    z |= i2 != i;
                    i++;
                } else {
                    throw new zzlg(zzlfVar);
                }
            }
        } else {
            throw new zzlg(zzlfVar);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzme
    public final void zzk() {
        this.zze = this.zzd;
    }

    @Override // com.google.android.gms.internal.ads.zzme
    public final void zzm() {
        this.zze = null;
        this.zzd = null;
    }

    public final void zzo(@Nullable int[] iArr) {
        this.zzd = iArr;
    }
}
