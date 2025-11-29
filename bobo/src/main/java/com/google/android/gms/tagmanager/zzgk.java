package com.google.android.gms.tagmanager;

import com.amazonaws.services.s3.internal.Constants;
import com.google.android.gms.internal.zzbs;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

public final class zzgk {
    private static final Object zzkkl = null;
    private static Long zzkkm = new Long(0);
    private static Double zzkkn = new Double(0.0d);
    private static zzgj zzkko = zzgj.zzbi(0);
    private static String zzkkp = new String("");
    private static Boolean zzkkq = new Boolean(false);
    private static List<Object> zzkkr = new ArrayList(0);
    private static Map<Object, Object> zzkks = new HashMap();
    private static zzbs zzkkt = zzam(zzkkp);

    private static double getDouble(Object obj) {
        if (obj instanceof Number) {
            return ((Number) obj).doubleValue();
        }
        zzdj.e("getDouble received non-Number");
        return 0.0d;
    }

    private static String zzal(Object obj) {
        return obj == null ? zzkkp : obj.toString();
    }

    public static zzbs zzam(Object obj) {
        String obj2;
        zzbs zzbs = new zzbs();
        if (obj instanceof zzbs) {
            return (zzbs) obj;
        }
        boolean z = false;
        if (obj instanceof String) {
            zzbs.type = 1;
            obj2 = (String) obj;
        } else {
            if (obj instanceof List) {
                zzbs.type = 2;
                List<Object> list = (List) obj;
                ArrayList arrayList = new ArrayList(list.size());
                boolean z2 = false;
                for (Object obj3 : list) {
                    zzbs zzam = zzam(obj3);
                    zzbs zzbs2 = zzkkt;
                    if (zzam == zzbs2) {
                        return zzbs2;
                    }
                    z2 = z2 || zzam.zzyu;
                    arrayList.add(zzam);
                }
                zzbs.zzyl = (zzbs[]) arrayList.toArray(new zzbs[0]);
                z = z2;
            } else if (obj instanceof Map) {
                zzbs.type = 3;
                Set<Map.Entry> entrySet = ((Map) obj).entrySet();
                ArrayList arrayList2 = new ArrayList(entrySet.size());
                ArrayList arrayList3 = new ArrayList(entrySet.size());
                boolean z3 = false;
                for (Map.Entry entry : entrySet) {
                    zzbs zzam2 = zzam(entry.getKey());
                    zzbs zzam3 = zzam(entry.getValue());
                    zzbs zzbs3 = zzkkt;
                    if (zzam2 == zzbs3 || zzam3 == zzbs3) {
                        return zzkkt;
                    }
                    z3 = z3 || zzam2.zzyu || zzam3.zzyu;
                    arrayList2.add(zzam2);
                    arrayList3.add(zzam3);
                }
                zzbs.zzym = (zzbs[]) arrayList2.toArray(new zzbs[0]);
                zzbs.zzyn = (zzbs[]) arrayList3.toArray(new zzbs[0]);
                z = z3;
            } else if (zzan(obj)) {
                zzbs.type = 1;
                obj2 = obj.toString();
            } else if (zzao(obj)) {
                zzbs.type = 6;
                zzbs.zzyq = zzap(obj);
            } else if (obj instanceof Boolean) {
                zzbs.type = 8;
                zzbs.zzyr = ((Boolean) obj).booleanValue();
            } else {
                String valueOf = String.valueOf(obj == null ? Constants.NULL_VERSION_ID : obj.getClass().toString());
                zzdj.e(valueOf.length() != 0 ? "Converting to Value from unknown object type: ".concat(valueOf) : new String("Converting to Value from unknown object type: "));
                return zzkkt;
            }
            zzbs.zzyu = z;
            return zzbs;
        }
        zzbs.string = obj2;
        zzbs.zzyu = z;
        return zzbs;
    }

    private static boolean zzan(Object obj) {
        if ((obj instanceof Double) || (obj instanceof Float)) {
            return true;
        }
        return (obj instanceof zzgj) && ((zzgj) obj).zzbgk();
    }

    private static boolean zzao(Object obj) {
        if ((obj instanceof Byte) || (obj instanceof Short) || (obj instanceof Integer) || (obj instanceof Long)) {
            return true;
        }
        return (obj instanceof zzgj) && ((zzgj) obj).zzbgl();
    }

    private static long zzap(Object obj) {
        if (obj instanceof Number) {
            return ((Number) obj).longValue();
        }
        zzdj.e("getInt64 received non-Number");
        return 0;
    }

    public static String zzb(zzbs zzbs) {
        return zzal(zzg(zzbs));
    }

    public static Object zzbgm() {
        return null;
    }

    public static Long zzbgn() {
        return zzkkm;
    }

    public static Double zzbgo() {
        return zzkkn;
    }

    public static Boolean zzbgp() {
        return zzkkq;
    }

    public static zzgj zzbgq() {
        return zzkko;
    }

    public static String zzbgr() {
        return zzkkp;
    }

    public static zzbs zzbgs() {
        return zzkkt;
    }

    public static zzgj zzc(zzbs zzbs) {
        Object zzg = zzg(zzbs);
        return zzg instanceof zzgj ? (zzgj) zzg : zzao(zzg) ? zzgj.zzbi(zzap(zzg)) : zzan(zzg) ? zzgj.zza(Double.valueOf(getDouble(zzg))) : zzmd(zzal(zzg));
    }

    public static Long zzd(zzbs zzbs) {
        long longValue;
        Object zzg = zzg(zzbs);
        if (zzao(zzg)) {
            longValue = zzap(zzg);
        } else {
            zzgj zzmd = zzmd(zzal(zzg));
            if (zzmd == zzkko) {
                return zzkkm;
            }
            longValue = zzmd.longValue();
        }
        return Long.valueOf(longValue);
    }

    public static Double zze(zzbs zzbs) {
        double doubleValue;
        Object zzg = zzg(zzbs);
        if (zzan(zzg)) {
            doubleValue = getDouble(zzg);
        } else {
            zzgj zzmd = zzmd(zzal(zzg));
            if (zzmd == zzkko) {
                return zzkkn;
            }
            doubleValue = zzmd.doubleValue();
        }
        return Double.valueOf(doubleValue);
    }

    public static Boolean zzf(zzbs zzbs) {
        Object zzg = zzg(zzbs);
        if (zzg instanceof Boolean) {
            return (Boolean) zzg;
        }
        String zzal = zzal(zzg);
        return "true".equalsIgnoreCase(zzal) ? Boolean.TRUE : "false".equalsIgnoreCase(zzal) ? Boolean.FALSE : zzkkq;
    }

    public static Object zzg(zzbs zzbs) {
        String str;
        if (zzbs == null) {
            return null;
        }
        int i = 0;
        switch (zzbs.type) {
            case 1:
                return zzbs.string;
            case 2:
                ArrayList arrayList = new ArrayList(zzbs.zzyl.length);
                zzbs[] zzbsArr = zzbs.zzyl;
                int length = zzbsArr.length;
                while (i < length) {
                    Object zzg = zzg(zzbsArr[i]);
                    if (zzg == null) {
                        return null;
                    }
                    arrayList.add(zzg);
                    i++;
                }
                return arrayList;
            case 3:
                if (zzbs.zzym.length != zzbs.zzyn.length) {
                    String valueOf = String.valueOf(zzbs.toString());
                    zzdj.e(valueOf.length() != 0 ? "Converting an invalid value to object: ".concat(valueOf) : new String("Converting an invalid value to object: "));
                    return null;
                }
                HashMap hashMap = new HashMap(zzbs.zzyn.length);
                while (i < zzbs.zzym.length) {
                    Object zzg2 = zzg(zzbs.zzym[i]);
                    Object zzg3 = zzg(zzbs.zzyn[i]);
                    if (zzg2 == null || zzg3 == null) {
                        return null;
                    }
                    hashMap.put(zzg2, zzg3);
                    i++;
                }
                return hashMap;
            case 4:
                str = "Trying to convert a macro reference to object";
                break;
            case 5:
                str = "Trying to convert a function id to object";
                break;
            case 6:
                return Long.valueOf(zzbs.zzyq);
            case 7:
                StringBuffer stringBuffer = new StringBuffer();
                zzbs[] zzbsArr2 = zzbs.zzys;
                int length2 = zzbsArr2.length;
                while (i < length2) {
                    String zzb = zzb(zzbsArr2[i]);
                    if (zzb == zzkkp) {
                        return null;
                    }
                    stringBuffer.append(zzb);
                    i++;
                }
                return stringBuffer.toString();
            case 8:
                return Boolean.valueOf(zzbs.zzyr);
            default:
                int i2 = zzbs.type;
                StringBuilder sb = new StringBuilder(46);
                sb.append("Failed to convert a value of type: ");
                sb.append(i2);
                str = sb.toString();
                break;
        }
        zzdj.e(str);
        return null;
    }

    public static zzbs zzmc(String str) {
        zzbs zzbs = new zzbs();
        zzbs.type = 5;
        zzbs.zzyp = str;
        return zzbs;
    }

    private static zzgj zzmd(String str) {
        try {
            return zzgj.zzmb(str);
        } catch (NumberFormatException unused) {
            StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 33);
            sb.append("Failed to convert '");
            sb.append(str);
            sb.append("' to a number.");
            zzdj.e(sb.toString());
            return zzkko;
        }
    }
}
