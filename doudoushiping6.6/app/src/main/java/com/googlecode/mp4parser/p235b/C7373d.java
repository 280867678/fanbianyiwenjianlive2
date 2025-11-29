package com.googlecode.mp4parser.p235b;

import com.googlecode.mp4parser.AbstractC7231a;
import com.googlecode.mp4parser.p228a.AbstractC7232a;
import com.googlecode.mp4parser.p235b.p242g.p243a.C7396c;
import com.googlecode.mp4parser.p235b.p242g.p243a.C7397d;
import com.p117c.p118a.C3928g;
import com.p117c.p118a.C3930i;
import java.nio.ByteBuffer;

/* renamed from: com.googlecode.mp4parser.b.d */
/* loaded from: classes4.dex */
public class C7373d extends AbstractC7231a {

    /* renamed from: a */
    public static final String f24488a = "ddts";

    /* renamed from: b */
    long f24489b;

    /* renamed from: c */
    long f24490c;

    /* renamed from: d */
    long f24491d;

    /* renamed from: e */
    int f24492e;

    /* renamed from: f */
    int f24493f;

    /* renamed from: o */
    int f24494o;

    /* renamed from: p */
    int f24495p;

    /* renamed from: q */
    int f24496q;

    /* renamed from: r */
    int f24497r;

    /* renamed from: s */
    int f24498s;

    /* renamed from: t */
    int f24499t;

    /* renamed from: u */
    int f24500u;

    /* renamed from: v */
    int f24501v;

    /* renamed from: w */
    int f24502w;

    /* renamed from: x */
    int f24503x;

    /* renamed from: y */
    int f24504y;

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: d */
    protected long mo45215d() {
        return 20L;
    }

    public C7373d() {
        super(f24488a);
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: a */
    public void mo45217a(ByteBuffer byteBuffer) {
        this.f24489b = C3928g.m57280b(byteBuffer);
        this.f24490c = C3928g.m57280b(byteBuffer);
        this.f24491d = C3928g.m57280b(byteBuffer);
        this.f24492e = C3928g.m57276f(byteBuffer);
        C7396c cVar = new C7396c(byteBuffer);
        this.f24493f = cVar.m45403a(2);
        this.f24494o = cVar.m45403a(5);
        this.f24495p = cVar.m45403a(1);
        this.f24496q = cVar.m45403a(6);
        this.f24497r = cVar.m45403a(14);
        this.f24498s = cVar.m45403a(1);
        this.f24499t = cVar.m45403a(3);
        this.f24500u = cVar.m45403a(16);
        this.f24501v = cVar.m45403a(1);
        this.f24502w = cVar.m45403a(1);
        this.f24503x = cVar.m45403a(1);
        this.f24504y = cVar.m45403a(5);
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: b */
    protected void mo45216b(ByteBuffer byteBuffer) {
        C3930i.m57260b(byteBuffer, this.f24489b);
        C3930i.m57260b(byteBuffer, this.f24490c);
        C3930i.m57260b(byteBuffer, this.f24491d);
        C3930i.m57254d(byteBuffer, this.f24492e);
        C7397d dVar = new C7397d(byteBuffer);
        dVar.m45399a(this.f24493f, 2);
        dVar.m45399a(this.f24494o, 5);
        dVar.m45399a(this.f24495p, 1);
        dVar.m45399a(this.f24496q, 6);
        dVar.m45399a(this.f24497r, 14);
        dVar.m45399a(this.f24498s, 1);
        dVar.m45399a(this.f24499t, 3);
        dVar.m45399a(this.f24500u, 16);
        dVar.m45399a(this.f24501v, 1);
        dVar.m45399a(this.f24502w, 1);
        dVar.m45399a(this.f24503x, 1);
        dVar.m45399a(this.f24504y, 5);
    }

    /* renamed from: a */
    public long m45555a() {
        return this.f24491d;
    }

    /* renamed from: a */
    public void m45553a(long j) {
        this.f24491d = j;
    }

    /* renamed from: b */
    public long m45552b() {
        return this.f24489b;
    }

    /* renamed from: b */
    public void m45550b(long j) {
        this.f24489b = j;
    }

    /* renamed from: c */
    public long m45549c() {
        return this.f24490c;
    }

    /* renamed from: c */
    public void m45547c(long j) {
        this.f24490c = j;
    }

    /* renamed from: i */
    public int m45541i() {
        return this.f24492e;
    }

    /* renamed from: a */
    public void m45554a(int i) {
        this.f24492e = i;
    }

    /* renamed from: j */
    public int m45539j() {
        return this.f24493f;
    }

    /* renamed from: b */
    public void m45551b(int i) {
        this.f24493f = i;
    }

    /* renamed from: k */
    public int m45537k() {
        return this.f24494o;
    }

    /* renamed from: c */
    public void m45548c(int i) {
        this.f24494o = i;
    }

    /* renamed from: l */
    public int m45535l() {
        return this.f24495p;
    }

    /* renamed from: d */
    public void m45546d(int i) {
        this.f24495p = i;
    }

    /* renamed from: m */
    public int m45533m() {
        return this.f24496q;
    }

    /* renamed from: e */
    public void m45545e(int i) {
        this.f24496q = i;
    }

    /* renamed from: n */
    public int m45531n() {
        return this.f24497r;
    }

    /* renamed from: f */
    public void m45544f(int i) {
        this.f24497r = i;
    }

    /* renamed from: o */
    public int m45530o() {
        return this.f24498s;
    }

    /* renamed from: g */
    public void m45543g(int i) {
        this.f24498s = i;
    }

    /* renamed from: p */
    public int m45529p() {
        return this.f24499t;
    }

    /* renamed from: h */
    public void m45542h(int i) {
        this.f24499t = i;
    }

    /* renamed from: q */
    public int m45528q() {
        return this.f24500u;
    }

    /* renamed from: i */
    public void m45540i(int i) {
        this.f24500u = i;
    }

    /* renamed from: r */
    public int m45527r() {
        return this.f24501v;
    }

    /* renamed from: j */
    public void m45538j(int i) {
        this.f24501v = i;
    }

    /* renamed from: s */
    public int m45526s() {
        return this.f24502w;
    }

    /* renamed from: k */
    public void m45536k(int i) {
        this.f24502w = i;
    }

    /* renamed from: t */
    public int m45525t() {
        return this.f24504y;
    }

    /* renamed from: l */
    public void m45534l(int i) {
        this.f24504y = i;
    }

    /* renamed from: u */
    public int m45524u() {
        return this.f24503x;
    }

    /* renamed from: m */
    public void m45532m(int i) {
        this.f24503x = i;
    }

    @AbstractC7232a
    /* renamed from: z */
    public int[] m45523z() {
        int i;
        int i2;
        int q = m45528q();
        if ((q & 1) == 1) {
            i2 = 1;
            i = 4;
        } else {
            i2 = 0;
            i = 0;
        }
        if ((q & 2) == 2) {
            i2 += 2;
            i = i | 1 | 2;
        }
        if ((q & 4) == 4) {
            i2 += 2;
            i = i | 16 | 32;
        }
        if ((q & 8) == 8) {
            i2++;
            i |= 8;
        }
        if ((q & 16) == 16) {
            i2++;
            i |= 256;
        }
        if ((q & 32) == 32) {
            i2 += 2;
            i = i | 4096 | 16384;
        }
        if ((q & 64) == 64) {
            i2 += 2;
            i = i | 16 | 32;
        }
        if ((q & 128) == 128) {
            i2++;
            i |= 8192;
        }
        if ((q & 256) == 256) {
            i2++;
            i |= 2048;
        }
        if ((q & 512) == 512) {
            i2 += 2;
            i = i | 64 | 128;
        }
        if ((q & 1024) == 1024) {
            i2 += 2;
            i = i | 512 | 1024;
        }
        if ((q & 2048) == 2048) {
            i2 += 2;
            i = i | 16 | 32;
        }
        if ((q & 4096) == 4096) {
            i2++;
            i |= 8;
        }
        if ((q & 8192) == 8192) {
            i2 += 2;
            i = i | 16 | 32;
        }
        if ((q & 16384) == 16384) {
            i2++;
            i |= 65536;
        }
        if ((32768 & q) == 32768) {
            i2 += 2;
            i = 131072 | 32768 | i;
        }
        if ((65536 & q) == 65536) {
            i2++;
        }
        if ((q & 131072) == 131072) {
            i2 += 2;
        }
        return new int[]{i2, i};
    }
}
