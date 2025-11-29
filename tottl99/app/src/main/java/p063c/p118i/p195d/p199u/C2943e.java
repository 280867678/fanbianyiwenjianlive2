package p063c.p118i.p195d.p199u;

import java.util.List;

/* renamed from: c.i.d.u.e */
/* loaded from: classes.dex */
public final class C2943e {

    /* renamed from: a */
    private final byte[] f12510a;

    /* renamed from: b */
    private int f12511b;

    /* renamed from: c */
    private final String f12512c;

    /* renamed from: d */
    private final List<byte[]> f12513d;

    /* renamed from: e */
    private final String f12514e;

    /* renamed from: f */
    private Integer f12515f;

    /* renamed from: g */
    private Integer f12516g;

    /* renamed from: h */
    private Object f12517h;

    /* renamed from: i */
    private final int f12518i;

    /* renamed from: j */
    private final int f12519j;

    public C2943e(byte[] bArr, String str, List<byte[]> list, String str2) {
        this(bArr, str, list, str2, -1, -1);
    }

    public C2943e(byte[] bArr, String str, List<byte[]> list, String str2, int i, int i2) {
        this.f12510a = bArr;
        this.f12511b = bArr == null ? 0 : bArr.length * 8;
        this.f12512c = str;
        this.f12513d = list;
        this.f12514e = str2;
        this.f12518i = i2;
        this.f12519j = i;
    }

    /* renamed from: a */
    public List<byte[]> mo10209a() {
        return this.f12513d;
    }

    /* renamed from: b */
    public String mo10210b() {
        return this.f12514e;
    }

    /* renamed from: c */
    public int mo10211c() {
        return this.f12511b;
    }

    /* renamed from: d */
    public Object mo10212d() {
        return this.f12517h;
    }

    /* renamed from: e */
    public byte[] mo10213e() {
        return this.f12510a;
    }

    /* renamed from: f */
    public int mo10214f() {
        return this.f12518i;
    }

    /* renamed from: g */
    public int mo10215g() {
        return this.f12519j;
    }

    /* renamed from: h */
    public String mo10216h() {
        return this.f12512c;
    }

    /* renamed from: i */
    public boolean mo10217i() {
        return this.f12518i >= 0 && this.f12519j >= 0;
    }

    /* renamed from: j */
    public void mo10218j(Integer num) {
        this.f12516g = num;
    }

    /* renamed from: k */
    public void mo10219k(Integer num) {
        this.f12515f = num;
    }

    /* renamed from: l */
    public void mo10220l(int i) {
        this.f12511b = i;
    }

    /* renamed from: m */
    public void mo10221m(Object obj) {
        this.f12517h = obj;
    }
}
