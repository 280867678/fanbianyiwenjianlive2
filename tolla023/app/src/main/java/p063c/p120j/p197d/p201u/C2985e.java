package p063c.p120j.p197d.p201u;

import java.util.List;

/* renamed from: c.j.d.u.e */
/* loaded from: classes.dex */
public final class C2985e {

    /* renamed from: a */
    private final byte[] f12544a;

    /* renamed from: b */
    private int f12545b;

    /* renamed from: c */
    private final String f12546c;

    /* renamed from: d */
    private final List<byte[]> f12547d;

    /* renamed from: e */
    private final String f12548e;

    /* renamed from: f */
    private Integer f12549f;

    /* renamed from: g */
    private Integer f12550g;

    /* renamed from: h */
    private Object f12551h;

    /* renamed from: i */
    private final int f12552i;

    /* renamed from: j */
    private final int f12553j;

    public C2985e(byte[] bArr, String str, List<byte[]> list, String str2) {
        this(bArr, str, list, str2, -1, -1);
    }

    public C2985e(byte[] bArr, String str, List<byte[]> list, String str2, int i, int i2) {
        this.f12544a = bArr;
        this.f12545b = bArr == null ? 0 : bArr.length * 8;
        this.f12546c = str;
        this.f12547d = list;
        this.f12548e = str2;
        this.f12552i = i2;
        this.f12553j = i;
    }

    /* renamed from: a */
    public List<byte[]> m16666a() {
        return this.f12547d;
    }

    /* renamed from: b */
    public String m16665b() {
        return this.f12548e;
    }

    /* renamed from: c */
    public int m16664c() {
        return this.f12545b;
    }

    /* renamed from: d */
    public Object m16663d() {
        return this.f12551h;
    }

    /* renamed from: e */
    public byte[] m16662e() {
        return this.f12544a;
    }

    /* renamed from: f */
    public int m16661f() {
        return this.f12552i;
    }

    /* renamed from: g */
    public int m16660g() {
        return this.f12553j;
    }

    /* renamed from: h */
    public String m16659h() {
        return this.f12546c;
    }

    /* renamed from: i */
    public boolean m16658i() {
        return this.f12552i >= 0 && this.f12553j >= 0;
    }

    /* renamed from: j */
    public void m16657j(Integer num) {
        this.f12550g = num;
    }

    /* renamed from: k */
    public void m16656k(Integer num) {
        this.f12549f = num;
    }

    /* renamed from: l */
    public void m16655l(int i) {
        this.f12545b = i;
    }

    /* renamed from: m */
    public void m16654m(Object obj) {
        this.f12551h = obj;
    }
}
