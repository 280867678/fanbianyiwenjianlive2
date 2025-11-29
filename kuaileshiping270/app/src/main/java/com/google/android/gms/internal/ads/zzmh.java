package com.google.android.gms.internal.ads;

import android.media.AudioAttributes;
import android.media.AudioFormat;
import android.media.AudioTrack;
import com.google.android.exoplayer2.audio.DefaultAudioSink;

/* loaded from: classes6.dex */
public final class zzmh {
    public final zzab zza;
    public final int zzb;
    public final int zzc = 0;
    public final int zzd;
    public final int zze;
    public final int zzf;
    public final int zzg;
    public final int zzh;
    public final zzlh[] zzi;

    public zzmh(zzab zzabVar, int i, int i2, int i3, int i4, int i5, int i6, int i7, boolean z, zzlh[] zzlhVarArr) {
        this.zza = zzabVar;
        this.zzb = i;
        boolean z2 = false;
        this.zzd = i3;
        this.zze = i4;
        this.zzf = i5;
        this.zzg = i6;
        this.zzi = zzlhVarArr;
        int minBufferSize = AudioTrack.getMinBufferSize(i4, i5, i6);
        zzdy.zzf(minBufferSize != -2 ? true : z2);
        this.zzh = zzfn.zzf(minBufferSize * 4, ((int) zza(250000L)) * this.zzd, Math.max(minBufferSize, ((int) zza(DefaultAudioSink.MAX_BUFFER_DURATION_US)) * this.zzd));
    }

    public final long zza(long j) {
        return (j * this.zze) / 1000000;
    }

    public final long zzb(long j) {
        return (j * 1000000) / this.zze;
    }

    public final AudioTrack zzc(boolean z, zzg zzgVar, int i) throws zzlv {
        AudioTrack audioTrack;
        AudioFormat build;
        AudioFormat build2;
        try {
            if (zzfn.zza >= 29) {
                int i2 = this.zze;
                build2 = new AudioFormat.Builder().setSampleRate(i2).setChannelMask(this.zzf).setEncoding(this.zzg).build();
                audioTrack = new AudioTrack.Builder().setAudioAttributes(zzgVar.zza()).setAudioFormat(build2).setTransferMode(1).setBufferSizeInBytes(this.zzh).setSessionId(i).setOffloadedPlayback(false).build();
            } else if (zzfn.zza >= 21) {
                AudioAttributes zza = zzgVar.zza();
                int i3 = this.zze;
                build = new AudioFormat.Builder().setSampleRate(i3).setChannelMask(this.zzf).setEncoding(this.zzg).build();
                audioTrack = new AudioTrack(zza, build, this.zzh, 1, i);
            } else {
                int i4 = zzgVar.zzc;
                if (i == 0) {
                    audioTrack = new AudioTrack(3, this.zze, this.zzf, this.zzg, this.zzh, 1);
                } else {
                    audioTrack = new AudioTrack(3, this.zze, this.zzf, this.zzg, this.zzh, 1, i);
                }
            }
            int state = audioTrack.getState();
            if (state == 1) {
                return audioTrack;
            }
            try {
                audioTrack.release();
            } catch (Exception unused) {
            }
            throw new zzlv(state, this.zze, this.zzf, this.zzh, this.zza, false, null);
        } catch (IllegalArgumentException | UnsupportedOperationException e) {
            throw new zzlv(0, this.zze, this.zzf, this.zzh, this.zza, false, e);
        }
    }
}
