package com.google.android.gms.internal.ads;

import android.media.MediaCodec;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import androidx.annotation.GuardedBy;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicReference;

@RequiresApi(23)
/* loaded from: classes6.dex */
public final class zznw {
    @GuardedBy("MESSAGE_PARAMS_INSTANCE_POOL")
    public static final ArrayDeque<zznv> zza = new ArrayDeque<>();
    public static final Object zzb = new Object();
    public final MediaCodec zzc;
    public final HandlerThread zzd;
    public Handler zze;
    public final AtomicReference<RuntimeException> zzf = new AtomicReference<>();
    public final zzeb zzg;
    public boolean zzh;

    public zznw(MediaCodec mediaCodec, HandlerThread handlerThread) {
        zzeb zzebVar = new zzeb(zzdz.zza);
        this.zzc = mediaCodec;
        this.zzd = handlerThread;
        this.zzg = zzebVar;
    }

    public static /* bridge */ /* synthetic */ void zza(zznw zznwVar, Message message) {
        int i = message.what;
        zznv zznvVar = null;
        if (i == 0) {
            zznvVar = (zznv) message.obj;
            int i2 = zznvVar.zza;
            int i3 = zznvVar.zzb;
            try {
                zznwVar.zzc.queueInputBuffer(i2, 0, zznvVar.zzc, zznvVar.zze, zznvVar.zzf);
            } catch (RuntimeException e) {
                zznwVar.zzf.set(e);
            }
        } else if (i == 1) {
            zznvVar = (zznv) message.obj;
            int i4 = zznvVar.zza;
            int i5 = zznvVar.zzb;
            MediaCodec.CryptoInfo cryptoInfo = zznvVar.zzd;
            long j = zznvVar.zze;
            int i6 = zznvVar.zzf;
            try {
                synchronized (zzb) {
                    zznwVar.zzc.queueSecureInputBuffer(i4, 0, cryptoInfo, j, i6);
                }
            } catch (RuntimeException e2) {
                zznwVar.zzf.set(e2);
            }
        } else if (i != 2) {
            zznwVar.zzf.set(new IllegalStateException(String.valueOf(message.what)));
        } else {
            zznwVar.zzg.zze();
        }
        if (zznvVar != null) {
            synchronized (zza) {
                zza.add(zznvVar);
            }
        }
    }

    public static zznv zzg() {
        synchronized (zza) {
            if (zza.isEmpty()) {
                return new zznv();
            }
            return zza.removeFirst();
        }
    }

    private final void zzh() {
        RuntimeException andSet = this.zzf.getAndSet(null);
        if (andSet != null) {
            throw andSet;
        }
    }

    @Nullable
    public static byte[] zzi(@Nullable byte[] bArr, @Nullable byte[] bArr2) {
        if (bArr == null) {
            return bArr2;
        }
        if (bArr2 != null) {
            int length = bArr2.length;
            int length2 = bArr.length;
            if (length >= length2) {
                System.arraycopy(bArr, 0, bArr2, 0, length2);
                return bArr2;
            }
        }
        return Arrays.copyOf(bArr, bArr.length);
    }

    @Nullable
    public static int[] zzj(@Nullable int[] iArr, @Nullable int[] iArr2) {
        if (iArr == null) {
            return iArr2;
        }
        if (iArr2 != null) {
            int length = iArr2.length;
            int length2 = iArr.length;
            if (length >= length2) {
                System.arraycopy(iArr, 0, iArr2, 0, length2);
                return iArr2;
            }
        }
        return Arrays.copyOf(iArr, iArr.length);
    }

    public final void zzb() {
        if (this.zzh) {
            try {
                Handler handler = this.zze;
                int i = zzfn.zza;
                handler.removeCallbacksAndMessages(null);
                this.zzg.zzc();
                this.zze.obtainMessage(2).sendToTarget();
                this.zzg.zza();
                zzh();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                throw new IllegalStateException(e);
            }
        }
    }

    public final void zzc(int i, int i2, int i3, long j, int i4) {
        zzh();
        zznv zzg = zzg();
        zzg.zza(i, 0, i3, j, i4);
        Handler handler = this.zze;
        int i5 = zzfn.zza;
        handler.obtainMessage(0, zzg).sendToTarget();
    }

    public final void zzd(int i, int i2, zzcx zzcxVar, long j, int i3) {
        zzh();
        zznv zzg = zzg();
        zzg.zza(i, 0, 0, j, 0);
        MediaCodec.CryptoInfo cryptoInfo = zzg.zzd;
        cryptoInfo.numSubSamples = zzcxVar.zzf;
        cryptoInfo.numBytesOfClearData = zzj(zzcxVar.zzd, cryptoInfo.numBytesOfClearData);
        cryptoInfo.numBytesOfEncryptedData = zzj(zzcxVar.zze, cryptoInfo.numBytesOfEncryptedData);
        byte[] zzi = zzi(zzcxVar.zzb, cryptoInfo.key);
        if (zzi != null) {
            cryptoInfo.key = zzi;
            byte[] zzi2 = zzi(zzcxVar.zza, cryptoInfo.iv);
            if (zzi2 != null) {
                cryptoInfo.iv = zzi2;
                cryptoInfo.mode = zzcxVar.zzc;
                if (zzfn.zza >= 24) {
                    cryptoInfo.setPattern(new MediaCodec.CryptoInfo.Pattern(zzcxVar.zzg, zzcxVar.zzh));
                }
                this.zze.obtainMessage(1, zzg).sendToTarget();
                return;
            }
            throw null;
        }
        throw null;
    }

    public final void zze() {
        if (this.zzh) {
            zzb();
            this.zzd.quit();
        }
        this.zzh = false;
    }

    public final void zzf() {
        if (!this.zzh) {
            this.zzd.start();
            this.zze = new zznu(this, this.zzd.getLooper());
            this.zzh = true;
        }
    }
}
