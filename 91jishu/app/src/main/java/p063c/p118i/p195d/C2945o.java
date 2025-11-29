package p063c.p118i.p195d;

import java.util.EnumMap;
import java.util.Map;

/* renamed from: c.i.d.o */
/* loaded from: classes.dex */
public final class C2945o {

    /* renamed from: a */
    private final String f12479a;

    /* renamed from: b */
    private final byte[] f12480b;

    /* renamed from: c */
    private final int f12481c;

    /* renamed from: d */
    private C2947q[] f12482d;

    /* renamed from: e */
    private final EnumC2931a f12483e;

    /* renamed from: f */
    private Map<EnumC2946p, Object> f12484f;

    /* renamed from: g */
    private final long f12485g;

    public C2945o(String str, byte[] bArr, int i, C2947q[] c2947qArr, EnumC2931a enumC2931a, long j) {
        this.f12479a = str;
        this.f12480b = bArr;
        this.f12481c = i;
        this.f12482d = c2947qArr;
        this.f12483e = enumC2931a;
        this.f12484f = null;
        this.f12485g = j;
    }

    public C2945o(String str, byte[] bArr, C2947q[] c2947qArr, EnumC2931a enumC2931a) {
        this(str, bArr, c2947qArr, enumC2931a, System.currentTimeMillis());
    }

    public C2945o(String str, byte[] bArr, C2947q[] c2947qArr, EnumC2931a enumC2931a, long j) {
        this(str, bArr, bArr == null ? 0 : bArr.length * 8, c2947qArr, enumC2931a, j);
    }

    /* renamed from: a */
    public void m15745a(C2947q[] c2947qArr) {
        C2947q[] c2947qArr2 = this.f12482d;
        if (c2947qArr2 == null) {
            this.f12482d = c2947qArr;
        } else if (c2947qArr == null || c2947qArr.length <= 0) {
        } else {
            C2947q[] c2947qArr3 = new C2947q[c2947qArr2.length + c2947qArr.length];
            System.arraycopy(c2947qArr2, 0, c2947qArr3, 0, c2947qArr2.length);
            System.arraycopy(c2947qArr, 0, c2947qArr3, c2947qArr2.length, c2947qArr.length);
            this.f12482d = c2947qArr3;
        }
    }

    /* renamed from: b */
    public EnumC2931a m15744b() {
        return this.f12483e;
    }

    /* renamed from: c */
    public byte[] m15743c() {
        return this.f12480b;
    }

    /* renamed from: d */
    public Map<EnumC2946p, Object> m15742d() {
        return this.f12484f;
    }

    /* renamed from: e */
    public C2947q[] m15741e() {
        return this.f12482d;
    }

    /* renamed from: f */
    public String m15740f() {
        return this.f12479a;
    }

    /* renamed from: g */
    public void m15739g(Map<EnumC2946p, Object> map) {
        if (map != null) {
            Map<EnumC2946p, Object> map2 = this.f12484f;
            if (map2 == null) {
                this.f12484f = map;
            } else {
                map2.putAll(map);
            }
        }
    }

    /* renamed from: h */
    public void m15738h(EnumC2946p enumC2946p, Object obj) {
        if (this.f12484f == null) {
            this.f12484f = new EnumMap(EnumC2946p.class);
        }
        this.f12484f.put(enumC2946p, obj);
    }

    public String toString() {
        return this.f12479a;
    }
}
