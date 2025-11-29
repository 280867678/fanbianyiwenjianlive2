package com.google.android.gms.internal.ads;

import com.google.android.exoplayer2.C1080C;
import java.io.EOFException;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import java.util.logging.Level;
import java.util.logging.Logger;

/* loaded from: classes6.dex */
public abstract class zzaib implements zzaic {
    public static final Logger zzb = Logger.getLogger(zzaib.class.getName());
    public final ThreadLocal<ByteBuffer> zza = new zzaia(this);

    public abstract zzaif zza(String str, byte[] bArr, String str2);

    @Override // com.google.android.gms.internal.ads.zzaic
    public final zzaif zzb(zzgpd zzgpdVar, zzaig zzaigVar) throws IOException {
        int zza;
        long j;
        long zzb2 = zzgpdVar.zzb();
        this.zza.get().rewind().limit(8);
        do {
            zza = zzgpdVar.zza(this.zza.get());
            if (zza == 8) {
                this.zza.get().rewind();
                long zze = zzaie.zze(this.zza.get());
                byte[] bArr = null;
                if (zze >= 8 || zze <= 1) {
                    byte[] bArr2 = new byte[4];
                    this.zza.get().get(bArr2);
                    try {
                        String str = new String(bArr2, C1080C.ISO88591_NAME);
                        if (zze == 1) {
                            this.zza.get().limit(16);
                            zzgpdVar.zza(this.zza.get());
                            this.zza.get().position(8);
                            j = zzaie.zzf(this.zza.get()) - 16;
                        } else {
                            j = zze == 0 ? zzgpdVar.zzc() - zzgpdVar.zzb() : zze - 8;
                        }
                        if ("uuid".equals(str)) {
                            this.zza.get().limit(this.zza.get().limit() + 16);
                            zzgpdVar.zza(this.zza.get());
                            bArr = new byte[16];
                            for (int position = this.zza.get().position() - 16; position < this.zza.get().position(); position++) {
                                bArr[position - (this.zza.get().position() - 16)] = this.zza.get().get(position);
                            }
                            j -= 16;
                        }
                        long j2 = j;
                        zzaif zza2 = zza(str, bArr, zzaigVar instanceof zzaif ? ((zzaif) zzaigVar).zza() : "");
                        zza2.zzc(zzaigVar);
                        this.zza.get().rewind();
                        zza2.zzb(zzgpdVar, this.zza.get(), j2, this);
                        return zza2;
                    } catch (UnsupportedEncodingException e) {
                        throw new RuntimeException(e);
                    }
                } else {
                    Logger logger = zzb;
                    Level level = Level.SEVERE;
                    StringBuilder sb = new StringBuilder(80);
                    sb.append("Plausibility check failed: size < 8 (size = ");
                    sb.append(zze);
                    sb.append("). Stop parsing!");
                    logger.logp(level, "com.coremedia.iso.AbstractBoxParser", "parseBox", sb.toString());
                    return null;
                }
            }
        } while (zza >= 0);
        zzgpdVar.zze(zzb2);
        throw new EOFException();
    }
}
