package com.google.android.gms.internal.ads;

import androidx.annotation.GuardedBy;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.C1080C;
import com.google.android.exoplayer2.util.FlacStreamMetadata;
import java.io.UnsupportedEncodingException;
import java.util.Map;

/* loaded from: classes6.dex */
public class zzahx extends zzags<String> {
    public final Object zza = new Object();
    @Nullable
    @GuardedBy("mLock")
    public final zzagx<String> zzb;

    public zzahx(int i, String str, zzagx<String> zzagxVar, @Nullable zzagw zzagwVar) {
        super(i, str, zzagwVar);
        this.zzb = zzagxVar;
    }

    @Override // com.google.android.gms.internal.ads.zzags
    public final zzagy<String> zzh(zzago zzagoVar) {
        String str;
        String str2;
        try {
            byte[] bArr = zzagoVar.zzb;
            Map<String, String> map = zzagoVar.zzc;
            String str3 = C1080C.ISO88591_NAME;
            if (map != null && (str2 = map.get("Content-Type")) != null) {
                String[] split = str2.split(";", 0);
                int i = 1;
                while (true) {
                    if (i >= split.length) {
                        break;
                    }
                    String[] split2 = split[i].trim().split(FlacStreamMetadata.SEPARATOR, 0);
                    if (split2.length == 2 && split2[0].equals("charset")) {
                        str3 = split2[1];
                        break;
                    }
                    i++;
                }
            }
            str = new String(bArr, str3);
        } catch (UnsupportedEncodingException unused) {
            str = new String(zzagoVar.zzb);
        }
        return zzagy.zzb(str, zzahp.zzb(zzagoVar));
    }

    /* renamed from: zzz */
    public void zzo(String str) {
        zzagx<String> zzagxVar;
        synchronized (this.zza) {
            zzagxVar = this.zzb;
        }
        zzagxVar.zza(str);
    }
}
