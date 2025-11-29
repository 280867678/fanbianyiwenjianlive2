package com.google.android.gms.internal.ads;

import android.content.Context;
import android.location.Location;
import android.os.Bundle;
import com.google.ads.mediation.admob.AdMobAdapter;
import com.google.android.gms.ads.RequestConfiguration;
import com.google.android.gms.ads.query.AdInfo;
import com.google.android.gms.ads.query.QueryInfo;
import com.google.android.gms.ads.search.SearchAdRequest;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.Set;

/* loaded from: classes6.dex */
public final class zzbfh {
    public static final zzbfh zza = new zzbfh();

    public final zzbfd zza(Context context, zzbjg zzbjgVar) {
        List list;
        Context context2;
        zzbeu zzbeuVar;
        String str;
        Date zzp = zzbjgVar.zzp();
        long time = zzp != null ? zzp.getTime() : -1L;
        String zzm = zzbjgVar.zzm();
        int zza2 = zzbjgVar.zza();
        Set<String> zzt = zzbjgVar.zzt();
        if (!zzt.isEmpty()) {
            list = Collections.unmodifiableList(new ArrayList(zzt));
            context2 = context;
        } else {
            context2 = context;
            list = null;
        }
        boolean zzv = zzbjgVar.zzv(context2);
        Location zzd = zzbjgVar.zzd();
        Bundle zzg = zzbjgVar.zzg(AdMobAdapter.class);
        AdInfo zzj = zzbjgVar.zzj();
        if (zzj != null) {
            QueryInfo queryInfo = zzj.getQueryInfo();
            zzbeuVar = new zzbeu(zzbjgVar.zzj().getAdString(), queryInfo != null ? queryInfo.zza().zzc() : "");
        } else {
            zzbeuVar = null;
        }
        String zzn = zzbjgVar.zzn();
        SearchAdRequest zzk = zzbjgVar.zzk();
        zzbkm zzbkmVar = zzk != null ? new zzbkm(zzk) : null;
        Context applicationContext = context.getApplicationContext();
        if (applicationContext != null) {
            String packageName = applicationContext.getPackageName();
            zzbgo.zzb();
            str = zzcis.zzl(Thread.currentThread().getStackTrace(), packageName);
        } else {
            str = null;
        }
        boolean zzu = zzbjgVar.zzu();
        RequestConfiguration zzc = zzbjq.zzf().zzc();
        return new zzbfd(8, time, zzg, zza2, list, zzv, Math.max(zzbjgVar.zzc(), zzc.getTagForChildDirectedTreatment()), false, zzn, zzbkmVar, zzd, zzm, zzbjgVar.zzh(), zzbjgVar.zzf(), Collections.unmodifiableList(new ArrayList(zzbjgVar.zzs())), zzbjgVar.zzo(), str, zzu, zzbeuVar, Math.max(-1, zzc.getTagForUnderAgeOfConsent()), (String) Collections.max(Arrays.asList(null, zzc.getMaxAdContentRating()), zzbfg.zza), zzbjgVar.zzq(), zzbjgVar.zzb(), zzbjgVar.zzl());
    }
}
