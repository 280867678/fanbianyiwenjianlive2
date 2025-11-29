package com.google.android.gms.internal.ads;

import android.media.AudioTrack;
import android.os.ConditionVariable;
import android.os.SystemClock;
import com.google.android.exoplayer2.audio.Ac3Util;
import com.google.android.exoplayer2.text.cea.Cea608Decoder;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.LinkedList;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* loaded from: classes6.dex */
public final class zzaqo {
    public Method zzA;
    public int zzB;
    public long zzC;
    public long zzD;
    public int zzE;
    public long zzF;
    public long zzG;
    public int zzH;
    public int zzI;
    public long zzJ;
    public long zzK;
    public long zzL;
    public float zzM;
    public zzapv[] zzN;
    public ByteBuffer[] zzO;
    public ByteBuffer zzP;
    public ByteBuffer zzQ;
    public byte[] zzR;
    public int zzS;
    public int zzT;
    public boolean zzU;
    public boolean zzV;
    public int zzW;
    public boolean zzX;
    public long zzY;
    public final zzaqp zza;
    public final zzaqv zzb;
    public final zzapv[] zzc;
    public final zzaqk zzd;
    public final ConditionVariable zze = new ConditionVariable(true);
    public final long[] zzf;
    public final zzaqg zzg;
    public final LinkedList<zzaqm> zzh;
    public AudioTrack zzi;
    public int zzj;
    public int zzk;
    public int zzl;
    public int zzm;
    public boolean zzn;
    public int zzo;
    public long zzp;
    public zzapk zzq;
    public zzapk zzr;
    public long zzs;
    public long zzt;
    public int zzu;
    public int zzv;
    public long zzw;
    public long zzx;
    public boolean zzy;
    public long zzz;

    public zzaqo(zzapt zzaptVar, zzapv[] zzapvVarArr, zzaqk zzaqkVar) {
        this.zzd = zzaqkVar;
        if (zzaxb.zza >= 18) {
            try {
                this.zzA = AudioTrack.class.getMethod("getLatency", null);
            } catch (NoSuchMethodException unused) {
            }
        }
        if (zzaxb.zza >= 19) {
            this.zzg = new zzaqh();
        } else {
            this.zzg = new zzaqg(null);
        }
        this.zza = new zzaqp();
        this.zzb = new zzaqv();
        zzapv[] zzapvVarArr2 = new zzapv[3];
        this.zzc = zzapvVarArr2;
        zzapvVarArr2[0] = new zzaqt();
        zzapv[] zzapvVarArr3 = this.zzc;
        zzapvVarArr3[1] = this.zza;
        System.arraycopy(zzapvVarArr, 0, zzapvVarArr3, 2, 0);
        this.zzc[2] = this.zzb;
        this.zzf = new long[10];
        this.zzM = 1.0f;
        this.zzI = 0;
        this.zzW = 0;
        this.zzr = zzapk.zza;
        this.zzT = -1;
        this.zzN = new zzapv[0];
        this.zzO = new ByteBuffer[0];
        this.zzh = new LinkedList<>();
    }

    private final long zzp(long j) {
        return (j * this.zzj) / 1000000;
    }

    private final long zzq(long j) {
        return (j * 1000000) / this.zzj;
    }

    private final long zzr() {
        return this.zzn ? this.zzG : this.zzF / this.zzE;
    }

    private final void zzs(long j) throws zzaqn {
        ByteBuffer byteBuffer;
        int length = this.zzN.length;
        int i = length;
        while (i >= 0) {
            if (i > 0) {
                byteBuffer = this.zzO[i - 1];
            } else {
                byteBuffer = this.zzP;
                if (byteBuffer == null) {
                    byteBuffer = zzapv.zza;
                }
            }
            if (i == length) {
                zzz(byteBuffer, j);
            } else {
                zzapv zzapvVar = this.zzN[i];
                zzapvVar.zzf(byteBuffer);
                ByteBuffer zzc = zzapvVar.zzc();
                this.zzO[i] = zzc;
                if (zzc.hasRemaining()) {
                    i++;
                }
            }
            if (!byteBuffer.hasRemaining()) {
                i--;
            } else {
                return;
            }
        }
    }

    private final void zzt() {
        ArrayList arrayList = new ArrayList();
        zzapv[] zzapvVarArr = this.zzc;
        for (int i = 0; i < 3; i++) {
            zzapv zzapvVar = zzapvVarArr[i];
            if (zzapvVar.zzi()) {
                arrayList.add(zzapvVar);
            } else {
                zzapvVar.zzd();
            }
        }
        int size = arrayList.size();
        this.zzN = (zzapv[]) arrayList.toArray(new zzapv[size]);
        this.zzO = new ByteBuffer[size];
        for (int i2 = 0; i2 < size; i2++) {
            zzapv zzapvVar2 = this.zzN[i2];
            zzapvVar2.zzd();
            this.zzO[i2] = zzapvVar2.zzc();
        }
    }

    private final void zzu() {
        this.zzw = 0L;
        this.zzv = 0;
        this.zzu = 0;
        this.zzx = 0L;
        this.zzy = false;
        this.zzz = 0L;
    }

    private final void zzv() {
        if (zzx()) {
            if (zzaxb.zza >= 21) {
                this.zzi.setVolume(this.zzM);
                return;
            }
            AudioTrack audioTrack = this.zzi;
            float f = this.zzM;
            audioTrack.setStereoVolume(f, f);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0021  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0038  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x0032 -> B:9:0x0012). Please submit an issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final boolean zzw() throws com.google.android.gms.internal.ads.zzaqn {
        /*
            r9 = this;
            int r0 = r9.zzT
            r1 = -1
            r2 = 1
            r3 = 0
            if (r0 != r1) goto L14
            boolean r0 = r9.zzn
            if (r0 == 0) goto Lf
            com.google.android.gms.internal.ads.zzapv[] r0 = r9.zzN
            int r0 = r0.length
            goto L10
        Lf:
            r0 = 0
        L10:
            r9.zzT = r0
        L12:
            r0 = 1
            goto L15
        L14:
            r0 = 0
        L15:
            int r4 = r9.zzT
            com.google.android.gms.internal.ads.zzapv[] r5 = r9.zzN
            int r6 = r5.length
            r7 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            if (r4 >= r6) goto L38
            r4 = r5[r4]
            if (r0 == 0) goto L28
            r4.zze()
        L28:
            r9.zzs(r7)
            boolean r0 = r4.zzj()
            if (r0 != 0) goto L32
            return r3
        L32:
            int r0 = r9.zzT
            int r0 = r0 + r2
            r9.zzT = r0
            goto L12
        L38:
            java.nio.ByteBuffer r0 = r9.zzQ
            if (r0 == 0) goto L44
            r9.zzz(r0, r7)
            java.nio.ByteBuffer r0 = r9.zzQ
            if (r0 == 0) goto L44
            return r3
        L44:
            r9.zzT = r1
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzaqo.zzw():boolean");
    }

    private final boolean zzx() {
        return this.zzi != null;
    }

    private final boolean zzy() {
        int i;
        return zzaxb.zza < 23 && ((i = this.zzm) == 5 || i == 6);
    }

    private final boolean zzz(ByteBuffer byteBuffer, long j) throws zzaqn {
        int i;
        if (!byteBuffer.hasRemaining()) {
            return true;
        }
        ByteBuffer byteBuffer2 = this.zzQ;
        if (byteBuffer2 != null) {
            zzawm.zzc(byteBuffer2 == byteBuffer);
        } else {
            this.zzQ = byteBuffer;
            if (zzaxb.zza < 21) {
                int remaining = byteBuffer.remaining();
                byte[] bArr = this.zzR;
                if (bArr == null || bArr.length < remaining) {
                    this.zzR = new byte[remaining];
                }
                int position = byteBuffer.position();
                byteBuffer.get(this.zzR, 0, remaining);
                byteBuffer.position(position);
                this.zzS = 0;
            }
        }
        int remaining2 = byteBuffer.remaining();
        if (zzaxb.zza < 21) {
            int zza = this.zzo - ((int) (this.zzF - (this.zzg.zza() * this.zzE)));
            if (zza > 0) {
                i = this.zzi.write(this.zzR, this.zzS, Math.min(remaining2, zza));
                if (i > 0) {
                    this.zzS += i;
                    byteBuffer.position(byteBuffer.position() + i);
                }
            } else {
                i = 0;
            }
        } else {
            i = this.zzi.write(byteBuffer, remaining2, 1);
        }
        this.zzY = SystemClock.elapsedRealtime();
        if (i >= 0) {
            boolean z = this.zzn;
            if (!z) {
                this.zzF += i;
            }
            if (i != remaining2) {
                return false;
            }
            if (z) {
                this.zzG += this.zzH;
            }
            this.zzQ = null;
            return true;
        }
        throw new zzaqn(i);
    }

    public final long zza(boolean z) {
        long j;
        long j2;
        long j3;
        long j4;
        long j5;
        zzapk zzapkVar;
        long j6;
        long j7;
        Method method;
        if (!zzx() || this.zzI == 0) {
            return Long.MIN_VALUE;
        }
        if (this.zzi.getPlayState() == 3) {
            long zzb = this.zzg.zzb();
            if (zzb != 0) {
                long nanoTime = System.nanoTime() / 1000;
                if (nanoTime - this.zzx >= 30000) {
                    long[] jArr = this.zzf;
                    int i = this.zzu;
                    jArr[i] = zzb - nanoTime;
                    this.zzu = (i + 1) % 10;
                    int i2 = this.zzv;
                    if (i2 < 10) {
                        this.zzv = i2 + 1;
                    }
                    this.zzx = nanoTime;
                    this.zzw = 0L;
                    int i3 = 0;
                    while (true) {
                        int i4 = this.zzv;
                        if (i3 >= i4) {
                            break;
                        }
                        this.zzw += this.zzf[i3] / i4;
                        i3++;
                    }
                }
                if (!zzy() && nanoTime - this.zzz >= 500000) {
                    boolean zzh = this.zzg.zzh();
                    this.zzy = zzh;
                    if (zzh) {
                        long zzd = this.zzg.zzd() / 1000;
                        long zzc = this.zzg.zzc();
                        if (zzd < this.zzK) {
                            this.zzy = false;
                        } else if (Math.abs(zzd - nanoTime) > 5000000) {
                            StringBuilder sb = new StringBuilder(136);
                            sb.append("Spurious audio timestamp (system clock mismatch): ");
                            sb.append(zzc);
                            sb.append(", ");
                            sb.append(zzd);
                            sb.append(", ");
                            sb.append(nanoTime);
                            sb.append(", ");
                            sb.append(zzb);
                            sb.toString();
                            this.zzy = false;
                        } else if (Math.abs(zzq(zzc) - zzb) > 5000000) {
                            StringBuilder sb2 = new StringBuilder(138);
                            sb2.append("Spurious audio timestamp (frame position mismatch): ");
                            sb2.append(zzc);
                            sb2.append(", ");
                            sb2.append(zzd);
                            sb2.append(", ");
                            sb2.append(nanoTime);
                            sb2.append(", ");
                            sb2.append(zzb);
                            sb2.toString();
                            this.zzy = false;
                        }
                    }
                    if (this.zzA != null && !this.zzn) {
                        try {
                            long intValue = (((Integer) method.invoke(this.zzi, null)).intValue() * 1000) - this.zzp;
                            this.zzL = intValue;
                            long max = Math.max(intValue, 0L);
                            this.zzL = max;
                            if (max > 5000000) {
                                StringBuilder sb3 = new StringBuilder(61);
                                sb3.append("Ignoring impossibly large audio latency: ");
                                sb3.append(max);
                                sb3.toString();
                                this.zzL = 0L;
                            }
                        } catch (Exception unused) {
                            this.zzA = null;
                        }
                    }
                    this.zzz = nanoTime;
                }
            }
        }
        long nanoTime2 = System.nanoTime() / 1000;
        if (this.zzy) {
            j = zzq(this.zzg.zzc() + zzp(nanoTime2 - (this.zzg.zzd() / 1000)));
        } else {
            if (this.zzv == 0) {
                j = this.zzg.zzb();
            } else {
                j = nanoTime2 + this.zzw;
            }
            if (!z) {
                j -= this.zzL;
            }
        }
        long j8 = this.zzJ;
        while (!this.zzh.isEmpty()) {
            j5 = this.zzh.getFirst().zzc;
            if (j < j5) {
                break;
            }
            zzaqm remove = this.zzh.remove();
            zzapkVar = remove.zza;
            this.zzr = zzapkVar;
            j6 = remove.zzc;
            this.zzt = j6;
            j7 = remove.zzb;
            this.zzs = j7 - this.zzJ;
        }
        if (this.zzr.zzb == 1.0f) {
            j2 = (j + this.zzs) - this.zzt;
        } else {
            if (!this.zzh.isEmpty() || this.zzb.zzn() < IjkMediaMeta.AV_CH_SIDE_RIGHT) {
                j3 = this.zzs;
                j4 = (long) (this.zzr.zzb * (j - this.zzt));
            } else {
                j3 = this.zzs;
                j4 = zzaxb.zzj(j - this.zzt, this.zzb.zzm(), this.zzb.zzn());
            }
            j2 = j4 + j3;
        }
        return j8 + j2;
    }

    public final zzapk zzc() {
        return this.zzr;
    }

    public final zzapk zzd(zzapk zzapkVar) {
        if (this.zzn) {
            zzapk zzapkVar2 = zzapk.zza;
            this.zzr = zzapkVar2;
            return zzapkVar2;
        }
        float zzl = this.zzb.zzl(zzapkVar.zzb);
        zzaqv zzaqvVar = this.zzb;
        float f = zzapkVar.zzc;
        zzaqvVar.zzk(1.0f);
        zzapk zzapkVar3 = new zzapk(zzl, 1.0f);
        zzapk zzapkVar4 = this.zzq;
        if (zzapkVar4 == null) {
            if (!this.zzh.isEmpty()) {
                zzapkVar4 = this.zzh.getLast().zza;
            } else {
                zzapkVar4 = this.zzr;
            }
        }
        if (!zzapkVar3.equals(zzapkVar4)) {
            if (zzx()) {
                this.zzq = zzapkVar3;
            } else {
                this.zzr = zzapkVar3;
            }
        }
        return this.zzr;
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00fb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void zze(java.lang.String r6, int r7, int r8, int r9, int r10, int[] r11) throws com.google.android.gms.internal.ads.zzaqi {
        /*
            Method dump skipped, instructions count: 292
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzaqo.zze(java.lang.String, int, int, int, int, int[]):void");
    }

    public final void zzf() {
        if (this.zzI == 1) {
            this.zzI = 2;
        }
    }

    public final void zzg() {
        this.zzV = false;
        if (zzx()) {
            zzu();
            this.zzg.zzf();
        }
    }

    public final void zzh() {
        this.zzV = true;
        if (zzx()) {
            this.zzK = System.nanoTime() / 1000;
            this.zzi.play();
        }
    }

    public final void zzi() throws zzaqn {
        if (!this.zzU && zzx() && zzw()) {
            this.zzg.zze(zzr());
            this.zzU = true;
        }
    }

    public final void zzj() {
        zzk();
        zzapv[] zzapvVarArr = this.zzc;
        for (int i = 0; i < 3; i++) {
            zzapvVarArr[i].zzg();
        }
        this.zzW = 0;
        this.zzV = false;
    }

    public final void zzk() {
        zzapk zzapkVar;
        if (zzx()) {
            this.zzC = 0L;
            this.zzD = 0L;
            this.zzF = 0L;
            this.zzG = 0L;
            this.zzH = 0;
            zzapk zzapkVar2 = this.zzq;
            if (zzapkVar2 != null) {
                this.zzr = zzapkVar2;
                this.zzq = null;
            } else if (!this.zzh.isEmpty()) {
                zzapkVar = this.zzh.getLast().zza;
                this.zzr = zzapkVar;
            }
            this.zzh.clear();
            this.zzs = 0L;
            this.zzt = 0L;
            this.zzP = null;
            this.zzQ = null;
            int i = 0;
            while (true) {
                zzapv[] zzapvVarArr = this.zzN;
                if (i >= zzapvVarArr.length) {
                    break;
                }
                zzapv zzapvVar = zzapvVarArr[i];
                zzapvVar.zzd();
                this.zzO[i] = zzapvVar.zzc();
                i++;
            }
            this.zzU = false;
            this.zzT = -1;
            this.zzI = 0;
            this.zzL = 0L;
            zzu();
            if (this.zzi.getPlayState() == 3) {
                this.zzi.pause();
            }
            AudioTrack audioTrack = this.zzi;
            this.zzi = null;
            this.zzg.zzg(null, false);
            this.zze.close();
            new zzaqe(this, audioTrack).start();
        }
    }

    public final void zzl(float f) {
        if (this.zzM != f) {
            this.zzM = f;
            zzv();
        }
    }

    public final boolean zzm(ByteBuffer byteBuffer, long j) throws zzaqj, zzaqn {
        long j2;
        int i;
        zzaqc zzaqcVar;
        zzaqc zzaqcVar2;
        ByteBuffer byteBuffer2 = this.zzP;
        zzawm.zzc(byteBuffer2 == null || byteBuffer == byteBuffer2);
        AudioTrack audioTrack = null;
        if (!zzx()) {
            this.zze.block();
            int i2 = this.zzW;
            if (i2 == 0) {
                audioTrack = new AudioTrack(3, this.zzj, this.zzk, this.zzm, this.zzo, 1);
            } else {
                audioTrack = new AudioTrack(3, this.zzj, this.zzk, this.zzm, this.zzo, 1, i2);
            }
            int state = this.zzi.getState();
            if (state == 1) {
                int audioSessionId = this.zzi.getAudioSessionId();
                if (this.zzW != audioSessionId) {
                    this.zzW = audioSessionId;
                    zzaqcVar2 = ((zzaqr) this.zzd).zza.zzb;
                    zzaqcVar2.zzb(audioSessionId);
                }
                this.zzg.zzg(this.zzi, zzy());
                zzv();
                this.zzX = false;
                if (this.zzV) {
                    zzh();
                }
            } else {
                try {
                    this.zzi.release();
                } catch (Exception unused) {
                } finally {
                    this.zzi = audioTrack;
                }
                throw new zzaqj(state, this.zzj, this.zzk, this.zzo);
            }
        }
        if (zzy()) {
            if (this.zzi.getPlayState() == 2) {
                this.zzX = false;
                return false;
            } else if (this.zzi.getPlayState() == 1 && this.zzg.zza() != 0) {
                return false;
            }
        }
        boolean z = this.zzX;
        boolean zzn = zzn();
        this.zzX = zzn;
        if (z && !zzn && this.zzi.getPlayState() != 1) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            long j3 = this.zzY;
            zzaqk zzaqkVar = this.zzd;
            int i3 = this.zzo;
            long zzb = zzaor.zzb(this.zzp);
            zzaqcVar = ((zzaqr) zzaqkVar).zza.zzb;
            zzaqcVar.zzc(i3, zzb, elapsedRealtime - j3);
        }
        if (this.zzP == null) {
            if (!byteBuffer.hasRemaining()) {
                return true;
            }
            if (this.zzn && this.zzH == 0) {
                int i4 = this.zzm;
                if (i4 == 7 || i4 == 8) {
                    int position = byteBuffer.position();
                    i = ((((byteBuffer.get(position + 5) & Cea608Decoder.CC_IMPLICIT_DATA_HEADER) >> 2) | ((byteBuffer.get(position + 4) & 1) << 6)) + 1) * 32;
                } else if (i4 == 5) {
                    int i5 = zzaps.zza;
                    i = Ac3Util.AC3_SYNCFRAME_AUDIO_SAMPLE_COUNT;
                } else if (i4 == 6) {
                    i = zzaps.zza(byteBuffer);
                } else {
                    StringBuilder sb = new StringBuilder(38);
                    sb.append("Unexpected audio encoding: ");
                    sb.append(i4);
                    throw new IllegalStateException(sb.toString());
                }
                this.zzH = i;
            }
            if (this.zzq != null) {
                if (!zzw()) {
                    return false;
                }
                this.zzh.add(new zzaqm(this.zzq, Math.max(0L, j), zzq(zzr()), null));
                this.zzq = null;
                zzt();
            }
            if (this.zzI == 0) {
                this.zzJ = Math.max(0L, j);
                this.zzI = 1;
            } else {
                long j4 = this.zzJ;
                if (this.zzn) {
                    j2 = this.zzD;
                } else {
                    j2 = this.zzC / this.zzB;
                }
                long zzq = j4 + zzq(j2);
                if (this.zzI == 1 && Math.abs(zzq - j) > 200000) {
                    StringBuilder sb2 = new StringBuilder(80);
                    sb2.append("Discontinuity detected [expected ");
                    sb2.append(zzq);
                    sb2.append(", got ");
                    sb2.append(j);
                    sb2.append("]");
                    sb2.toString();
                    this.zzI = 2;
                }
                if (this.zzI == 2) {
                    this.zzJ += j - zzq;
                    this.zzI = 1;
                    ((zzaqr) this.zzd).zza.zzh = true;
                }
            }
            if (this.zzn) {
                this.zzD += this.zzH;
            } else {
                this.zzC += byteBuffer.remaining();
            }
            this.zzP = byteBuffer;
        }
        if (this.zzn) {
            zzz(this.zzP, j);
        } else {
            zzs(j);
        }
        if (this.zzP.hasRemaining()) {
            return false;
        }
        this.zzP = null;
        return true;
    }

    public final boolean zzn() {
        if (zzx()) {
            if (zzr() > this.zzg.zza()) {
                return true;
            }
            if (zzy() && this.zzi.getPlayState() == 2 && this.zzi.getPlaybackHeadPosition() == 0) {
                return true;
            }
        }
        return false;
    }

    public final boolean zzo() {
        return !zzx() || (this.zzU && !zzn());
    }
}
