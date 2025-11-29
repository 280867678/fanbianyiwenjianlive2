package com.googlecode.mp4parser.p249d.p251b;

import com.googlecode.mp4parser.p249d.C7455b;
import java.io.IOException;
import java.io.InputStream;

/* renamed from: com.googlecode.mp4parser.d.b.a */
/* loaded from: classes4.dex */
public class C7456a {

    /* renamed from: b */
    protected static int f24918b;

    /* renamed from: a */
    int f24919a;

    /* renamed from: c */
    protected C7455b f24920c = new C7455b(50);

    /* renamed from: d */
    private InputStream f24921d;

    /* renamed from: e */
    private int f24922e;

    /* renamed from: f */
    private int f24923f;

    /* renamed from: h */
    public void m45181h() throws IOException {
    }

    public C7456a(InputStream inputStream) throws IOException {
        this.f24921d = inputStream;
        this.f24922e = inputStream.read();
        this.f24923f = inputStream.read();
    }

    /* renamed from: a */
    public boolean m45190a() throws IOException {
        return m45188b() == 1;
    }

    /* renamed from: b */
    public int m45188b() throws IOException {
        if (this.f24919a == 8) {
            m45179j();
            if (this.f24922e == -1) {
                return -1;
            }
        }
        int i = this.f24922e;
        int i2 = this.f24919a;
        int i3 = (i >> (7 - i2)) & 1;
        this.f24919a = i2 + 1;
        this.f24920c.m45193a(i3 == 0 ? '0' : '1');
        f24918b++;
        return i3;
    }

    /* renamed from: a */
    public long m45189a(int i) throws IOException {
        if (i <= 64) {
            long j = 0;
            for (int i2 = 0; i2 < i; i2++) {
                j = (j << 1) | m45188b();
            }
            return j;
        }
        throw new IllegalArgumentException("Can not readByte more then 64 bit");
    }

    /* renamed from: j */
    private void m45179j() throws IOException {
        this.f24922e = this.f24923f;
        this.f24923f = this.f24921d.read();
        this.f24919a = 0;
    }

    /* renamed from: c */
    public int m45186c() throws IOException {
        if (this.f24919a > 0) {
            m45179j();
        }
        int i = this.f24922e;
        m45179j();
        return i;
    }

    /* renamed from: d */
    public boolean m45185d() throws IOException {
        if (this.f24919a == 8) {
            m45179j();
        }
        int i = 1 << ((8 - this.f24919a) - 1);
        return this.f24922e != -1 && (this.f24923f != -1 || !((((i << 1) - 1) & this.f24922e) == i));
    }

    /* renamed from: e */
    public long m45184e() {
        return (f24918b * 8) + (this.f24919a % 8);
    }

    /* renamed from: f */
    public long m45183f() throws IOException {
        return m45189a(8 - this.f24919a);
    }

    /* renamed from: b */
    public int m45187b(int i) throws IOException {
        if (i <= 8) {
            if (this.f24919a == 8) {
                m45179j();
                if (this.f24922e == -1) {
                    return -1;
                }
            }
            int i2 = this.f24919a;
            int[] iArr = new int[16 - i2];
            int i3 = 0;
            while (i2 < 8) {
                i3++;
                iArr[i3] = (this.f24922e >> (7 - i2)) & 1;
                i2++;
            }
            for (int i4 = 0; i4 < 8; i4++) {
                i3++;
                iArr[i3] = (this.f24923f >> (7 - i4)) & 1;
            }
            int i5 = 0;
            for (int i6 = 0; i6 < i; i6++) {
                i5 = (i5 << 1) | iArr[i6];
            }
            return i5;
        }
        throw new IllegalArgumentException("N should be less then 8");
    }

    /* renamed from: g */
    public boolean m45182g() {
        return this.f24919a % 8 == 0;
    }

    /* renamed from: i */
    public int m45180i() {
        return this.f24919a;
    }
}
