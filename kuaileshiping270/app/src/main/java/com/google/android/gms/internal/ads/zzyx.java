package com.google.android.gms.internal.ads;

import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.IOException;

/* loaded from: classes6.dex */
public final class zzyx {
    public final ByteArrayOutputStream zza = new ByteArrayOutputStream(512);
    public final DataOutputStream zzb = new DataOutputStream(this.zza);

    public static void zzb(DataOutputStream dataOutputStream, String str) throws IOException {
        dataOutputStream.writeBytes(str);
        dataOutputStream.writeByte(0);
    }

    public final byte[] zza(zzyw zzywVar) {
        this.zza.reset();
        try {
            zzb(this.zzb, zzywVar.zza);
            String str = zzywVar.zzb;
            if (str == null) {
                str = "";
            }
            zzb(this.zzb, str);
            this.zzb.writeLong(zzywVar.zzc);
            this.zzb.writeLong(zzywVar.zzd);
            this.zzb.write(zzywVar.zze);
            this.zzb.flush();
            return this.zza.toByteArray();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
