package p063c.p120j.p197d;

import java.util.EnumMap;
import java.util.Map;

/* renamed from: c.j.d.o */
/* loaded from: classes.dex */
public final class C2969o {

    /* renamed from: a */
    private final String f12507a;

    /* renamed from: b */
    private final byte[] f12508b;

    /* renamed from: c */
    private final int f12509c;

    /* renamed from: d */
    private C2971q[] f12510d;

    /* renamed from: e */
    private final EnumC2955a f12511e;

    /* renamed from: f */
    private Map<EnumC2970p, Object> f12512f;

    /* renamed from: g */
    private final long f12513g;

    public C2969o(String str, byte[] bArr, int i, C2971q[] c2971qArr, EnumC2955a enumC2955a, long j) {
        this.f12507a = str;
        this.f12508b = bArr;
        this.f12509c = i;
        this.f12510d = c2971qArr;
        this.f12511e = enumC2955a;
        this.f12512f = null;
        this.f12513g = j;
    }

    public C2969o(String str, byte[] bArr, C2971q[] c2971qArr, EnumC2955a enumC2955a) {
        this(str, bArr, c2971qArr, enumC2955a, System.currentTimeMillis());
    }

    public C2969o(String str, byte[] bArr, C2971q[] c2971qArr, EnumC2955a enumC2955a, long j) {
        this(str, bArr, bArr == null ? 0 : bArr.length * 8, c2971qArr, enumC2955a, j);
    }

    /* renamed from: a */
    public void m16752a(C2971q[] c2971qArr) {
        C2971q[] c2971qArr2 = this.f12510d;
        if (c2971qArr2 == null) {
            this.f12510d = c2971qArr;
        } else if (c2971qArr == null || c2971qArr.length <= 0) {
        } else {
            C2971q[] c2971qArr3 = new C2971q[c2971qArr2.length + c2971qArr.length];
            System.arraycopy(c2971qArr2, 0, c2971qArr3, 0, c2971qArr2.length);
            System.arraycopy(c2971qArr, 0, c2971qArr3, c2971qArr2.length, c2971qArr.length);
            this.f12510d = c2971qArr3;
        }
    }

    /* renamed from: b */
    public EnumC2955a m16751b() {
        return this.f12511e;
    }

    /* renamed from: c */
    public byte[] m16750c() {
        return this.f12508b;
    }

    /* renamed from: d */
    public Map<EnumC2970p, Object> m16749d() {
        return this.f12512f;
    }

    /* renamed from: e */
    public C2971q[] m16748e() {
        return this.f12510d;
    }

    /* renamed from: f */
    public String m16747f() {
        return this.f12507a;
    }

    /* renamed from: g */
    public void m16746g(Map<EnumC2970p, Object> map) {
        if (map != null) {
            Map<EnumC2970p, Object> map2 = this.f12512f;
            if (map2 == null) {
                this.f12512f = map;
            } else {
                map2.putAll(map);
            }
        }
    }

    /* renamed from: h */
    public void m16745h(EnumC2970p enumC2970p, Object obj) {
        if (this.f12512f == null) {
            this.f12512f = new EnumMap(EnumC2970p.class);
        }
        this.f12512f.put(enumC2970p, obj);
    }

    public String toString() {
        return this.f12507a;
    }
}
