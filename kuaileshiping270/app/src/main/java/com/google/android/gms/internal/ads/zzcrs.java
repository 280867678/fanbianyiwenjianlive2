package com.google.android.gms.internal.ads;

import android.content.Context;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ScheduledExecutorService;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class zzcrs extends zzewf {
    public final zzexm zza;
    public final zzcui zzb;
    public final zzgqe<Integer> zzd;
    public final zzgqe<zzewc> zze;
    public final zzgqe<String> zzf;
    public final zzgqe<zzewl> zzg;
    public final zzgqe<zzewr> zzh;
    public final zzgqe<zzewv> zzi;
    public final zzgqe<zzexc> zzj;
    public final zzgqe<zzexj> zzk;
    public final zzgqe<Boolean> zzm;
    public final zzgqe<zzexw> zzn;
    public final zzgqe<String> zzo;
    public final zzgqe<Map<zzfhy, zzdyh>> zzt;
    public final zzgqe<Set<zzdlw<zzfif>>> zzu;
    public final zzgqe<Set<zzdlw<zzfif>>> zzv;
    public final zzgqe zzw;
    public final zzgqe<zzfie> zzx;
    public final zzcrs zzc = this;
    public final zzgqe<zzeya> zzl = new zzeyc(zzfgz.zza());
    public final zzgqe<zzdyh> zzp = zzgpq.zzc(zzdya.zza());
    public final zzgqe<zzdyh> zzq = zzgpq.zzc(zzdxy.zza());
    public final zzgqe<zzdyh> zzr = zzgpq.zzc(zzdyc.zza());
    public final zzgqe<zzdyh> zzs = zzgpq.zzc(zzdye.zza());

    public /* synthetic */ zzcrs(zzcui zzcuiVar, zzexm zzexmVar, zzcrr zzcrrVar) {
        zzcvk zzcvkVar;
        zzgqe zzgqeVar;
        zzgqe zzgqeVar2;
        zzcre zzcreVar;
        zzgqe zzgqeVar3;
        zzcvk zzcvkVar2;
        zzgqe zzgqeVar4;
        zzgqe zzgqeVar5;
        zzgqe zzgqeVar6;
        zzcve zzcveVar;
        zzgqe zzgqeVar7;
        zzcvg zzcvgVar;
        zzcvi zzcviVar;
        zzgqe zzgqeVar8;
        zzgqe zzgqeVar9;
        zzgqe zzgqeVar10;
        zzcvm zzcvmVar;
        zzgqe zzgqeVar11;
        zzgqe zzgqeVar12;
        zzgqe zzgqeVar13;
        this.zzb = zzcuiVar;
        this.zza = zzexmVar;
        this.zzd = new zzexo(zzexmVar);
        zzcvkVar = zzcvj.zza;
        zzgqeVar = this.zzb.zzh;
        zzgqeVar2 = this.zzb.zzn;
        this.zze = new zzewe(zzcvkVar, zzgqeVar, zzgqeVar2, zzfgz.zza(), this.zzd);
        this.zzf = new zzexn(zzexmVar);
        zzcreVar = zzcrd.zza;
        zzgqeVar3 = this.zzb.zzh;
        this.zzg = new zzewn(zzcreVar, zzgqeVar3, this.zzf, zzfgz.zza());
        zzcvkVar2 = zzcvj.zza;
        zzgqe<Integer> zzgqeVar14 = this.zzd;
        zzgqeVar4 = this.zzb.zzh;
        zzgqeVar5 = this.zzb.zzaa;
        zzgqeVar6 = this.zzb.zzn;
        this.zzh = new zzewt(zzcvkVar2, zzgqeVar14, zzgqeVar4, zzgqeVar5, zzgqeVar6, zzfgz.zza(), this.zzf);
        zzcveVar = zzcvd.zza;
        zzfgz zza = zzfgz.zza();
        zzgqeVar7 = this.zzb.zzh;
        this.zzi = new zzewx(zzcveVar, zza, zzgqeVar7);
        zzcvgVar = zzcvf.zza;
        this.zzj = new zzexe(zzcvgVar, zzfgz.zza(), this.zzf);
        zzcviVar = zzcvh.zza;
        zzgqeVar8 = this.zzb.zzn;
        zzgqeVar9 = this.zzb.zzh;
        this.zzk = new zzexl(zzcviVar, zzgqeVar8, zzgqeVar9);
        this.zzm = new zzexp(zzexmVar);
        zzgqeVar10 = this.zzb.zzaa;
        zzgqe<Boolean> zzgqeVar15 = this.zzm;
        zzcvmVar = zzcvl.zza;
        zzfgz zza2 = zzfgz.zza();
        zzgqe<String> zzgqeVar16 = this.zzf;
        zzgqeVar11 = this.zzb.zzn;
        this.zzn = new zzexy(zzgqeVar10, zzgqeVar15, zzcvmVar, zza2, zzgqeVar16, zzgqeVar11);
        this.zzo = new zzexq(zzexmVar);
        zzgpu zzc = zzgpv.zzc(4);
        zzc.zzb(zzfhy.GMS_SIGNALS, this.zzp);
        zzc.zzb(zzfhy.BUILD_URL, this.zzq);
        zzc.zzb(zzfhy.HTTP, this.zzr);
        zzc.zzb(zzfhy.PRE_PROCESS, this.zzs);
        this.zzt = zzc.zzc();
        zzgqe<String> zzgqeVar17 = this.zzo;
        zzgqeVar12 = this.zzb.zzh;
        this.zzu = zzgpq.zzc(new zzdyf(zzgqeVar17, zzgqeVar12, zzfgz.zza(), this.zzt));
        zzgqb zza3 = zzgqc.zza(0, 1);
        zza3.zza(this.zzu);
        zzgqc zzc2 = zza3.zzc();
        this.zzv = zzc2;
        this.zzw = new zzfih(zzc2);
        zzfgz zza4 = zzfgz.zza();
        zzgqeVar13 = this.zzb.zzn;
        this.zzx = zzgpq.zzc(new zzfig(zza4, zzgqeVar13, this.zzw));
    }

    private final zzewi zzd() {
        zzcic zzcicVar = new zzcic();
        zzfxb zzfxbVar = zzcjm.zza;
        zzgpz.zzb(zzfxbVar);
        String zzd = this.zza.zzd();
        zzgpz.zzb(zzd);
        return new zzewi(zzcicVar, zzfxbVar, zzd, this.zza.zzb(), this.zza.zza(), null);
    }

    private final zzexg zze() {
        zzbku zzbkuVar = new zzbku();
        zzfxb zzfxbVar = zzcjm.zza;
        zzgpz.zzb(zzfxbVar);
        List<String> zzf = this.zza.zzf();
        zzgpz.zzb(zzf);
        return new zzexg(zzbkuVar, zzfxbVar, zzf, null);
    }

    @Override // com.google.android.gms.internal.ads.zzewf
    public final zzevq<JSONObject> zza() {
        zzgqe zzgqeVar;
        zzgqe zzgqeVar2;
        zzchz zzchzVar = new zzchz();
        zzcia zzciaVar = new zzcia();
        zzgqeVar = this.zzb.zzay;
        Object zzb = zzgqeVar.zzb();
        zzewi zzd = zzd();
        zzexg zze = zze();
        zzgpl zza = zzgpq.zza(this.zze);
        zzgpl zza2 = zzgpq.zza(this.zzg);
        zzgpl zza3 = zzgpq.zza(this.zzh);
        zzgpl zza4 = zzgpq.zza(this.zzi);
        zzgpl zza5 = zzgpq.zza(this.zzj);
        zzgpl zza6 = zzgpq.zza(this.zzk);
        zzgpl zza7 = zzgpq.zza(this.zzl);
        zzgpl zza8 = zzgpq.zza(this.zzn);
        zzfxb zzfxbVar = zzcjm.zza;
        zzgpz.zzb(zzfxbVar);
        zzgqeVar2 = this.zzb.zzn;
        return zzext.zza(zzchzVar, zzciaVar, zzb, zzd, zze, zza, zza2, zza3, zza4, zza5, zza6, zza7, zza8, zzfxbVar, (ScheduledExecutorService) zzgqeVar2.zzb());
    }

    @Override // com.google.android.gms.internal.ads.zzewf
    public final zzevq<JSONObject> zzb() {
        zzgqe zzgqeVar;
        zzgqe zzgqeVar2;
        zzcqp zzcqpVar;
        zzgqe zzgqeVar3;
        zzcqp zzcqpVar2;
        zzgqe zzgqeVar4;
        zzgqe zzgqeVar5;
        zzgqe zzgqeVar6;
        zzcqp zzcqpVar3;
        zzcqp zzcqpVar4;
        zzcqp zzcqpVar5;
        zzgqe zzgqeVar7;
        zzgqe zzgqeVar8;
        zzgqe zzgqeVar9;
        zzfxb zzfxbVar = zzcjm.zza;
        zzgpz.zzb(zzfxbVar);
        zzchz zzchzVar = new zzchz();
        zzfxb zzfxbVar2 = zzcjm.zza;
        zzgpz.zzb(zzfxbVar2);
        String zzc = this.zza.zzc();
        zzgpz.zzb(zzc);
        zzexc zzexcVar = new zzexc(zzchzVar, zzfxbVar2, zzc, null);
        zzgqeVar = this.zzb.zzn;
        zzetx zzetxVar = new zzetx(zzexcVar, 0L, (ScheduledExecutorService) zzgqeVar.zzb());
        zzcbw zzcbwVar = new zzcbw();
        zzgqeVar2 = this.zzb.zzn;
        zzcqpVar = this.zzb.zza;
        Context zza = zzcqpVar.zza();
        zzgpz.zzb(zza);
        zzexj zzexjVar = new zzexj(zzcbwVar, (ScheduledExecutorService) zzgqeVar2.zzb(), zza, null);
        zzgqeVar3 = this.zzb.zzn;
        zzetx zzetxVar2 = new zzetx(zzexjVar, ((Long) zzbgq.zzc().zzb(zzblj.zzcF)).longValue(), (ScheduledExecutorService) zzgqeVar3.zzb());
        zzcic zzcicVar = new zzcic();
        zzcqpVar2 = this.zzb.zza;
        Context zza2 = zzcqpVar2.zza();
        zzgpz.zzb(zza2);
        zzgqeVar4 = this.zzb.zzn;
        zzfxb zzfxbVar3 = zzcjm.zza;
        zzgpz.zzb(zzfxbVar3);
        zzewc zzewcVar = new zzewc(zzcicVar, zza2, (ScheduledExecutorService) zzgqeVar4.zzb(), zzfxbVar3, this.zza.zza(), null);
        zzgqeVar5 = this.zzb.zzn;
        zzetx zzetxVar3 = new zzetx(zzewcVar, 0L, (ScheduledExecutorService) zzgqeVar5.zzb());
        zzfxb zzfxbVar4 = zzcjm.zza;
        zzgpz.zzb(zzfxbVar4);
        zzeya zzeyaVar = new zzeya(zzfxbVar4);
        zzgqeVar6 = this.zzb.zzn;
        zzetx zzetxVar4 = new zzetx(zzeyaVar, 0L, (ScheduledExecutorService) zzgqeVar6.zzb());
        zzexs zzexsVar = zzexs.zza;
        zzcqpVar3 = this.zzb.zza;
        Context zza3 = zzcqpVar3.zza();
        zzgpz.zzb(zza3);
        String zzc2 = this.zza.zzc();
        zzgpz.zzb(zzc2);
        zzfxb zzfxbVar5 = zzcjm.zza;
        zzgpz.zzb(zzfxbVar5);
        zzewl zzewlVar = new zzewl(null, zza3, zzc2, zzfxbVar5);
        zzban zzbanVar = new zzban();
        zzfxb zzfxbVar6 = zzcjm.zza;
        zzgpz.zzb(zzfxbVar6);
        zzcqpVar4 = this.zzb.zza;
        Context zza4 = zzcqpVar4.zza();
        zzgpz.zzb(zza4);
        zzcic zzcicVar2 = new zzcic();
        int zza5 = this.zza.zza();
        zzcqpVar5 = this.zzb.zza;
        Context zza6 = zzcqpVar5.zza();
        zzgpz.zzb(zza6);
        zzgqeVar7 = this.zzb.zzaa;
        zzcik zzcikVar = (zzcik) zzgqeVar7.zzb();
        zzgqeVar8 = this.zzb.zzn;
        ScheduledExecutorService scheduledExecutorService = (ScheduledExecutorService) zzgqeVar8.zzb();
        zzfxb zzfxbVar7 = zzcjm.zza;
        zzgpz.zzb(zzfxbVar7);
        String zzc3 = this.zza.zzc();
        zzgpz.zzb(zzc3);
        zzgqeVar9 = this.zzb.zzay;
        return new zzevq<>(zzfxbVar, zzftc.zzm(zzetxVar, zzetxVar2, zzetxVar3, zzetxVar4, zzexsVar, zzewlVar, new zzewv(zzbanVar, zzfxbVar6, zza4, null), zze(), zzd(), new zzewr(zzcicVar2, zza5, zza6, zzcikVar, scheduledExecutorService, zzfxbVar7, zzc3, null), (zzevn) zzgqeVar9.zzb()));
    }

    @Override // com.google.android.gms.internal.ads.zzewf
    public final zzfie zzc() {
        return this.zzx.zzb();
    }
}
