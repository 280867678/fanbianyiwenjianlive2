package com.google.android.gms.tagmanager;

import com.google.android.gms.internal.zzbg;
import com.google.android.gms.internal.zzbh;
import com.google.android.gms.internal.zzbs;
import java.io.UnsupportedEncodingException;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* access modifiers changed from: package-private */
public final class zzcy extends zzbr {
    private static final String ID = zzbg.JOINER.toString();
    private static final String zzkfo = zzbh.ARG0.toString();
    private static final String zzkgg = zzbh.ITEM_SEPARATOR.toString();
    private static final String zzkgh = zzbh.KEY_VALUE_SEPARATOR.toString();
    private static final String zzkgi = zzbh.ESCAPE.toString();

    public zzcy() {
        super(ID, zzkfo);
    }

    /* JADX WARN: Incorrect types in method signature: (Ljava/lang/String;Ljava/lang/Integer;Ljava/util/Set<Ljava/lang/Character;>;)Ljava/lang/String; */
    private static String zza(String str, int i, Set set) {
        int i2 = zzcz.zzkgj[i - 1];
        if (i2 == 1) {
            try {
                return zzgo.zzmg(str);
            } catch (UnsupportedEncodingException e) {
                zzdj.zzb("Joiner: unsupported encoding", e);
                return str;
            }
        } else if (i2 != 2) {
            return str;
        } else {
            String replace = str.replace("\\", "\\\\");
            Iterator it2 = set.iterator();
            while (it2.hasNext()) {
                String ch = ((Character) it2.next()).toString();
                String valueOf = String.valueOf(ch);
                replace = replace.replace(ch, valueOf.length() != 0 ? "\\".concat(valueOf) : new String("\\"));
            }
            return replace;
        }
    }

    /* JADX WARN: Incorrect types in method signature: (Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/Integer;Ljava/util/Set<Ljava/lang/Character;>;)V */
    private static void zza(StringBuilder sb, String str, int i, Set set) {
        sb.append(zza(str, i, set));
    }

    private static void zza(Set<Character> set, String str) {
        for (int i = 0; i < str.length(); i++) {
            set.add(Character.valueOf(str.charAt(i)));
        }
    }

    @Override // com.google.android.gms.tagmanager.zzbr
    public final boolean zzbdp() {
        return true;
    }

    @Override // com.google.android.gms.tagmanager.zzbr
    public final zzbs zzv(Map<String, zzbs> map) {
        zzbs zzbs = map.get(zzkfo);
        if (zzbs == null) {
            return zzgk.zzbgs();
        }
        zzbs zzbs2 = map.get(zzkgg);
        String zzb = zzbs2 != null ? zzgk.zzb(zzbs2) : "";
        zzbs zzbs3 = map.get(zzkgh);
        String zzb2 = zzbs3 != null ? zzgk.zzb(zzbs3) : "=";
        int i = zzda.zzkgk;
        zzbs zzbs4 = map.get(zzkgi);
        HashSet hashSet = null;
        if (zzbs4 != null) {
            String zzb3 = zzgk.zzb(zzbs4);
            if ("url".equals(zzb3)) {
                i = zzda.zzkgl;
            } else if ("backslash".equals(zzb3)) {
                i = zzda.zzkgm;
                hashSet = new HashSet();
                zza(hashSet, zzb);
                zza(hashSet, zzb2);
                hashSet.remove('\\');
            } else {
                String valueOf = String.valueOf(zzb3);
                zzdj.e(valueOf.length() != 0 ? "Joiner: unsupported escape type: ".concat(valueOf) : new String("Joiner: unsupported escape type: "));
                return zzgk.zzbgs();
            }
        }
        StringBuilder sb = new StringBuilder();
        int i2 = zzbs.type;
        if (i2 == 2) {
            zzbs[] zzbsArr = zzbs.zzyl;
            int length = zzbsArr.length;
            int i3 = 0;
            boolean z = true;
            while (i3 < length) {
                zzbs zzbs5 = zzbsArr[i3];
                if (!z) {
                    sb.append(zzb);
                }
                zza(sb, zzgk.zzb(zzbs5), i, hashSet);
                i3++;
                z = false;
            }
        } else if (i2 != 3) {
            zza(sb, zzgk.zzb(zzbs), i, hashSet);
        } else {
            for (int i4 = 0; i4 < zzbs.zzym.length; i4++) {
                if (i4 > 0) {
                    sb.append(zzb);
                }
                String zzb4 = zzgk.zzb(zzbs.zzym[i4]);
                String zzb5 = zzgk.zzb(zzbs.zzyn[i4]);
                zza(sb, zzb4, i, hashSet);
                sb.append(zzb2);
                zza(sb, zzb5, i, hashSet);
            }
        }
        return zzgk.zzam(sb.toString());
    }
}
