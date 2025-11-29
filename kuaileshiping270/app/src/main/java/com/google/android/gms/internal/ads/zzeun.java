package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.dynamic.ObjectWrapper;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class zzeun implements zzevn<zzeuo> {
    public final String zza;
    public final zzfxb zzb;
    public final ScheduledExecutorService zzc;
    public final zzenu zzd;
    public final Context zze;
    public final zzfef zzf;
    public final zzenq zzg;
    public final zzdww zzh;

    public zzeun(zzfxb zzfxbVar, ScheduledExecutorService scheduledExecutorService, String str, zzenu zzenuVar, Context context, zzfef zzfefVar, zzenq zzenqVar, zzdww zzdwwVar) {
        this.zzb = zzfxbVar;
        this.zzc = scheduledExecutorService;
        this.zza = str;
        this.zzd = zzenuVar;
        this.zze = context;
        this.zzf = zzfefVar;
        this.zzg = zzenqVar;
        this.zzh = zzdwwVar;
    }

    public static /* synthetic */ zzfxa zza(final zzeun zzeunVar) {
        String str;
        if (((Boolean) zzbgq.zzc().zzb(zzblj.zzhp)).booleanValue()) {
            str = zzeunVar.zzf.zzf.toLowerCase(Locale.ROOT);
        } else {
            str = zzeunVar.zzf.zzf;
        }
        Map<String, List<Bundle>> zza = zzeunVar.zzd.zza(zzeunVar.zza, str);
        final ArrayList arrayList = new ArrayList();
        Iterator<E> it = ((zzfsw) zza).entrySet().iterator();
        while (true) {
            final Bundle bundle = null;
            if (!it.hasNext()) {
                break;
            }
            Map.Entry entry = (Map.Entry) it.next();
            final String str2 = (String) entry.getKey();
            final List list = (List) entry.getValue();
            Bundle bundle2 = zzeunVar.zzf.zzd.zzm;
            if (bundle2 != null) {
                bundle = bundle2.getBundle(str2);
            }
            arrayList.add(zzfwq.zzf((zzfwh) zzfwq.zzo(zzfwh.zzw(zzfwq.zzl(new zzfvw() { // from class: com.google.android.gms.internal.ads.zzeul
                @Override // com.google.android.gms.internal.ads.zzfvw
                public final zzfxa zza() {
                    return zzeun.this.zzc(str2, list, bundle);
                }
            }, zzeunVar.zzb)), ((Long) zzbgq.zzc().zzb(zzblj.zzbd)).longValue(), TimeUnit.MILLISECONDS, zzeunVar.zzc), Throwable.class, new zzfpv() { // from class: com.google.android.gms.internal.ads.zzeuh
                @Override // com.google.android.gms.internal.ads.zzfpv
                public final Object apply(Object obj) {
                    Throwable th = (Throwable) obj;
                    String valueOf = String.valueOf(str2);
                    zzciz.zzg(valueOf.length() != 0 ? "Error calling adapter: ".concat(valueOf) : new String("Error calling adapter: "));
                    return null;
                }
            }, zzeunVar.zzb));
        }
        for (Map.Entry entry2 : ((zzfsw) zzeunVar.zzd.zzb()).entrySet()) {
            final zzeny zzenyVar = (zzeny) entry2.getValue();
            final String str3 = zzenyVar.zza;
            Bundle bundle3 = zzeunVar.zzf.zzd.zzm;
            final Bundle bundle4 = bundle3 != null ? bundle3.getBundle(str3) : null;
            arrayList.add(zzfwq.zzf((zzfwh) zzfwq.zzo(zzfwh.zzw(zzfwq.zzl(new zzfvw() { // from class: com.google.android.gms.internal.ads.zzeuk
                @Override // com.google.android.gms.internal.ads.zzfvw
                public final zzfxa zza() {
                    return zzeun.this.zzd(str3, zzenyVar, bundle4);
                }
            }, zzeunVar.zzb)), ((Long) zzbgq.zzc().zzb(zzblj.zzbd)).longValue(), TimeUnit.MILLISECONDS, zzeunVar.zzc), Throwable.class, new zzfpv() { // from class: com.google.android.gms.internal.ads.zzeui
                @Override // com.google.android.gms.internal.ads.zzfpv
                public final Object apply(Object obj) {
                    Throwable th = (Throwable) obj;
                    String valueOf = String.valueOf(str3);
                    zzciz.zzg(valueOf.length() != 0 ? "Error calling adapter: ".concat(valueOf) : new String("Error calling adapter: "));
                    return null;
                }
            }, zzeunVar.zzb));
        }
        return zzfwq.zzc(arrayList).zza(new Callable() { // from class: com.google.android.gms.internal.ads.zzeum
            @Override // java.util.concurrent.Callable
            public final Object call() {
                List<zzfxa> list2 = arrayList;
                JSONArray jSONArray = new JSONArray();
                for (zzfxa zzfxaVar : list2) {
                    if (((JSONObject) zzfxaVar.get()) != null) {
                        jSONArray.put(zzfxaVar.get());
                    }
                }
                if (jSONArray.length() == 0) {
                    return null;
                }
                return new zzeuo(jSONArray.toString());
            }
        }, zzeunVar.zzb);
    }

    private final zzfxa<JSONObject> zze(String str, List<Bundle> list, Bundle bundle, boolean z, boolean z2) throws RemoteException {
        zzbzo zzbzoVar;
        zzbzo zza;
        zzcjr zzcjrVar = new zzcjr();
        if (z2) {
            this.zzg.zzb(str);
            zza = this.zzg.zza(str);
        } else {
            try {
                zza = this.zzh.zza(str);
            } catch (RemoteException e) {
                zzciz.zzh("Couldn't create RTB adapter : ", e);
                zzbzoVar = null;
            }
        }
        zzbzoVar = zza;
        if (zzbzoVar != null) {
            zzenx zzenxVar = new zzenx(str, zzbzoVar, zzcjrVar);
            if (z) {
                zzbzoVar.zzh(ObjectWrapper.wrap(this.zze), this.zza, bundle, list.get(0), this.zzf.zze, zzenxVar);
            } else {
                zzenxVar.zzb();
            }
            return zzcjrVar;
        }
        throw null;
    }

    @Override // com.google.android.gms.internal.ads.zzevn
    public final zzfxa<zzeuo> zzb() {
        return zzfwq.zzl(new zzfvw() { // from class: com.google.android.gms.internal.ads.zzeuj
            @Override // com.google.android.gms.internal.ads.zzfvw
            public final zzfxa zza() {
                return zzeun.zza(zzeun.this);
            }
        }, this.zzb);
    }

    public final /* synthetic */ zzfxa zzc(String str, List list, Bundle bundle) throws Exception {
        return zze(str, list, bundle, true, true);
    }

    public final /* synthetic */ zzfxa zzd(String str, zzeny zzenyVar, Bundle bundle) throws Exception {
        return zze(str, Collections.singletonList(zzenyVar.zzd), bundle, zzenyVar.zzb, zzenyVar.zzc);
    }
}
