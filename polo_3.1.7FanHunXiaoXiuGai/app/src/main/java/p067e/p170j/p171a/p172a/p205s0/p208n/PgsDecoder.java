package p067e.p170j.p171a.p172a.p205s0.p208n;

import android.graphics.Bitmap;
import com.google.android.exoplayer2.text.SubtitleDecoderException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.zip.Inflater;
import p067e.p170j.p171a.p172a.p205s0.Cue;
import p067e.p170j.p171a.p172a.p205s0.SimpleSubtitleDecoder;
import p067e.p170j.p171a.p172a.p205s0.Subtitle;
import p067e.p170j.p171a.p172a.p219w0.C4643i0;
import p067e.p170j.p171a.p172a.p219w0.ParsableByteArray;

/* renamed from: e.j.a.a.s0.n.a */
/* loaded from: classes.dex */
public final class PgsDecoder extends SimpleSubtitleDecoder {

    /* renamed from: n */
    public final ParsableByteArray f15903n = new ParsableByteArray();

    /* renamed from: o */
    public final ParsableByteArray f15904o = new ParsableByteArray();

    /* renamed from: p */
    public final C4592a f15905p = new C4592a();

    /* renamed from: q */
    public Inflater f15906q;

    /* compiled from: PgsDecoder.java */
    /* renamed from: e.j.a.a.s0.n.a$a */
    /* loaded from: classes.dex */
    public static final class C4592a {

        /* renamed from: a */
        public final ParsableByteArray f15907a = new ParsableByteArray();

        /* renamed from: b */
        public final int[] f15908b = new int[256];

        /* renamed from: c */
        public boolean f15909c;

        /* renamed from: d */
        public int f15910d;

        /* renamed from: e */
        public int f15911e;

        /* renamed from: f */
        public int f15912f;

        /* renamed from: g */
        public int f15913g;

        /* renamed from: h */
        public int f15914h;

        /* renamed from: i */
        public int f15915i;

        /* renamed from: a */
        public final void m6844a(ParsableByteArray vVar, int i) {
            int x;
            if (i >= 4) {
                vVar.m6113f(3);
                int i2 = i - 4;
                if ((vVar.m6098u() & 128) != 0) {
                    if (i2 >= 7 && (x = vVar.m6095x()) >= 4) {
                        this.f15914h = vVar.m6132A();
                        this.f15915i = vVar.m6132A();
                        this.f15907a.m6119c(x - 4);
                        i2 -= 7;
                    } else {
                        return;
                    }
                }
                int c = this.f15907a.m6120c();
                int d = this.f15907a.m6118d();
                if (c < d && i2 > 0) {
                    int min = Math.min(i2, d - c);
                    vVar.m6123a(this.f15907a.f16474a, c, min);
                    this.f15907a.m6115e(c + min);
                }
            }
        }

        /* renamed from: b */
        public final void m6841b(ParsableByteArray vVar, int i) {
            if (i >= 19) {
                this.f15910d = vVar.m6132A();
                this.f15911e = vVar.m6132A();
                vVar.m6113f(11);
                this.f15912f = vVar.m6132A();
                this.f15913g = vVar.m6132A();
            }
        }

        /* renamed from: c */
        public final void m6839c(ParsableByteArray vVar, int i) {
            if (i % 5 == 2) {
                vVar.m6113f(2);
                Arrays.fill(this.f15908b, 0);
                int i2 = i / 5;
                for (int i3 = 0; i3 < i2; i3++) {
                    int u = vVar.m6098u();
                    int u2 = vVar.m6098u();
                    int u3 = vVar.m6098u();
                    int u4 = vVar.m6098u();
                    int u5 = vVar.m6098u();
                    double d = u2;
                    double d2 = u3 - 128;
                    Double.isNaN(d2);
                    Double.isNaN(d);
                    double d3 = u4 - 128;
                    Double.isNaN(d3);
                    Double.isNaN(d);
                    Double.isNaN(d2);
                    Double.isNaN(d3);
                    Double.isNaN(d);
                    this.f15908b[u] = C4643i0.m6283a((int) (d + (d3 * 1.772d)), 0, 255) | (C4643i0.m6283a((int) ((d - (0.34414d * d3)) - (d2 * 0.71414d)), 0, 255) << 8) | (u5 << 24) | (C4643i0.m6283a((int) ((1.402d * d2) + d), 0, 255) << 16);
                }
                this.f15909c = true;
            }
        }

        /* renamed from: b */
        public void m6843b() {
            this.f15910d = 0;
            this.f15911e = 0;
            this.f15912f = 0;
            this.f15913g = 0;
            this.f15914h = 0;
            this.f15915i = 0;
            this.f15907a.m6119c(0);
            this.f15909c = false;
        }

        /* renamed from: a */
        public Cue m6846a() {
            if (this.f15910d == 0 || this.f15911e == 0 || this.f15914h == 0 || this.f15915i == 0 || this.f15907a.m6118d() == 0 || this.f15907a.m6120c() != this.f15907a.m6118d() || !this.f15909c) {
                return null;
            }
            this.f15907a.m6115e(0);
            int[] iArr = new int[this.f15914h * this.f15915i];
            int i = 0;
            while (i < iArr.length) {
                int u = this.f15907a.m6098u();
                if (u != 0) {
                    i++;
                    iArr[i] = this.f15908b[u];
                } else {
                    int u2 = this.f15907a.m6098u();
                    if (u2 != 0) {
                        i = ((u2 & 64) == 0 ? u2 & 63 : ((u2 & 63) << 8) | this.f15907a.m6098u()) + i;
                        Arrays.fill(iArr, i, i, (u2 & 128) == 0 ? 0 : this.f15908b[this.f15907a.m6098u()]);
                    }
                }
            }
            Bitmap createBitmap = Bitmap.createBitmap(iArr, this.f15914h, this.f15915i, Bitmap.Config.ARGB_8888);
            int i2 = this.f15910d;
            float f = this.f15912f / i2;
            int i3 = this.f15911e;
            return new Cue(createBitmap, f, 0, this.f15913g / i3, 0, this.f15914h / i2, this.f15915i / i3);
        }
    }

    public PgsDecoder() {
        super("PgsDecoder");
    }

    @Override // p067e.p170j.p171a.p172a.p205s0.SimpleSubtitleDecoder
    /* renamed from: a */
    public Subtitle mo6694a(byte[] bArr, int i, boolean z) throws SubtitleDecoderException {
        this.f15903n.m6124a(bArr, i);
        m6848a(this.f15903n);
        this.f15905p.m6843b();
        ArrayList arrayList = new ArrayList();
        while (this.f15903n.m6129a() >= 3) {
            Cue a = m6847a(this.f15903n, this.f15905p);
            if (a != null) {
                arrayList.add(a);
            }
        }
        return new PgsSubtitle(Collections.unmodifiableList(arrayList));
    }

    /* renamed from: a */
    public final void m6848a(ParsableByteArray vVar) {
        if (vVar.m6129a() > 0 && vVar.m6114f() == 120) {
            if (this.f15906q == null) {
                this.f15906q = new Inflater();
            }
            if (C4643i0.m6267a(vVar, this.f15904o, this.f15906q)) {
                ParsableByteArray vVar2 = this.f15904o;
                vVar.m6124a(vVar2.f16474a, vVar2.m6118d());
            }
        }
    }

    /* renamed from: a */
    public static Cue m6847a(ParsableByteArray vVar, C4592a aVar) {
        int d = vVar.m6118d();
        int u = vVar.m6098u();
        int A = vVar.m6132A();
        int c = vVar.m6120c() + A;
        Cue bVar = null;
        if (c > d) {
            vVar.m6115e(d);
            return null;
        }
        if (u != 128) {
            switch (u) {
                case 20:
                    aVar.m6839c(vVar, A);
                    break;
                case 21:
                    aVar.m6844a(vVar, A);
                    break;
                case 22:
                    aVar.m6841b(vVar, A);
                    break;
            }
        } else {
            bVar = aVar.m6846a();
            aVar.m6843b();
        }
        vVar.m6115e(c);
        return bVar;
    }
}
