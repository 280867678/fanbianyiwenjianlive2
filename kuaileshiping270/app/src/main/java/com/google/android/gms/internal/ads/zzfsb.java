package com.google.android.gms.internal.ads;

import java.io.Serializable;
import java.util.AbstractMap;
import java.util.Arrays;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import javax.annotation.CheckForNull;

/* loaded from: classes6.dex */
public final class zzfsb<K, V> extends AbstractMap<K, V> implements Serializable {
    public static final Object zzd = new Object();
    @CheckForNull
    public transient int[] zza;
    @CheckForNull
    public transient Object[] zzb;
    @CheckForNull
    public transient Object[] zzc;
    @CheckForNull
    public transient Object zze;
    public transient int zzf;
    public transient int zzg;
    @CheckForNull
    public transient Set<K> zzh;
    @CheckForNull
    public transient Set<Map.Entry<K, V>> zzi;
    @CheckForNull
    public transient Collection<V> zzj;

    public zzfsb() {
        zzp(3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int[] zzA() {
        int[] iArr = this.zza;
        iArr.getClass();
        return iArr;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object[] zzB() {
        Object[] objArr = this.zzb;
        objArr.getClass();
        return objArr;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object[] zzC() {
        Object[] objArr = this.zzc;
        objArr.getClass();
        return objArr;
    }

    public static /* synthetic */ Object zzg(zzfsb zzfsbVar, int i) {
        return zzfsbVar.zzB()[i];
    }

    public static /* synthetic */ Object zzi(zzfsb zzfsbVar) {
        Object obj = zzfsbVar.zze;
        obj.getClass();
        return obj;
    }

    public static /* synthetic */ Object zzj(zzfsb zzfsbVar, int i) {
        return zzfsbVar.zzC()[i];
    }

    public static /* synthetic */ void zzn(zzfsb zzfsbVar, int i, Object obj) {
        zzfsbVar.zzC()[i] = obj;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int zzv() {
        return (1 << (this.zzf & 31)) - 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int zzw(@CheckForNull Object obj) {
        if (zzr()) {
            return -1;
        }
        int zzb = zzfsk.zzb(obj);
        int zzv = zzv();
        Object obj2 = this.zze;
        obj2.getClass();
        int zzc = zzfsc.zzc(obj2, zzb & zzv);
        if (zzc == 0) {
            return -1;
        }
        int i = ~zzv;
        int i2 = zzb & i;
        do {
            int i3 = zzc - 1;
            int i4 = zzA()[i3];
            if ((i4 & i) == i2 && zzfqc.zza(obj, zzB()[i3])) {
                return i3;
            }
            zzc = i4 & zzv;
        } while (zzc != 0);
        return -1;
    }

    private final int zzx(int i, int i2, int i3, int i4) {
        Object zzd2 = zzfsc.zzd(i2);
        int i5 = i2 - 1;
        if (i4 != 0) {
            zzfsc.zze(zzd2, i3 & i5, i4 + 1);
        }
        Object obj = this.zze;
        obj.getClass();
        int[] zzA = zzA();
        for (int i6 = 0; i6 <= i; i6++) {
            int zzc = zzfsc.zzc(obj, i6);
            while (zzc != 0) {
                int i7 = zzc - 1;
                int i8 = zzA[i7];
                int i9 = ((~i) & i8) | i6;
                int i10 = i9 & i5;
                int zzc2 = zzfsc.zzc(zzd2, i10);
                zzfsc.zze(zzd2, i10, zzc);
                zzA[i7] = ((~i5) & i9) | (zzc2 & i5);
                zzc = i8 & i;
            }
        }
        this.zze = zzd2;
        zzz(i5);
        return i5;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object zzy(@CheckForNull Object obj) {
        if (zzr()) {
            return zzd;
        }
        int zzv = zzv();
        Object obj2 = this.zze;
        obj2.getClass();
        int zzb = zzfsc.zzb(obj, null, zzv, obj2, zzA(), zzB(), null);
        if (zzb == -1) {
            return zzd;
        }
        Object obj3 = zzC()[zzb];
        zzq(zzb, zzv);
        this.zzg--;
        zzo();
        return obj3;
    }

    private final void zzz(int i) {
        this.zzf = ((32 - Integer.numberOfLeadingZeros(i)) & 31) | (this.zzf & (-32));
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        if (!zzr()) {
            zzo();
            Map<K, V> zzl = zzl();
            if (zzl != null) {
                this.zzf = zzfva.zza(size(), 3, 1073741823);
                zzl.clear();
                this.zze = null;
                this.zzg = 0;
                return;
            }
            Arrays.fill(zzB(), 0, this.zzg, (Object) null);
            Arrays.fill(zzC(), 0, this.zzg, (Object) null);
            Object obj = this.zze;
            obj.getClass();
            if (obj instanceof byte[]) {
                Arrays.fill((byte[]) obj, (byte) 0);
            } else if (obj instanceof short[]) {
                Arrays.fill((short[]) obj, (short) 0);
            } else {
                Arrays.fill((int[]) obj, 0);
            }
            Arrays.fill(zzA(), 0, this.zzg, 0);
            this.zzg = 0;
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(@CheckForNull Object obj) {
        Map<K, V> zzl = zzl();
        if (zzl != null) {
            return zzl.containsKey(obj);
        }
        return zzw(obj) != -1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsValue(@CheckForNull Object obj) {
        Map<K, V> zzl = zzl();
        if (zzl != null) {
            return zzl.containsValue(obj);
        }
        for (int i = 0; i < this.zzg; i++) {
            if (zzfqc.zza(obj, zzC()[i])) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set<Map.Entry<K, V>> entrySet() {
        Set<Map.Entry<K, V>> set = this.zzi;
        if (set != null) {
            return set;
        }
        zzfrv zzfrvVar = new zzfrv(this);
        this.zzi = zzfrvVar;
        return zzfrvVar;
    }

    @Override // java.util.AbstractMap, java.util.Map
    @CheckForNull
    public final V get(@CheckForNull Object obj) {
        Map<K, V> zzl = zzl();
        if (zzl != null) {
            return zzl.get(obj);
        }
        int zzw = zzw(obj);
        if (zzw == -1) {
            return null;
        }
        return (V) zzC()[zzw];
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean isEmpty() {
        return size() == 0;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set<K> keySet() {
        Set<K> set = this.zzh;
        if (set != null) {
            return set;
        }
        zzfry zzfryVar = new zzfry(this);
        this.zzh = zzfryVar;
        return zzfryVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.AbstractMap, java.util.Map
    @CheckForNull
    public final V put(K k, V v) {
        int min;
        if (zzr()) {
            zzfqg.zzg(zzr(), "Arrays already allocated");
            int i = this.zzf;
            int max = Math.max(i + 1, 2);
            int highestOneBit = Integer.highestOneBit(max);
            if (max > highestOneBit && (highestOneBit = highestOneBit + highestOneBit) <= 0) {
                highestOneBit = 1073741824;
            }
            int max2 = Math.max(4, highestOneBit);
            this.zze = zzfsc.zzd(max2);
            zzz(max2 - 1);
            this.zza = new int[i];
            this.zzb = new Object[i];
            this.zzc = new Object[i];
        }
        Map<K, V> zzl = zzl();
        if (zzl != null) {
            return zzl.put(k, v);
        }
        int[] zzA = zzA();
        Object[] zzB = zzB();
        Object[] zzC = zzC();
        int i2 = this.zzg;
        int i3 = i2 + 1;
        int zzb = zzfsk.zzb(k);
        int zzv = zzv();
        int i4 = zzb & zzv;
        Object obj = this.zze;
        obj.getClass();
        int zzc = zzfsc.zzc(obj, i4);
        if (zzc != 0) {
            int i5 = ~zzv;
            int i6 = zzb & i5;
            int i7 = 0;
            while (true) {
                int i8 = zzc - 1;
                int i9 = zzA[i8];
                int i10 = i9 & i5;
                if (i10 != i6 || !zzfqc.zza(k, zzB[i8])) {
                    int i11 = i9 & zzv;
                    i7++;
                    if (i11 != 0) {
                        zzc = i11;
                    } else if (i7 >= 9) {
                        LinkedHashMap linkedHashMap = new LinkedHashMap(zzv() + 1, 1.0f);
                        int zze = zze();
                        while (zze >= 0) {
                            linkedHashMap.put(zzB()[zze], zzC()[zze]);
                            zze = zzf(zze);
                        }
                        this.zze = linkedHashMap;
                        this.zza = null;
                        this.zzb = null;
                        this.zzc = null;
                        zzo();
                        return (V) linkedHashMap.put(k, v);
                    } else if (i3 > zzv) {
                        zzv = zzx(zzv, zzfsc.zza(zzv), zzb, i2);
                    } else {
                        zzA[i8] = (i3 & zzv) | i10;
                    }
                } else {
                    V v2 = (V) zzC[i8];
                    zzC[i8] = v;
                    return v2;
                }
            }
        } else if (i3 > zzv) {
            zzv = zzx(zzv, zzfsc.zza(zzv), zzb, i2);
        } else {
            Object obj2 = this.zze;
            obj2.getClass();
            zzfsc.zze(obj2, i4, i3);
        }
        int length = zzA().length;
        if (i3 > length && (min = Math.min(1073741823, (Math.max(1, length >>> 1) + length) | 1)) != length) {
            this.zza = Arrays.copyOf(zzA(), min);
            this.zzb = Arrays.copyOf(zzB(), min);
            this.zzc = Arrays.copyOf(zzC(), min);
        }
        zzA()[i2] = (~zzv) & zzb;
        zzB()[i2] = k;
        zzC()[i2] = v;
        this.zzg = i3;
        zzo();
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    @CheckForNull
    public final V remove(@CheckForNull Object obj) {
        Map<K, V> zzl = zzl();
        if (zzl != null) {
            return zzl.remove(obj);
        }
        V v = (V) zzy(obj);
        if (v == zzd) {
            return null;
        }
        return v;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        Map<K, V> zzl = zzl();
        return zzl != null ? zzl.size() : this.zzg;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Collection<V> values() {
        Collection<V> collection = this.zzj;
        if (collection != null) {
            return collection;
        }
        zzfsa zzfsaVar = new zzfsa(this);
        this.zzj = zzfsaVar;
        return zzfsaVar;
    }

    public final int zze() {
        return isEmpty() ? -1 : 0;
    }

    public final int zzf(int i) {
        int i2 = i + 1;
        if (i2 < this.zzg) {
            return i2;
        }
        return -1;
    }

    @CheckForNull
    public final Map<K, V> zzl() {
        Object obj = this.zze;
        if (obj instanceof Map) {
            return (Map) obj;
        }
        return null;
    }

    public final void zzo() {
        this.zzf += 32;
    }

    public final void zzp(int i) {
        this.zzf = zzfva.zza(i, 1, 1073741823);
    }

    public final void zzq(int i, int i2) {
        Object obj = this.zze;
        obj.getClass();
        int[] zzA = zzA();
        Object[] zzB = zzB();
        Object[] zzC = zzC();
        int size = size() - 1;
        if (i < size) {
            Object obj2 = zzB[size];
            zzB[i] = obj2;
            zzC[i] = zzC[size];
            zzB[size] = null;
            zzC[size] = null;
            zzA[i] = zzA[size];
            zzA[size] = 0;
            int zzb = zzfsk.zzb(obj2) & i2;
            int zzc = zzfsc.zzc(obj, zzb);
            int i3 = size + 1;
            if (zzc != i3) {
                while (true) {
                    int i4 = zzc - 1;
                    int i5 = zzA[i4];
                    int i6 = i5 & i2;
                    if (i6 != i3) {
                        zzc = i6;
                    } else {
                        zzA[i4] = ((i + 1) & i2) | (i5 & (~i2));
                        return;
                    }
                }
            } else {
                zzfsc.zze(obj, zzb, i + 1);
            }
        } else {
            zzB[i] = null;
            zzC[i] = null;
            zzA[i] = 0;
        }
    }

    public final boolean zzr() {
        return this.zze == null;
    }

    public zzfsb(int i) {
        zzp(8);
    }
}
