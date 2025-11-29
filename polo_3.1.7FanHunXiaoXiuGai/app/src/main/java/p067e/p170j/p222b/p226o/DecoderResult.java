package p067e.p170j.p222b.p226o;

import java.util.List;

/* renamed from: e.j.b.o.d */
/* loaded from: classes.dex */
public final class DecoderResult {

    /* renamed from: a */
    public final byte[] f16680a;

    /* renamed from: b */
    public int f16681b;

    /* renamed from: c */
    public final String f16682c;

    /* renamed from: d */
    public final List<byte[]> f16683d;

    /* renamed from: e */
    public final String f16684e;

    /* renamed from: f */
    public Object f16685f;

    /* renamed from: g */
    public final int f16686g;

    /* renamed from: h */
    public final int f16687h;

    public DecoderResult(byte[] bArr, String str, List<byte[]> list, String str2) {
        this(bArr, str, list, str2, -1, -1);
    }

    /* renamed from: a */
    public void m5803a(int i) {
        this.f16681b = i;
    }

    /* renamed from: a */
    public void m5802a(Integer num) {
    }

    /* renamed from: b */
    public String m5800b() {
        return this.f16684e;
    }

    /* renamed from: b */
    public void m5799b(Integer num) {
    }

    /* renamed from: c */
    public int m5798c() {
        return this.f16681b;
    }

    /* renamed from: d */
    public Object m5797d() {
        return this.f16685f;
    }

    /* renamed from: e */
    public byte[] m5796e() {
        return this.f16680a;
    }

    /* renamed from: f */
    public int m5795f() {
        return this.f16686g;
    }

    /* renamed from: g */
    public int m5794g() {
        return this.f16687h;
    }

    /* renamed from: h */
    public String m5793h() {
        return this.f16682c;
    }

    /* renamed from: i */
    public boolean m5792i() {
        return this.f16686g >= 0 && this.f16687h >= 0;
    }

    public DecoderResult(byte[] bArr, String str, List<byte[]> list, String str2, int i, int i2) {
        this.f16680a = bArr;
        this.f16681b = bArr == null ? 0 : bArr.length * 8;
        this.f16682c = str;
        this.f16683d = list;
        this.f16684e = str2;
        this.f16686g = i2;
        this.f16687h = i;
    }

    /* renamed from: a */
    public List<byte[]> m5804a() {
        return this.f16683d;
    }

    /* renamed from: a */
    public void m5801a(Object obj) {
        this.f16685f = obj;
    }
}
