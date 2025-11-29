package com.google.android.gms.internal.ads;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;
import javax.annotation.CheckForNull;

/* loaded from: classes6.dex */
public abstract class zzfss<E> extends zzfsn<E> implements List<E>, RandomAccess {
    public static final zzfuv<Object> zza = new zzfsq(zzfug.zza, 0);

    public static <E> zzfsp<E> zzi() {
        return new zzfsp<>(4);
    }

    public static <E> zzfss<E> zzj(Object[] objArr) {
        return zzk(objArr, objArr.length);
    }

    public static <E> zzfss<E> zzk(Object[] objArr, int i) {
        if (i == 0) {
            return (zzfss<E>) zzfug.zza;
        }
        return new zzfug(objArr, i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static <E> zzfss<E> zzl(Iterable<? extends E> iterable) {
        if (iterable != 0) {
            return zzm(iterable);
        }
        throw null;
    }

    public static <E> zzfss<E> zzm(Collection<? extends E> collection) {
        if (collection instanceof zzfsn) {
            zzfss<E> zzd = ((zzfsn) collection).zzd();
            if (!zzd.zzf()) {
                return zzd;
            }
            Object[] array = zzd.toArray();
            return zzk(array, array.length);
        }
        Object[] array2 = collection.toArray();
        int length = array2.length;
        zzfue.zzb(array2, length);
        return zzk(array2, length);
    }

    public static <E> zzfss<E> zzn(E[] eArr) {
        Object[] objArr = (Object[]) eArr.clone();
        int length = objArr.length;
        zzfue.zzb(objArr, length);
        return zzk(objArr, length);
    }

    public static <E> zzfss<E> zzo() {
        return (zzfss<E>) zzfug.zza;
    }

    public static <E> zzfss<E> zzp(E e) {
        Object[] objArr = {e};
        zzfue.zzb(objArr, 1);
        return zzk(objArr, 1);
    }

    public static <E> zzfss<E> zzq(E e, E e2) {
        Object[] objArr = {e, e2};
        zzfue.zzb(objArr, 2);
        return zzk(objArr, 2);
    }

    public static <E> zzfss<E> zzr(E e, E e2, E e3) {
        Object[] objArr = {"2011", "1009", "3010"};
        zzfue.zzb(objArr, 3);
        return zzk(objArr, 3);
    }

    public static <E> zzfss<E> zzs(E e, E e2, E e3, E e4, E e5) {
        Object[] objArr = {e, e2, e3, e4, e5};
        zzfue.zzb(objArr, 5);
        return zzk(objArr, 5);
    }

    public static <E> zzfss<E> zzt(E e, E e2, E e3, E e4, E e5, E e6) {
        Object[] objArr = {e, e2, e3, e4, e5, e6};
        zzfue.zzb(objArr, 6);
        return zzk(objArr, 6);
    }

    @Override // java.util.List
    @Deprecated
    public final void add(int i, E e) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List
    @Deprecated
    public final boolean addAll(int i, Collection<? extends E> collection) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.android.gms.internal.ads.zzfsn, java.util.AbstractCollection, java.util.Collection
    public final boolean contains(@CheckForNull Object obj) {
        return indexOf(obj) >= 0;
    }

    @Override // java.util.Collection, java.util.List
    public final boolean equals(@CheckForNull Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof List) {
            List list = (List) obj;
            int size = size();
            if (size == list.size()) {
                if (list instanceof RandomAccess) {
                    for (int i = 0; i < size; i++) {
                        if (zzfqc.zza(get(i), list.get(i))) {
                        }
                    }
                    return true;
                }
                Iterator<E> it = iterator();
                Iterator<E> it2 = list.iterator();
                while (true) {
                    if (it.hasNext()) {
                        if (it2.hasNext()) {
                            if (!zzfqc.zza(it.next(), it2.next())) {
                                break;
                            }
                        } else {
                            break;
                        }
                    } else if (!it2.hasNext()) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @Override // java.util.Collection, java.util.List
    public final int hashCode() {
        int size = size();
        int i = 1;
        for (int i2 = 0; i2 < size; i2++) {
            i = (i * 31) + get(i2).hashCode();
        }
        return i;
    }

    @Override // java.util.List
    public final int indexOf(@CheckForNull Object obj) {
        if (obj == null) {
            return -1;
        }
        int size = size();
        for (int i = 0; i < size; i++) {
            if (obj.equals(get(i))) {
                return i;
            }
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.ads.zzfsn, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final /* synthetic */ Iterator iterator() {
        return listIterator(0);
    }

    @Override // java.util.List
    public final int lastIndexOf(@CheckForNull Object obj) {
        if (obj == null) {
            return -1;
        }
        for (int size = size() - 1; size >= 0; size--) {
            if (obj.equals(get(size))) {
                return size;
            }
        }
        return -1;
    }

    @Override // java.util.List
    public final /* synthetic */ ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // java.util.List
    @Deprecated
    public final E remove(int i) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List
    @Deprecated
    public final E set(int i, E e) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.android.gms.internal.ads.zzfsn
    public int zza(Object[] objArr, int i) {
        int size = size();
        for (int i2 = 0; i2 < size; i2++) {
            objArr[i + i2] = get(i2);
        }
        return i + size;
    }

    @Override // com.google.android.gms.internal.ads.zzfsn
    @Deprecated
    public final zzfss<E> zzd() {
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zzfsn
    public final zzfuu<E> zze() {
        return listIterator(0);
    }

    /* renamed from: zzh */
    public zzfss<E> subList(int i, int i2) {
        zzfqg.zzf(i, i2, size());
        int i3 = i2 - i;
        if (i3 == size()) {
            return this;
        }
        if (i3 == 0) {
            return (zzfss<E>) zzfug.zza;
        }
        return new zzfsr(this, i, i3);
    }

    /* renamed from: zzu */
    public final zzfuv<E> listIterator(int i) {
        zzfqg.zzb(i, size(), "index");
        return isEmpty() ? (zzfuv<E>) zza : new zzfsq(this, i);
    }
}
