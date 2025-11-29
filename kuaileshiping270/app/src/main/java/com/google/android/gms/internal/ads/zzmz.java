package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.ShortBuffer;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* loaded from: classes6.dex */
public final class zzmz implements zzlh {
    public zzlf zze;
    public zzlf zzf;
    public zzlf zzg;
    public zzlf zzh;
    public boolean zzi;
    @Nullable
    public zzmy zzj;
    public ByteBuffer zzk;
    public ShortBuffer zzl;
    public long zzn;
    public long zzo;
    public boolean zzp;
    public float zzc = 1.0f;
    public float zzd = 1.0f;
    public ByteBuffer zzm = zzlh.zza;
    public int zzb = -1;

    public zzmz() {
        zzlf zzlfVar = zzlf.zza;
        this.zze = zzlfVar;
        this.zzf = zzlfVar;
        this.zzg = zzlfVar;
        this.zzh = zzlfVar;
        ByteBuffer byteBuffer = zzlh.zza;
        this.zzk = byteBuffer;
        this.zzl = byteBuffer.asShortBuffer();
    }

    @Override // com.google.android.gms.internal.ads.zzlh
    public final zzlf zza(zzlf zzlfVar) throws zzlg {
        if (zzlfVar.zzd == 2) {
            int i = this.zzb;
            if (i == -1) {
                i = zzlfVar.zzb;
            }
            this.zze = zzlfVar;
            zzlf zzlfVar2 = new zzlf(i, zzlfVar.zzc, 2);
            this.zzf = zzlfVar2;
            this.zzi = true;
            return zzlfVar2;
        }
        throw new zzlg(zzlfVar);
    }

    @Override // com.google.android.gms.internal.ads.zzlh
    public final ByteBuffer zzb() {
        int zza;
        zzmy zzmyVar = this.zzj;
        if (zzmyVar != null && (zza = zzmyVar.zza()) > 0) {
            if (this.zzk.capacity() < zza) {
                ByteBuffer order = ByteBuffer.allocateDirect(zza).order(ByteOrder.nativeOrder());
                this.zzk = order;
                this.zzl = order.asShortBuffer();
            } else {
                this.zzk.clear();
                this.zzl.clear();
            }
            zzmyVar.zzd(this.zzl);
            this.zzo += zza;
            this.zzk.limit(zza);
            this.zzm = this.zzk;
        }
        ByteBuffer byteBuffer = this.zzm;
        this.zzm = zzlh.zza;
        return byteBuffer;
    }

    @Override // com.google.android.gms.internal.ads.zzlh
    public final void zzc() {
        if (zzg()) {
            zzlf zzlfVar = this.zze;
            this.zzg = zzlfVar;
            zzlf zzlfVar2 = this.zzf;
            this.zzh = zzlfVar2;
            if (this.zzi) {
                this.zzj = new zzmy(zzlfVar.zzb, zzlfVar.zzc, this.zzc, this.zzd, zzlfVar2.zzb);
            } else {
                zzmy zzmyVar = this.zzj;
                if (zzmyVar != null) {
                    zzmyVar.zzc();
                }
            }
        }
        this.zzm = zzlh.zza;
        this.zzn = 0L;
        this.zzo = 0L;
        this.zzp = false;
    }

    @Override // com.google.android.gms.internal.ads.zzlh
    public final void zzd() {
        zzmy zzmyVar = this.zzj;
        if (zzmyVar != null) {
            zzmyVar.zze();
        }
        this.zzp = true;
    }

    @Override // com.google.android.gms.internal.ads.zzlh
    public final void zze(ByteBuffer byteBuffer) {
        if (byteBuffer.hasRemaining()) {
            zzmy zzmyVar = this.zzj;
            if (zzmyVar != null) {
                ShortBuffer asShortBuffer = byteBuffer.asShortBuffer();
                int remaining = byteBuffer.remaining();
                this.zzn += remaining;
                zzmyVar.zzf(asShortBuffer);
                byteBuffer.position(byteBuffer.position() + remaining);
                return;
            }
            throw null;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzlh
    public final void zzf() {
        this.zzc = 1.0f;
        this.zzd = 1.0f;
        zzlf zzlfVar = zzlf.zza;
        this.zze = zzlfVar;
        this.zzf = zzlfVar;
        this.zzg = zzlfVar;
        this.zzh = zzlfVar;
        ByteBuffer byteBuffer = zzlh.zza;
        this.zzk = byteBuffer;
        this.zzl = byteBuffer.asShortBuffer();
        this.zzm = zzlh.zza;
        this.zzb = -1;
        this.zzi = false;
        this.zzj = null;
        this.zzn = 0L;
        this.zzo = 0L;
        this.zzp = false;
    }

    @Override // com.google.android.gms.internal.ads.zzlh
    public final boolean zzg() {
        if (this.zzf.zzb != -1) {
            return Math.abs(this.zzc + (-1.0f)) >= 1.0E-4f || Math.abs(this.zzd + (-1.0f)) >= 1.0E-4f || this.zzf.zzb != this.zze.zzb;
        }
        return false;
    }

    @Override // com.google.android.gms.internal.ads.zzlh
    public final boolean zzh() {
        zzmy zzmyVar;
        return this.zzp && ((zzmyVar = this.zzj) == null || zzmyVar.zza() == 0);
    }

    public final long zzi(long j) {
        if (this.zzo < IjkMediaMeta.AV_CH_SIDE_RIGHT) {
            return (long) (this.zzc * j);
        }
        long j2 = this.zzn;
        zzmy zzmyVar = this.zzj;
        if (zzmyVar != null) {
            long zzb = j2 - zzmyVar.zzb();
            int i = this.zzh.zzb;
            int i2 = this.zzg.zzb;
            if (i == i2) {
                return zzfn.zzt(j, zzb, this.zzo);
            }
            return zzfn.zzt(j, zzb * i, this.zzo * i2);
        }
        throw null;
    }

    public final void zzj(float f) {
        if (this.zzd != f) {
            this.zzd = f;
            this.zzi = true;
        }
    }

    public final void zzk(float f) {
        if (this.zzc != f) {
            this.zzc = f;
            this.zzi = true;
        }
    }
}
