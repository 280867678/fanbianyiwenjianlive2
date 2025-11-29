package p063c.p118i.p195d.p199u;

import java.util.List;

/* renamed from: c.i.d.u.e */
/* loaded from: classes.dex */
public final class C2961e {

    /* renamed from: a */
    private final byte[] f12516a;

    /* renamed from: b */
    private int f12517b;

    /* renamed from: c */
    private final String f12518c;

    /* renamed from: d */
    private final List<byte[]> f12519d;

    /* renamed from: e */
    private final String f12520e;

    /* renamed from: f */
    private Integer f12521f;

    /* renamed from: g */
    private Integer f12522g;

    /* renamed from: h */
    private Object f12523h;

    /* renamed from: i */
    private final int f12524i;

    /* renamed from: j */
    private final int f12525j;

    public C2961e(byte[] bArr, String str, List<byte[]> list, String str2) {
        this(bArr, str, list, str2, -1, -1);
    }

    public C2961e(byte[] bArr, String str, List<byte[]> list, String str2, int i, int i2) {
        this.f12516a = bArr;
        this.f12517b = bArr == null ? 0 : bArr.length * 8;
        this.f12518c = str;
        this.f12519d = list;
        this.f12520e = str2;
        this.f12524i = i2;
        this.f12525j = i;
    }

    /* renamed from: a */
    public List<byte[]> m15659a() {
        return this.f12519d;
    }

    /* renamed from: b */
    public String m15658b() {
        return this.f12520e;
    }

    /* renamed from: c */
    public int m15657c() {
        return this.f12517b;
    }

    /* renamed from: d */
    public Object m15656d() {
        return this.f12523h;
    }

    /* renamed from: e */
    public byte[] m15655e() {
        return this.f12516a;
    }

    /* renamed from: f */
    public int m15654f() {
        return this.f12524i;
    }

    /* renamed from: g */
    public int m15653g() {
        return this.f12525j;
    }

    /* renamed from: h */
    public String m15652h() {
        return this.f12518c;
    }

    /* renamed from: i */
    public boolean m15651i() {
        return this.f12524i >= 0 && this.f12525j >= 0;
    }

    /* renamed from: j */
    public void m15650j(Integer num) {
        this.f12522g = num;
    }

    /* renamed from: k */
    public void m15649k(Integer num) {
        this.f12521f = num;
    }

    /* renamed from: l */
    public void m15648l(int i) {
        this.f12517b = i;
    }

    /* renamed from: m */
    public void m15647m(Object obj) {
        this.f12523h = obj;
    }
}
