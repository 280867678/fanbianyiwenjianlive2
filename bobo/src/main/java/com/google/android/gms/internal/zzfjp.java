package com.google.android.gms.internal;

import java.io.IOException;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* access modifiers changed from: package-private */
public final class zzfjp implements Cloneable {
    private Object value;
    private zzfjn<?, ?> zzpni;
    private List<zzfju> zzpnj = new ArrayList();

    zzfjp() {
    }

    private final byte[] toByteArray() throws IOException {
        byte[] bArr = new byte[zzq()];
        zza(zzfjk.zzbf(bArr));
        return bArr;
    }

    /* access modifiers changed from: private */
    /* renamed from: zzdah */
    public zzfjp clone() {
        Object clone;
        zzfjp zzfjp = new zzfjp();
        try {
            zzfjp.zzpni = this.zzpni;
            if (this.zzpnj == null) {
                zzfjp.zzpnj = null;
            } else {
                zzfjp.zzpnj.addAll(this.zzpnj);
            }
            if (this.value != null) {
                if (this.value instanceof zzfjs) {
                    clone = (zzfjs) ((zzfjs) this.value).clone();
                } else if (this.value instanceof byte[]) {
                    clone = ((byte[]) this.value).clone();
                } else {
                    int i = 0;
                    if (this.value instanceof byte[][]) {
                        byte[][] bArr = (byte[][]) this.value;
                        byte[][] bArr2 = new byte[bArr.length][];
                        zzfjp.value = bArr2;
                        while (i < bArr.length) {
                            bArr2[i] = (byte[]) bArr[i].clone();
                            i++;
                        }
                    } else if (this.value instanceof boolean[]) {
                        clone = ((boolean[]) this.value).clone();
                    } else if (this.value instanceof int[]) {
                        clone = ((int[]) this.value).clone();
                    } else if (this.value instanceof long[]) {
                        clone = ((long[]) this.value).clone();
                    } else if (this.value instanceof float[]) {
                        clone = ((float[]) this.value).clone();
                    } else if (this.value instanceof double[]) {
                        clone = ((double[]) this.value).clone();
                    } else if (this.value instanceof zzfjs[]) {
                        zzfjs[] zzfjsArr = (zzfjs[]) this.value;
                        zzfjs[] zzfjsArr2 = new zzfjs[zzfjsArr.length];
                        zzfjp.value = zzfjsArr2;
                        while (i < zzfjsArr.length) {
                            zzfjsArr2[i] = (zzfjs) zzfjsArr[i].clone();
                            i++;
                        }
                    }
                }
                zzfjp.value = clone;
            }
            return zzfjp;
        } catch (CloneNotSupportedException e) {
            throw new AssertionError(e);
        }
    }

    public final boolean equals(Object obj) {
        List<zzfju> list;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zzfjp)) {
            return false;
        }
        zzfjp zzfjp = (zzfjp) obj;
        if (this.value == null || zzfjp.value == null) {
            List<zzfju> list2 = this.zzpnj;
            if (list2 != null && (list = zzfjp.zzpnj) != null) {
                return list2.equals(list);
            }
            try {
                return Arrays.equals(toByteArray(), zzfjp.toByteArray());
            } catch (IOException e) {
                throw new IllegalStateException(e);
            }
        } else {
            zzfjn<?, ?> zzfjn = this.zzpni;
            if (zzfjn != zzfjp.zzpni) {
                return false;
            }
            if (!zzfjn.zznfk.isArray()) {
                return this.value.equals(zzfjp.value);
            }
            Object obj2 = this.value;
            return obj2 instanceof byte[] ? Arrays.equals((byte[]) obj2, (byte[]) zzfjp.value) : obj2 instanceof int[] ? Arrays.equals((int[]) obj2, (int[]) zzfjp.value) : obj2 instanceof long[] ? Arrays.equals((long[]) obj2, (long[]) zzfjp.value) : obj2 instanceof float[] ? Arrays.equals((float[]) obj2, (float[]) zzfjp.value) : obj2 instanceof double[] ? Arrays.equals((double[]) obj2, (double[]) zzfjp.value) : obj2 instanceof boolean[] ? Arrays.equals((boolean[]) obj2, (boolean[]) zzfjp.value) : Arrays.deepEquals((Object[]) obj2, (Object[]) zzfjp.value);
        }
    }

    public final int hashCode() {
        try {
            return Arrays.hashCode(toByteArray()) + 527;
        } catch (IOException e) {
            throw new IllegalStateException(e);
        }
    }

    /* access modifiers changed from: package-private */
    public final void zza(zzfjk zzfjk) throws IOException {
        Object obj = this.value;
        if (obj != null) {
            zzfjn<?, ?> zzfjn = this.zzpni;
            if (zzfjn.zzpnd) {
                int length = Array.getLength(obj);
                for (int i = 0; i < length; i++) {
                    Object obj2 = Array.get(obj, i);
                    if (obj2 != null) {
                        zzfjn.zza(obj2, zzfjk);
                    }
                }
                return;
            }
            zzfjn.zza(obj, zzfjk);
            return;
        }
        for (zzfju zzfju : this.zzpnj) {
            zzfjk.zzmi(zzfju.tag);
            zzfjk.zzbh(zzfju.zzjng);
        }
    }

    /* access modifiers changed from: package-private */
    public final void zza(zzfju zzfju) {
        this.zzpnj.add(zzfju);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: com.google.android.gms.internal.zzfjn<?, T> */
    /* JADX WARN: Multi-variable type inference failed */
    /* access modifiers changed from: package-private */
    public final <T> T zzb(zzfjn<?, T> zzfjn) {
        if (this.value == null) {
            this.zzpni = zzfjn;
            this.value = zzfjn.zzbq(this.zzpnj);
            this.zzpnj = null;
        } else if (!this.zzpni.equals(zzfjn)) {
            throw new IllegalStateException("Tried to getExtension with a different Extension.");
        }
        return (T) this.value;
    }

    /* access modifiers changed from: package-private */
    public final int zzq() {
        Object obj = this.value;
        if (obj != null) {
            zzfjn<?, ?> zzfjn = this.zzpni;
            if (!zzfjn.zzpnd) {
                return zzfjn.zzcs(obj);
            }
            int length = Array.getLength(obj);
            int i = 0;
            for (int i2 = 0; i2 < length; i2++) {
                if (Array.get(obj, i2) != null) {
                    i += zzfjn.zzcs(Array.get(obj, i2));
                }
            }
            return i;
        }
        int i3 = 0;
        for (zzfju zzfju : this.zzpnj) {
            i3 += zzfjk.zzlp(zzfju.tag) + 0 + zzfju.zzjng.length;
        }
        return i3;
    }
}
