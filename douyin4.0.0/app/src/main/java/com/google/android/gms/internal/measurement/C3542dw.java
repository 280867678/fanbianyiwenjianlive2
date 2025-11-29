package com.google.android.gms.internal.measurement;

import com.google.android.gms.internal.measurement.AbstractC3543dx;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-base@@17.2.0 */
/* renamed from: com.google.android.gms.internal.measurement.dw */
/* loaded from: classes.dex */
public final class C3542dw<T extends AbstractC3543dx<T>> {

    /* renamed from: d */
    private static final C3542dw f22115d = new C3542dw(true);

    /* renamed from: a */
    final C3613gg<T, Object> f22116a;

    /* renamed from: b */
    private boolean f22117b;

    /* renamed from: c */
    private boolean f22118c;

    private C3542dw() {
        this.f22116a = C3613gg.m20302a(16);
    }

    private C3542dw(boolean z) {
        this(C3613gg.m20302a(0));
        m20598b();
    }

    private C3542dw(C3613gg<T, Object> ggVar) {
        this.f22116a = ggVar;
        m20598b();
    }

    /* renamed from: a */
    public static <T extends AbstractC3543dx<T>> C3542dw<T> m20607a() {
        return f22115d;
    }

    /* renamed from: b */
    public final void m20598b() {
        if (!this.f22117b) {
            this.f22116a.mo20303a();
            this.f22117b = true;
        }
    }

    /* renamed from: c */
    public final boolean m20594c() {
        return this.f22117b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3542dw)) {
            return false;
        }
        return this.f22116a.equals(((C3542dw) obj).f22116a);
    }

    public final int hashCode() {
        return this.f22116a.hashCode();
    }

    /* renamed from: d */
    public final Iterator<Map.Entry<T, Object>> m20592d() {
        if (this.f22118c) {
            return new C3570er(this.f22116a.entrySet().iterator());
        }
        return this.f22116a.entrySet().iterator();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public final Iterator<Map.Entry<T, Object>> m20591e() {
        if (this.f22118c) {
            return new C3570er(this.f22116a.m20289e().iterator());
        }
        return this.f22116a.m20289e().iterator();
    }

    /* renamed from: a */
    private final Object m20605a(T t) {
        Object obj = this.f22116a.get(t);
        if (!(obj instanceof C3566en)) {
            return obj;
        }
        C3566en enVar = (C3566en) obj;
        return C3566en.m20528a();
    }

    /* renamed from: b */
    private final void m20597b(T t, Object obj) {
        if (!t.mo20551d()) {
            m20601a(t.mo20553b(), obj);
        } else if (obj instanceof List) {
            ArrayList arrayList = new ArrayList();
            arrayList.addAll((List) obj);
            ArrayList arrayList2 = arrayList;
            int size = arrayList2.size();
            int i = 0;
            while (i < size) {
                Object obj2 = arrayList2.get(i);
                i++;
                m20601a(t.mo20553b(), obj2);
            }
            obj = arrayList;
        } else {
            throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
        }
        if (obj instanceof C3566en) {
            this.f22118c = true;
        }
        this.f22116a.m20298a((C3613gg<T, Object>) t, (T) obj);
    }

    /* renamed from: a */
    private static void m20601a(zzim zzimVar, Object obj) {
        C3558ef.m20543a(obj);
        boolean z = true;
        switch (C3541dv.f22113a[zzimVar.zza().ordinal()]) {
            case 1:
                z = obj instanceof Integer;
                break;
            case 2:
                z = obj instanceof Long;
                break;
            case 3:
                z = obj instanceof Float;
                break;
            case 4:
                z = obj instanceof Double;
                break;
            case 5:
                z = obj instanceof Boolean;
                break;
            case 6:
                z = obj instanceof String;
                break;
            case 7:
                if (!(obj instanceof zzdu) && !(obj instanceof byte[])) {
                    z = false;
                    break;
                }
                break;
            case 8:
                if (!(obj instanceof Integer) && !(obj instanceof AbstractC3561ei)) {
                    z = false;
                    break;
                }
                break;
            case 9:
                if (!(obj instanceof AbstractC3591fl) && !(obj instanceof C3566en)) {
                    z = false;
                    break;
                }
                break;
            default:
                z = false;
                break;
        }
        if (!z) {
            throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
        }
    }

    /* renamed from: f */
    public final boolean m20590f() {
        for (int i = 0; i < this.f22116a.m20294c(); i++) {
            if (!m20599a((Map.Entry) this.f22116a.m20296b(i))) {
                return false;
            }
        }
        for (Map.Entry<T, Object> entry : this.f22116a.m20291d()) {
            if (!m20599a((Map.Entry) entry)) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: a */
    private static <T extends AbstractC3543dx<T>> boolean m20599a(Map.Entry<T, Object> entry) {
        T key = entry.getKey();
        if (key.mo20552c() == zzip.MESSAGE) {
            if (key.mo20551d()) {
                for (AbstractC3591fl flVar : (List) entry.getValue()) {
                    if (!flVar.mo20474ak()) {
                        return false;
                    }
                }
            } else {
                Object value = entry.getValue();
                if (value instanceof AbstractC3591fl) {
                    if (!((AbstractC3591fl) value).mo20474ak()) {
                        return false;
                    }
                } else if (value instanceof C3566en) {
                    return true;
                } else {
                    throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
                }
            }
        }
        return true;
    }

    /* renamed from: a */
    public final void m20606a(C3542dw<T> dwVar) {
        for (int i = 0; i < dwVar.f22116a.m20294c(); i++) {
            m20595b(dwVar.f22116a.m20296b(i));
        }
        for (Map.Entry<T, Object> entry : dwVar.f22116a.m20291d()) {
            m20595b(entry);
        }
    }

    /* renamed from: a */
    private static Object m20600a(Object obj) {
        if (obj instanceof AbstractC3596fq) {
            return ((AbstractC3596fq) obj).mo20432a();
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
    private final void m20595b(Map.Entry<T, Object> entry) {
        AbstractC3591fl flVar;
        T key = entry.getKey();
        Object value = entry.getValue();
        if (value instanceof C3566en) {
            C3566en enVar = (C3566en) value;
            value = C3566en.m20528a();
        }
        if (key.mo20551d()) {
            Object a = m20605a((C3542dw<T>) key);
            if (a == null) {
                a = new ArrayList();
            }
            for (Object obj : (List) value) {
                ((List) a).add(m20600a(obj));
            }
            this.f22116a.m20298a((C3613gg<T, Object>) key, (T) a);
        } else if (key.mo20552c() == zzip.MESSAGE) {
            Object a2 = m20605a((C3542dw<T>) key);
            if (a2 == null) {
                this.f22116a.m20298a((C3613gg<T, Object>) key, (T) m20600a(value));
                return;
            }
            if (a2 instanceof AbstractC3596fq) {
                flVar = key.mo20554a((AbstractC3596fq) a2, (AbstractC3596fq) value);
            } else {
                flVar = key.mo20555a(((AbstractC3591fl) a2).mo20480aq(), (AbstractC3591fl) value).mo20484t();
            }
            this.f22116a.m20298a((C3613gg<T, Object>) key, (T) flVar);
        } else {
            this.f22116a.m20298a((C3613gg<T, Object>) key, (T) m20600a(value));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m20603a(zzen zzenVar, zzim zzimVar, int i, Object obj) throws IOException {
        if (zzimVar == zzim.GROUP) {
            AbstractC3591fl flVar = (AbstractC3591fl) obj;
            C3558ef.m20544a(flVar);
            zzenVar.mo19213a(i, 3);
            flVar.mo20483a(zzenVar);
            zzenVar.mo19213a(i, 4);
            return;
        }
        zzenVar.mo19213a(i, zzimVar.zzb());
        switch (C3541dv.f22114b[zzimVar.ordinal()]) {
            case 1:
                zzenVar.m19276a(((Double) obj).doubleValue());
                return;
            case 2:
                zzenVar.m19275a(((Float) obj).floatValue());
                return;
            case 3:
                zzenVar.mo19206a(((Long) obj).longValue());
                return;
            case 4:
                zzenVar.mo19206a(((Long) obj).longValue());
                return;
            case 5:
                zzenVar.mo19214a(((Integer) obj).intValue());
                return;
            case 6:
                zzenVar.mo19195c(((Long) obj).longValue());
                return;
            case 7:
                zzenVar.mo19193d(((Integer) obj).intValue());
                return;
            case 8:
                zzenVar.m19268a(((Boolean) obj).booleanValue());
                return;
            case 9:
                ((AbstractC3591fl) obj).mo20483a(zzenVar);
                return;
            case 10:
                zzenVar.mo19205a((AbstractC3591fl) obj);
                return;
            case 11:
                if (obj instanceof zzdu) {
                    zzenVar.mo19204a((zzdu) obj);
                    return;
                } else {
                    zzenVar.mo19203a((String) obj);
                    return;
                }
            case 12:
                if (obj instanceof zzdu) {
                    zzenVar.mo19204a((zzdu) obj);
                    return;
                }
                byte[] bArr = (byte[]) obj;
                zzenVar.mo19198b(bArr, 0, bArr.length);
                return;
            case 13:
                zzenVar.mo19201b(((Integer) obj).intValue());
                return;
            case 14:
                zzenVar.mo19193d(((Integer) obj).intValue());
                return;
            case 15:
                zzenVar.mo19195c(((Long) obj).longValue());
                return;
            case 16:
                zzenVar.m19248c(((Integer) obj).intValue());
                return;
            case 17:
                zzenVar.m19255b(((Long) obj).longValue());
                return;
            case 18:
                if (obj instanceof AbstractC3561ei) {
                    zzenVar.mo19214a(((AbstractC3561ei) obj).zza());
                    return;
                } else {
                    zzenVar.mo19214a(((Integer) obj).intValue());
                    return;
                }
            default:
                return;
        }
    }

    /* renamed from: g */
    public final int m20589g() {
        int i = 0;
        for (int i2 = 0; i2 < this.f22116a.m20294c(); i2++) {
            i += m20593c(this.f22116a.m20296b(i2));
        }
        for (Map.Entry<T, Object> entry : this.f22116a.m20291d()) {
            i += m20593c(entry);
        }
        return i;
    }

    /* renamed from: c */
    private static int m20593c(Map.Entry<T, Object> entry) {
        T key = entry.getKey();
        Object value = entry.getValue();
        if (key.mo20552c() != zzip.MESSAGE || key.mo20551d() || key.mo20550e()) {
            return m20604a((AbstractC3543dx<?>) key, value);
        }
        if (value instanceof C3566en) {
            return zzen.m19260b(entry.getKey().mo20556a(), (C3566en) value);
        }
        return zzen.m19259b(entry.getKey().mo20556a(), (AbstractC3591fl) value);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static int m20602a(zzim zzimVar, int i, Object obj) {
        int e = zzen.m19240e(i);
        if (zzimVar == zzim.GROUP) {
            C3558ef.m20544a((AbstractC3591fl) obj);
            e <<= 1;
        }
        return e + m20596b(zzimVar, obj);
    }

    /* renamed from: b */
    private static int m20596b(zzim zzimVar, Object obj) {
        switch (C3541dv.f22114b[zzimVar.ordinal()]) {
            case 1:
                return zzen.m19265b(((Double) obj).doubleValue());
            case 2:
                return zzen.m19264b(((Float) obj).floatValue());
            case 3:
                return zzen.m19241d(((Long) obj).longValue());
            case 4:
                return zzen.m19238e(((Long) obj).longValue());
            case 5:
                return zzen.m19237f(((Integer) obj).intValue());
            case 6:
                return zzen.m19230g(((Long) obj).longValue());
            case 7:
                return zzen.m19225i(((Integer) obj).intValue());
            case 8:
                return zzen.m19251b(((Boolean) obj).booleanValue());
            case 9:
                return zzen.m19245c((AbstractC3591fl) obj);
            case 10:
                if (obj instanceof C3566en) {
                    return zzen.m19271a((C3566en) obj);
                }
                return zzen.m19254b((AbstractC3591fl) obj);
            case 11:
                if (obj instanceof zzdu) {
                    return zzen.m19253b((zzdu) obj);
                }
                return zzen.m19252b((String) obj);
            case 12:
                if (obj instanceof zzdu) {
                    return zzen.m19253b((zzdu) obj);
                }
                return zzen.m19250b((byte[]) obj);
            case 13:
                return zzen.m19233g(((Integer) obj).intValue());
            case 14:
                return zzen.m19222j(((Integer) obj).intValue());
            case 15:
                return zzen.m19226h(((Long) obj).longValue());
            case 16:
                return zzen.m19229h(((Integer) obj).intValue());
            case 17:
                return zzen.m19234f(((Long) obj).longValue());
            case 18:
                if (obj instanceof AbstractC3561ei) {
                    return zzen.m19220k(((AbstractC3561ei) obj).zza());
                }
                return zzen.m19220k(((Integer) obj).intValue());
            default:
                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
        }
    }

    /* renamed from: a */
    public static int m20604a(AbstractC3543dx<?> dxVar, Object obj) {
        zzim b = dxVar.mo20553b();
        int a = dxVar.mo20556a();
        if (!dxVar.mo20551d()) {
            return m20602a(b, a, obj);
        }
        int i = 0;
        if (dxVar.mo20550e()) {
            for (Object obj2 : (List) obj) {
                i += m20596b(b, obj2);
            }
            return zzen.m19240e(a) + i + zzen.m19218l(i);
        }
        for (Object obj3 : (List) obj) {
            i += m20602a(b, a, obj3);
        }
        return i;
    }

    public final /* synthetic */ Object clone() throws CloneNotSupportedException {
        C3542dw dwVar = new C3542dw();
        for (int i = 0; i < this.f22116a.m20294c(); i++) {
            Map.Entry<T, Object> b = this.f22116a.m20296b(i);
            dwVar.m20597b((C3542dw) b.getKey(), b.getValue());
        }
        for (Map.Entry<T, Object> entry : this.f22116a.m20291d()) {
            dwVar.m20597b((C3542dw) entry.getKey(), entry.getValue());
        }
        dwVar.f22118c = this.f22118c;
        return dwVar;
    }
}
