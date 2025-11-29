package com.google.android.gms.internal;

import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

final class zzffy extends zzfeo<Integer> implements zzfgc, zzfhl, RandomAccess {
    private static final zzffy zzphs;
    private int size;
    private int[] zzpht;

    static {
        zzffy zzffy = new zzffy();
        zzphs = zzffy;
        zzffy.zzbiy();
    }

    zzffy() {
        this(new int[10], 0);
    }

    private zzffy(int[] iArr, int i) {
        this.zzpht = iArr;
        this.size = i;
    }

    private final void zzai(int i, int i2) {
        int i3;
        zzcvj();
        if (i < 0 || i > (i3 = this.size)) {
            throw new IndexOutOfBoundsException(zzlx(i));
        }
        int[] iArr = this.zzpht;
        if (i3 < iArr.length) {
            System.arraycopy(iArr, i, iArr, i + 1, i3 - i);
        } else {
            int[] iArr2 = new int[(((i3 * 3) / 2) + 1)];
            System.arraycopy(iArr, 0, iArr2, 0, i);
            System.arraycopy(this.zzpht, i, iArr2, i + 1, this.size - i);
            this.zzpht = iArr2;
        }
        this.zzpht[i] = i2;
        this.size++;
        this.modCount++;
    }

    public static zzffy zzcxz() {
        return zzphs;
    }

    private final void zzlw(int i) {
        if (i < 0 || i >= this.size) {
            throw new IndexOutOfBoundsException(zzlx(i));
        }
    }

    private final String zzlx(int i) {
        int i2 = this.size;
        StringBuilder sb = new StringBuilder(35);
        sb.append("Index:");
        sb.append(i);
        sb.append(", Size:");
        sb.append(i2);
        return sb.toString();
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [int, java.lang.Object] */
    @Override // java.util.List, java.util.AbstractList, com.google.android.gms.internal.zzfeo
    public final /* synthetic */ void add(int i, Integer num) {
        zzai(i, num.intValue());
    }

    @Override // java.util.AbstractCollection, java.util.List, java.util.Collection, com.google.android.gms.internal.zzfeo
    public final boolean addAll(Collection<? extends Integer> collection) {
        zzcvj();
        zzffz.checkNotNull(collection);
        if (!(collection instanceof zzffy)) {
            return super.addAll(collection);
        }
        zzffy zzffy = (zzffy) collection;
        int i = zzffy.size;
        if (i == 0) {
            return false;
        }
        int i2 = this.size;
        if (Integer.MAX_VALUE - i2 >= i) {
            int i3 = i2 + i;
            int[] iArr = this.zzpht;
            if (i3 > iArr.length) {
                this.zzpht = Arrays.copyOf(iArr, i3);
            }
            System.arraycopy(zzffy.zzpht, 0, this.zzpht, this.size, zzffy.size);
            this.size = i3;
            this.modCount++;
            return true;
        }
        throw new OutOfMemoryError();
    }

    @Override // com.google.android.gms.internal.zzfeo
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzffy)) {
            return super.equals(obj);
        }
        zzffy zzffy = (zzffy) obj;
        if (this.size != zzffy.size) {
            return false;
        }
        int[] iArr = zzffy.zzpht;
        for (int i = 0; i < this.size; i++) {
            if (this.zzpht[i] != iArr[i]) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.List, java.util.AbstractList
    public final /* synthetic */ Object get(int i) {
        return Integer.valueOf(getInt(i));
    }

    @Override // com.google.android.gms.internal.zzfgc
    public final int getInt(int i) {
        zzlw(i);
        return this.zzpht[i];
    }

    @Override // com.google.android.gms.internal.zzfeo
    public final int hashCode() {
        int i = 1;
        for (int i2 = 0; i2 < this.size; i2++) {
            i = (i * 31) + this.zzpht[i2];
        }
        return i;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    @Override // java.util.List, java.util.AbstractList, com.google.android.gms.internal.zzfeo
    public final /* synthetic */ Integer remove(int i) {
        zzcvj();
        zzlw(i);
        int[] iArr = this.zzpht;
        int i2 = iArr[i];
        System.arraycopy(iArr, i + 1, iArr, i, this.size - i);
        this.size--;
        this.modCount++;
        return Integer.valueOf(i2);
    }

    @Override // java.util.List, com.google.android.gms.internal.zzfeo
    public final boolean remove(Object obj) {
        zzcvj();
        for (int i = 0; i < this.size; i++) {
            if (obj.equals(Integer.valueOf(this.zzpht[i]))) {
                int[] iArr = this.zzpht;
                System.arraycopy(iArr, i + 1, iArr, i, this.size - i);
                this.size--;
                this.modCount++;
                return true;
            }
        }
        return false;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [int, java.lang.Object] */
    @Override // java.util.List, java.util.AbstractList, com.google.android.gms.internal.zzfeo
    public final /* synthetic */ Integer set(int i, Integer num) {
        int intValue = num.intValue();
        zzcvj();
        zzlw(i);
        int[] iArr = this.zzpht;
        int i2 = iArr[i];
        iArr[i] = intValue;
        return Integer.valueOf(i2);
    }

    public final int size() {
        return this.size;
    }

    @Override // com.google.android.gms.internal.zzfgc
    /* renamed from: zzlu */
    public final zzfgc zzly(int i) {
        if (i >= this.size) {
            return new zzffy(Arrays.copyOf(this.zzpht, i), this.size);
        }
        throw new IllegalArgumentException();
    }

    @Override // com.google.android.gms.internal.zzfgc
    public final void zzlv(int i) {
        zzai(this.size, i);
    }
}
