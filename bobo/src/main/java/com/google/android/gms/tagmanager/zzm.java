package com.google.android.gms.tagmanager;

import android.content.Context;
import android.net.Uri;
import com.google.android.gms.internal.zzbg;
import com.google.android.gms.internal.zzbh;
import com.google.android.gms.internal.zzbs;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* access modifiers changed from: package-private */
public class zzm extends zzgi {
    private static final String ID = zzbg.ARBITRARY_PIXEL.toString();
    private static final String URL = zzbh.URL.toString();
    private static final String zzkcx = zzbh.ADDITIONAL_PARAMS.toString();
    private static final String zzkcy = zzbh.UNREPEATABLE.toString();
    private static String zzkcz;
    private static final Set<String> zzkda = new HashSet();
    private final Context mContext;
    private final zza zzkdb;

    public interface zza {
        zzby zzbdq();
    }

    static {
        String str = ID;
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 17);
        sb.append("gtm_");
        sb.append(str);
        sb.append("_unrepeatable");
        zzkcz = sb.toString();
    }

    public zzm(Context context) {
        this(context, new zzn(context));
    }

    private zzm(Context context, zza zza2) {
        super(ID, URL);
        this.zzkdb = zza2;
        this.mContext = context;
    }

    private final synchronized boolean zzla(String str) {
        if (zzkda.contains(str)) {
            return true;
        }
        if (!this.mContext.getSharedPreferences(zzkcz, 0).contains(str)) {
            return false;
        }
        zzkda.add(str);
        return true;
    }

    @Override // com.google.android.gms.tagmanager.zzgi
    public final void zzx(Map<String, zzbs> map) {
        String zzb = map.get(zzkcy) != null ? zzgk.zzb(map.get(zzkcy)) : null;
        if (zzb == null || !zzla(zzb)) {
            Uri.Builder buildUpon = Uri.parse(zzgk.zzb(map.get(URL))).buildUpon();
            zzbs zzbs = map.get(zzkcx);
            if (zzbs != null) {
                Object zzg = zzgk.zzg(zzbs);
                if (!(zzg instanceof List)) {
                    String valueOf = String.valueOf(buildUpon.build().toString());
                    zzdj.e(valueOf.length() != 0 ? "ArbitraryPixel: additional params not a list: not sending partial hit: ".concat(valueOf) : new String("ArbitraryPixel: additional params not a list: not sending partial hit: "));
                    return;
                }
                for (Object obj : (List) zzg) {
                    if (!(obj instanceof Map)) {
                        String valueOf2 = String.valueOf(buildUpon.build().toString());
                        zzdj.e(valueOf2.length() != 0 ? "ArbitraryPixel: additional params contains non-map: not sending partial hit: ".concat(valueOf2) : new String("ArbitraryPixel: additional params contains non-map: not sending partial hit: "));
                        return;
                    }
                    for (Map.Entry entry : ((Map) obj).entrySet()) {
                        buildUpon.appendQueryParameter(entry.getKey().toString(), entry.getValue().toString());
                    }
                }
            }
            String uri = buildUpon.build().toString();
            this.zzkdb.zzbdq().zzll(uri);
            String valueOf3 = String.valueOf(uri);
            zzdj.v(valueOf3.length() != 0 ? "ArbitraryPixel: url = ".concat(valueOf3) : new String("ArbitraryPixel: url = "));
            if (zzb != null) {
                synchronized (zzm.class) {
                    zzkda.add(zzb);
                    zzfu.zze(this.mContext, zzkcz, zzb, "true");
                }
            }
        }
    }
}
