package e.j.a.a.m0.y;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.drm.DrmInitData;
import e.j.a.a.m0.i;
import e.j.a.a.m0.q;
import e.j.a.a.m0.y.e0;
import e.j.a.a.w0.s;
import e.j.a.a.w0.v;
import e.j.a.a.w0.w;
import java.util.Collections;

/* compiled from: H265Reader.java */
/* loaded from: classes.dex */
public final class o implements l {

    /* renamed from: a  reason: collision with root package name */
    public final z f9679a;

    /* renamed from: b  reason: collision with root package name */
    public String f9680b;

    /* renamed from: c  reason: collision with root package name */
    public q f9681c;

    /* renamed from: d  reason: collision with root package name */
    public a f9682d;

    /* renamed from: e  reason: collision with root package name */
    public boolean f9683e;
    public long l;
    public long m;

    /* renamed from: f  reason: collision with root package name */
    public final boolean[] f9684f = new boolean[3];

    /* renamed from: g  reason: collision with root package name */
    public final s f9685g = new s(32, 128);

    /* renamed from: h  reason: collision with root package name */
    public final s f9686h = new s(33, 128);

    /* renamed from: i  reason: collision with root package name */
    public final s f9687i = new s(34, 128);
    public final s j = new s(39, 128);
    public final s k = new s(40, 128);
    public final v n = new v();

    public o(z zVar) {
        this.f9679a = zVar;
    }

    @Override // e.j.a.a.m0.y.l
    public void a() {
        s.a(this.f9684f);
        this.f9685g.b();
        this.f9686h.b();
        this.f9687i.b();
        this.j.b();
        this.k.b();
        this.f9682d.a();
        this.l = 0L;
    }

    @Override // e.j.a.a.m0.y.l
    public void b() {
    }

    public final void b(long j, int i2, int i3, long j2) {
        if (this.f9683e) {
            this.f9682d.a(j, i2, i3, j2);
        } else {
            this.f9685g.b(i3);
            this.f9686h.b(i3);
            this.f9687i.b(i3);
        }
        this.j.b(i3);
        this.k.b(i3);
    }

    /* compiled from: H265Reader.java */
    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public final q f9688a;

        /* renamed from: b  reason: collision with root package name */
        public long f9689b;

        /* renamed from: c  reason: collision with root package name */
        public boolean f9690c;

        /* renamed from: d  reason: collision with root package name */
        public int f9691d;

        /* renamed from: e  reason: collision with root package name */
        public long f9692e;

        /* renamed from: f  reason: collision with root package name */
        public boolean f9693f;

        /* renamed from: g  reason: collision with root package name */
        public boolean f9694g;

        /* renamed from: h  reason: collision with root package name */
        public boolean f9695h;

        /* renamed from: i  reason: collision with root package name */
        public boolean f9696i;
        public boolean j;
        public long k;
        public long l;
        public boolean m;

        public a(q qVar) {
            this.f9688a = qVar;
        }

        public void a() {
            this.f9693f = false;
            this.f9694g = false;
            this.f9695h = false;
            this.f9696i = false;
            this.j = false;
        }

        public void a(long j, int i2, int i3, long j2) {
            this.f9694g = false;
            this.f9695h = false;
            this.f9692e = j2;
            this.f9691d = 0;
            this.f9689b = j;
            boolean z = true;
            if (i3 >= 32) {
                if (!this.j && this.f9696i) {
                    a(i2);
                    this.f9696i = false;
                }
                if (i3 <= 34) {
                    this.f9695h = !this.j;
                    this.j = true;
                }
            }
            this.f9690c = i3 >= 16 && i3 <= 21;
            if (!this.f9690c && i3 > 9) {
                z = false;
            }
            this.f9693f = z;
        }

        public void a(byte[] bArr, int i2, int i3) {
            if (this.f9693f) {
                int i4 = this.f9691d;
                int i5 = (i2 + 2) - i4;
                if (i5 < i3) {
                    this.f9694g = (bArr[i5] & 128) != 0;
                    this.f9693f = false;
                    return;
                }
                this.f9691d = i4 + (i3 - i2);
            }
        }

        public void a(long j, int i2) {
            if (this.j && this.f9694g) {
                this.m = this.f9690c;
                this.j = false;
            } else if (this.f9695h || this.f9694g) {
                if (this.f9696i) {
                    a(i2 + ((int) (j - this.f9689b)));
                }
                this.k = this.f9689b;
                this.l = this.f9692e;
                this.f9696i = true;
                this.m = this.f9690c;
            }
        }

        public final void a(int i2) {
            boolean z = this.m;
            this.f9688a.a(this.l, z ? 1 : 0, (int) (this.f9689b - this.k), i2, null);
        }
    }

    public static void b(w wVar) {
        int f2 = wVar.f();
        boolean z = false;
        int i2 = 0;
        for (int i3 = 0; i3 < f2; i3++) {
            if (i3 != 0) {
                z = wVar.c();
            }
            if (z) {
                wVar.g();
                wVar.f();
                for (int i4 = 0; i4 <= i2; i4++) {
                    if (wVar.c()) {
                        wVar.g();
                    }
                }
            } else {
                int f3 = wVar.f();
                int f4 = wVar.f();
                i2 = f3 + f4;
                for (int i5 = 0; i5 < f3; i5++) {
                    wVar.f();
                    wVar.g();
                }
                for (int i6 = 0; i6 < f4; i6++) {
                    wVar.f();
                    wVar.g();
                }
            }
        }
    }

    @Override // e.j.a.a.m0.y.l
    public void a(i iVar, e0.d dVar) {
        dVar.a();
        this.f9680b = dVar.b();
        this.f9681c = iVar.a(dVar.c(), 2);
        this.f9682d = new a(this.f9681c);
        this.f9679a.a(iVar, dVar);
    }

    @Override // e.j.a.a.m0.y.l
    public void a(long j, int i2) {
        this.m = j;
    }

    @Override // e.j.a.a.m0.y.l
    public void a(v vVar) {
        while (vVar.a() > 0) {
            int c2 = vVar.c();
            int d2 = vVar.d();
            byte[] bArr = vVar.f10906a;
            this.l += vVar.a();
            this.f9681c.a(vVar, vVar.a());
            while (c2 < d2) {
                int a2 = s.a(bArr, c2, d2, this.f9684f);
                if (a2 == d2) {
                    a(bArr, c2, d2);
                    return;
                }
                int a3 = s.a(bArr, a2);
                int i2 = a2 - c2;
                if (i2 > 0) {
                    a(bArr, c2, a2);
                }
                int i3 = d2 - a2;
                long j = this.l - i3;
                a(j, i3, i2 < 0 ? -i2 : 0, this.m);
                b(j, i3, a3, this.m);
                c2 = a2 + 3;
            }
        }
    }

    public final void a(byte[] bArr, int i2, int i3) {
        if (this.f9683e) {
            this.f9682d.a(bArr, i2, i3);
        } else {
            this.f9685g.a(bArr, i2, i3);
            this.f9686h.a(bArr, i2, i3);
            this.f9687i.a(bArr, i2, i3);
        }
        this.j.a(bArr, i2, i3);
        this.k.a(bArr, i2, i3);
    }

    public final void a(long j, int i2, int i3, long j2) {
        if (this.f9683e) {
            this.f9682d.a(j, i2);
        } else {
            this.f9685g.a(i3);
            this.f9686h.a(i3);
            this.f9687i.a(i3);
            if (this.f9685g.a() && this.f9686h.a() && this.f9687i.a()) {
                this.f9681c.a(a(this.f9680b, this.f9685g, this.f9686h, this.f9687i));
                this.f9683e = true;
            }
        }
        if (this.j.a(i3)) {
            s sVar = this.j;
            this.n.a(this.j.f9724d, s.c(sVar.f9724d, sVar.f9725e));
            this.n.f(5);
            this.f9679a.a(j2, this.n);
        }
        if (this.k.a(i3)) {
            s sVar2 = this.k;
            this.n.a(this.k.f9724d, s.c(sVar2.f9724d, sVar2.f9725e));
            this.n.f(5);
            this.f9679a.a(j2, this.n);
        }
    }

    public static Format a(String str, s sVar, s sVar2, s sVar3) {
        int i2 = sVar.f9725e;
        byte[] bArr = new byte[sVar2.f9725e + i2 + sVar3.f9725e];
        System.arraycopy(sVar.f9724d, 0, bArr, 0, i2);
        System.arraycopy(sVar2.f9724d, 0, bArr, sVar.f9725e, sVar2.f9725e);
        System.arraycopy(sVar3.f9724d, 0, bArr, sVar.f9725e + sVar2.f9725e, sVar3.f9725e);
        w wVar = new w(sVar2.f9724d, 0, sVar2.f9725e);
        wVar.d(44);
        int b2 = wVar.b(3);
        wVar.g();
        wVar.d(88);
        wVar.d(8);
        int i3 = 0;
        for (int i4 = 0; i4 < b2; i4++) {
            if (wVar.c()) {
                i3 += 89;
            }
            if (wVar.c()) {
                i3 += 8;
            }
        }
        wVar.d(i3);
        if (b2 > 0) {
            wVar.d((8 - b2) * 2);
        }
        wVar.f();
        int f2 = wVar.f();
        if (f2 == 3) {
            wVar.g();
        }
        int f3 = wVar.f();
        int f4 = wVar.f();
        if (wVar.c()) {
            int f5 = wVar.f();
            int f6 = wVar.f();
            int f7 = wVar.f();
            int f8 = wVar.f();
            f3 -= ((f2 == 1 || f2 == 2) ? 2 : 1) * (f5 + f6);
            f4 -= (f2 == 1 ? 2 : 1) * (f7 + f8);
        }
        wVar.f();
        wVar.f();
        int f9 = wVar.f();
        for (int i5 = wVar.c() ? 0 : b2; i5 <= b2; i5++) {
            wVar.f();
            wVar.f();
            wVar.f();
        }
        wVar.f();
        wVar.f();
        wVar.f();
        wVar.f();
        wVar.f();
        wVar.f();
        if (wVar.c() && wVar.c()) {
            a(wVar);
        }
        wVar.d(2);
        if (wVar.c()) {
            wVar.d(8);
            wVar.f();
            wVar.f();
            wVar.g();
        }
        b(wVar);
        if (wVar.c()) {
            for (int i6 = 0; i6 < wVar.f(); i6++) {
                wVar.d(f9 + 4 + 1);
            }
        }
        wVar.d(2);
        float f10 = 1.0f;
        if (wVar.c() && wVar.c()) {
            int b3 = wVar.b(8);
            if (b3 == 255) {
                int b4 = wVar.b(16);
                int b5 = wVar.b(16);
                if (!(b4 == 0 || b5 == 0)) {
                    f10 = b4 / b5;
                }
            } else {
                float[] fArr = s.f10887b;
                if (b3 < fArr.length) {
                    f10 = fArr[b3];
                } else {
                    e.j.a.a.w0.o.d("H265Reader", "Unexpected aspect_ratio_idc value: " + b3);
                }
            }
            return Format.a(str, "video/hevc", (String) null, -1, -1, f3, f4, -1.0f, Collections.singletonList(bArr), -1, f10, (DrmInitData) null);
        }
        f10 = 1.0f;
        return Format.a(str, "video/hevc", (String) null, -1, -1, f3, f4, -1.0f, Collections.singletonList(bArr), -1, f10, (DrmInitData) null);
    }

    public static void a(w wVar) {
        for (int i2 = 0; i2 < 4; i2++) {
            int i3 = 0;
            while (i3 < 6) {
                if (!wVar.c()) {
                    wVar.f();
                } else {
                    int min = Math.min(64, 1 << ((i2 << 1) + 4));
                    if (i2 > 1) {
                        wVar.e();
                    }
                    for (int i4 = 0; i4 < min; i4++) {
                        wVar.e();
                    }
                }
                int i5 = 3;
                if (i2 != 3) {
                    i5 = 1;
                }
                i3 += i5;
            }
        }
    }
}
