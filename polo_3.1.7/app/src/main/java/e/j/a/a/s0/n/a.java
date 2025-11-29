package e.j.a.a.s0.n;

import android.graphics.Bitmap;
import com.google.android.exoplayer2.text.SubtitleDecoderException;
import e.j.a.a.s0.b;
import e.j.a.a.s0.c;
import e.j.a.a.s0.e;
import e.j.a.a.w0.i0;
import e.j.a.a.w0.v;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.zip.Inflater;

/* compiled from: PgsDecoder.java */
/* loaded from: classes.dex */
public final class a extends c {
    public final v n = new v();
    public final v o = new v();
    public final C0106a p = new C0106a();
    public Inflater q;

    /* compiled from: PgsDecoder.java */
    /* renamed from: e.j.a.a.s0.n.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static final class C0106a {

        /* renamed from: a  reason: collision with root package name */
        public final v f10485a = new v();

        /* renamed from: b  reason: collision with root package name */
        public final int[] f10486b = new int[256];

        /* renamed from: c  reason: collision with root package name */
        public boolean f10487c;

        /* renamed from: d  reason: collision with root package name */
        public int f10488d;

        /* renamed from: e  reason: collision with root package name */
        public int f10489e;

        /* renamed from: f  reason: collision with root package name */
        public int f10490f;

        /* renamed from: g  reason: collision with root package name */
        public int f10491g;

        /* renamed from: h  reason: collision with root package name */
        public int f10492h;

        /* renamed from: i  reason: collision with root package name */
        public int f10493i;

        public final void a(v vVar, int i2) {
            int x;
            if (i2 >= 4) {
                vVar.f(3);
                int i3 = i2 - 4;
                if ((vVar.u() & 128) != 0) {
                    if (i3 >= 7 && (x = vVar.x()) >= 4) {
                        this.f10492h = vVar.A();
                        this.f10493i = vVar.A();
                        this.f10485a.c(x - 4);
                        i3 -= 7;
                    } else {
                        return;
                    }
                }
                int c2 = this.f10485a.c();
                int d2 = this.f10485a.d();
                if (c2 < d2 && i3 > 0) {
                    int min = Math.min(i3, d2 - c2);
                    vVar.a(this.f10485a.f10906a, c2, min);
                    this.f10485a.e(c2 + min);
                }
            }
        }

        public final void b(v vVar, int i2) {
            if (i2 >= 19) {
                this.f10488d = vVar.A();
                this.f10489e = vVar.A();
                vVar.f(11);
                this.f10490f = vVar.A();
                this.f10491g = vVar.A();
            }
        }

        public final void c(v vVar, int i2) {
            if (i2 % 5 == 2) {
                vVar.f(2);
                Arrays.fill(this.f10486b, 0);
                int i3 = i2 / 5;
                for (int i4 = 0; i4 < i3; i4++) {
                    int u = vVar.u();
                    int u2 = vVar.u();
                    int u3 = vVar.u();
                    int u4 = vVar.u();
                    int u5 = vVar.u();
                    double d2 = u2;
                    double d3 = u3 - 128;
                    Double.isNaN(d3);
                    Double.isNaN(d2);
                    double d4 = u4 - 128;
                    Double.isNaN(d4);
                    Double.isNaN(d2);
                    Double.isNaN(d3);
                    Double.isNaN(d4);
                    Double.isNaN(d2);
                    this.f10486b[u] = i0.a((int) (d2 + (d4 * 1.772d)), 0, 255) | (i0.a((int) ((d2 - (0.34414d * d4)) - (d3 * 0.71414d)), 0, 255) << 8) | (u5 << 24) | (i0.a((int) ((1.402d * d3) + d2), 0, 255) << 16);
                }
                this.f10487c = true;
            }
        }

        public void b() {
            this.f10488d = 0;
            this.f10489e = 0;
            this.f10490f = 0;
            this.f10491g = 0;
            this.f10492h = 0;
            this.f10493i = 0;
            this.f10485a.c(0);
            this.f10487c = false;
        }

        public b a() {
            if (this.f10488d == 0 || this.f10489e == 0 || this.f10492h == 0 || this.f10493i == 0 || this.f10485a.d() == 0 || this.f10485a.c() != this.f10485a.d() || !this.f10487c) {
                return null;
            }
            this.f10485a.e(0);
            int[] iArr = new int[this.f10492h * this.f10493i];
            int i2 = 0;
            while (i2 < iArr.length) {
                int u = this.f10485a.u();
                if (u != 0) {
                    i2++;
                    iArr[i2] = this.f10486b[u];
                } else {
                    int u2 = this.f10485a.u();
                    if (u2 != 0) {
                        i2 = ((u2 & 64) == 0 ? u2 & 63 : ((u2 & 63) << 8) | this.f10485a.u()) + i2;
                        Arrays.fill(iArr, i2, i2, (u2 & 128) == 0 ? 0 : this.f10486b[this.f10485a.u()]);
                    }
                }
            }
            Bitmap createBitmap = Bitmap.createBitmap(iArr, this.f10492h, this.f10493i, Bitmap.Config.ARGB_8888);
            int i3 = this.f10488d;
            float f2 = this.f10490f / i3;
            int i4 = this.f10489e;
            return new b(createBitmap, f2, 0, this.f10491g / i4, 0, this.f10492h / i3, this.f10493i / i4);
        }
    }

    public a() {
        super("PgsDecoder");
    }

    @Override // e.j.a.a.s0.c
    public e a(byte[] bArr, int i2, boolean z) throws SubtitleDecoderException {
        this.n.a(bArr, i2);
        a(this.n);
        this.p.b();
        ArrayList arrayList = new ArrayList();
        while (this.n.a() >= 3) {
            b a2 = a(this.n, this.p);
            if (a2 != null) {
                arrayList.add(a2);
            }
        }
        return new b(Collections.unmodifiableList(arrayList));
    }

    public final void a(v vVar) {
        if (vVar.a() > 0 && vVar.f() == 120) {
            if (this.q == null) {
                this.q = new Inflater();
            }
            if (i0.a(vVar, this.o, this.q)) {
                v vVar2 = this.o;
                vVar.a(vVar2.f10906a, vVar2.d());
            }
        }
    }

    public static b a(v vVar, C0106a aVar) {
        int d2 = vVar.d();
        int u = vVar.u();
        int A = vVar.A();
        int c2 = vVar.c() + A;
        b bVar = null;
        if (c2 > d2) {
            vVar.e(d2);
            return null;
        }
        if (u != 128) {
            switch (u) {
                case 20:
                    aVar.c(vVar, A);
                    break;
                case 21:
                    aVar.a(vVar, A);
                    break;
                case 22:
                    aVar.b(vVar, A);
                    break;
            }
        } else {
            bVar = aVar.a();
            aVar.b();
        }
        vVar.e(c2);
        return bVar;
    }
}
