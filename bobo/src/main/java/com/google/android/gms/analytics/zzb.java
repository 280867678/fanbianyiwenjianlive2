package com.google.android.gms.analytics;

import android.net.Uri;
import android.text.TextUtils;
import com.gg.ssp.video.a.t;
import com.gg.ssp.video.a.x;
import com.google.android.gms.analytics.ecommerce.Product;
import com.google.android.gms.analytics.ecommerce.ProductAction;
import com.google.android.gms.analytics.ecommerce.Promotion;
import com.google.android.gms.common.internal.zzbq;
import com.google.android.gms.internal.zzapd;
import com.google.android.gms.internal.zzape;
import com.google.android.gms.internal.zzapf;
import com.google.android.gms.internal.zzapg;
import com.google.android.gms.internal.zzaph;
import com.google.android.gms.internal.zzapi;
import com.google.android.gms.internal.zzapj;
import com.google.android.gms.internal.zzapk;
import com.google.android.gms.internal.zzapl;
import com.google.android.gms.internal.zzapm;
import com.google.android.gms.internal.zzapn;
import com.google.android.gms.internal.zzapo;
import com.google.android.gms.internal.zzapp;
import com.google.android.gms.internal.zzapz;
import com.google.android.gms.internal.zzaqb;
import com.google.android.gms.internal.zzaqc;
import com.google.android.gms.internal.zzaqf;
import com.google.android.gms.internal.zzarq;
import com.google.android.gms.internal.zzasl;
import java.text.DecimalFormat;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class zzb extends zzapz implements zzm {
    private static DecimalFormat zzdol;
    private final zzaqc zzdoh;
    private final String zzdom;
    private final Uri zzdon;

    public zzb(zzaqc zzaqc, String str) {
        this(zzaqc, str, true, false);
    }

    private zzb(zzaqc zzaqc, String str, boolean z, boolean z2) {
        super(zzaqc);
        zzbq.zzgm(str);
        this.zzdoh = zzaqc;
        this.zzdom = str;
        this.zzdon = zzdf(this.zzdom);
    }

    private static void zza(Map<String, String> map, String str, double d) {
        if (d != 0.0d) {
            map.put(str, zzb(d));
        }
    }

    private static void zza(Map<String, String> map, String str, int i, int i2) {
        if (i > 0 && i2 > 0) {
            StringBuilder sb = new StringBuilder(23);
            sb.append(i);
            sb.append(x.a);
            sb.append(i2);
            map.put(str, sb.toString());
        }
    }

    private static void zza(Map<String, String> map, String str, String str2) {
        if (!TextUtils.isEmpty(str2)) {
            map.put(str, str2);
        }
    }

    private static void zza(Map<String, String> map, String str, boolean z) {
        if (z) {
            map.put(str, "1");
        }
    }

    private static String zzb(double d) {
        if (zzdol == null) {
            zzdol = new DecimalFormat("0.######");
        }
        return zzdol.format(d);
    }

    private static Map<String, String> zzc(zzg zzg) {
        HashMap hashMap = new HashMap();
        zzaph zzaph = (zzaph) zzg.zza(zzaph.class);
        if (zzaph != null) {
            for (Map.Entry<String, Object> entry : zzaph.zzvt().entrySet()) {
                Object value = entry.getValue();
                String str = null;
                if (value != null) {
                    if (value instanceof String) {
                        String str2 = (String) value;
                        if (!TextUtils.isEmpty(str2)) {
                            str = str2;
                        }
                    } else if (value instanceof Double) {
                        Double d = (Double) value;
                        if (d.doubleValue() != 0.0d) {
                            str = zzb(d.doubleValue());
                        }
                    } else if (!(value instanceof Boolean)) {
                        str = String.valueOf(value);
                    } else if (value != Boolean.FALSE) {
                        str = "1";
                    }
                }
                if (str != null) {
                    hashMap.put(entry.getKey(), str);
                }
            }
        }
        zzapm zzapm = (zzapm) zzg.zza(zzapm.class);
        if (zzapm != null) {
            zza(hashMap, t.b, zzapm.zzvy());
            zza(hashMap, "cid", zzapm.zzvz());
            zza(hashMap, "uid", zzapm.getUserId());
            zza(hashMap, "sc", zzapm.zzwc());
            zza(hashMap, "sf", zzapm.zzwe());
            zza(hashMap, "ni", zzapm.zzwd());
            zza(hashMap, "adid", zzapm.zzwa());
            zza(hashMap, "ate", zzapm.zzwb());
        }
        zzapn zzapn = (zzapn) zzg.zza(zzapn.class);
        if (zzapn != null) {
            zza(hashMap, "cd", zzapn.zzwf());
            zza(hashMap, "a", (double) zzapn.zzwg());
            zza(hashMap, "dr", zzapn.zzwh());
        }
        zzapk zzapk = (zzapk) zzg.zza(zzapk.class);
        if (zzapk != null) {
            zza(hashMap, "ec", zzapk.getCategory());
            zza(hashMap, "ea", zzapk.getAction());
            zza(hashMap, "el", zzapk.getLabel());
            zza(hashMap, "ev", (double) zzapk.getValue());
        }
        zzape zzape = (zzape) zzg.zza(zzape.class);
        if (zzape != null) {
            zza(hashMap, "cn", zzape.getName());
            zza(hashMap, "cs", zzape.getSource());
            zza(hashMap, "cm", zzape.zzvl());
            zza(hashMap, "ck", zzape.zzvm());
            zza(hashMap, "cc", zzape.getContent());
            zza(hashMap, "ci", zzape.getId());
            zza(hashMap, "anid", zzape.zzvn());
            zza(hashMap, "gclid", zzape.zzvo());
            zza(hashMap, "dclid", zzape.zzvp());
            zza(hashMap, "aclid", zzape.zzvq());
        }
        zzapl zzapl = (zzapl) zzg.zza(zzapl.class);
        if (zzapl != null) {
            zza(hashMap, "exd", zzapl.zzdrs);
            zza(hashMap, "exf", zzapl.zzdrt);
        }
        zzapo zzapo = (zzapo) zzg.zza(zzapo.class);
        if (zzapo != null) {
            zza(hashMap, "sn", zzapo.zzdsh);
            zza(hashMap, "sa", zzapo.zzdrp);
            zza(hashMap, "st", zzapo.zzdsi);
        }
        zzapp zzapp = (zzapp) zzg.zza(zzapp.class);
        if (zzapp != null) {
            zza(hashMap, "utv", zzapp.zzdsj);
            zza(hashMap, "utt", (double) zzapp.zzdsk);
            zza(hashMap, "utc", zzapp.mCategory);
            zza(hashMap, "utl", zzapp.zzdrq);
        }
        zzapf zzapf = (zzapf) zzg.zza(zzapf.class);
        if (zzapf != null) {
            for (Map.Entry<Integer, String> entry2 : zzapf.zzvr().entrySet()) {
                String zzaj = zzd.zzaj(entry2.getKey().intValue());
                if (!TextUtils.isEmpty(zzaj)) {
                    hashMap.put(zzaj, entry2.getValue());
                }
            }
        }
        zzapg zzapg = (zzapg) zzg.zza(zzapg.class);
        if (zzapg != null) {
            for (Map.Entry<Integer, Double> entry3 : zzapg.zzvs().entrySet()) {
                String zzal = zzd.zzal(entry3.getKey().intValue());
                if (!TextUtils.isEmpty(zzal)) {
                    hashMap.put(zzal, zzb(entry3.getValue().doubleValue()));
                }
            }
        }
        zzapj zzapj = (zzapj) zzg.zza(zzapj.class);
        if (zzapj != null) {
            ProductAction zzvu = zzapj.zzvu();
            if (zzvu != null) {
                for (Map.Entry<String, String> entry4 : zzvu.build().entrySet()) {
                    hashMap.put(entry4.getKey().startsWith("&") ? entry4.getKey().substring(1) : entry4.getKey(), entry4.getValue());
                }
            }
            int i = 1;
            for (Promotion promotion : zzapj.zzvx()) {
                hashMap.putAll(promotion.zzdr(zzd.zzap(i)));
                i++;
            }
            int i2 = 1;
            for (Product product : zzapj.zzvv()) {
                hashMap.putAll(product.zzdr(zzd.zzan(i2)));
                i2++;
            }
            int i3 = 1;
            for (Map.Entry<String, List<Product>> entry5 : zzapj.zzvw().entrySet()) {
                String zzas = zzd.zzas(i3);
                int i4 = 1;
                for (Product product2 : entry5.getValue()) {
                    String valueOf = String.valueOf(zzas);
                    String valueOf2 = String.valueOf(zzd.zzaq(i4));
                    hashMap.putAll(product2.zzdr(valueOf2.length() != 0 ? valueOf.concat(valueOf2) : new String(valueOf)));
                    i4++;
                }
                if (!TextUtils.isEmpty(entry5.getKey())) {
                    String valueOf3 = String.valueOf(zzas);
                    hashMap.put("nm".length() != 0 ? valueOf3.concat("nm") : new String(valueOf3), entry5.getKey());
                }
                i3++;
            }
        }
        zzapi zzapi = (zzapi) zzg.zza(zzapi.class);
        if (zzapi != null) {
            zza(hashMap, "ul", zzapi.getLanguage());
            zza(hashMap, "sd", (double) zzapi.zzdrm);
            zza(hashMap, "sr", zzapi.zzchl, zzapi.zzchm);
            zza(hashMap, "vp", zzapi.zzdrn, zzapi.zzdro);
        }
        zzapd zzapd = (zzapd) zzg.zza(zzapd.class);
        if (zzapd != null) {
            zza(hashMap, "an", zzapd.zzvi());
            zza(hashMap, "aid", zzapd.getAppId());
            zza(hashMap, "aiid", zzapd.zzvk());
            zza(hashMap, "av", zzapd.zzvj());
        }
        return hashMap;
    }

    static Uri zzdf(String str) {
        zzbq.zzgm(str);
        Uri.Builder builder = new Uri.Builder();
        builder.scheme("uri");
        builder.authority("google-analytics.com");
        builder.path(str);
        return builder.build();
    }

    @Override // com.google.android.gms.analytics.zzm
    public final void zzb(zzg zzg) {
        zzbq.checkNotNull(zzg);
        zzbq.checkArgument(zzg.zzuw(), "Can't deliver not submitted measurement");
        zzbq.zzgn("deliver should be called on worker thread");
        zzg zzus = zzg.zzus();
        zzapm zzapm = (zzapm) zzus.zzb(zzapm.class);
        if (TextUtils.isEmpty(zzapm.zzvy())) {
            zzwt().zzf(zzc(zzus), "Ignoring measurement without type");
        } else if (TextUtils.isEmpty(zzapm.zzvz())) {
            zzwt().zzf(zzc(zzus), "Ignoring measurement without client id");
        } else if (!this.zzdoh.zzxi().getAppOptOut()) {
            double zzwe = zzapm.zzwe();
            if (zzasl.zza(zzwe, zzapm.zzvz())) {
                zzb("Sampling enabled. Hit sampled out. sampling rate", Double.valueOf(zzwe));
                return;
            }
            Map<String, String> zzc = zzc(zzus);
            zzc.put("v", "1");
            zzc.put("_v", zzaqb.zzdtc);
            zzc.put("tid", this.zzdom);
            if (this.zzdoh.zzxi().isDryRunEnabled()) {
                StringBuilder sb = new StringBuilder();
                for (Map.Entry<String, String> entry : zzc.entrySet()) {
                    if (sb.length() != 0) {
                        sb.append(", ");
                    }
                    sb.append(entry.getKey());
                    sb.append("=");
                    sb.append(entry.getValue());
                }
                zzc("Dry run is enabled. GoogleAnalytics would have sent", sb.toString());
                return;
            }
            HashMap hashMap = new HashMap();
            zzasl.zzb(hashMap, "uid", zzapm.getUserId());
            zzapd zzapd = (zzapd) zzg.zza(zzapd.class);
            if (zzapd != null) {
                zzasl.zzb(hashMap, "an", zzapd.zzvi());
                zzasl.zzb(hashMap, "aid", zzapd.getAppId());
                zzasl.zzb(hashMap, "av", zzapd.zzvj());
                zzasl.zzb(hashMap, "aiid", zzapd.zzvk());
            }
            zzc.put("_s", String.valueOf(zzwx().zza(new zzaqf(0, zzapm.zzvz(), this.zzdom, !TextUtils.isEmpty(zzapm.zzwa()), 0, hashMap))));
            zzwx().zza(new zzarq(zzwt(), zzc, zzg.zzuu(), true));
        }
    }

    @Override // com.google.android.gms.analytics.zzm
    public final Uri zzup() {
        return this.zzdon;
    }
}
