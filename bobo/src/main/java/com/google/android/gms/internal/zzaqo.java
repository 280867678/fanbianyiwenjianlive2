package com.google.android.gms.internal;

import android.content.ContentValues;
import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Pair;
import com.google.android.gms.analytics.CampaignTrackingReceiver;
import com.google.android.gms.analytics.zza;
import com.google.android.gms.analytics.zzg;
import com.google.android.gms.analytics.zzj;
import com.google.android.gms.common.internal.zzbq;
import com.microsoft.appcenter.Constants;
import com.slzhibo.library.utils.DateUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* access modifiers changed from: package-private */
public final class zzaqo extends zzaqa {
    private boolean mStarted;
    private final zzaql zzdum;
    private final zzarx zzdun;
    private final zzarw zzduo;
    private final zzaqg zzdup;
    private long zzduq = Long.MIN_VALUE;
    private final zzarf zzdur;
    private final zzarf zzdus;
    private final zzash zzdut;
    private long zzduu;
    private boolean zzduv;

    protected zzaqo(zzaqc zzaqc, zzaqe zzaqe) {
        super(zzaqc);
        zzbq.checkNotNull(zzaqe);
        this.zzduo = new zzarw(zzaqc);
        this.zzdum = new zzaql(zzaqc);
        this.zzdun = new zzarx(zzaqc);
        this.zzdup = new zzaqg(zzaqc);
        this.zzdut = new zzash(zzws());
        this.zzdur = new zzaqp(this, zzaqc);
        this.zzdus = new zzaqq(this, zzaqc);
    }

    private final void zza(zzaqf zzaqf, zzape zzape) {
        zzbq.checkNotNull(zzaqf);
        zzbq.checkNotNull(zzape);
        zza zza = new zza(zzwr());
        zza.zzde(zzaqf.zzxn());
        zza.enableAdvertisingIdCollection(zzaqf.zzxo());
        zzg zzun = zza.zzun();
        zzapm zzapm = (zzapm) zzun.zzb(zzapm.class);
        zzapm.zzdp("data");
        zzapm.zzaj(true);
        zzun.zza(zzape);
        zzaph zzaph = (zzaph) zzun.zzb(zzaph.class);
        zzapd zzapd = (zzapd) zzun.zzb(zzapd.class);
        for (Map.Entry<String, String> entry : zzaqf.zzjh().entrySet()) {
            String key = entry.getKey();
            String value = entry.getValue();
            if ("an".equals(key)) {
                zzapd.setAppName(value);
            } else if ("av".equals(key)) {
                zzapd.setAppVersion(value);
            } else if ("aid".equals(key)) {
                zzapd.setAppId(value);
            } else if ("aiid".equals(key)) {
                zzapd.setAppInstallerId(value);
            } else if ("uid".equals(key)) {
                zzapm.setUserId(value);
            } else {
                zzaph.set(key, value);
            }
        }
        zzb("Sending installation campaign to", zzaqf.zzxn(), zzape);
        zzun.zzl(zzxa().zzzw());
        zzun.zzuv();
    }

    private final boolean zzeb(String str) {
        return zzbhf.zzdb(getContext()).checkCallingOrSelfPermission(str) == 0;
    }

    private final long zzxv() {
        zzj.zzve();
        zzxf();
        try {
            return this.zzdum.zzxv();
        } catch (SQLiteException e) {
            zze("Failed to get min/max hit times from local store", e);
            return 0;
        }
    }

    /* access modifiers changed from: private */
    public final void zzya() {
        zzb(new zzaqs(this));
    }

    /* access modifiers changed from: private */
    public final void zzyb() {
        try {
            this.zzdum.zzxu();
            zzyf();
        } catch (SQLiteException e) {
            zzd("Failed to delete stale hits", e);
        }
        this.zzdus.zzs(DateUtils.ONE_DAY_MILLIONS);
    }

    private final void zzyc() {
        if (!this.zzduv && zzard.zzyq() && !this.zzdup.isConnected()) {
            if (this.zzdut.zzu(zzarl.zzdxk.get().longValue())) {
                this.zzdut.start();
                zzdu("Connecting to service");
                if (this.zzdup.connect()) {
                    zzdu("Connected to service");
                    this.zzdut.clear();
                    onServiceConnected();
                }
            }
        }
    }

    private final boolean zzyd() {
        zzj.zzve();
        zzxf();
        zzdu("Dispatching a batch of local hits");
        boolean z = !this.zzdup.isConnected();
        boolean z2 = !this.zzdun.zzzs();
        if (!z || !z2) {
            long max = (long) Math.max(zzard.zzyu(), zzard.zzyv());
            ArrayList arrayList = new ArrayList();
            long j = 0;
            while (true) {
                try {
                    this.zzdum.beginTransaction();
                    arrayList.clear();
                    try {
                        List<zzarq> zzo = this.zzdum.zzo(max);
                        if (zzo.isEmpty()) {
                            zzdu("Store is empty, nothing to dispatch");
                            zzyh();
                            try {
                                this.zzdum.setTransactionSuccessful();
                                this.zzdum.endTransaction();
                                return false;
                            } catch (SQLiteException e) {
                                zze("Failed to commit local dispatch transaction", e);
                                zzyh();
                                return false;
                            }
                        } else {
                            zza("Hits loaded from store. count", Integer.valueOf(zzo.size()));
                            for (zzarq zzarq : zzo) {
                                if (zzarq.zzzh() == j) {
                                    zzd("Database contains successfully uploaded hit", Long.valueOf(j), Integer.valueOf(zzo.size()));
                                    zzyh();
                                    try {
                                        return false;
                                    } catch (SQLiteException e2) {
                                        zze("Failed to commit local dispatch transaction", e2);
                                        zzyh();
                                        return false;
                                    }
                                }
                            }
                            if (this.zzdup.isConnected()) {
                                zzdu("Service connected, sending hits to the service");
                                while (!zzo.isEmpty()) {
                                    zzarq zzarq2 = zzo.get(0);
                                    if (!this.zzdup.zzb(zzarq2)) {
                                        break;
                                    }
                                    j = Math.max(j, zzarq2.zzzh());
                                    zzo.remove(zzarq2);
                                    zzb("Hit sent do device AnalyticsService for delivery", zzarq2);
                                    try {
                                        this.zzdum.zzp(zzarq2.zzzh());
                                        arrayList.add(Long.valueOf(zzarq2.zzzh()));
                                    } catch (SQLiteException e3) {
                                        zze("Failed to remove hit that was send for delivery", e3);
                                        zzyh();
                                        try {
                                            this.zzdum.setTransactionSuccessful();
                                            this.zzdum.endTransaction();
                                            return false;
                                        } catch (SQLiteException e4) {
                                            zze("Failed to commit local dispatch transaction", e4);
                                            zzyh();
                                            return false;
                                        }
                                    }
                                }
                            }
                            if (this.zzdun.zzzs()) {
                                List<Long> zzu = this.zzdun.zzu(zzo);
                                for (Long l : zzu) {
                                    j = Math.max(j, l.longValue());
                                }
                                try {
                                    this.zzdum.zzs(zzu);
                                    arrayList.addAll(zzu);
                                } catch (SQLiteException e5) {
                                    zze("Failed to remove successfully uploaded hits", e5);
                                    zzyh();
                                    try {
                                        this.zzdum.setTransactionSuccessful();
                                        this.zzdum.endTransaction();
                                        return false;
                                    } catch (SQLiteException e6) {
                                        zze("Failed to commit local dispatch transaction", e6);
                                        zzyh();
                                        return false;
                                    }
                                }
                            }
                            if (arrayList.isEmpty()) {
                                try {
                                    this.zzdum.setTransactionSuccessful();
                                    this.zzdum.endTransaction();
                                    return false;
                                } catch (SQLiteException e7) {
                                    zze("Failed to commit local dispatch transaction", e7);
                                    zzyh();
                                    return false;
                                }
                            } else {
                                try {
                                    this.zzdum.setTransactionSuccessful();
                                    this.zzdum.endTransaction();
                                } catch (SQLiteException e8) {
                                    zze("Failed to commit local dispatch transaction", e8);
                                    zzyh();
                                    return false;
                                }
                            }
                        }
                    } catch (SQLiteException e9) {
                        zzd("Failed to read hits from persisted store", e9);
                        zzyh();
                        try {
                            this.zzdum.setTransactionSuccessful();
                            this.zzdum.endTransaction();
                            return false;
                        } catch (SQLiteException e10) {
                            zze("Failed to commit local dispatch transaction", e10);
                            zzyh();
                            return false;
                        }
                    }
                } finally {
                    try {
                        this.zzdum.setTransactionSuccessful();
                        this.zzdum.endTransaction();
                    } catch (SQLiteException e11) {
                        zze("Failed to commit local dispatch transaction", e11);
                        zzyh();
                        return false;
                    }
                }
            }
        } else {
            zzdu("No network or service available. Will retry later");
            return false;
        }
    }

    private final void zzyg() {
        zzari zzwy = zzwy();
        if (zzwy.zzze() && !zzwy.zzdx()) {
            long zzxv = zzxv();
            if (zzxv != 0 && Math.abs(zzws().currentTimeMillis() - zzxv) <= zzarl.zzdwj.get().longValue()) {
                zza("Dispatch alarm scheduled (ms)", Long.valueOf(zzard.zzyt()));
                zzwy.schedule();
            }
        }
    }

    private final void zzyh() {
        if (this.zzdur.zzdx()) {
            zzdu("All hits dispatched or no network/service. Going to power save mode");
        }
        this.zzdur.cancel();
        zzari zzwy = zzwy();
        if (zzwy.zzdx()) {
            zzwy.cancel();
        }
    }

    private final long zzyi() {
        long j = this.zzduq;
        if (j != Long.MIN_VALUE) {
            return j;
        }
        long longValue = zzarl.zzdwe.get().longValue();
        zzasm zzwz = zzwz();
        zzwz.zzxf();
        if (!zzwz.zzdzk) {
            return longValue;
        }
        zzasm zzwz2 = zzwz();
        zzwz2.zzxf();
        return ((long) zzwz2.zzdxr) * 1000;
    }

    private final void zzyj() {
        zzxf();
        zzj.zzve();
        this.zzduv = true;
        this.zzdup.disconnect();
        zzyf();
    }

    /* access modifiers changed from: protected */
    /* JADX WARNING: Removed duplicated region for block: B:15:0x0044 A[LOOP:1: B:15:0x0044->B:23:?, LOOP_START] */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x0040 A[SYNTHETIC] */
    public final void onServiceConnected() {
        zzj.zzve();
        zzj.zzve();
        zzxf();
        if (!zzard.zzyq()) {
            zzdx("Service client disabled. Can't dispatch local hits to device AnalyticsService");
        }
        if (!this.zzdup.isConnected()) {
            zzdu("Service not connected");
        } else if (!this.zzdum.isEmpty()) {
            zzdu("Dispatching local hits to device AnalyticsService");
            while (true) {
                try {
                    List<zzarq> zzo = this.zzdum.zzo((long) zzard.zzyu());
                    if (!zzo.isEmpty()) {
                        zzyf();
                        return;
                    }
                    while (true) {
                        if (!zzo.isEmpty()) {
                            zzarq zzarq = zzo.get(0);
                            if (!this.zzdup.zzb(zzarq)) {
                                zzyf();
                                return;
                            }
                            zzo.remove(zzarq);
                            try {
                                this.zzdum.zzp(zzarq.zzzh());
                            } catch (SQLiteException e) {
                                zze("Failed to remove hit that was send for delivery", e);
                                zzyh();
                                return;
                            }
                        }
                    }
                    List<zzarq> zzo2 = this.zzdum.zzo((long) zzard.zzyu());
                    if (!zzo2.isEmpty()) {
                    }
                } catch (SQLiteException e2) {
                    zze("Failed to read hits from store", e2);
                    zzyh();
                    return;
                }
            }
        }
    }

    /* access modifiers changed from: package-private */
    public final void start() {
        zzxf();
        zzbq.zza(!this.mStarted, "Analytics backend already started");
        this.mStarted = true;
        zzwv().zzc(new zzaqr(this));
    }

    public final long zza(zzaqf zzaqf, boolean z) {
        zzbq.checkNotNull(zzaqf);
        zzxf();
        zzj.zzve();
        try {
            this.zzdum.beginTransaction();
            zzaql zzaql = this.zzdum;
            long zzxm = zzaqf.zzxm();
            String zzvz = zzaqf.zzvz();
            zzbq.zzgm(zzvz);
            zzaql.zzxf();
            zzj.zzve();
            int i = 1;
            int delete = zzaql.getWritableDatabase().delete("properties", "app_uid=? AND cid<>?", new String[]{String.valueOf(zzxm), zzvz});
            if (delete > 0) {
                zzaql.zza("Deleted property records", Integer.valueOf(delete));
            }
            long zza = this.zzdum.zza(zzaqf.zzxm(), zzaqf.zzvz(), zzaqf.zzxn());
            zzaqf.zzm(1 + zza);
            zzaql zzaql2 = this.zzdum;
            zzbq.checkNotNull(zzaqf);
            zzaql2.zzxf();
            zzj.zzve();
            SQLiteDatabase writableDatabase = zzaql2.getWritableDatabase();
            Map<String, String> zzjh = zzaqf.zzjh();
            zzbq.checkNotNull(zzjh);
            Uri.Builder builder = new Uri.Builder();
            for (Map.Entry<String, String> entry : zzjh.entrySet()) {
                builder.appendQueryParameter(entry.getKey(), entry.getValue());
            }
            String encodedQuery = builder.build().getEncodedQuery();
            if (encodedQuery == null) {
                encodedQuery = "";
            }
            ContentValues contentValues = new ContentValues();
            contentValues.put("app_uid", Long.valueOf(zzaqf.zzxm()));
            contentValues.put("cid", zzaqf.zzvz());
            contentValues.put("tid", zzaqf.zzxn());
            if (!zzaqf.zzxo()) {
                i = 0;
            }
            contentValues.put("adid", Integer.valueOf(i));
            contentValues.put("hits_count", Long.valueOf(zzaqf.zzxp()));
            contentValues.put("params", encodedQuery);
            try {
                if (writableDatabase.insertWithOnConflict("properties", null, contentValues, 5) == -1) {
                    zzaql2.zzdy("Failed to insert/update a property (got -1)");
                }
            } catch (SQLiteException e) {
                zzaql2.zze("Error storing a property", e);
            }
            this.zzdum.setTransactionSuccessful();
            try {
                this.zzdum.endTransaction();
            } catch (SQLiteException e2) {
                zze("Failed to end transaction", e2);
            }
            return zza;
        } catch (SQLiteException e3) {
            zze("Failed to update Analytics property", e3);
            try {
                this.zzdum.endTransaction();
            } catch (SQLiteException e4) {
                zze("Failed to end transaction", e4);
            }
            return -1;
        } catch (Throwable th) {
            try {
                this.zzdum.endTransaction();
            } catch (SQLiteException e5) {
                zze("Failed to end transaction", e5);
            }
            throw th;
        }
    }

    public final void zza(zzarq zzarq) {
        Pair<String, Long> zzaad;
        zzbq.checkNotNull(zzarq);
        zzj.zzve();
        zzxf();
        if (this.zzduv) {
            zzdv("Hit delivery not possible. Missing network permissions. See http://goo.gl/8Rd3yj for instructions");
        } else {
            zza("Delivering hit", zzarq);
        }
        if (TextUtils.isEmpty(zzarq.zzzm()) && (zzaad = zzxa().zzaab().zzaad()) != null) {
            String str = (String) zzaad.first;
            String valueOf = String.valueOf((Long) zzaad.second);
            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 1 + String.valueOf(str).length());
            sb.append(valueOf);
            sb.append(Constants.COMMON_SCHEMA_PREFIX_SEPARATOR);
            sb.append(str);
            String sb2 = sb.toString();
            HashMap hashMap = new HashMap(zzarq.zzjh());
            hashMap.put("_m", sb2);
            zzarq = new zzarq(this, hashMap, zzarq.zzzi(), zzarq.zzzk(), zzarq.zzzh(), zzarq.zzzg(), zzarq.zzzj());
        }
        zzyc();
        if (this.zzdup.zzb(zzarq)) {
            zzdv("Hit sent to the device AnalyticsService for delivery");
            return;
        }
        try {
            this.zzdum.zzc(zzarq);
            zzyf();
        } catch (SQLiteException e) {
            zze("Delivery failed to save hit to a database", e);
            zzwt().zza(zzarq, "deliver: failed to insert hit to database");
        }
    }

    /* access modifiers changed from: protected */
    public final void zzb(zzaqf zzaqf) {
        zzj.zzve();
        zzb("Sending first hit to property", zzaqf.zzxn());
        if (!zzxa().zzzx().zzu(zzard.zzza())) {
            String zzaaa = zzxa().zzaaa();
            if (!TextUtils.isEmpty(zzaaa)) {
                zzape zza = zzasl.zza(zzwt(), zzaaa);
                zzb("Found relevant installation campaign", zza);
                zza(zzaqf, zza);
            }
        }
    }

    public final void zzb(zzarj zzarj) {
        long j = this.zzduu;
        zzj.zzve();
        zzxf();
        long zzzy = zzxa().zzzy();
        zzb("Dispatching local hits. Elapsed time since last dispatch (ms)", Long.valueOf(zzzy != 0 ? Math.abs(zzws().currentTimeMillis() - zzzy) : -1));
        zzyc();
        try {
            zzyd();
            zzxa().zzzz();
            zzyf();
            if (zzarj != null) {
                zzarj.zzd(null);
            }
            if (this.zzduu != j) {
                this.zzduo.zzzr();
            }
        } catch (Throwable th) {
            zze("Local dispatch failed", th);
            zzxa().zzzz();
            zzyf();
            if (zzarj != null) {
                zzarj.zzd(th);
            }
        }
    }

    public final void zzec(String str) {
        zzbq.zzgm(str);
        zzj.zzve();
        zzape zza = zzasl.zza(zzwt(), str);
        if (zza == null) {
            zzd("Parsing failed. Ignoring invalid campaign data", str);
            return;
        }
        String zzaaa = zzxa().zzaaa();
        if (str.equals(zzaaa)) {
            zzdx("Ignoring duplicate install campaign");
        } else if (!TextUtils.isEmpty(zzaaa)) {
            zzd("Ignoring multiple install campaigns. original, new", zzaaa, str);
        } else {
            zzxa().zzef(str);
            if (zzxa().zzzx().zzu(zzard.zzza())) {
                zzd("Campaign received too late, ignoring", zza);
                return;
            }
            zzb("Received installation campaign", zza);
            for (zzaqf zzaqf : this.zzdum.zzq(0)) {
                zza(zzaqf, zza);
            }
        }
    }

    public final void zzr(long j) {
        zzj.zzve();
        zzxf();
        if (j < 0) {
            j = 0;
        }
        this.zzduq = j;
        zzyf();
    }

    /* access modifiers changed from: protected */
    @Override // com.google.android.gms.internal.zzaqa
    public final void zzvf() {
        this.zzdum.initialize();
        this.zzdun.initialize();
        this.zzdup.initialize();
    }

    public final void zzwm() {
        zzj.zzve();
        zzxf();
        zzdu("Delete all hits from local store");
        try {
            zzaql zzaql = this.zzdum;
            zzj.zzve();
            zzaql.zzxf();
            zzaql.getWritableDatabase().delete("hits2", null, null);
            zzaql zzaql2 = this.zzdum;
            zzj.zzve();
            zzaql2.zzxf();
            zzaql2.getWritableDatabase().delete("properties", null, null);
            zzyf();
        } catch (SQLiteException e) {
            zzd("Failed to delete hits from store", e);
        }
        zzyc();
        if (this.zzdup.zzxq()) {
            zzdu("Device service unavailable. Can't clear hits stored on the device service.");
        }
    }

    /* access modifiers changed from: package-private */
    public final void zzwq() {
        zzj.zzve();
        this.zzduu = zzws().currentTimeMillis();
    }

    /* access modifiers changed from: protected */
    public final void zzxz() {
        zzxf();
        zzj.zzve();
        Context context = zzwr().getContext();
        if (!zzasc.zzbk(context)) {
            zzdx("AnalyticsReceiver is not registered or is disabled. Register the receiver for reliable dispatching on non-Google Play devices. See http://goo.gl/8Rd3yj for instructions.");
        } else if (!zzasd.zzbo(context)) {
            zzdy("AnalyticsService is not registered or is disabled. Analytics service at risk of not starting. See http://goo.gl/8Rd3yj for instructions.");
        }
        if (!CampaignTrackingReceiver.zzbk(context)) {
            zzdx("CampaignTrackingReceiver is not registered, not exported or is disabled. Installation campaign tracking is not possible. See http://goo.gl/8Rd3yj for instructions.");
        }
        zzxa().zzzw();
        if (!zzeb("android.permission.ACCESS_NETWORK_STATE")) {
            zzdy("Missing required android.permission.ACCESS_NETWORK_STATE. Google Analytics disabled. See http://goo.gl/8Rd3yj for instructions");
            zzyj();
        }
        if (!zzeb("android.permission.INTERNET")) {
            zzdy("Missing required android.permission.INTERNET. Google Analytics disabled. See http://goo.gl/8Rd3yj for instructions");
            zzyj();
        }
        if (zzasd.zzbo(getContext())) {
            zzdu("AnalyticsService registered in the app manifest and enabled");
        } else {
            zzdx("AnalyticsService not registered in the app manifest. Hits might not be delivered reliably. See http://goo.gl/8Rd3yj for instructions.");
        }
        if (!this.zzduv && !this.zzdum.isEmpty()) {
            zzyc();
        }
        zzyf();
    }

    public final void zzye() {
        zzj.zzve();
        zzxf();
        zzdv("Sync dispatching local hits");
        long j = this.zzduu;
        zzyc();
        try {
            zzyd();
            zzxa().zzzz();
            zzyf();
            if (this.zzduu != j) {
                this.zzduo.zzzr();
            }
        } catch (Throwable th) {
            zze("Sync local dispatch failed", th);
            zzyf();
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:20:0x0073, code lost:
        if (r4 > 0) goto L_0x007e;
     */
    public final void zzyf() {
        long j;
        zzj.zzve();
        zzxf();
        boolean z = true;
        if (!(!this.zzduv && zzyi() > 0)) {
            this.zzduo.unregister();
            zzyh();
        } else if (this.zzdum.isEmpty()) {
            this.zzduo.unregister();
            zzyh();
        } else {
            if (!zzarl.zzdxf.get().booleanValue()) {
                this.zzduo.zzzp();
                z = this.zzduo.isConnected();
            }
            if (z) {
                zzyg();
                long zzyi = zzyi();
                long zzzy = zzxa().zzzy();
                if (zzzy != 0) {
                    j = zzyi - Math.abs(zzws().currentTimeMillis() - zzzy);
                }
                j = Math.min(zzard.zzys(), zzyi);
                zza("Dispatch scheduled (ms)", Long.valueOf(j));
                if (this.zzdur.zzdx()) {
                    this.zzdur.zzt(Math.max(1L, j + this.zzdur.zzzb()));
                } else {
                    this.zzdur.zzs(j);
                }
            } else {
                zzyh();
                zzyg();
            }
        }
    }
}
