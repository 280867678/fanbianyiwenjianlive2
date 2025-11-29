package p063c.p118i.p195d;

import java.util.EnumMap;
import java.util.Map;

/* renamed from: c.i.d.o */
/* loaded from: classes.dex */
public final class C2927o {

    /* renamed from: a */
    private final String f12473a;

    /* renamed from: b */
    private final byte[] f12474b;

    /* renamed from: c */
    private final int f12475c;

    /* renamed from: d */
    private C2929q[] f12476d;

    /* renamed from: e */
    private final EnumC2913a f12477e;

    /* renamed from: f */
    private Map<EnumC2928p, Object> f12478f;

    /* renamed from: g */
    private final long f12479g;

    public C2927o(String str, byte[] bArr, int i, C2929q[] c2929qArr, EnumC2913a enumC2913a, long j) {
        this.f12473a = str;
        this.f12474b = bArr;
        this.f12475c = i;
        this.f12476d = c2929qArr;
        this.f12477e = enumC2913a;
        this.f12478f = null;
        this.f12479g = j;
    }

    public C2927o(String str, byte[] bArr, C2929q[] c2929qArr, EnumC2913a enumC2913a) {
        this(str, bArr, c2929qArr, enumC2913a, System.currentTimeMillis());
    }

    public C2927o(String str, byte[] bArr, C2929q[] c2929qArr, EnumC2913a enumC2913a, long j) {
        this(str, bArr, bArr == null ? 0 : bArr.length * 8, c2929qArr, enumC2913a, j);
    }

    /* renamed from: a */
    public void mo10141a(C2929q[] c2929qArr) {
        C2929q[] c2929qArr2 = this.f12476d;
        if (c2929qArr2 == null) {
            this.f12476d = c2929qArr;
        } else if (c2929qArr == null || c2929qArr.length <= 0) {
        } else {
            C2929q[] c2929qArr3 = new C2929q[c2929qArr2.length + c2929qArr.length];
            System.arraycopy(c2929qArr2, 0, c2929qArr3, 0, c2929qArr2.length);
            System.arraycopy(c2929qArr, 0, c2929qArr3, c2929qArr2.length, c2929qArr.length);
            this.f12476d = c2929qArr3;
        }
    }

    /* renamed from: b */
    public EnumC2913a mo10142b() {
        return this.f12477e;
    }

    /* renamed from: c */
    public byte[] mo10143c() {
        return this.f12474b;
    }

    /* renamed from: d */
    public Map<EnumC2928p, Object> mo10144d() {
        return this.f12478f;
    }

    /* renamed from: e */
    public C2929q[] mo10145e() {
        return this.f12476d;
    }

    /* renamed from: f */
    public String mo10146f() {
        return this.f12473a;
    }

    /* renamed from: g */
    public void mo10147g(Map<EnumC2928p, Object> map) {
        if (map != null) {
            Map<EnumC2928p, Object> map2 = this.f12478f;
            if (map2 == null) {
                this.f12478f = map;
            } else {
                map2.putAll(map);
            }
        }
    }

    /* renamed from: h */
    public void mo10148h(EnumC2928p enumC2928p, Object obj) {
        if (this.f12478f == null) {
            this.f12478f = new EnumMap(EnumC2928p.class);
        }
        this.f12478f.put(enumC2928p, obj);
    }

    public String toString() {
        return this.f12473a;
    }
}
