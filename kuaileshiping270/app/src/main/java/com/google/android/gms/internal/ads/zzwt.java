package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.io.EOFException;
import java.io.IOException;
import org.checkerframework.dataflow.qual.Pure;

/* loaded from: classes6.dex */
public final class zzwt {
    public static int zza(zzwq zzwqVar, byte[] bArr, int i, int i2) throws IOException {
        int i3 = 0;
        while (i3 < i2) {
            int zza = zzwqVar.zza(bArr, i + i3, i2 - i3);
            if (zza == -1) {
                break;
            }
            i3 += zza;
        }
        return i3;
    }

    @Pure
    public static void zzb(boolean z, @Nullable String str) throws zzbj {
        if (!z) {
            throw zzbj.zza(str, null);
        }
    }

    public static boolean zzc(zzwq zzwqVar, byte[] bArr, int i, int i2, boolean z) throws IOException {
        try {
            return zzwqVar.zzm(bArr, 0, i2, z);
        } catch (EOFException e) {
            if (z) {
                return false;
            }
            throw e;
        }
    }

    public static boolean zzd(zzwq zzwqVar, byte[] bArr, int i, int i2) throws IOException {
        try {
            ((zzwk) zzwqVar).zzn(bArr, i, i2, false);
            return true;
        } catch (EOFException unused) {
            return false;
        }
    }

    public static boolean zze(zzwq zzwqVar, int i) throws IOException {
        try {
            ((zzwk) zzwqVar).zzo(i, false);
            return true;
        } catch (EOFException unused) {
            return false;
        }
    }
}
