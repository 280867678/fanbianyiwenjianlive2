package p063c.p118i.p195d.p207x;

import com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView;
import java.util.Arrays;
import java.util.EnumMap;
import java.util.Map;
import p063c.p118i.p195d.AbstractC2925m;
import p063c.p118i.p195d.AbstractC2926n;
import p063c.p118i.p195d.C2915c;
import p063c.p118i.p195d.C2922j;
import p063c.p118i.p195d.C2927o;
import p063c.p118i.p195d.C2929q;
import p063c.p118i.p195d.EnumC2917e;
import p063c.p118i.p195d.EnumC2928p;
import p063c.p118i.p195d.p199u.C2939a;

/* renamed from: c.i.d.x.k */
/* loaded from: classes.dex */
public abstract class AbstractC2987k implements AbstractC2925m {
    /* JADX WARN: Removed duplicated region for block: B:36:0x007d A[Catch: n -> 0x00c6, TryCatch #2 {n -> 0x00c6, blocks: (B:34:0x0077, B:36:0x007d, B:38:0x008e), top: B:33:0x0077 }] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00c5 A[SYNTHETIC] */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private C2927o m14236c(C2915c c2915c, Map<EnumC2917e, ?> map) {
        AbstractC2987k abstractC2987k;
        Map<EnumC2917e, ?> map2;
        int i;
        EnumMap enumMap = map;
        int mo10124d = c2915c.mo10124d();
        int mo10123c = c2915c.mo10123c();
        C2939a c2939a = new C2939a(mo10124d);
        char c = 0;
        int i2 = 1;
        boolean z = enumMap != null && enumMap.containsKey(EnumC2917e.TRY_HARDER);
        int max = Math.max(1, mo10123c >> (z ? 8 : 5));
        int i3 = z ? mo10123c : 15;
        int i4 = mo10123c / 2;
        int i5 = 0;
        while (i5 < i3) {
            int i6 = i5 + 1;
            int i7 = i6 / 2;
            if (!((i5 & 1) == 0)) {
                i7 = -i7;
            }
            int i8 = (i7 * max) + i4;
            if (i8 < 0 || i8 >= mo10123c) {
                break;
            }
            try {
                c2939a = c2915c.mo10122b(i8, c2939a);
                int i9 = 0;
                while (i9 < 2) {
                    try {
                        if (i9 == i2) {
                            c2939a.mo10180p();
                            if (enumMap != null) {
                                EnumC2917e enumC2917e = EnumC2917e.NEED_RESULT_POINT_CALLBACK;
                                if (enumMap.containsKey(enumC2917e)) {
                                    EnumMap enumMap2 = new EnumMap(EnumC2917e.class);
                                    enumMap2.putAll(enumMap);
                                    enumMap2.remove(enumC2917e);
                                    abstractC2987k = this;
                                    enumMap = enumMap2;
                                    C2927o mo10279b = abstractC2987k.mo10279b(i8, c2939a, enumMap);
                                    if (i9 != i2) {
                                        mo10279b.mo10148h(EnumC2928p.ORIENTATION, 180);
                                        C2929q[] mo10145e = mo10279b.mo10145e();
                                        if (mo10145e != null) {
                                            map2 = enumMap;
                                            float f = mo10124d;
                                            try {
                                                i = mo10124d;
                                            } catch (AbstractC2926n unused) {
                                                i = mo10124d;
                                                i9++;
                                                enumMap = map2;
                                                mo10124d = i;
                                                c = 0;
                                                i2 = 1;
                                            }
                                            try {
                                                mo10145e[0] = new C2929q((f - mo10145e[c].mo10150c()) - 1.0f, mo10145e[c].mo10151d());
                                            } catch (AbstractC2926n unused2) {
                                                i9++;
                                                enumMap = map2;
                                                mo10124d = i;
                                                c = 0;
                                                i2 = 1;
                                            }
                                            try {
                                                mo10145e[1] = new C2929q((f - mo10145e[1].mo10150c()) - 1.0f, mo10145e[1].mo10151d());
                                            } catch (AbstractC2926n unused3) {
                                                continue;
                                                i9++;
                                                enumMap = map2;
                                                mo10124d = i;
                                                c = 0;
                                                i2 = 1;
                                            }
                                        }
                                    }
                                    return mo10279b;
                                }
                            }
                        }
                        C2927o mo10279b2 = abstractC2987k.mo10279b(i8, c2939a, enumMap);
                        if (i9 != i2) {
                        }
                        return mo10279b2;
                    } catch (AbstractC2926n unused4) {
                        map2 = enumMap;
                    }
                    abstractC2987k = this;
                }
                continue;
            } catch (C2922j unused5) {
            }
            i5 = i6;
            mo10124d = mo10124d;
            c = 0;
            i2 = 1;
        }
        throw C2922j.m13963a();
    }

    /* renamed from: d */
    public static float m14237d(int[] iArr, int[] iArr2, float f) {
        int length = iArr.length;
        int i = 0;
        int i2 = 0;
        for (int i3 = 0; i3 < length; i3++) {
            i += iArr[i3];
            i2 += iArr2[i3];
        }
        if (i < i2) {
            return Float.POSITIVE_INFINITY;
        }
        float f2 = i;
        float f3 = f2 / i2;
        float f4 = f * f3;
        float f5 = 0.0f;
        for (int i4 = 0; i4 < length; i4++) {
            float f6 = iArr2[i4] * f3;
            float f7 = iArr[i4];
            float f8 = f7 > f6 ? f7 - f6 : f6 - f7;
            if (f8 > f4) {
                return Float.POSITIVE_INFINITY;
            }
            f5 += f8;
        }
        return f5 / f2;
    }

    /* renamed from: e */
    public static void m14238e(C2939a c2939a, int i, int[] iArr) {
        int length = iArr.length;
        int i2 = 0;
        Arrays.fill(iArr, 0, length, 0);
        int mo10177k = c2939a.mo10177k();
        if (i < mo10177k) {
            boolean z = !c2939a.mo10172g(i);
            while (i < mo10177k) {
                if (c2939a.mo10172g(i) == z) {
                    i2++;
                    if (i2 == length) {
                        break;
                    }
                    iArr[i2] = 1;
                    z = !z;
                } else {
                    iArr[i2] = iArr[i2] + 1;
                }
                i++;
            }
            if (i2 == length) {
                return;
            }
            if (i2 != length - 1 || i != mo10177k) {
                throw C2922j.m13963a();
            }
            return;
        }
        throw C2922j.m13963a();
    }

    /* renamed from: f */
    public static void m14239f(C2939a c2939a, int i, int[] iArr) {
        int length = iArr.length;
        boolean mo10172g = c2939a.mo10172g(i);
        while (i > 0 && length >= 0) {
            i--;
            if (c2939a.mo10172g(i) != mo10172g) {
                length--;
                mo10172g = !mo10172g;
            }
        }
        if (length < 0) {
            m14238e(c2939a, i + 1, iArr);
            return;
        }
        throw C2922j.m13963a();
    }

    @Override // p063c.p118i.p195d.AbstractC2925m
    /* renamed from: a */
    public C2927o mo10136a(C2915c c2915c, Map<EnumC2917e, ?> map) {
        try {
            return m14236c(c2915c, map);
        } catch (C2922j e) {
            if (!(map != null && map.containsKey(EnumC2917e.TRY_HARDER)) || !c2915c.mo10125e()) {
                throw e;
            }
            C2915c mo10126f = c2915c.mo10126f();
            C2927o m14236c = m14236c(mo10126f, map);
            Map<EnumC2928p, Object> mo10144d = m14236c.mo10144d();
            int i = SubsamplingScaleImageView.ORIENTATION_270;
            if (mo10144d != null) {
                EnumC2928p enumC2928p = EnumC2928p.ORIENTATION;
                if (mo10144d.containsKey(enumC2928p)) {
                    i = (((Integer) mo10144d.get(enumC2928p)).intValue() + SubsamplingScaleImageView.ORIENTATION_270) % 360;
                }
            }
            m14236c.mo10148h(EnumC2928p.ORIENTATION, Integer.valueOf(i));
            C2929q[] mo10145e = m14236c.mo10145e();
            if (mo10145e != null) {
                int mo10123c = mo10126f.mo10123c();
                for (int i2 = 0; i2 < mo10145e.length; i2++) {
                    mo10145e[i2] = new C2929q((mo10123c - mo10145e[i2].mo10151d()) - 1.0f, mo10145e[i2].mo10150c());
                }
            }
            return m14236c;
        }
    }

    /* renamed from: b */
    public abstract C2927o mo10279b(int i, C2939a c2939a, Map<EnumC2917e, ?> map);

    @Override // p063c.p118i.p195d.AbstractC2925m
    public void reset() {
    }
}
