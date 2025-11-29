package com.google.android.gms.internal.measurement;

import com.google.android.gms.internal.measurement.x3;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-base@@17.2.0 */
/* loaded from: classes.dex */
public final class w3<T extends x3<T>> {

    /* renamed from: d  reason: collision with root package name */
    private static final w3 f6356d = new w3(true);

    /* renamed from: a  reason: collision with root package name */
    final g6<T, Object> f6357a;

    /* renamed from: b  reason: collision with root package name */
    private boolean f6358b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f6359c;

    private w3() {
        this.f6357a = g6.b(16);
    }

    public static <T extends x3<T>> w3<T> g() {
        return f6356d;
    }

    public final void a() {
        if (!this.f6358b) {
            this.f6357a.a();
            this.f6358b = true;
        }
    }

    public final boolean b() {
        return this.f6358b;
    }

    public final Iterator<Map.Entry<T, Object>> c() {
        if (this.f6359c) {
            return new r4(this.f6357a.entrySet().iterator());
        }
        return this.f6357a.entrySet().iterator();
    }

    public final /* synthetic */ Object clone() throws CloneNotSupportedException {
        w3 w3Var = new w3();
        for (int i = 0; i < this.f6357a.c(); i++) {
            Map.Entry<T, Object> a2 = this.f6357a.a(i);
            w3Var.b((w3) a2.getKey(), a2.getValue());
        }
        for (Map.Entry<T, Object> entry : this.f6357a.d()) {
            w3Var.b((w3) entry.getKey(), entry.getValue());
        }
        w3Var.f6359c = this.f6359c;
        return w3Var;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final Iterator<Map.Entry<T, Object>> d() {
        if (this.f6359c) {
            return new r4(this.f6357a.e().iterator());
        }
        return this.f6357a.e().iterator();
    }

    public final boolean e() {
        for (int i = 0; i < this.f6357a.c(); i++) {
            if (!a((Map.Entry) this.f6357a.a(i))) {
                return false;
            }
        }
        for (Map.Entry<T, Object> entry : this.f6357a.d()) {
            if (!a((Map.Entry) entry)) {
                return false;
            }
        }
        return true;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w3)) {
            return false;
        }
        return this.f6357a.equals(((w3) obj).f6357a);
    }

    public final int f() {
        int i = 0;
        for (int i2 = 0; i2 < this.f6357a.c(); i2++) {
            i += c(this.f6357a.a(i2));
        }
        for (Map.Entry<T, Object> entry : this.f6357a.d()) {
            i += c(entry);
        }
        return i;
    }

    public final int hashCode() {
        return this.f6357a.hashCode();
    }

    private final void b(T t, Object obj) {
        if (!t.d()) {
            a(t.zzb(), obj);
        } else if (obj instanceof List) {
            ArrayList arrayList = new ArrayList();
            arrayList.addAll((List) obj);
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj2 = arrayList.get(i);
                i++;
                a(t.zzb(), obj2);
            }
            obj = arrayList;
        } else {
            throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
        }
        if (obj instanceof n4) {
            this.f6359c = true;
        }
        this.f6357a.a((g6<T, Object>) t, (T) obj);
    }

    private w3(boolean z) {
        this(g6.b(0));
        a();
    }

    private final Object a(T t) {
        Object obj = this.f6357a.get(t);
        if (!(obj instanceof n4)) {
            return obj;
        }
        n4 n4Var = (n4) obj;
        return n4.c();
    }

    private static int c(Map.Entry<T, Object> entry) {
        T key = entry.getKey();
        Object value = entry.getValue();
        if (key.c() != zzip.MESSAGE || key.d() || key.e()) {
            return a((x3<?>) key, value);
        }
        if (value instanceof n4) {
            return zzen.b(entry.getKey().zza(), (n4) value);
        }
        return zzen.b(entry.getKey().zza(), (l5) value);
    }

    private w3(g6<T, Object> g6Var) {
        this.f6357a = g6Var;
        a();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0025, code lost:
        if ((r3 instanceof com.google.android.gms.internal.measurement.i4) == false) goto L_0x0014;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x002e, code lost:
        if ((r3 instanceof byte[]) == false) goto L_0x0014;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x001c, code lost:
        if ((r3 instanceof com.google.android.gms.internal.measurement.n4) == false) goto L_0x0014;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void a(com.google.android.gms.internal.measurement.zzim r2, java.lang.Object r3) {
        /*
            com.google.android.gms.internal.measurement.f4.a(r3)
            int[] r0 = com.google.android.gms.internal.measurement.v3.f6341a
            com.google.android.gms.internal.measurement.zzip r2 = r2.zza()
            int r2 = r2.ordinal()
            r2 = r0[r2]
            r0 = 1
            r1 = 0
            switch(r2) {
                case 1: goto L_0x0040;
                case 2: goto L_0x003d;
                case 3: goto L_0x003a;
                case 4: goto L_0x0037;
                case 5: goto L_0x0034;
                case 6: goto L_0x0031;
                case 7: goto L_0x0028;
                case 8: goto L_0x001f;
                case 9: goto L_0x0016;
                default: goto L_0x0014;
            }
        L_0x0014:
            r0 = 0
            goto L_0x0042
        L_0x0016:
            boolean r2 = r3 instanceof com.google.android.gms.internal.measurement.l5
            if (r2 != 0) goto L_0x0042
            boolean r2 = r3 instanceof com.google.android.gms.internal.measurement.n4
            if (r2 == 0) goto L_0x0014
            goto L_0x0042
        L_0x001f:
            boolean r2 = r3 instanceof java.lang.Integer
            if (r2 != 0) goto L_0x0042
            boolean r2 = r3 instanceof com.google.android.gms.internal.measurement.i4
            if (r2 == 0) goto L_0x0014
            goto L_0x0042
        L_0x0028:
            boolean r2 = r3 instanceof com.google.android.gms.internal.measurement.zzdu
            if (r2 != 0) goto L_0x0042
            boolean r2 = r3 instanceof byte[]
            if (r2 == 0) goto L_0x0014
            goto L_0x0042
        L_0x0031:
            boolean r0 = r3 instanceof java.lang.String
            goto L_0x0042
        L_0x0034:
            boolean r0 = r3 instanceof java.lang.Boolean
            goto L_0x0042
        L_0x0037:
            boolean r0 = r3 instanceof java.lang.Double
            goto L_0x0042
        L_0x003a:
            boolean r0 = r3 instanceof java.lang.Float
            goto L_0x0042
        L_0x003d:
            boolean r0 = r3 instanceof java.lang.Long
            goto L_0x0042
        L_0x0040:
            boolean r0 = r3 instanceof java.lang.Integer
        L_0x0042:
            if (r0 == 0) goto L_0x0045
            return
        L_0x0045:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r3 = "Wrong object type used with protocol message reflection."
            r2.<init>(r3)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.w3.a(com.google.android.gms.internal.measurement.zzim, java.lang.Object):void");
    }

    private final void b(Map.Entry<T, Object> entry) {
        l5 l5Var;
        T key = entry.getKey();
        Object value = entry.getValue();
        if (value instanceof n4) {
            n4 n4Var = (n4) value;
            value = n4.c();
        }
        if (key.d()) {
            Object a2 = a((w3<T>) key);
            if (a2 == null) {
                a2 = new ArrayList();
            }
            for (Object obj : (List) value) {
                ((List) a2).add(a(obj));
            }
            this.f6357a.a((g6<T, Object>) key, (T) a2);
        } else if (key.c() == zzip.MESSAGE) {
            Object a3 = a((w3<T>) key);
            if (a3 == null) {
                this.f6357a.a((g6<T, Object>) key, (T) a(value));
                return;
            }
            if (a3 instanceof q5) {
                l5Var = key.a((q5) a3, (q5) value);
            } else {
                l5Var = key.a(((l5) a3).c(), (l5) value).u();
            }
            this.f6357a.a((g6<T, Object>) key, (T) l5Var);
        } else {
            this.f6357a.a((g6<T, Object>) key, (T) a(value));
        }
    }

    private static <T extends x3<T>> boolean a(Map.Entry<T, Object> entry) {
        T key = entry.getKey();
        if (key.c() == zzip.MESSAGE) {
            if (key.d()) {
                for (l5 l5Var : (List) entry.getValue()) {
                    if (!l5Var.a()) {
                        return false;
                    }
                }
            } else {
                Object value = entry.getValue();
                if (value instanceof l5) {
                    if (!((l5) value).a()) {
                        return false;
                    }
                } else if (value instanceof n4) {
                    return true;
                } else {
                    throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
                }
            }
        }
        return true;
    }

    public final void a(w3<T> w3Var) {
        for (int i = 0; i < w3Var.f6357a.c(); i++) {
            b(w3Var.f6357a.a(i));
        }
        for (Map.Entry<T, Object> entry : w3Var.f6357a.d()) {
            b(entry);
        }
    }

    private static Object a(Object obj) {
        if (obj instanceof q5) {
            return ((q5) obj).zza();
        }
        if (!(obj instanceof byte[])) {
            return obj;
        }
        byte[] bArr = (byte[]) obj;
        byte[] bArr2 = new byte[bArr.length];
        System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
        return bArr2;
    }

    private static int b(zzim zzimVar, Object obj) {
        switch (v3.f6342b[zzimVar.ordinal()]) {
            case 1:
                return zzen.b(((Double) obj).doubleValue());
            case 2:
                return zzen.b(((Float) obj).floatValue());
            case 3:
                return zzen.d(((Long) obj).longValue());
            case 4:
                return zzen.e(((Long) obj).longValue());
            case 5:
                return zzen.f(((Integer) obj).intValue());
            case 6:
                return zzen.g(((Long) obj).longValue());
            case 7:
                return zzen.i(((Integer) obj).intValue());
            case 8:
                return zzen.b(((Boolean) obj).booleanValue());
            case 9:
                return zzen.c((l5) obj);
            case 10:
                if (obj instanceof n4) {
                    return zzen.a((n4) obj);
                }
                return zzen.b((l5) obj);
            case 11:
                if (obj instanceof zzdu) {
                    return zzen.b((zzdu) obj);
                }
                return zzen.b((String) obj);
            case 12:
                if (obj instanceof zzdu) {
                    return zzen.b((zzdu) obj);
                }
                return zzen.b((byte[]) obj);
            case 13:
                return zzen.g(((Integer) obj).intValue());
            case 14:
                return zzen.j(((Integer) obj).intValue());
            case 15:
                return zzen.h(((Long) obj).longValue());
            case 16:
                return zzen.h(((Integer) obj).intValue());
            case 17:
                return zzen.f(((Long) obj).longValue());
            case 18:
                if (obj instanceof i4) {
                    return zzen.k(((i4) obj).zza());
                }
                return zzen.k(((Integer) obj).intValue());
            default:
                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void a(zzen zzenVar, zzim zzimVar, int i, Object obj) throws IOException {
        if (zzimVar == zzim.GROUP) {
            l5 l5Var = (l5) obj;
            f4.a(l5Var);
            zzenVar.a(i, 3);
            l5Var.a(zzenVar);
            zzenVar.a(i, 4);
            return;
        }
        zzenVar.a(i, zzimVar.zzb());
        switch (v3.f6342b[zzimVar.ordinal()]) {
            case 1:
                zzenVar.a(((Double) obj).doubleValue());
                return;
            case 2:
                zzenVar.a(((Float) obj).floatValue());
                return;
            case 3:
                zzenVar.a(((Long) obj).longValue());
                return;
            case 4:
                zzenVar.a(((Long) obj).longValue());
                return;
            case 5:
                zzenVar.a(((Integer) obj).intValue());
                return;
            case 6:
                zzenVar.c(((Long) obj).longValue());
                return;
            case 7:
                zzenVar.d(((Integer) obj).intValue());
                return;
            case 8:
                zzenVar.a(((Boolean) obj).booleanValue());
                return;
            case 9:
                ((l5) obj).a(zzenVar);
                return;
            case 10:
                zzenVar.a((l5) obj);
                return;
            case 11:
                if (obj instanceof zzdu) {
                    zzenVar.a((zzdu) obj);
                    return;
                } else {
                    zzenVar.a((String) obj);
                    return;
                }
            case 12:
                if (obj instanceof zzdu) {
                    zzenVar.a((zzdu) obj);
                    return;
                }
                byte[] bArr = (byte[]) obj;
                zzenVar.b(bArr, 0, bArr.length);
                return;
            case 13:
                zzenVar.b(((Integer) obj).intValue());
                return;
            case 14:
                zzenVar.d(((Integer) obj).intValue());
                return;
            case 15:
                zzenVar.c(((Long) obj).longValue());
                return;
            case 16:
                zzenVar.c(((Integer) obj).intValue());
                return;
            case 17:
                zzenVar.b(((Long) obj).longValue());
                return;
            case 18:
                if (obj instanceof i4) {
                    zzenVar.a(((i4) obj).zza());
                    return;
                } else {
                    zzenVar.a(((Integer) obj).intValue());
                    return;
                }
            default:
                return;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int a(zzim zzimVar, int i, Object obj) {
        int e = zzen.e(i);
        if (zzimVar == zzim.GROUP) {
            f4.a((l5) obj);
            e <<= 1;
        }
        return e + b(zzimVar, obj);
    }

    public static int a(x3<?> x3Var, Object obj) {
        zzim zzb = x3Var.zzb();
        int zza = x3Var.zza();
        if (!x3Var.d()) {
            return a(zzb, zza, obj);
        }
        int i = 0;
        if (x3Var.e()) {
            for (Object obj2 : (List) obj) {
                i += b(zzb, obj2);
            }
            return zzen.e(zza) + i + zzen.l(i);
        }
        for (Object obj3 : (List) obj) {
            i += a(zzb, zza, obj3);
        }
        return i;
    }
}
