package com.google.android.gms.analytics;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import com.gg.ssp.video.a.t;
import com.gg.ssp.video.a.x;
import com.google.android.gms.analytics.GoogleAnalytics;
import com.google.android.gms.common.internal.zzbq;
import com.google.android.gms.internal.zzaqa;
import com.google.android.gms.internal.zzaqc;
import com.google.android.gms.internal.zzart;
import com.google.android.gms.internal.zzask;
import com.google.android.gms.internal.zzasl;
import com.slzhibo.library.analytics.AopConstants;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Random;

public class Tracker extends zzaqa {
    private final Map<String, String> zzbsr = new HashMap();
    private boolean zzdqg;
    private final Map<String, String> zzdqh = new HashMap();
    private final zzart zzdqi;
    private final zza zzdqj;
    private ExceptionReporter zzdqk;
    private zzask zzdql;

    /* access modifiers changed from: package-private */
    public class zza extends zzaqa implements GoogleAnalytics.zza {
        private boolean zzdqu;
        private int zzdqv;
        private long zzdqw = -1;
        private boolean zzdqx;
        private long zzdqy;

        protected zza(zzaqc zzaqc) {
            super(zzaqc);
        }

        private final void zzvh() {
            if (this.zzdqw >= 0 || this.zzdqu) {
                zzww().zza(Tracker.this.zzdqj);
            } else {
                zzww().zzb(Tracker.this.zzdqj);
            }
        }

        public final void enableAutoActivityTracking(boolean z) {
            this.zzdqu = z;
            zzvh();
        }

        public final void setSessionTimeout(long j) {
            this.zzdqw = j;
            zzvh();
        }

        @Override // com.google.android.gms.analytics.GoogleAnalytics.zza
        public final void zzl(Activity activity) {
            String str;
            if (this.zzdqv == 0) {
                if (zzws().elapsedRealtime() >= this.zzdqy + Math.max(1000, this.zzdqw)) {
                    this.zzdqx = true;
                }
            }
            this.zzdqv++;
            if (this.zzdqu) {
                Intent intent = activity.getIntent();
                if (intent != null) {
                    Tracker.this.setCampaignParamsOnNextHit(intent.getData());
                }
                HashMap hashMap = new HashMap();
                hashMap.put("&t", "screenview");
                Tracker tracker = Tracker.this;
                if (tracker.zzdql != null) {
                    zzask zzask = Tracker.this.zzdql;
                    str = activity.getClass().getCanonicalName();
                    String str2 = zzask.zzdzi.get(str);
                    if (str2 != null) {
                        str = str2;
                    }
                } else {
                    str = activity.getClass().getCanonicalName();
                }
                tracker.set("&cd", str);
                if (TextUtils.isEmpty((CharSequence) hashMap.get("&dr"))) {
                    zzbq.checkNotNull(activity);
                    Intent intent2 = activity.getIntent();
                    String str3 = null;
                    if (intent2 != null) {
                        String stringExtra = intent2.getStringExtra("android.intent.extra.REFERRER_NAME");
                        if (!TextUtils.isEmpty(stringExtra)) {
                            str3 = stringExtra;
                        }
                    }
                    if (!TextUtils.isEmpty(str3)) {
                        hashMap.put("&dr", str3);
                    }
                }
                Tracker.this.send(hashMap);
            }
        }

        @Override // com.google.android.gms.analytics.GoogleAnalytics.zza
        public final void zzm(Activity activity) {
            this.zzdqv--;
            this.zzdqv = Math.max(0, this.zzdqv);
            if (this.zzdqv == 0) {
                this.zzdqy = zzws().elapsedRealtime();
            }
        }

        /* access modifiers changed from: protected */
        @Override // com.google.android.gms.internal.zzaqa
        public final void zzvf() {
        }

        public final synchronized boolean zzvg() {
            boolean z;
            z = this.zzdqx;
            this.zzdqx = false;
            return z;
        }
    }

    Tracker(zzaqc zzaqc, String str, zzart zzart) {
        super(zzaqc);
        if (str != null) {
            this.zzbsr.put("&tid", str);
        }
        this.zzbsr.put("useSecure", "1");
        this.zzbsr.put("&a", Integer.toString(new Random().nextInt(Integer.MAX_VALUE) + 1));
        this.zzdqi = new zzart("tracking", zzws());
        this.zzdqj = new zza(zzaqc);
    }

    private static String zza(Map.Entry<String, String> entry) {
        String key = entry.getKey();
        if (!(key.startsWith("&") && key.length() >= 2)) {
            return null;
        }
        return entry.getKey().substring(1);
    }

    private static void zzb(Map<String, String> map, Map<String, String> map2) {
        zzbq.checkNotNull(map2);
        if (map != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                String zza2 = zza(entry);
                if (zza2 != null) {
                    map2.put(zza2, entry.getValue());
                }
            }
        }
    }

    private static void zzc(Map<String, String> map, Map<String, String> map2) {
        zzbq.checkNotNull(map2);
        if (map != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                String zza2 = zza(entry);
                if (zza2 != null && !map2.containsKey(zza2)) {
                    map2.put(zza2, entry.getValue());
                }
            }
        }
    }

    public void enableAdvertisingIdCollection(boolean z) {
        this.zzdqg = z;
    }

    public void enableAutoActivityTracking(boolean z) {
        this.zzdqj.enableAutoActivityTracking(z);
    }

    public void enableExceptionReporting(boolean z) {
        String str;
        synchronized (this) {
            if ((this.zzdqk != null) != z) {
                if (z) {
                    this.zzdqk = new ExceptionReporter(this, Thread.getDefaultUncaughtExceptionHandler(), getContext());
                    Thread.setDefaultUncaughtExceptionHandler(this.zzdqk);
                    str = "Uncaught exceptions will be reported to Google Analytics";
                } else {
                    Thread.setDefaultUncaughtExceptionHandler(this.zzdqk.zzuq());
                    str = "Uncaught exceptions will not be reported to Google Analytics";
                }
                zzdu(str);
            }
        }
    }

    public String get(String str) {
        zzxf();
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (this.zzbsr.containsKey(str)) {
            return this.zzbsr.get(str);
        }
        if (str.equals("&ul")) {
            return zzasl.zza(Locale.getDefault());
        }
        if (str.equals("&cid")) {
            return zzxb().zzyk();
        }
        if (str.equals("&sr")) {
            return zzxe().zzzd();
        }
        if (str.equals("&aid")) {
            return zzxd().zzxy().getAppId();
        }
        if (str.equals("&an")) {
            return zzxd().zzxy().zzvi();
        }
        if (str.equals("&av")) {
            return zzxd().zzxy().zzvj();
        }
        if (str.equals("&aiid")) {
            return zzxd().zzxy().zzvk();
        }
        return null;
    }

    public void send(Map<String, String> map) {
        long currentTimeMillis = zzws().currentTimeMillis();
        if (zzww().getAppOptOut()) {
            zzdv("AppOptOut is set to true. Not sending Google Analytics hit");
            return;
        }
        boolean isDryRunEnabled = zzww().isDryRunEnabled();
        HashMap hashMap = new HashMap();
        zzb(this.zzbsr, hashMap);
        zzb(map, hashMap);
        boolean zzd = zzasl.zzd(this.zzbsr.get("useSecure"), true);
        zzc(this.zzdqh, hashMap);
        this.zzdqh.clear();
        String str = hashMap.get(t.b);
        if (TextUtils.isEmpty(str)) {
            zzwt().zzf(hashMap, "Missing hit type parameter");
            return;
        }
        String str2 = hashMap.get("tid");
        if (TextUtils.isEmpty(str2)) {
            zzwt().zzf(hashMap, "Missing tracking id parameter");
            return;
        }
        boolean z = this.zzdqg;
        synchronized (this) {
            if ("screenview".equalsIgnoreCase(str) || "pageview".equalsIgnoreCase(str) || "appview".equalsIgnoreCase(str) || TextUtils.isEmpty(str)) {
                int parseInt = Integer.parseInt(this.zzbsr.get("&a")) + 1;
                if (parseInt >= Integer.MAX_VALUE) {
                    parseInt = 1;
                }
                this.zzbsr.put("&a", Integer.toString(parseInt));
            }
        }
        zzwv().zzc(new zzn(this, hashMap, z, str, currentTimeMillis, isDryRunEnabled, zzd, str2));
    }

    public void set(String str, String str2) {
        zzbq.checkNotNull(str, "Key should be non-null");
        if (!TextUtils.isEmpty(str)) {
            this.zzbsr.put(str, str2);
        }
    }

    public void setAnonymizeIp(boolean z) {
        set("&aip", zzasl.zzak(z));
    }

    public void setAppId(String str) {
        set("&aid", str);
    }

    public void setAppInstallerId(String str) {
        set("&aiid", str);
    }

    public void setAppName(String str) {
        set("&an", str);
    }

    public void setAppVersion(String str) {
        set("&av", str);
    }

    public void setCampaignParamsOnNextHit(Uri uri) {
        if (uri != null && !uri.isOpaque()) {
            String queryParameter = uri.getQueryParameter(AopConstants.REFERRER);
            if (!TextUtils.isEmpty(queryParameter)) {
                String valueOf = String.valueOf(queryParameter);
                Uri parse = Uri.parse(valueOf.length() != 0 ? "http://hostname/?".concat(valueOf) : new String("http://hostname/?"));
                String queryParameter2 = parse.getQueryParameter("utm_id");
                if (queryParameter2 != null) {
                    this.zzdqh.put("&ci", queryParameter2);
                }
                String queryParameter3 = parse.getQueryParameter("anid");
                if (queryParameter3 != null) {
                    this.zzdqh.put("&anid", queryParameter3);
                }
                String queryParameter4 = parse.getQueryParameter("utm_campaign");
                if (queryParameter4 != null) {
                    this.zzdqh.put("&cn", queryParameter4);
                }
                String queryParameter5 = parse.getQueryParameter("utm_content");
                if (queryParameter5 != null) {
                    this.zzdqh.put("&cc", queryParameter5);
                }
                String queryParameter6 = parse.getQueryParameter("utm_medium");
                if (queryParameter6 != null) {
                    this.zzdqh.put("&cm", queryParameter6);
                }
                String queryParameter7 = parse.getQueryParameter("utm_source");
                if (queryParameter7 != null) {
                    this.zzdqh.put("&cs", queryParameter7);
                }
                String queryParameter8 = parse.getQueryParameter("utm_term");
                if (queryParameter8 != null) {
                    this.zzdqh.put("&ck", queryParameter8);
                }
                String queryParameter9 = parse.getQueryParameter("dclid");
                if (queryParameter9 != null) {
                    this.zzdqh.put("&dclid", queryParameter9);
                }
                String queryParameter10 = parse.getQueryParameter("gclid");
                if (queryParameter10 != null) {
                    this.zzdqh.put("&gclid", queryParameter10);
                }
                String queryParameter11 = parse.getQueryParameter("aclid");
                if (queryParameter11 != null) {
                    this.zzdqh.put("&aclid", queryParameter11);
                }
            }
        }
    }

    public void setClientId(String str) {
        set("&cid", str);
    }

    public void setEncoding(String str) {
        set("&de", str);
    }

    public void setHostname(String str) {
        set("&dh", str);
    }

    public void setLanguage(String str) {
        set("&ul", str);
    }

    public void setLocation(String str) {
        set("&dl", str);
    }

    public void setPage(String str) {
        set("&dp", str);
    }

    public void setReferrer(String str) {
        set("&dr", str);
    }

    public void setSampleRate(double d) {
        set("&sf", Double.toString(d));
    }

    public void setScreenColors(String str) {
        set("&sd", str);
    }

    public void setScreenName(String str) {
        set("&cd", str);
    }

    public void setScreenResolution(int i, int i2) {
        if (i >= 0 || i2 >= 0) {
            StringBuilder sb = new StringBuilder(23);
            sb.append(i);
            sb.append(x.a);
            sb.append(i2);
            set("&sr", sb.toString());
            return;
        }
        zzdx("Invalid width or height. The values should be non-negative.");
    }

    public void setSessionTimeout(long j) {
        this.zzdqj.setSessionTimeout(j * 1000);
    }

    public void setTitle(String str) {
        set("&dt", str);
    }

    public void setUseSecure(boolean z) {
        set("useSecure", zzasl.zzak(z));
    }

    public void setViewportSize(String str) {
        set("&vp", str);
    }

    /* access modifiers changed from: package-private */
    public final void zza(zzask zzask) {
        zzdu("Loading Tracker config values");
        this.zzdql = zzask;
        boolean z = false;
        if (this.zzdql.zzdom != null) {
            String str = this.zzdql.zzdom;
            set("&tid", str);
            zza("trackingId loaded", str);
        }
        if (this.zzdql.zzdzd >= 0.0d) {
            String d = Double.toString(this.zzdql.zzdzd);
            set("&sf", d);
            zza("Sample frequency loaded", d);
        }
        if (this.zzdql.zzdze >= 0) {
            int i = this.zzdql.zzdze;
            setSessionTimeout((long) i);
            zza("Session timeout loaded", Integer.valueOf(i));
        }
        if (this.zzdql.zzdzf != -1) {
            boolean z2 = this.zzdql.zzdzf == 1;
            enableAutoActivityTracking(z2);
            zza("Auto activity tracking loaded", Boolean.valueOf(z2));
        }
        if (this.zzdql.zzdzg != -1) {
            boolean z3 = this.zzdql.zzdzg == 1;
            if (z3) {
                set("&aip", "1");
            }
            zza("Anonymize ip loaded", Boolean.valueOf(z3));
        }
        if (this.zzdql.zzdzh == 1) {
            z = true;
        }
        enableExceptionReporting(z);
    }

    /* access modifiers changed from: protected */
    @Override // com.google.android.gms.internal.zzaqa
    public final void zzvf() {
        this.zzdqj.initialize();
        String zzvi = zzwz().zzvi();
        if (zzvi != null) {
            set("&an", zzvi);
        }
        String zzvj = zzwz().zzvj();
        if (zzvj != null) {
            set("&av", zzvj);
        }
    }
}
