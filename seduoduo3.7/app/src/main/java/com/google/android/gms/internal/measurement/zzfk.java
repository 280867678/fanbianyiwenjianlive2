package com.google.android.gms.internal.measurement;

import com.tencent.smtt.export.external.interfaces.ISelectionInterface;
import java.util.Map;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.5.0 */
/* loaded from: classes.dex */
public final class zzfk<K, V> extends zzfb<K, V> {

    /* renamed from: e */
    public static final zzfb<Object, Object> f20470e = new zzfk(null, new Object[0], 0);

    /* renamed from: f */
    public final transient Object f20471f;

    /* renamed from: g */
    public final transient Object[] f20472g;

    /* renamed from: h */
    public final transient int f20473h;

    public zzfk(Object obj, Object[] objArr, int i) {
        this.f20471f = obj;
        this.f20472g = objArr;
        this.f20473h = i;
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0057, code lost:
        r2[r6] = (byte) r3;
        r1 = r1 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0095, code lost:
        r2[r6] = (short) r3;
        r1 = r1 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00ca, code lost:
        r2[r7] = r3;
        r1 = r1 + 1;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v4, types: [int[]] */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static <K, V> com.google.android.gms.internal.measurement.zzfk<K, V> m23836a(int r10, java.lang.Object[] r11) {
        /*
            Method dump skipped, instructions count: 229
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.zzfk.m23836a(int, java.lang.Object[]):com.google.android.gms.internal.measurement.zzfk");
    }

    @Override // com.google.android.gms.internal.measurement.zzfb
    /* renamed from: b */
    public final zzff<Map.Entry<K, V>> mo23834b() {
        return new zzfn(this, this.f20472g, 0, this.f20473h);
    }

    @Override // com.google.android.gms.internal.measurement.zzfb
    /* renamed from: c */
    public final zzff<K> mo23833c() {
        return new zzfp(this, new zzfo(this.f20472g, 0, this.f20473h));
    }

    @Override // com.google.android.gms.internal.measurement.zzfb
    /* renamed from: d */
    public final zzex<V> mo23832d() {
        return new zzfo(this.f20472g, 1, this.f20473h);
    }

    @Override // com.google.android.gms.internal.measurement.zzfb, java.util.Map
    public final V get(Object obj) {
        Object obj2 = this.f20471f;
        Object[] objArr = this.f20472g;
        int i = this.f20473h;
        if (obj == null) {
            return null;
        }
        if (i == 1) {
            if (objArr[0].equals(obj)) {
                return (V) objArr[1];
            }
            return null;
        } else if (obj2 == null) {
            return null;
        } else {
            if (obj2 instanceof byte[]) {
                byte[] bArr = (byte[]) obj2;
                int length = bArr.length - 1;
                int a = zzeu.m23850a(obj.hashCode());
                while (true) {
                    int i2 = a & length;
                    int i3 = bArr[i2] & 255;
                    if (i3 == 255) {
                        return null;
                    }
                    if (objArr[i3].equals(obj)) {
                        return (V) objArr[i3 ^ 1];
                    }
                    a = i2 + 1;
                }
            } else if (obj2 instanceof short[]) {
                short[] sArr = (short[]) obj2;
                int length2 = sArr.length - 1;
                int a2 = zzeu.m23850a(obj.hashCode());
                while (true) {
                    int i4 = a2 & length2;
                    int i5 = sArr[i4] & ISelectionInterface.HELD_NOTHING;
                    if (i5 == 65535) {
                        return null;
                    }
                    if (objArr[i5].equals(obj)) {
                        return (V) objArr[i5 ^ 1];
                    }
                    a2 = i4 + 1;
                }
            } else {
                int[] iArr = (int[]) obj2;
                int length3 = iArr.length - 1;
                int a3 = zzeu.m23850a(obj.hashCode());
                while (true) {
                    int i6 = a3 & length3;
                    int i7 = iArr[i6];
                    if (i7 == -1) {
                        return null;
                    }
                    if (objArr[i7].equals(obj)) {
                        return (V) objArr[i7 ^ 1];
                    }
                    a3 = i6 + 1;
                }
            }
        }
    }

    @Override // java.util.Map
    public final int size() {
        return this.f20473h;
    }

    /* renamed from: a */
    public static IllegalArgumentException m23835a(Object obj, Object obj2, Object[] objArr, int i) {
        String valueOf = String.valueOf(obj);
        String valueOf2 = String.valueOf(obj2);
        String valueOf3 = String.valueOf(objArr[i]);
        String valueOf4 = String.valueOf(objArr[i ^ 1]);
        StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 39 + String.valueOf(valueOf2).length() + String.valueOf(valueOf3).length() + String.valueOf(valueOf4).length());
        sb.append("Multiple entries with same key: ");
        sb.append(valueOf);
        sb.append("=");
        sb.append(valueOf2);
        sb.append(" and ");
        sb.append(valueOf3);
        sb.append("=");
        sb.append(valueOf4);
        return new IllegalArgumentException(sb.toString());
    }
}
