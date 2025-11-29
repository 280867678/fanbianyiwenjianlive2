package com.google.android.gms.internal.measurement;

import com.google.android.gms.internal.measurement.zzhq;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: com.google.android.gms:play-services-measurement-base@@17.5.0 */
/* loaded from: classes.dex */
public final class zzho<T extends zzhq<T>> {

    /* renamed from: a */
    public static final zzho f20569a = new zzho(true);

    /* renamed from: b */
    public final zzka<T, Object> f20570b;

    /* renamed from: c */
    public boolean f20571c;

    /* renamed from: d */
    public boolean f20572d;

    public zzho() {
        this.f20570b = zzka.m23288a(16);
    }

    /* renamed from: a */
    public static <T extends zzhq<T>> zzho<T> m23608a() {
        return f20569a;
    }

    /* renamed from: b */
    public final void m23599b() {
        if (!this.f20571c) {
            this.f20570b.mo23289a();
            this.f20571c = true;
        }
    }

    /* renamed from: c */
    public final boolean m23595c() {
        return this.f20571c;
    }

    public final /* synthetic */ Object clone() throws CloneNotSupportedException {
        zzho zzhoVar = new zzho();
        for (int i = 0; i < this.f20570b.m23280c(); i++) {
            Map.Entry<T, Object> b = this.f20570b.m23282b(i);
            zzhoVar.m23598b((zzho) b.getKey(), b.getValue());
        }
        for (Map.Entry<T, Object> entry : this.f20570b.m23277d()) {
            zzhoVar.m23598b((zzho) entry.getKey(), entry.getValue());
        }
        zzhoVar.f20572d = this.f20572d;
        return zzhoVar;
    }

    /* renamed from: d */
    public final Iterator<Map.Entry<T, Object>> m23593d() {
        if (this.f20572d) {
            return new zzim(this.f20570b.entrySet().iterator());
        }
        return this.f20570b.entrySet().iterator();
    }

    /* renamed from: e */
    public final Iterator<Map.Entry<T, Object>> m23592e() {
        if (this.f20572d) {
            return new zzim(this.f20570b.m23275e().iterator());
        }
        return this.f20570b.m23275e().iterator();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzho)) {
            return false;
        }
        return this.f20570b.equals(((zzho) obj).f20570b);
    }

    /* renamed from: f */
    public final boolean m23591f() {
        for (int i = 0; i < this.f20570b.m23280c(); i++) {
            if (!m23600a((Map.Entry) this.f20570b.m23282b(i))) {
                return false;
            }
        }
        for (Map.Entry<T, Object> entry : this.f20570b.m23277d()) {
            if (!m23600a((Map.Entry) entry)) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: g */
    public final int m23590g() {
        int i = 0;
        for (int i2 = 0; i2 < this.f20570b.m23280c(); i2++) {
            i += m23594c(this.f20570b.m23282b(i2));
        }
        for (Map.Entry<T, Object> entry : this.f20570b.m23277d()) {
            i += m23594c(entry);
        }
        return i;
    }

    public final int hashCode() {
        return this.f20570b.hashCode();
    }

    /* renamed from: c */
    public static int m23594c(Map.Entry<T, Object> entry) {
        T key = entry.getKey();
        Object value = entry.getValue();
        if (key.mo23552m() != zzlh.MESSAGE || key.mo23551n() || key.mo23550o()) {
            return m23604a((zzhq<?>) key, value);
        }
        if (value instanceof zzih) {
            return zzhf.m23697b(entry.getKey().mo23554b(), (zzih) value);
        }
        return zzhf.m23696b(entry.getKey().mo23554b(), (zzjg) value);
    }

    /* renamed from: a */
    public final Object m23605a(T t) {
        Object obj = this.f20570b.get(t);
        if (!(obj instanceof zzih)) {
            return obj;
        }
        zzih zzihVar = (zzih) obj;
        zzih.m23517c();
        throw null;
    }

    public zzho(boolean z) {
        this(zzka.m23288a(0));
        m23599b();
    }

    /* renamed from: b */
    public final void m23598b(T t, Object obj) {
        if (!t.mo23551n()) {
            m23602a(t.mo23553l(), obj);
        } else if (obj instanceof List) {
            ArrayList arrayList = new ArrayList();
            arrayList.addAll((List) obj);
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj2 = arrayList.get(i);
                i++;
                m23602a(t.mo23553l(), obj2);
            }
            obj = arrayList;
        } else {
            throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
        }
        if (obj instanceof zzih) {
            this.f20572d = true;
        }
        this.f20570b.m23284a((zzka<T, Object>) t, (T) obj);
    }

    public zzho(zzka<T, Object> zzkaVar) {
        this.f20570b = zzkaVar;
        m23599b();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0025, code lost:
        if ((r3 instanceof com.google.android.gms.internal.measurement.zzia) == false) goto L4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x002e, code lost:
        if ((r3 instanceof byte[]) == false) goto L4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x001c, code lost:
        if ((r3 instanceof com.google.android.gms.internal.measurement.zzih) == false) goto L4;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void m23602a(com.google.android.gms.internal.measurement.zzle r2, java.lang.Object r3) {
        /*
            com.google.android.gms.internal.measurement.zzhx.m23543a(r3)
            int[] r0 = com.google.android.gms.internal.measurement.zzhn.f20567a
            com.google.android.gms.internal.measurement.zzlh r2 = r2.m23139b()
            int r2 = r2.ordinal()
            r2 = r0[r2]
            r0 = 1
            r1 = 0
            switch(r2) {
                case 1: goto L40;
                case 2: goto L3d;
                case 3: goto L3a;
                case 4: goto L37;
                case 5: goto L34;
                case 6: goto L31;
                case 7: goto L28;
                case 8: goto L1f;
                case 9: goto L16;
                default: goto L14;
            }
        L14:
            r0 = 0
            goto L42
        L16:
            boolean r2 = r3 instanceof com.google.android.gms.internal.measurement.zzjg
            if (r2 != 0) goto L42
            boolean r2 = r3 instanceof com.google.android.gms.internal.measurement.zzih
            if (r2 == 0) goto L14
            goto L42
        L1f:
            boolean r2 = r3 instanceof java.lang.Integer
            if (r2 != 0) goto L42
            boolean r2 = r3 instanceof com.google.android.gms.internal.measurement.zzia
            if (r2 == 0) goto L14
            goto L42
        L28:
            boolean r2 = r3 instanceof com.google.android.gms.internal.measurement.zzgm
            if (r2 != 0) goto L42
            boolean r2 = r3 instanceof byte[]
            if (r2 == 0) goto L14
            goto L42
        L31:
            boolean r0 = r3 instanceof java.lang.String
            goto L42
        L34:
            boolean r0 = r3 instanceof java.lang.Boolean
            goto L42
        L37:
            boolean r0 = r3 instanceof java.lang.Double
            goto L42
        L3a:
            boolean r0 = r3 instanceof java.lang.Float
            goto L42
        L3d:
            boolean r0 = r3 instanceof java.lang.Long
            goto L42
        L40:
            boolean r0 = r3 instanceof java.lang.Integer
        L42:
            if (r0 == 0) goto L45
            return
        L45:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r3 = "Wrong object type used with protocol message reflection."
            r2.<init>(r3)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.zzho.m23602a(com.google.android.gms.internal.measurement.zzle, java.lang.Object):void");
    }

    /* renamed from: b */
    public final void m23596b(Map.Entry<T, Object> entry) {
        zzjg zzjgVar;
        T key = entry.getKey();
        Object value = entry.getValue();
        if (value instanceof zzih) {
            zzih zzihVar = (zzih) value;
            zzih.m23517c();
            throw null;
        } else if (key.mo23551n()) {
            Object a = m23605a((zzho<T>) key);
            if (a == null) {
                a = new ArrayList();
            }
            for (Object obj : (List) value) {
                ((List) a).add(m23601a(obj));
            }
            this.f20570b.m23284a((zzka<T, Object>) key, (T) a);
        } else if (key.mo23552m() == zzlh.MESSAGE) {
            Object a2 = m23605a((zzho<T>) key);
            if (a2 == null) {
                this.f20570b.m23284a((zzka<T, Object>) key, (T) m23601a(value));
                return;
            }
            if (a2 instanceof zzjl) {
                zzjgVar = key.mo23555a((zzjl) a2, (zzjl) value);
            } else {
                zzjgVar = key.mo23556a(((zzjg) a2).mo23463f(), (zzjg) value).mo23467z();
            }
            this.f20570b.m23284a((zzka<T, Object>) key, (T) zzjgVar);
        } else {
            this.f20570b.m23284a((zzka<T, Object>) key, (T) m23601a(value));
        }
    }

    /* renamed from: a */
    public static <T extends zzhq<T>> boolean m23600a(Map.Entry<T, Object> entry) {
        T key = entry.getKey();
        if (key.mo23552m() == zzlh.MESSAGE) {
            if (key.mo23551n()) {
                for (zzjg zzjgVar : (List) entry.getValue()) {
                    if (!zzjgVar.mo23457a()) {
                        return false;
                    }
                }
            } else {
                Object value = entry.getValue();
                if (value instanceof zzjg) {
                    if (!((zzjg) value).mo23457a()) {
                        return false;
                    }
                } else if (value instanceof zzih) {
                    return true;
                } else {
                    throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
                }
            }
        }
        return true;
    }

    /* renamed from: a */
    public final void m23606a(zzho<T> zzhoVar) {
        for (int i = 0; i < zzhoVar.f20570b.m23280c(); i++) {
            m23596b(zzhoVar.f20570b.m23282b(i));
        }
        for (Map.Entry<T, Object> entry : zzhoVar.f20570b.m23277d()) {
            m23596b(entry);
        }
    }

    /* renamed from: a */
    public static Object m23601a(Object obj) {
        if (obj instanceof zzjl) {
            return ((zzjl) obj).mo23415b();
        }
        if (!(obj instanceof byte[])) {
            return obj;
        }
        byte[] bArr = (byte[]) obj;
        byte[] bArr2 = new byte[bArr.length];
        System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
        return bArr2;
    }

    /* renamed from: b */
    public static int m23597b(zzle zzleVar, Object obj) {
        switch (zzhn.f20568b[zzleVar.ordinal()]) {
            case 1:
                return zzhf.m23702b(((Double) obj).doubleValue());
            case 2:
                return zzhf.m23701b(((Float) obj).floatValue());
            case 3:
                return zzhf.m23678d(((Long) obj).longValue());
            case 4:
                return zzhf.m23675e(((Long) obj).longValue());
            case 5:
                return zzhf.m23674f(((Integer) obj).intValue());
            case 6:
                return zzhf.m23667g(((Long) obj).longValue());
            case 7:
                return zzhf.m23662i(((Integer) obj).intValue());
            case 8:
                return zzhf.m23688b(((Boolean) obj).booleanValue());
            case 9:
                return zzhf.m23682c((zzjg) obj);
            case 10:
                if (obj instanceof zzih) {
                    return zzhf.m23708a((zzih) obj);
                }
                return zzhf.m23690b((zzjg) obj);
            case 11:
                if (obj instanceof zzgm) {
                    return zzhf.m23691b((zzgm) obj);
                }
                return zzhf.m23689b((String) obj);
            case 12:
                if (obj instanceof zzgm) {
                    return zzhf.m23691b((zzgm) obj);
                }
                return zzhf.m23687b((byte[]) obj);
            case 13:
                return zzhf.m23670g(((Integer) obj).intValue());
            case 14:
                return zzhf.m23659j(((Integer) obj).intValue());
            case 15:
                return zzhf.m23663h(((Long) obj).longValue());
            case 16:
                return zzhf.m23666h(((Integer) obj).intValue());
            case 17:
                return zzhf.m23671f(((Long) obj).longValue());
            case 18:
                if (obj instanceof zzia) {
                    return zzhf.m23657k(((zzia) obj).mo23530b());
                }
                return zzhf.m23657k(((Integer) obj).intValue());
            default:
                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
        }
    }

    /* renamed from: a */
    public static void m23607a(zzhf zzhfVar, zzle zzleVar, int i, Object obj) throws IOException {
        if (zzleVar == zzle.GROUP) {
            zzjg zzjgVar = (zzjg) obj;
            zzhx.m23544a(zzjgVar);
            zzhfVar.mo23650a(i, 3);
            zzjgVar.mo23466a(zzhfVar);
            zzhfVar.mo23650a(i, 4);
            return;
        }
        zzhfVar.mo23650a(i, zzleVar.m23138l());
        switch (zzhn.f20568b[zzleVar.ordinal()]) {
            case 1:
                zzhfVar.m23713a(((Double) obj).doubleValue());
                return;
            case 2:
                zzhfVar.m23712a(((Float) obj).floatValue());
                return;
            case 3:
                zzhfVar.mo23643a(((Long) obj).longValue());
                return;
            case 4:
                zzhfVar.mo23643a(((Long) obj).longValue());
                return;
            case 5:
                zzhfVar.mo23651a(((Integer) obj).intValue());
                return;
            case 6:
                zzhfVar.mo23632c(((Long) obj).longValue());
                return;
            case 7:
                zzhfVar.mo23630d(((Integer) obj).intValue());
                return;
            case 8:
                zzhfVar.m23705a(((Boolean) obj).booleanValue());
                return;
            case 9:
                ((zzjg) obj).mo23466a(zzhfVar);
                return;
            case 10:
                zzhfVar.mo23641a((zzjg) obj);
                return;
            case 11:
                if (obj instanceof zzgm) {
                    zzhfVar.mo23642a((zzgm) obj);
                    return;
                } else {
                    zzhfVar.mo23640a((String) obj);
                    return;
                }
            case 12:
                if (obj instanceof zzgm) {
                    zzhfVar.mo23642a((zzgm) obj);
                    return;
                }
                byte[] bArr = (byte[]) obj;
                zzhfVar.mo23635b(bArr, 0, bArr.length);
                return;
            case 13:
                zzhfVar.mo23638b(((Integer) obj).intValue());
                return;
            case 14:
                zzhfVar.mo23630d(((Integer) obj).intValue());
                return;
            case 15:
                zzhfVar.mo23632c(((Long) obj).longValue());
                return;
            case 16:
                zzhfVar.m23685c(((Integer) obj).intValue());
                return;
            case 17:
                zzhfVar.m23692b(((Long) obj).longValue());
                return;
            case 18:
                if (obj instanceof zzia) {
                    zzhfVar.mo23651a(((zzia) obj).mo23530b());
                    return;
                } else {
                    zzhfVar.mo23651a(((Integer) obj).intValue());
                    return;
                }
            default:
                return;
        }
    }

    /* renamed from: a */
    public static int m23603a(zzle zzleVar, int i, Object obj) {
        int e = zzhf.m23677e(i);
        if (zzleVar == zzle.GROUP) {
            zzhx.m23544a((zzjg) obj);
            e <<= 1;
        }
        return e + m23597b(zzleVar, obj);
    }

    /* renamed from: a */
    public static int m23604a(zzhq<?> zzhqVar, Object obj) {
        zzle l = zzhqVar.mo23553l();
        int b = zzhqVar.mo23554b();
        if (!zzhqVar.mo23551n()) {
            return m23603a(l, b, obj);
        }
        int i = 0;
        if (zzhqVar.mo23550o()) {
            for (Object obj2 : (List) obj) {
                i += m23597b(l, obj2);
            }
            return zzhf.m23677e(b) + i + zzhf.m23655l(i);
        }
        for (Object obj3 : (List) obj) {
            i += m23603a(l, b, obj3);
        }
        return i;
    }
}
