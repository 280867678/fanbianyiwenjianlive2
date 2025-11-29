package e.j.a.a.m0.y;

import android.util.SparseArray;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.drm.DrmInitData;
import e.j.a.a.m0.i;
import e.j.a.a.m0.q;
import e.j.a.a.m0.y.e0;
import e.j.a.a.w0.h;
import e.j.a.a.w0.s;
import e.j.a.a.w0.v;
import e.j.a.a.w0.w;
import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: H264Reader.java */
/* loaded from: classes.dex */
public final class n implements l {

    /* renamed from: a  reason: collision with root package name */
    public final z f9652a;

    /* renamed from: b  reason: collision with root package name */
    public final boolean f9653b;

    /* renamed from: c  reason: collision with root package name */
    public final boolean f9654c;

    /* renamed from: g  reason: collision with root package name */
    public long f9658g;

    /* renamed from: i  reason: collision with root package name */
    public String f9660i;
    public q j;
    public b k;
    public boolean l;
    public long m;
    public boolean n;

    /* renamed from: h  reason: collision with root package name */
    public final boolean[] f9659h = new boolean[3];

    /* renamed from: d  reason: collision with root package name */
    public final s f9655d = new s(7, 128);

    /* renamed from: e  reason: collision with root package name */
    public final s f9656e = new s(8, 128);

    /* renamed from: f  reason: collision with root package name */
    public final s f9657f = new s(6, 128);
    public final v o = new v();

    /* compiled from: H264Reader.java */
    /* loaded from: classes.dex */
    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        public final q f9661a;

        /* renamed from: b  reason: collision with root package name */
        public final boolean f9662b;

        /* renamed from: c  reason: collision with root package name */
        public final boolean f9663c;

        /* renamed from: h  reason: collision with root package name */
        public int f9668h;

        /* renamed from: i  reason: collision with root package name */
        public int f9669i;
        public long j;
        public boolean k;
        public long l;
        public boolean o;
        public long p;
        public long q;
        public boolean r;

        /* renamed from: d  reason: collision with root package name */
        public final SparseArray<s.b> f9664d = new SparseArray<>();

        /* renamed from: e  reason: collision with root package name */
        public final SparseArray<s.a> f9665e = new SparseArray<>();
        public a m = new a();
        public a n = new a();

        /* renamed from: g  reason: collision with root package name */
        public byte[] f9667g = new byte[128];

        /* renamed from: f  reason: collision with root package name */
        public final w f9666f = new w(this.f9667g, 0, 0);

        /* compiled from: H264Reader.java */
        /* loaded from: classes.dex */
        public static final class a {

            /* renamed from: a  reason: collision with root package name */
            public boolean f9670a;

            /* renamed from: b  reason: collision with root package name */
            public boolean f9671b;

            /* renamed from: c  reason: collision with root package name */
            public s.b f9672c;

            /* renamed from: d  reason: collision with root package name */
            public int f9673d;

            /* renamed from: e  reason: collision with root package name */
            public int f9674e;

            /* renamed from: f  reason: collision with root package name */
            public int f9675f;

            /* renamed from: g  reason: collision with root package name */
            public int f9676g;

            /* renamed from: h  reason: collision with root package name */
            public boolean f9677h;

            /* renamed from: i  reason: collision with root package name */
            public boolean f9678i;
            public boolean j;
            public boolean k;
            public int l;
            public int m;
            public int n;
            public int o;
            public int p;

            public a() {
            }

            public boolean b() {
                int i2;
                return this.f9671b && ((i2 = this.f9674e) == 7 || i2 == 2);
            }

            public void a() {
                this.f9671b = false;
                this.f9670a = false;
            }

            public void a(int i2) {
                this.f9674e = i2;
                this.f9671b = true;
            }

            public void a(s.b bVar, int i2, int i3, int i4, int i5, boolean z, boolean z2, boolean z3, boolean z4, int i6, int i7, int i8, int i9, int i10) {
                this.f9672c = bVar;
                this.f9673d = i2;
                this.f9674e = i3;
                this.f9675f = i4;
                this.f9676g = i5;
                this.f9677h = z;
                this.f9678i = z2;
                this.j = z3;
                this.k = z4;
                this.l = i6;
                this.m = i7;
                this.n = i8;
                this.o = i9;
                this.p = i10;
                this.f9670a = true;
                this.f9671b = true;
            }

            public final boolean a(a aVar) {
                boolean z;
                boolean z2;
                if (this.f9670a) {
                    if (!aVar.f9670a || this.f9675f != aVar.f9675f || this.f9676g != aVar.f9676g || this.f9677h != aVar.f9677h) {
                        return true;
                    }
                    if (this.f9678i && aVar.f9678i && this.j != aVar.j) {
                        return true;
                    }
                    int i2 = this.f9673d;
                    int i3 = aVar.f9673d;
                    if (i2 != i3 && (i2 == 0 || i3 == 0)) {
                        return true;
                    }
                    if (this.f9672c.k == 0 && aVar.f9672c.k == 0 && (this.m != aVar.m || this.n != aVar.n)) {
                        return true;
                    }
                    if ((this.f9672c.k == 1 && aVar.f9672c.k == 1 && (this.o != aVar.o || this.p != aVar.p)) || (z = this.k) != (z2 = aVar.k)) {
                        return true;
                    }
                    if (z && z2 && this.l != aVar.l) {
                        return true;
                    }
                }
                return false;
            }
        }

        public b(q qVar, boolean z, boolean z2) {
            this.f9661a = qVar;
            this.f9662b = z;
            this.f9663c = z2;
            b();
        }

        public boolean a() {
            return this.f9663c;
        }

        public void b() {
            this.k = false;
            this.o = false;
            this.n.a();
        }

        public void a(s.b bVar) {
            this.f9664d.append(bVar.f10896d, bVar);
        }

        public void a(s.a aVar) {
            this.f9665e.append(aVar.f10890a, aVar);
        }

        public void a(long j, int i2, long j2) {
            this.f9669i = i2;
            this.l = j2;
            this.j = j;
            if (!this.f9662b || this.f9669i != 1) {
                if (this.f9663c) {
                    int i3 = this.f9669i;
                    if (!(i3 == 5 || i3 == 1 || i3 == 2)) {
                        return;
                    }
                } else {
                    return;
                }
            }
            a aVar = this.m;
            this.m = this.n;
            this.n = aVar;
            this.n.a();
            this.f9668h = 0;
            this.k = true;
        }

        /* JADX WARN: Removed duplicated region for block: B:53:0x0101  */
        /* JADX WARN: Removed duplicated region for block: B:54:0x0104  */
        /* JADX WARN: Removed duplicated region for block: B:56:0x0108  */
        /* JADX WARN: Removed duplicated region for block: B:60:0x011a  */
        /* JADX WARN: Removed duplicated region for block: B:63:0x0120  */
        /* JADX WARN: Removed duplicated region for block: B:74:0x0150  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void a(byte[] r24, int r25, int r26) {
            /*
                Method dump skipped, instructions count: 410
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: e.j.a.a.m0.y.n.b.a(byte[], int, int):void");
        }

        public boolean a(long j, int i2, boolean z, boolean z2) {
            boolean z3 = false;
            if (this.f9669i == 9 || (this.f9663c && this.n.a(this.m))) {
                if (z && this.o) {
                    a(i2 + ((int) (j - this.j)));
                }
                this.p = this.j;
                this.q = this.l;
                this.r = false;
                this.o = true;
            }
            if (this.f9662b) {
                z2 = this.n.b();
            }
            boolean z4 = this.r;
            int i3 = this.f9669i;
            if (i3 == 5 || (z2 && i3 == 1)) {
                z3 = true;
            }
            this.r = z4 | z3;
            return this.r;
        }

        public final void a(int i2) {
            boolean z = this.r;
            this.f9661a.a(this.q, z ? 1 : 0, (int) (this.j - this.p), i2, null);
        }
    }

    public n(z zVar, boolean z, boolean z2) {
        this.f9652a = zVar;
        this.f9653b = z;
        this.f9654c = z2;
    }

    @Override // e.j.a.a.m0.y.l
    public void a() {
        s.a(this.f9659h);
        this.f9655d.b();
        this.f9656e.b();
        this.f9657f.b();
        this.k.b();
        this.f9658g = 0L;
        this.n = false;
    }

    @Override // e.j.a.a.m0.y.l
    public void b() {
    }

    @Override // e.j.a.a.m0.y.l
    public void a(i iVar, e0.d dVar) {
        dVar.a();
        this.f9660i = dVar.b();
        this.j = iVar.a(dVar.c(), 2);
        this.k = new b(this.j, this.f9653b, this.f9654c);
        this.f9652a.a(iVar, dVar);
    }

    @Override // e.j.a.a.m0.y.l
    public void a(long j, int i2) {
        this.m = j;
        this.n |= (i2 & 2) != 0;
    }

    @Override // e.j.a.a.m0.y.l
    public void a(v vVar) {
        int c2 = vVar.c();
        int d2 = vVar.d();
        byte[] bArr = vVar.f10906a;
        this.f9658g += vVar.a();
        this.j.a(vVar, vVar.a());
        while (true) {
            int a2 = s.a(bArr, c2, d2, this.f9659h);
            if (a2 == d2) {
                a(bArr, c2, d2);
                return;
            }
            int b2 = s.b(bArr, a2);
            int i2 = a2 - c2;
            if (i2 > 0) {
                a(bArr, c2, a2);
            }
            int i3 = d2 - a2;
            long j = this.f9658g - i3;
            a(j, i3, i2 < 0 ? -i2 : 0, this.m);
            a(j, b2, this.m);
            c2 = a2 + 3;
        }
    }

    public final void a(long j, int i2, long j2) {
        if (!this.l || this.k.a()) {
            this.f9655d.b(i2);
            this.f9656e.b(i2);
        }
        this.f9657f.b(i2);
        this.k.a(j, i2, j2);
    }

    public final void a(byte[] bArr, int i2, int i3) {
        if (!this.l || this.k.a()) {
            this.f9655d.a(bArr, i2, i3);
            this.f9656e.a(bArr, i2, i3);
        }
        this.f9657f.a(bArr, i2, i3);
        this.k.a(bArr, i2, i3);
    }

    public final void a(long j, int i2, int i3, long j2) {
        if (!this.l || this.k.a()) {
            this.f9655d.a(i3);
            this.f9656e.a(i3);
            if (!this.l) {
                if (this.f9655d.a() && this.f9656e.a()) {
                    ArrayList arrayList = new ArrayList();
                    s sVar = this.f9655d;
                    arrayList.add(Arrays.copyOf(sVar.f9724d, sVar.f9725e));
                    s sVar2 = this.f9656e;
                    arrayList.add(Arrays.copyOf(sVar2.f9724d, sVar2.f9725e));
                    s sVar3 = this.f9655d;
                    s.b c2 = s.c(sVar3.f9724d, 3, sVar3.f9725e);
                    s sVar4 = this.f9656e;
                    s.a b2 = s.b(sVar4.f9724d, 3, sVar4.f9725e);
                    this.j.a(Format.a(this.f9660i, "video/avc", h.b(c2.f10893a, c2.f10894b, c2.f10895c), -1, -1, c2.f10897e, c2.f10898f, -1.0f, arrayList, -1, c2.f10899g, (DrmInitData) null));
                    this.l = true;
                    this.k.a(c2);
                    this.k.a(b2);
                    this.f9655d.b();
                    this.f9656e.b();
                }
            } else if (this.f9655d.a()) {
                s sVar5 = this.f9655d;
                this.k.a(s.c(sVar5.f9724d, 3, sVar5.f9725e));
                this.f9655d.b();
            } else if (this.f9656e.a()) {
                s sVar6 = this.f9656e;
                this.k.a(s.b(sVar6.f9724d, 3, sVar6.f9725e));
                this.f9656e.b();
            }
        }
        if (this.f9657f.a(i3)) {
            s sVar7 = this.f9657f;
            this.o.a(this.f9657f.f9724d, s.c(sVar7.f9724d, sVar7.f9725e));
            this.o.e(4);
            this.f9652a.a(j2, this.o);
        }
        if (this.k.a(j, i2, this.l, this.n)) {
            this.n = false;
        }
    }
}
