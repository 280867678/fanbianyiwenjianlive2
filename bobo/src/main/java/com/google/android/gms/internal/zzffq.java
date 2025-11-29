package com.google.android.gms.internal;

import com.google.android.gms.internal.zzffs;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

final class zzffq<FieldDescriptorType extends zzffs<FieldDescriptorType>> {
    private static final zzffq zzpgm = new zzffq(true);
    private boolean zzktj;
    private final zzfhy<FieldDescriptorType, Object> zzpgk = zzfhy.zzma(16);
    private boolean zzpgl = false;

    private zzffq() {
    }

    private zzffq(boolean z) {
        if (!this.zzktj) {
            this.zzpgk.zzbiy();
            this.zzktj = true;
        }
    }

    static int zza(zzfiy zzfiy, int i, Object obj) {
        int zzlg = zzffg.zzlg(i);
        if (zzfiy == zzfiy.GROUP) {
            zzffz.zzh((zzfhe) obj);
            zzlg <<= 1;
        }
        return zzlg + zzb(zzfiy, obj);
    }

    public static Object zza(zzffb zzffb, zzfiy zzfiy, boolean z) throws IOException {
        zzfje zzfje = zzfje.STRICT;
        switch (zzfix.zzpgo[zzfiy.ordinal()]) {
            case 1:
                return Double.valueOf(zzffb.readDouble());
            case 2:
                return Float.valueOf(zzffb.readFloat());
            case 3:
                return Long.valueOf(zzffb.zzcvv());
            case 4:
                return Long.valueOf(zzffb.zzcvu());
            case 5:
                return Integer.valueOf(zzffb.zzcvw());
            case 6:
                return Long.valueOf(zzffb.zzcvx());
            case 7:
                return Integer.valueOf(zzffb.zzcvy());
            case 8:
                return Boolean.valueOf(zzffb.zzcvz());
            case 9:
                return zzffb.zzcwb();
            case 10:
                return Integer.valueOf(zzffb.zzcwc());
            case 11:
                return Integer.valueOf(zzffb.zzcwe());
            case 12:
                return Long.valueOf(zzffb.zzcwf());
            case 13:
                return Integer.valueOf(zzffb.zzcwg());
            case 14:
                return Long.valueOf(zzffb.zzcwh());
            case 15:
                return zzfje.zza(zzffb);
            case 16:
                throw new IllegalArgumentException("readPrimitiveField() cannot handle nested groups.");
            case 17:
                throw new IllegalArgumentException("readPrimitiveField() cannot handle embedded messages.");
            case 18:
                throw new IllegalArgumentException("readPrimitiveField() cannot handle enums.");
            default:
                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
        }
    }

    static void zza(zzffg zzffg, zzfiy zzfiy, int i, Object obj) throws IOException {
        if (zzfiy == zzfiy.GROUP) {
            zzfhe zzfhe = (zzfhe) obj;
            zzffz.zzh(zzfhe);
            zzffg.zze(i, zzfhe);
            return;
        }
        zzffg.zzz(i, zzfiy.zzdae());
        switch (zzfiy) {
            case DOUBLE:
                zzffg.zzn(((Double) obj).doubleValue());
                return;
            case FLOAT:
                zzffg.zzf(((Float) obj).floatValue());
                return;
            case INT64:
                zzffg.zzct(((Long) obj).longValue());
                return;
            case UINT64:
                zzffg.zzct(((Long) obj).longValue());
                return;
            case INT32:
                zzffg.zzlc(((Integer) obj).intValue());
                return;
            case FIXED64:
                zzffg.zzcv(((Long) obj).longValue());
                return;
            case FIXED32:
                zzffg.zzlf(((Integer) obj).intValue());
                return;
            case BOOL:
                zzffg.zzdd(((Boolean) obj).booleanValue());
                return;
            case GROUP:
                ((zzfhe) obj).zza(zzffg);
                return;
            case MESSAGE:
                zzffg.zze((zzfhe) obj);
                return;
            case STRING:
                if (obj instanceof zzfes) {
                    zzffg.zzay((zzfes) obj);
                    return;
                } else {
                    zzffg.zzts((String) obj);
                    return;
                }
            case BYTES:
                if (obj instanceof zzfes) {
                    zzffg.zzay((zzfes) obj);
                    return;
                }
                byte[] bArr = (byte[]) obj;
                zzffg.zzi(bArr, 0, bArr.length);
                return;
            case UINT32:
                zzffg.zzld(((Integer) obj).intValue());
                return;
            case SFIXED32:
                zzffg.zzlf(((Integer) obj).intValue());
                return;
            case SFIXED64:
                zzffg.zzcv(((Long) obj).longValue());
                return;
            case SINT32:
                zzffg.zzle(((Integer) obj).intValue());
                return;
            case SINT64:
                zzffg.zzcu(((Long) obj).longValue());
                return;
            case ENUM:
                if (obj instanceof zzfga) {
                    zzffg.zzlc(((zzfga) obj).zzhq());
                    return;
                } else {
                    zzffg.zzlc(((Integer) obj).intValue());
                    return;
                }
            default:
                return;
        }
    }

    private void zza(FieldDescriptorType fielddescriptortype, Object obj) {
        if (!fielddescriptortype.zzcxj()) {
            zza(fielddescriptortype.zzcxh(), obj);
        } else if (obj instanceof List) {
            ArrayList arrayList = new ArrayList();
            arrayList.addAll((List) obj);
            ArrayList arrayList2 = arrayList;
            int size = arrayList2.size();
            int i = 0;
            while (i < size) {
                Object obj2 = arrayList2.get(i);
                i++;
                zza(fielddescriptortype.zzcxh(), obj2);
            }
            obj = arrayList;
        } else {
            throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
        }
        if (obj instanceof zzfgg) {
            this.zzpgl = true;
        }
        this.zzpgk.put(fielddescriptortype, obj);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:14:0x002e, code lost:
        if ((r3 instanceof byte[]) == false) goto L_0x0043;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:5:0x001b, code lost:
        if ((r3 instanceof com.google.android.gms.internal.zzfgg) == false) goto L_0x0043;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:9:0x0024, code lost:
        if ((r3 instanceof com.google.android.gms.internal.zzfga) == false) goto L_0x0043;
     */
    private static void zza(zzfiy zzfiy, Object obj) {
        boolean z;
        zzffz.checkNotNull(obj);
        boolean z2 = false;
        switch (zzfiy.zzdad()) {
            case INT:
                z = obj instanceof Integer;
                z2 = z;
                break;
            case LONG:
                z = obj instanceof Long;
                z2 = z;
                break;
            case FLOAT:
                z = obj instanceof Float;
                z2 = z;
                break;
            case DOUBLE:
                z = obj instanceof Double;
                z2 = z;
                break;
            case BOOLEAN:
                z = obj instanceof Boolean;
                z2 = z;
                break;
            case STRING:
                z = obj instanceof String;
                z2 = z;
                break;
            case BYTE_STRING:
                if (!(obj instanceof zzfes)) {
                    break;
                }
                z2 = true;
                break;
            case ENUM:
                if (!(obj instanceof Integer)) {
                    break;
                }
                z2 = true;
                break;
            case MESSAGE:
                if (!(obj instanceof zzfhe)) {
                    break;
                }
                z2 = true;
                break;
        }
        if (!z2) {
            throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
        }
    }

    private static int zzb(zzffs<?> zzffs, Object obj) {
        zzfiy zzcxh = zzffs.zzcxh();
        int zzhq = zzffs.zzhq();
        if (!zzffs.zzcxj()) {
            return zza(zzcxh, zzhq, obj);
        }
        int i = 0;
        if (zzffs.zzcxk()) {
            for (Object obj2 : (List) obj) {
                i += zzb(zzcxh, obj2);
            }
            return zzffg.zzlg(zzhq) + i + zzffg.zzlp(i);
        }
        for (Object obj3 : (List) obj) {
            i += zza(zzcxh, zzhq, obj3);
        }
        return i;
    }

    private static int zzb(zzfiy zzfiy, Object obj) {
        switch (zzfiy) {
            case DOUBLE:
                return zzffg.zzo(((Double) obj).doubleValue());
            case FLOAT:
                return zzffg.zzg(((Float) obj).floatValue());
            case INT64:
                return zzffg.zzcw(((Long) obj).longValue());
            case UINT64:
                return zzffg.zzcx(((Long) obj).longValue());
            case INT32:
                return zzffg.zzlh(((Integer) obj).intValue());
            case FIXED64:
                return zzffg.zzcz(((Long) obj).longValue());
            case FIXED32:
                return zzffg.zzlk(((Integer) obj).intValue());
            case BOOL:
                return zzffg.zzde(((Boolean) obj).booleanValue());
            case GROUP:
                return zzffg.zzg((zzfhe) obj);
            case MESSAGE:
                return obj instanceof zzfgg ? zzffg.zza((zzfgg) obj) : zzffg.zzf((zzfhe) obj);
            case STRING:
                return obj instanceof zzfes ? zzffg.zzaz((zzfes) obj) : zzffg.zztt((String) obj);
            case BYTES:
                return obj instanceof zzfes ? zzffg.zzaz((zzfes) obj) : zzffg.zzbd((byte[]) obj);
            case UINT32:
                return zzffg.zzli(((Integer) obj).intValue());
            case SFIXED32:
                return zzffg.zzll(((Integer) obj).intValue());
            case SFIXED64:
                return zzffg.zzda(((Long) obj).longValue());
            case SINT32:
                return zzffg.zzlj(((Integer) obj).intValue());
            case SINT64:
                return zzffg.zzcy(((Long) obj).longValue());
            case ENUM:
                return obj instanceof zzfga ? zzffg.zzlm(((zzfga) obj).zzhq()) : zzffg.zzlm(((Integer) obj).intValue());
            default:
                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
        }
    }

    private static int zzb(Map.Entry<FieldDescriptorType, Object> entry) {
        FieldDescriptorType key = entry.getKey();
        Object value = entry.getValue();
        return (key.zzcxi() != zzfjd.MESSAGE || key.zzcxj() || key.zzcxk()) ? zzb((zzffs<?>) key, value) : value instanceof zzfgg ? zzffg.zzb(entry.getKey().zzhq(), (zzfgg) value) : zzffg.zzd(entry.getKey().zzhq(), (zzfhe) value);
    }

    public static <T extends zzffs<T>> zzffq<T> zzcxf() {
        return new zzffq<>();
    }

    public final /* synthetic */ Object clone() throws CloneNotSupportedException {
        zzffq zzffq = new zzffq();
        for (int i = 0; i < this.zzpgk.zzczj(); i++) {
            Map.Entry<FieldDescriptorType, Object> zzmb = this.zzpgk.zzmb(i);
            zzffq.zza(zzmb.getKey(), zzmb.getValue());
        }
        for (Map.Entry<FieldDescriptorType, Object> entry : this.zzpgk.zzczk()) {
            zzffq.zza(entry.getKey(), entry.getValue());
        }
        zzffq.zzpgl = this.zzpgl;
        return zzffq;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzffq)) {
            return false;
        }
        return this.zzpgk.equals(((zzffq) obj).zzpgk);
    }

    public final int hashCode() {
        return this.zzpgk.hashCode();
    }

    public final Iterator<Map.Entry<FieldDescriptorType, Object>> iterator() {
        return this.zzpgl ? new zzfgj(this.zzpgk.entrySet().iterator()) : this.zzpgk.entrySet().iterator();
    }

    public final int zzcxg() {
        int i = 0;
        for (int i2 = 0; i2 < this.zzpgk.zzczj(); i2++) {
            i += zzb(this.zzpgk.zzmb(i2));
        }
        for (Map.Entry<FieldDescriptorType, Object> entry : this.zzpgk.zzczk()) {
            i += zzb(entry);
        }
        return i;
    }
}
