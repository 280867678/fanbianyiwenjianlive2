package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.nio.ByteBuffer;

/* loaded from: classes6.dex */
public abstract class zzgoy implements zzaif {
    public static final zzgpj zza = zzgpj.zzb(zzgoy.class);
    public final String zzb;
    public long zze;
    public zzgpd zzg;
    public zzaig zzh;
    public ByteBuffer zzi;
    public long zzf = -1;
    public ByteBuffer zzj = null;
    public boolean zzd = true;
    public boolean zzc = true;

    public zzgoy(String str) {
        this.zzb = str;
    }

    private final synchronized void zzd() {
        if (!this.zzd) {
            try {
                zzgpj zzgpjVar = zza;
                String str = this.zzb;
                zzgpjVar.zza(str.length() != 0 ? "mem mapping ".concat(str) : new String("mem mapping "));
                this.zzi = this.zzg.zzd(this.zze, this.zzf);
                this.zzd = true;
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzaif
    public final String zza() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.ads.zzaif
    public final void zzb(zzgpd zzgpdVar, ByteBuffer byteBuffer, long j, zzaic zzaicVar) throws IOException {
        this.zze = zzgpdVar.zzb();
        byteBuffer.remaining();
        this.zzf = j;
        this.zzg = zzgpdVar;
        zzgpdVar.zze(zzgpdVar.zzb() + j);
        this.zzd = false;
        this.zzc = false;
        zzg();
    }

    @Override // com.google.android.gms.internal.ads.zzaif
    public final void zzc(zzaig zzaigVar) {
        this.zzh = zzaigVar;
    }

    public abstract void zzf(ByteBuffer byteBuffer);

    public final synchronized void zzg() {
        String str;
        zzd();
        zzgpj zzgpjVar = zza;
        String str2 = this.zzb;
        if (str2.length() != 0) {
            str = "parsing details of ".concat(str2);
        } else {
            str = new String("parsing details of ");
        }
        zzgpjVar.zza(str);
        ByteBuffer byteBuffer = this.zzi;
        if (byteBuffer != null) {
            this.zzc = true;
            byteBuffer.rewind();
            zzf(byteBuffer);
            if (byteBuffer.remaining() > 0) {
                this.zzj = byteBuffer.slice();
            }
            this.zzi = null;
        }
    }
}
