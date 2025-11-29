package com.google.android.gms.internal.ads;

import android.media.AudioTrack;
import android.os.SystemClock;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.C1080C;
import com.google.android.flexbox.FlexboxHelper;
import java.lang.reflect.Method;

/* loaded from: classes6.dex */
public final class zzmd {
    public long zzA;
    public long zzB;
    public long zzC;
    public boolean zzD;
    public long zzE;
    public long zzF;
    public final zzmc zza;
    public final long[] zzb;
    @Nullable
    public AudioTrack zzc;
    public int zzd;
    public int zze;
    @Nullable
    public zzmb zzf;
    public int zzg;
    public boolean zzh;
    public long zzi;
    public float zzj;
    public boolean zzk;
    public long zzl;
    public long zzm;
    @Nullable
    public Method zzn;
    public long zzo;
    public boolean zzp;
    public boolean zzq;
    public long zzr;
    public long zzs;
    public long zzt;
    public long zzu;
    public int zzv;
    public int zzw;
    public long zzx;
    public long zzy;
    public long zzz;

    public zzmd(zzmc zzmcVar) {
        this.zza = zzmcVar;
        if (zzfn.zza >= 18) {
            try {
                this.zzn = AudioTrack.class.getMethod("getLatency", null);
            } catch (NoSuchMethodException unused) {
            }
        }
        this.zzb = new long[10];
    }

    private final long zzm(long j) {
        return (j * 1000000) / this.zzg;
    }

    private final long zzn() {
        AudioTrack audioTrack = this.zzc;
        if (audioTrack == null) {
            throw null;
        } else if (this.zzx != C1080C.TIME_UNSET) {
            return Math.min(this.zzA, this.zzz + ((((SystemClock.elapsedRealtime() * 1000) - this.zzx) * this.zzg) / 1000000));
        } else {
            int playState = audioTrack.getPlayState();
            if (playState == 1) {
                return 0L;
            }
            long playbackHeadPosition = audioTrack.getPlaybackHeadPosition() & FlexboxHelper.MEASURE_SPEC_WIDTH_MASK;
            if (this.zzh) {
                if (playState == 2) {
                    if (playbackHeadPosition == 0) {
                        this.zzu = this.zzs;
                    }
                    playState = 2;
                }
                playbackHeadPosition += this.zzu;
            }
            if (zzfn.zza <= 29) {
                if (playbackHeadPosition == 0 && this.zzs > 0 && playState == 3) {
                    if (this.zzy == C1080C.TIME_UNSET) {
                        this.zzy = SystemClock.elapsedRealtime();
                    }
                    return this.zzs;
                }
                this.zzy = C1080C.TIME_UNSET;
            }
            if (this.zzs > playbackHeadPosition) {
                this.zzt++;
            }
            this.zzs = playbackHeadPosition;
            return playbackHeadPosition + (this.zzt << 32);
        }
    }

    private final void zzo() {
        this.zzl = 0L;
        this.zzw = 0;
        this.zzv = 0;
        this.zzm = 0L;
        this.zzC = 0L;
        this.zzF = 0L;
        this.zzk = false;
    }

    public final int zza(long j) {
        return this.zze - ((int) (j - (zzn() * this.zzd)));
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x0191  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x023b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final long zzb(boolean r22) {
        /*
            Method dump skipped, instructions count: 575
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzmd.zzb(boolean):long");
    }

    public final long zzc(long j) {
        return zzk.zzd(zzm(-zzn()));
    }

    public final void zzd(long j) {
        this.zzz = zzn();
        this.zzx = SystemClock.elapsedRealtime() * 1000;
        this.zzA = j;
    }

    public final void zze() {
        zzo();
        this.zzc = null;
        this.zzf = null;
    }

    public final void zzf(AudioTrack audioTrack, boolean z, int i, int i2, int i3) {
        this.zzc = audioTrack;
        this.zzd = i2;
        this.zze = i3;
        this.zzf = new zzmb(audioTrack);
        this.zzg = audioTrack.getSampleRate();
        this.zzh = false;
        boolean zzR = zzfn.zzR(i);
        this.zzq = zzR;
        this.zzi = zzR ? zzm(i3 / i2) : -9223372036854775807L;
        this.zzs = 0L;
        this.zzt = 0L;
        this.zzu = 0L;
        this.zzp = false;
        this.zzx = C1080C.TIME_UNSET;
        this.zzy = C1080C.TIME_UNSET;
        this.zzr = 0L;
        this.zzo = 0L;
        this.zzj = 1.0f;
    }

    public final void zzg() {
        zzmb zzmbVar = this.zzf;
        if (zzmbVar != null) {
            zzmbVar.zze();
            return;
        }
        throw null;
    }

    public final boolean zzh(long j) {
        if (j > zzn()) {
            return true;
        }
        if (!this.zzh) {
            return false;
        }
        AudioTrack audioTrack = this.zzc;
        if (audioTrack != null) {
            return audioTrack.getPlayState() == 2 && zzn() == 0;
        }
        throw null;
    }

    public final boolean zzi() {
        AudioTrack audioTrack = this.zzc;
        if (audioTrack != null) {
            return audioTrack.getPlayState() == 3;
        }
        throw null;
    }

    public final boolean zzj(long j) {
        return this.zzy != C1080C.TIME_UNSET && j > 0 && SystemClock.elapsedRealtime() - this.zzy >= 200;
    }

    public final boolean zzk(long j) {
        zzlw zzlwVar;
        long j2;
        zzlw zzlwVar2;
        zzls zzlsVar;
        AudioTrack audioTrack = this.zzc;
        if (audioTrack != null) {
            int playState = audioTrack.getPlayState();
            if (this.zzh) {
                if (playState == 2) {
                    this.zzp = false;
                    return false;
                } else if (playState == 1) {
                    if (zzn() == 0) {
                        return false;
                    }
                    playState = 1;
                }
            }
            boolean z = this.zzp;
            boolean zzh = zzh(j);
            this.zzp = zzh;
            if (z && !zzh && playState != 1) {
                zzmc zzmcVar = this.zza;
                int i = this.zze;
                long zzd = zzk.zzd(this.zzi);
                zzmn zzmnVar = (zzmn) zzmcVar;
                zzlwVar = zzmnVar.zza.zzk;
                if (zzlwVar != null) {
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    j2 = zzmnVar.zza.zzM;
                    zzlwVar2 = zzmnVar.zza.zzk;
                    zzlsVar = ((zzmu) zzlwVar2).zza.zzc;
                    zzlsVar.zzt(i, zzd, elapsedRealtime - j2);
                }
            }
            return true;
        }
        throw null;
    }

    public final boolean zzl() {
        zzo();
        if (this.zzx != C1080C.TIME_UNSET) {
            return false;
        }
        zzmb zzmbVar = this.zzf;
        if (zzmbVar != null) {
            zzmbVar.zze();
            return true;
        }
        throw null;
    }
}
