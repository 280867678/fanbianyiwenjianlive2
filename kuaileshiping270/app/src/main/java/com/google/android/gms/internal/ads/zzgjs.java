package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;

/* loaded from: classes6.dex */
public abstract class zzgjs extends zzgit {
    public static final Logger zzb = Logger.getLogger(zzgjs.class.getName());
    public static final boolean zzc = zzgnp.zzA();
    public zzgjt zza;

    public zzgjs() {
    }

    public /* synthetic */ zzgjs(zzgjr zzgjrVar) {
    }

    public static int zzA(int i) {
        if ((i & (-128)) == 0) {
            return 1;
        }
        if ((i & (-16384)) == 0) {
            return 2;
        }
        if (((-2097152) & i) == 0) {
            return 3;
        }
        return (i & (-268435456)) == 0 ? 4 : 5;
    }

    public static int zzB(long j) {
        int i;
        if (((-128) & j) == 0) {
            return 1;
        }
        if (j < 0) {
            return 10;
        }
        if (((-34359738368L) & j) != 0) {
            j >>>= 28;
            i = 6;
        } else {
            i = 2;
        }
        if (((-2097152) & j) != 0) {
            i += 2;
            j >>>= 14;
        }
        return (j & (-16384)) != 0 ? i + 1 : i;
    }

    public static zzgjs zzC(byte[] bArr) {
        return new zzgjp(bArr, 0, bArr.length);
    }

    public static int zzt(zzgjf zzgjfVar) {
        int zzd = zzgjfVar.zzd();
        return zzA(zzd) + zzd;
    }

    @Deprecated
    public static int zzu(int i, zzglv zzglvVar, zzgmo zzgmoVar) {
        int zzA = zzA(i << 3);
        int i2 = zzA + zzA;
        zzgin zzginVar = (zzgin) zzglvVar;
        int zzan = zzginVar.zzan();
        if (zzan == -1) {
            zzan = zzgmoVar.zza(zzginVar);
            zzginVar.zzaq(zzan);
        }
        return i2 + zzan;
    }

    public static int zzv(int i) {
        if (i >= 0) {
            return zzA(i);
        }
        return 10;
    }

    public static int zzw(zzglb zzglbVar) {
        int zza = zzglbVar.zza();
        return zzA(zza) + zza;
    }

    public static int zzx(zzglv zzglvVar, zzgmo zzgmoVar) {
        zzgin zzginVar = (zzgin) zzglvVar;
        int zzan = zzginVar.zzan();
        if (zzan == -1) {
            zzan = zzgmoVar.zza(zzginVar);
            zzginVar.zzaq(zzan);
        }
        return zzA(zzan) + zzan;
    }

    public static int zzy(String str) {
        int i;
        try {
            i = zzgnu.zze(str);
        } catch (zzgnt unused) {
            i = str.getBytes(zzgkv.zzb).length;
        }
        return zzA(i) + i;
    }

    public static int zzz(int i) {
        return zzA(i << 3);
    }

    public final void zzD() {
        if (zza() != 0) {
            throw new IllegalStateException("Did not write as much data as expected.");
        }
    }

    public final void zzE(String str, zzgnt zzgntVar) throws IOException {
        zzb.logp(Level.WARNING, "com.google.protobuf.CodedOutputStream", "inefficientWriteStringNoTag", "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) zzgntVar);
        byte[] bytes = str.getBytes(zzgkv.zzb);
        try {
            int length = bytes.length;
            zzq(length);
            zzl(bytes, 0, length);
        } catch (zzgjq e) {
            throw e;
        } catch (IndexOutOfBoundsException e2) {
            throw new zzgjq(e2);
        }
    }

    public abstract int zza();

    public abstract void zzb(byte b) throws IOException;

    public abstract void zzd(int i, boolean z) throws IOException;

    public abstract void zze(int i, zzgjf zzgjfVar) throws IOException;

    public abstract void zzf(int i, int i2) throws IOException;

    public abstract void zzg(int i) throws IOException;

    public abstract void zzh(int i, long j) throws IOException;

    public abstract void zzi(long j) throws IOException;

    public abstract void zzj(int i, int i2) throws IOException;

    public abstract void zzk(int i) throws IOException;

    public abstract void zzl(byte[] bArr, int i, int i2) throws IOException;

    public abstract void zzm(int i, String str) throws IOException;

    public abstract void zzo(int i, int i2) throws IOException;

    public abstract void zzp(int i, int i2) throws IOException;

    public abstract void zzq(int i) throws IOException;

    public abstract void zzr(int i, long j) throws IOException;

    public abstract void zzs(long j) throws IOException;
}
