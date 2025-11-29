package com.google.android.gms.internal.measurement;

import com.google.android.gms.internal.measurement.AbstractC3180dx;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-base@@17.2.0 */
/* renamed from: com.google.android.gms.internal.measurement.dw */
/* loaded from: classes.dex */
public final class C3179dw<T extends AbstractC3180dx<T>> {

    /* renamed from: d */
    private static final C3179dw f20089d = new C3179dw(true);

    /* renamed from: a */
    final C3250gg<T, Object> f20090a;

    /* renamed from: b */
    private boolean f20091b;

    /* renamed from: c */
    private boolean f20092c;

    private C3179dw() {
        this.f20090a = C3250gg.m17717a(16);
    }

    private C3179dw(boolean z) {
        this(C3250gg.m17717a(0));
        m18013b();
    }

    private C3179dw(C3250gg<T, Object> ggVar) {
        this.f20090a = ggVar;
        m18013b();
    }

    /* renamed from: a */
    public static <T extends AbstractC3180dx<T>> C3179dw<T> m18022a() {
        return f20089d;
    }

    /* renamed from: b */
    public final void m18013b() {
        if (!this.f20091b) {
            this.f20090a.mo17718a();
            this.f20091b = true;
        }
    }

    /* renamed from: c */
    public final boolean m18009c() {
        return this.f20091b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3179dw)) {
            return false;
        }
        return this.f20090a.equals(((C3179dw) obj).f20090a);
    }

    public final int hashCode() {
        return this.f20090a.hashCode();
    }

    /* renamed from: d */
    public final Iterator<Map.Entry<T, Object>> m18007d() {
        if (this.f20092c) {
            return new C3207er(this.f20090a.entrySet().iterator());
        }
        return this.f20090a.entrySet().iterator();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public final Iterator<Map.Entry<T, Object>> m18006e() {
        if (this.f20092c) {
            return new C3207er(this.f20090a.m17704e().iterator());
        }
        return this.f20090a.m17704e().iterator();
    }

    /* renamed from: a */
    private final Object m18020a(T t) {
        Object obj = this.f20090a.get(t);
        if (!(obj instanceof C3203en)) {
            return obj;
        }
        C3203en enVar = (C3203en) obj;
        return C3203en.m17943a();
    }

    /* renamed from: b */
    private final void m18012b(T t, Object obj) {
        if (!t.mo17966d()) {
            m18016a(t.mo17968b(), obj);
        } else if (obj instanceof List) {
            ArrayList arrayList = new ArrayList();
            arrayList.addAll((List) obj);
            ArrayList arrayList2 = arrayList;
            int size = arrayList2.size();
            int i = 0;
            while (i < size) {
                Object obj2 = arrayList2.get(i);
                i++;
                m18016a(t.mo17968b(), obj2);
            }
            obj = arrayList;
        } else {
            throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
        }
        if (obj instanceof C3203en) {
            this.f20092c = true;
        }
        this.f20090a.m17713a((C3250gg<T, Object>) t, (T) obj);
    }

    /* renamed from: a */
    private static void m18016a(zzim zzimVar, Object obj) {
        C3195ef.m17958a(obj);
        boolean z = true;
        switch (C3178dv.f20087a[zzimVar.zza().ordinal()]) {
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
                if (!(obj instanceof Integer) && !(obj instanceof AbstractC3198ei)) {
                    z = false;
                    break;
                }
                break;
            case 9:
                if (!(obj instanceof AbstractC3228fl) && !(obj instanceof C3203en)) {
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
    public final boolean m18005f() {
        for (int i = 0; i < this.f20090a.m17709c(); i++) {
            if (!m18014a((Map.Entry) this.f20090a.m17711b(i))) {
                return false;
            }
        }
        for (Map.Entry<T, Object> entry : this.f20090a.m17706d()) {
            if (!m18014a((Map.Entry) entry)) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: a */
    private static <T extends AbstractC3180dx<T>> boolean m18014a(Map.Entry<T, Object> entry) {
        T key = entry.getKey();
        if (key.mo17967c() == zzip.MESSAGE) {
            if (key.mo17966d()) {
                for (AbstractC3228fl flVar : (List) entry.getValue()) {
                    if (!flVar.mo17889ak()) {
                        return false;
                    }
                }
            } else {
                Object value = entry.getValue();
                if (value instanceof AbstractC3228fl) {
                    if (!((AbstractC3228fl) value).mo17889ak()) {
                        return false;
                    }
                } else if (value instanceof C3203en) {
                    return true;
                } else {
                    throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
                }
            }
        }
        return true;
    }

    /* renamed from: a */
    public final void m18021a(C3179dw<T> dwVar) {
        for (int i = 0; i < dwVar.f20090a.m17709c(); i++) {
            m18010b(dwVar.f20090a.m17711b(i));
        }
        for (Map.Entry<T, Object> entry : dwVar.f20090a.m17706d()) {
            m18010b(entry);
        }
    }

    /* renamed from: a */
    private static Object m18015a(Object obj) {
        if (obj instanceof AbstractC3233fq) {
            return ((AbstractC3233fq) obj).mo17847a();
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
    private final void m18010b(Map.Entry<T, Object> entry) {
        AbstractC3228fl flVar;
        T key = entry.getKey();
        Object value = entry.getValue();
        if (value instanceof C3203en) {
            C3203en enVar = (C3203en) value;
            value = C3203en.m17943a();
        }
        if (key.mo17966d()) {
            Object a = m18020a((C3179dw<T>) key);
            if (a == null) {
                a = new ArrayList();
            }
            for (Object obj : (List) value) {
                ((List) a).add(m18015a(obj));
            }
            this.f20090a.m17713a((C3250gg<T, Object>) key, (T) a);
        } else if (key.mo17967c() == zzip.MESSAGE) {
            Object a2 = m18020a((C3179dw<T>) key);
            if (a2 == null) {
                this.f20090a.m17713a((C3250gg<T, Object>) key, (T) m18015a(value));
                return;
            }
            if (a2 instanceof AbstractC3233fq) {
                flVar = key.mo17969a((AbstractC3233fq) a2, (AbstractC3233fq) value);
            } else {
                flVar = key.mo17970a(((AbstractC3228fl) a2).mo17895aq(), (AbstractC3228fl) value).mo17899t();
            }
            this.f20090a.m17713a((C3250gg<T, Object>) key, (T) flVar);
        } else {
            this.f20090a.m17713a((C3250gg<T, Object>) key, (T) m18015a(value));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m18018a(zzen zzenVar, zzim zzimVar, int i, Object obj) throws IOException {
        if (zzimVar == zzim.GROUP) {
            AbstractC3228fl flVar = (AbstractC3228fl) obj;
            C3195ef.m17959a(flVar);
            zzenVar.mo16628a(i, 3);
            flVar.mo17898a(zzenVar);
            zzenVar.mo16628a(i, 4);
            return;
        }
        zzenVar.mo16628a(i, zzimVar.zzb());
        switch (C3178dv.f20088b[zzimVar.ordinal()]) {
            case 1:
                zzenVar.m16691a(((Double) obj).doubleValue());
                return;
            case 2:
                zzenVar.m16690a(((Float) obj).floatValue());
                return;
            case 3:
                zzenVar.mo16621a(((Long) obj).longValue());
                return;
            case 4:
                zzenVar.mo16621a(((Long) obj).longValue());
                return;
            case 5:
                zzenVar.mo16629a(((Integer) obj).intValue());
                return;
            case 6:
                zzenVar.mo16610c(((Long) obj).longValue());
                return;
            case 7:
                zzenVar.mo16608d(((Integer) obj).intValue());
                return;
            case 8:
                zzenVar.m16683a(((Boolean) obj).booleanValue());
                return;
            case 9:
                ((AbstractC3228fl) obj).mo17898a(zzenVar);
                return;
            case 10:
                zzenVar.mo16620a((AbstractC3228fl) obj);
                return;
            case 11:
                if (obj instanceof zzdu) {
                    zzenVar.mo16619a((zzdu) obj);
                    return;
                } else {
                    zzenVar.mo16618a((String) obj);
                    return;
                }
            case 12:
                if (obj instanceof zzdu) {
                    zzenVar.mo16619a((zzdu) obj);
                    return;
                }
                byte[] bArr = (byte[]) obj;
                zzenVar.mo16613b(bArr, 0, bArr.length);
                return;
            case 13:
                zzenVar.mo16616b(((Integer) obj).intValue());
                return;
            case 14:
                zzenVar.mo16608d(((Integer) obj).intValue());
                return;
            case 15:
                zzenVar.mo16610c(((Long) obj).longValue());
                return;
            case 16:
                zzenVar.m16663c(((Integer) obj).intValue());
                return;
            case 17:
                zzenVar.m16670b(((Long) obj).longValue());
                return;
            case 18:
                if (obj instanceof AbstractC3198ei) {
                    zzenVar.mo16629a(((AbstractC3198ei) obj).zza());
                    return;
                } else {
                    zzenVar.mo16629a(((Integer) obj).intValue());
                    return;
                }
            default:
                return;
        }
    }

    /* renamed from: g */
    public final int m18004g() {
        int i = 0;
        for (int i2 = 0; i2 < this.f20090a.m17709c(); i2++) {
            i += m18008c(this.f20090a.m17711b(i2));
        }
        for (Map.Entry<T, Object> entry : this.f20090a.m17706d()) {
            i += m18008c(entry);
        }
        return i;
    }

    /* renamed from: c */
    private static int m18008c(Map.Entry<T, Object> entry) {
        T key = entry.getKey();
        Object value = entry.getValue();
        if (key.mo17967c() != zzip.MESSAGE || key.mo17966d() || key.mo17965e()) {
            return m18019a((AbstractC3180dx<?>) key, value);
        }
        if (value instanceof C3203en) {
            return zzen.m16675b(entry.getKey().mo17971a(), (C3203en) value);
        }
        return zzen.m16674b(entry.getKey().mo17971a(), (AbstractC3228fl) value);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static int m18017a(zzim zzimVar, int i, Object obj) {
        int e = zzen.m16655e(i);
        if (zzimVar == zzim.GROUP) {
            C3195ef.m17959a((AbstractC3228fl) obj);
            e <<= 1;
        }
        return e + m18011b(zzimVar, obj);
    }

    /* renamed from: b */
    private static int m18011b(zzim zzimVar, Object obj) {
        switch (C3178dv.f20088b[zzimVar.ordinal()]) {
            case 1:
                return zzen.m16680b(((Double) obj).doubleValue());
            case 2:
                return zzen.m16679b(((Float) obj).floatValue());
            case 3:
                return zzen.m16656d(((Long) obj).longValue());
            case 4:
                return zzen.m16653e(((Long) obj).longValue());
            case 5:
                return zzen.m16652f(((Integer) obj).intValue());
            case 6:
                return zzen.m16645g(((Long) obj).longValue());
            case 7:
                return zzen.m16640i(((Integer) obj).intValue());
            case 8:
                return zzen.m16666b(((Boolean) obj).booleanValue());
            case 9:
                return zzen.m16660c((AbstractC3228fl) obj);
            case 10:
                if (obj instanceof C3203en) {
                    return zzen.m16686a((C3203en) obj);
                }
                return zzen.m16669b((AbstractC3228fl) obj);
            case 11:
                if (obj instanceof zzdu) {
                    return zzen.m16668b((zzdu) obj);
                }
                return zzen.m16667b((String) obj);
            case 12:
                if (obj instanceof zzdu) {
                    return zzen.m16668b((zzdu) obj);
                }
                return zzen.m16665b((byte[]) obj);
            case 13:
                return zzen.m16648g(((Integer) obj).intValue());
            case 14:
                return zzen.m16637j(((Integer) obj).intValue());
            case 15:
                return zzen.m16641h(((Long) obj).longValue());
            case 16:
                return zzen.m16644h(((Integer) obj).intValue());
            case 17:
                return zzen.m16649f(((Long) obj).longValue());
            case 18:
                if (obj instanceof AbstractC3198ei) {
                    return zzen.m16635k(((AbstractC3198ei) obj).zza());
                }
                return zzen.m16635k(((Integer) obj).intValue());
            default:
                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
        }
    }

    /* renamed from: a */
    public static int m18019a(AbstractC3180dx<?> dxVar, Object obj) {
        zzim b = dxVar.mo17968b();
        int a = dxVar.mo17971a();
        if (!dxVar.mo17966d()) {
            return m18017a(b, a, obj);
        }
        int i = 0;
        if (dxVar.mo17965e()) {
            for (Object obj2 : (List) obj) {
                i += m18011b(b, obj2);
            }
            return zzen.m16655e(a) + i + zzen.m16633l(i);
        }
        for (Object obj3 : (List) obj) {
            i += m18017a(b, a, obj3);
        }
        return i;
    }

    public final /* synthetic */ Object clone() throws CloneNotSupportedException {
        C3179dw dwVar = new C3179dw();
        for (int i = 0; i < this.f20090a.m17709c(); i++) {
            Map.Entry<T, Object> b = this.f20090a.m17711b(i);
            dwVar.m18012b((C3179dw) b.getKey(), b.getValue());
        }
        for (Map.Entry<T, Object> entry : this.f20090a.m17706d()) {
            dwVar.m18012b((C3179dw) entry.getKey(), entry.getValue());
        }
        dwVar.f20092c = this.f20092c;
        return dwVar;
    }
}
