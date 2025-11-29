package e.j.b.o;

import java.util.List;

/* compiled from: DecoderResult.java */
/* loaded from: classes.dex */
public final class d {

    /* renamed from: a  reason: collision with root package name */
    public final byte[] f11058a;

    /* renamed from: b  reason: collision with root package name */
    public int f11059b;

    /* renamed from: c  reason: collision with root package name */
    public final String f11060c;

    /* renamed from: d  reason: collision with root package name */
    public final List<byte[]> f11061d;

    /* renamed from: e  reason: collision with root package name */
    public final String f11062e;

    /* renamed from: f  reason: collision with root package name */
    public Object f11063f;

    /* renamed from: g  reason: collision with root package name */
    public final int f11064g;

    /* renamed from: h  reason: collision with root package name */
    public final int f11065h;

    public d(byte[] bArr, String str, List<byte[]> list, String str2) {
        this(bArr, str, list, str2, -1, -1);
    }

    public void a(int i2) {
        this.f11059b = i2;
    }

    public void a(Integer num) {
    }

    public String b() {
        return this.f11062e;
    }

    public void b(Integer num) {
    }

    public int c() {
        return this.f11059b;
    }

    public Object d() {
        return this.f11063f;
    }

    public byte[] e() {
        return this.f11058a;
    }

    public int f() {
        return this.f11064g;
    }

    public int g() {
        return this.f11065h;
    }

    public String h() {
        return this.f11060c;
    }

    public boolean i() {
        return this.f11064g >= 0 && this.f11065h >= 0;
    }

    public d(byte[] bArr, String str, List<byte[]> list, String str2, int i2, int i3) {
        this.f11058a = bArr;
        this.f11059b = bArr == null ? 0 : bArr.length * 8;
        this.f11060c = str;
        this.f11061d = list;
        this.f11062e = str2;
        this.f11064g = i3;
        this.f11065h = i2;
    }

    public List<byte[]> a() {
        return this.f11061d;
    }

    public void a(Object obj) {
        this.f11063f = obj;
    }
}
