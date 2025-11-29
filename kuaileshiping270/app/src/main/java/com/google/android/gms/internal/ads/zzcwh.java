package com.google.android.gms.internal.ads;

import android.content.Context;
import android.text.TextUtils;
import android.webkit.CookieManager;
import com.google.android.exoplayer2.text.webvtt.WebvttCueParser;
import com.google.android.gms.ads.internal.zzt;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes6.dex */
public final class zzcwh implements zzcvr {
    public final CookieManager zza;

    public zzcwh(Context context) {
        this.zza = zzt.zzq().zzl(context);
    }

    @Override // com.google.android.gms.internal.ads.zzcvr
    public final void zza(Map<String, String> map) {
        if (this.zza != null) {
            if (map.get("clear") != null) {
                String str = (String) zzbgq.zzc().zzb(zzblj.zzaC);
                String cookie = this.zza.getCookie(str);
                if (cookie != null) {
                    List<String> zzf = zzfqp.zzc(zzfps.zzb(WebvttCueParser.CHAR_SEMI_COLON)).zzf(cookie);
                    for (int i = 0; i < zzf.size(); i++) {
                        CookieManager cookieManager = this.zza;
                        Iterator<String> it = zzfqp.zzc(zzfps.zzb('=')).zzd(zzf.get(i)).iterator();
                        if (it == null) {
                            throw null;
                        } else if (it.hasNext()) {
                            String valueOf = String.valueOf(it.next());
                            String valueOf2 = String.valueOf((String) zzbgq.zzc().zzb(zzblj.zzar));
                            cookieManager.setCookie(str, valueOf2.length() != 0 ? valueOf.concat(valueOf2) : new String(valueOf));
                        } else {
                            StringBuilder sb = new StringBuilder(91);
                            sb.append("position (0) must be less than the number of elements that remained (");
                            sb.append(0);
                            sb.append(")");
                            throw new IndexOutOfBoundsException(sb.toString());
                        }
                    }
                    return;
                }
                return;
            }
            String str2 = map.get("cookie");
            if (!TextUtils.isEmpty(str2)) {
                this.zza.setCookie((String) zzbgq.zzc().zzb(zzblj.zzaC), str2);
            }
        }
    }
}
