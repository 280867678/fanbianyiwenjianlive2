package com.google.android.gms.internal;

import com.google.android.gms.common.internal.zzbq;
import com.microsoft.appcenter.Constants;
import java.util.Map;
import org.objectweb.asm.signature.SignatureVisitor;

public class zzarv extends zzaqa {
    private static zzarv zzdyf;

    public zzarv(zzaqc zzaqc) {
        super(zzaqc);
    }

    private static String zzo(Object obj) {
        if (obj == null) {
            return null;
        }
        if (obj instanceof Integer) {
            obj = Long.valueOf((long) ((Integer) obj).intValue());
        }
        String str = "-";
        if (!(obj instanceof Long)) {
            return obj instanceof Boolean ? String.valueOf(obj) : obj instanceof Throwable ? obj.getClass().getCanonicalName() : str;
        }
        Long l = (Long) obj;
        if (Math.abs(l.longValue()) < 100) {
            return String.valueOf(obj);
        }
        if (String.valueOf(obj).charAt(0) != '-') {
            str = "";
        }
        String valueOf = String.valueOf(Math.abs(l.longValue()));
        return str + Math.round(Math.pow(10.0d, (double) (valueOf.length() - 1))) + "..." + str + Math.round(Math.pow(10.0d, (double) valueOf.length()) - 1.0d);
    }

    public static zzarv zzzo() {
        return zzdyf;
    }

    public final void zza(zzarq zzarq, String str) {
        String zzarq2 = zzarq != null ? zzarq.toString() : "no hit data";
        String valueOf = String.valueOf(str);
        zzd(valueOf.length() != 0 ? "Discarding hit. ".concat(valueOf) : new String("Discarding hit. "), zzarq2);
    }

    public final synchronized void zzb(int i, String str, Object obj, Object obj2, Object obj3) {
        zzbq.checkNotNull(str);
        if (i < 0) {
            i = 0;
        }
        if (i >= 9) {
            i = 8;
        }
        char c = zzwu().zzyp() ? 'C' : 'c';
        char charAt = "01VDIWEA?".charAt(i);
        String str2 = zzaqb.VERSION;
        String zzc = zzc(str, zzo(obj), zzo(obj2), zzo(obj3));
        StringBuilder sb = new StringBuilder("3".length() + 3 + String.valueOf(str2).length() + String.valueOf(zzc).length());
        sb.append("3");
        sb.append(charAt);
        sb.append(c);
        sb.append(str2);
        sb.append(Constants.COMMON_SCHEMA_PREFIX_SEPARATOR);
        sb.append(zzc);
        String sb2 = sb.toString();
        if (sb2.length() > 1024) {
            sb2 = sb2.substring(0, 1024);
        }
        zzarz zzxj = zzwr().zzxj();
        if (zzxj != null) {
            zzxj.zzaab().zzeg(sb2);
        }
    }

    public final void zzf(Map<String, String> map, String str) {
        String str2;
        if (map != null) {
            StringBuilder sb = new StringBuilder();
            for (Map.Entry<String, String> entry : map.entrySet()) {
                if (sb.length() > 0) {
                    sb.append(',');
                }
                sb.append(entry.getKey());
                sb.append(SignatureVisitor.INSTANCEOF);
                sb.append(entry.getValue());
            }
            str2 = sb.toString();
        } else {
            str2 = "no hit data";
        }
        String valueOf = String.valueOf(str);
        zzd(valueOf.length() != 0 ? "Discarding hit. ".concat(valueOf) : new String("Discarding hit. "), str2);
    }

    /* access modifiers changed from: protected */
    @Override // com.google.android.gms.internal.zzaqa
    public final void zzvf() {
        synchronized (zzarv.class) {
            zzdyf = this;
        }
    }
}
