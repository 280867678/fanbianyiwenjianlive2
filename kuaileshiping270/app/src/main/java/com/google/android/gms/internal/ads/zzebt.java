package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.RemoteException;
import android.text.TextUtils;
import com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistParser;
import com.google.android.gms.ads.internal.zzt;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class zzebt implements zzecb, zzebe {
    public final zzeca zza;
    public final zzecc zzb;
    public final zzebf zzc;
    public final zzebo zzd;
    public final zzebd zze;
    public final String zzf;
    public boolean zzl;
    public int zzm;
    public boolean zzn;
    public String zzh = "{}";
    public String zzi = "";
    public long zzj = Long.MAX_VALUE;
    public zzebp zzk = zzebp.NONE;
    public zzebs zzo = zzebs.UNKNOWN;
    public final Map<String, List<zzebh>> zzg = new HashMap();

    public zzebt(zzeca zzecaVar, zzecc zzeccVar, zzebf zzebfVar, Context context, zzcjf zzcjfVar, zzebo zzeboVar) {
        this.zza = zzecaVar;
        this.zzb = zzeccVar;
        this.zzc = zzebfVar;
        this.zze = new zzebd(context);
        this.zzf = zzcjfVar.zza;
        this.zzd = zzeboVar;
        zzt.zzs().zzg(this);
    }

    private final synchronized JSONObject zzo() throws JSONException {
        JSONObject jSONObject;
        jSONObject = new JSONObject();
        for (Map.Entry<String, List<zzebh>> entry : this.zzg.entrySet()) {
            JSONArray jSONArray = new JSONArray();
            for (zzebh zzebhVar : entry.getValue()) {
                if (zzebhVar.zzc()) {
                    jSONArray.put(zzebhVar.zzb());
                }
            }
            if (jSONArray.length() > 0) {
                jSONObject.put(entry.getKey(), jSONArray);
            }
        }
        return jSONObject;
    }

    private final void zzp() {
        this.zzn = true;
        this.zzd.zzc();
        this.zza.zzg(this);
        this.zzb.zzc(this);
        this.zzc.zzc(this);
        zzv(zzt.zzo().zzh().zzm());
    }

    private final void zzq() {
        zzt.zzo().zzh().zzC(zzc());
    }

    private final synchronized void zzr(zzebp zzebpVar, boolean z) {
        if (this.zzk != zzebpVar) {
            if (zzm()) {
                zzt();
            }
            this.zzk = zzebpVar;
            if (zzm()) {
                zzu();
            }
            if (z) {
                zzq();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0036 A[Catch: all -> 0x003d, TRY_LEAVE, TryCatch #0 {, blocks: (B:3:0x0001, B:7:0x0007, B:9:0x000b, B:11:0x001d, B:13:0x0027, B:14:0x002b, B:16:0x0031, B:18:0x0036), top: B:25:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x003b A[DONT_GENERATE] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final synchronized void zzs(boolean r2, boolean r3) {
        /*
            r1 = this;
            monitor-enter(r1)
            boolean r0 = r1.zzl     // Catch: java.lang.Throwable -> L3d
            if (r0 != r2) goto L7
            monitor-exit(r1)
            return
        L7:
            r1.zzl = r2     // Catch: java.lang.Throwable -> L3d
            if (r2 == 0) goto L2b
            com.google.android.gms.internal.ads.zzblb<java.lang.Boolean> r2 = com.google.android.gms.internal.ads.zzblj.zzgP     // Catch: java.lang.Throwable -> L3d
            com.google.android.gms.internal.ads.zzblh r0 = com.google.android.gms.internal.ads.zzbgq.zzc()     // Catch: java.lang.Throwable -> L3d
            java.lang.Object r2 = r0.zzb(r2)     // Catch: java.lang.Throwable -> L3d
            java.lang.Boolean r2 = (java.lang.Boolean) r2     // Catch: java.lang.Throwable -> L3d
            boolean r2 = r2.booleanValue()     // Catch: java.lang.Throwable -> L3d
            if (r2 == 0) goto L27
            com.google.android.gms.ads.internal.util.zzba r2 = com.google.android.gms.ads.internal.zzt.zzs()     // Catch: java.lang.Throwable -> L3d
            boolean r2 = r2.zzl()     // Catch: java.lang.Throwable -> L3d
            if (r2 != 0) goto L2b
        L27:
            r1.zzu()     // Catch: java.lang.Throwable -> L3d
            goto L34
        L2b:
            boolean r2 = r1.zzm()     // Catch: java.lang.Throwable -> L3d
            if (r2 != 0) goto L34
            r1.zzt()     // Catch: java.lang.Throwable -> L3d
        L34:
            if (r3 == 0) goto L3b
            r1.zzq()     // Catch: java.lang.Throwable -> L3d
            monitor-exit(r1)
            return
        L3b:
            monitor-exit(r1)
            return
        L3d:
            r2 = move-exception
            monitor-exit(r1)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzebt.zzs(boolean, boolean):void");
    }

    private final synchronized void zzt() {
        zzebp zzebpVar = zzebp.NONE;
        int ordinal = this.zzk.ordinal();
        if (ordinal == 1) {
            this.zzb.zza();
        } else if (ordinal == 2) {
            this.zzc.zza();
        }
    }

    private final synchronized void zzu() {
        zzebp zzebpVar = zzebp.NONE;
        int ordinal = this.zzk.ordinal();
        if (ordinal == 1) {
            this.zzb.zzb();
        } else if (ordinal == 2) {
            this.zzc.zzb();
        }
    }

    private final synchronized void zzv(String str) {
        if (!TextUtils.isEmpty(str)) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                zzs(jSONObject.optBoolean("isTestMode", false), false);
                zzr(zzebp.zza(jSONObject.optString("gesture", HlsPlaylistParser.METHOD_NONE)), false);
                this.zzh = jSONObject.optString("networkExtras", "{}");
                this.zzj = jSONObject.optLong("networkExtrasExpirationSecs", Long.MAX_VALUE);
            } catch (JSONException unused) {
            }
        }
    }

    public final zzebp zza() {
        return this.zzk;
    }

    public final synchronized String zzb() {
        if (((Boolean) zzbgq.zzc().zzb(zzblj.zzgA)).booleanValue() && zzm()) {
            if (this.zzj < zzt.zzA().currentTimeMillis() / 1000) {
                this.zzh = "{}";
                this.zzj = Long.MAX_VALUE;
                return "";
            } else if (this.zzh.equals("{}")) {
                return "";
            } else {
                return this.zzh;
            }
        }
        return "";
    }

    public final synchronized String zzc() {
        JSONObject jSONObject;
        jSONObject = new JSONObject();
        try {
            jSONObject.put("isTestMode", this.zzl);
            jSONObject.put("gesture", this.zzk);
            if (this.zzj > zzt.zzA().currentTimeMillis() / 1000) {
                jSONObject.put("networkExtras", this.zzh);
                jSONObject.put("networkExtrasExpirationSecs", this.zzj);
            }
        } catch (JSONException unused) {
        }
        return jSONObject.toString();
    }

    public final synchronized JSONObject zzd() {
        JSONObject jSONObject;
        jSONObject = new JSONObject();
        try {
            jSONObject.put("platform", "ANDROID");
            jSONObject.put("internalSdkVersion", this.zzf);
            jSONObject.put("adapters", this.zzd.zza());
            if (this.zzj < zzt.zzA().currentTimeMillis() / 1000) {
                this.zzh = "{}";
            }
            jSONObject.put("networkExtras", this.zzh);
            jSONObject.put("adSlots", zzo());
            jSONObject.put("appInfo", this.zze.zza());
            String zzc = zzt.zzo().zzh().zzg().zzc();
            if (!TextUtils.isEmpty(zzc)) {
                jSONObject.put("cld", new JSONObject(zzc));
            }
            if (((Boolean) zzbgq.zzc().zzb(zzblj.zzgQ)).booleanValue() && !TextUtils.isEmpty(this.zzi)) {
                String valueOf = String.valueOf(this.zzi);
                zzciz.zze(valueOf.length() != 0 ? "Policy violation data: ".concat(valueOf) : new String("Policy violation data: "));
                jSONObject.put("policyViolations", new JSONObject(this.zzi));
            }
            if (((Boolean) zzbgq.zzc().zzb(zzblj.zzgP)).booleanValue()) {
                jSONObject.put("openAction", this.zzo);
                jSONObject.put("gesture", this.zzk);
            }
        } catch (JSONException e) {
            zzt.zzo().zzr(e, "Inspector.toJson");
            zzciz.zzk("Ad inspector encountered an error", e);
        }
        return jSONObject;
    }

    public final synchronized void zze(String str, zzebh zzebhVar) {
        if (((Boolean) zzbgq.zzc().zzb(zzblj.zzgA)).booleanValue() && zzm()) {
            if (this.zzm >= ((Integer) zzbgq.zzc().zzb(zzblj.zzgC)).intValue()) {
                zzciz.zzj("Maximum number of ad requests stored reached. Dropping the current request.");
                return;
            }
            if (!this.zzg.containsKey(str)) {
                this.zzg.put(str, new ArrayList());
            }
            this.zzm++;
            this.zzg.get(str).add(zzebhVar);
        }
    }

    public final void zzf() {
        if (((Boolean) zzbgq.zzc().zzb(zzblj.zzgA)).booleanValue()) {
            if (!((Boolean) zzbgq.zzc().zzb(zzblj.zzgP)).booleanValue() || !zzt.zzo().zzh().zzK()) {
                String zzm = zzt.zzo().zzh().zzm();
                if (!TextUtils.isEmpty(zzm)) {
                    try {
                        if (new JSONObject(zzm).optBoolean("isTestMode", false)) {
                            zzp();
                        }
                    } catch (JSONException unused) {
                    }
                }
            } else {
                zzp();
            }
        }
    }

    public final synchronized void zzg(zzbin zzbinVar, zzebs zzebsVar) {
        if (!zzm()) {
            try {
                zzbinVar.zze(zzfey.zzd(18, null, null));
                return;
            } catch (RemoteException unused) {
                zzciz.zzj("Ad inspector cannot be opened because the device is not in test mode. See https://developers.google.com/admob/android/test-ads#enable_test_devices for more information.");
                return;
            }
        } else {
            if (!((Boolean) zzbgq.zzc().zzb(zzblj.zzgA)).booleanValue()) {
                try {
                    zzbinVar.zze(zzfey.zzd(1, null, null));
                    return;
                } catch (RemoteException unused2) {
                    zzciz.zzj("Ad inspector had an internal error.");
                    return;
                }
            } else {
                this.zzo = zzebsVar;
                this.zza.zzi(zzbinVar, new zzbru(this));
                return;
            }
        }
    }

    public final synchronized void zzh(String str, long j) {
        this.zzh = str;
        this.zzj = j;
        zzq();
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x000a, code lost:
        if (r2 != false) goto L7;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void zzi(boolean r2) {
        /*
            r1 = this;
            boolean r0 = r1.zzn
            if (r0 != 0) goto La
            if (r2 == 0) goto L15
            r1.zzp()
            goto Lc
        La:
            if (r2 == 0) goto L15
        Lc:
            boolean r2 = r1.zzl
            if (r2 == 0) goto L11
            goto L15
        L11:
            r1.zzu()
            return
        L15:
            boolean r2 = r1.zzm()
            if (r2 != 0) goto L1e
            r1.zzt()
        L1e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzebt.zzi(boolean):void");
    }

    public final void zzj(zzebp zzebpVar) {
        zzr(zzebpVar, true);
    }

    public final synchronized void zzk(String str) {
        this.zzi = str;
    }

    public final void zzl(boolean z) {
        if (!this.zzn && z) {
            zzp();
        }
        zzs(z, true);
    }

    public final synchronized boolean zzm() {
        if (((Boolean) zzbgq.zzc().zzb(zzblj.zzgP)).booleanValue()) {
            return this.zzl || zzt.zzs().zzl();
        }
        return this.zzl;
    }

    public final synchronized boolean zzn() {
        return this.zzl;
    }
}
