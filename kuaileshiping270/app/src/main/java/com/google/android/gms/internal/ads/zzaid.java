package com.google.android.gms.internal.ads;

import java.io.Closeable;
import java.io.IOException;

/* loaded from: classes6.dex */
public final class zzaid extends zzgpc implements Closeable {
    public static final zzgpj zza = zzgpj.zzb(zzaid.class);

    public zzaid(zzgpd zzgpdVar, zzaic zzaicVar) throws IOException {
        zzf(zzgpdVar, zzgpdVar.zzc(), zzaicVar);
    }

    @Override // com.google.android.gms.internal.ads.zzgpc, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
    }

    @Override // com.google.android.gms.internal.ads.zzgpc
    public final String toString() {
        String obj = this.zzd.toString();
        StringBuilder sb = new StringBuilder(String.valueOf(obj).length() + 7);
        sb.append("model(");
        sb.append(obj);
        sb.append(")");
        return sb.toString();
    }
}
