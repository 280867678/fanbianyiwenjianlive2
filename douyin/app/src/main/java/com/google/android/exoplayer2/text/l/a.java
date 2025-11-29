package com.google.android.exoplayer2.text.l;

import android.graphics.Bitmap;
import com.google.android.exoplayer2.text.Cue;
import com.google.android.exoplayer2.text.SubtitleDecoderException;
import com.google.android.exoplayer2.text.c;
import com.google.android.exoplayer2.util.b0;
import com.google.android.exoplayer2.util.q;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.zip.DataFormatException;
import java.util.zip.Inflater;

/* compiled from: PgsDecoder.java */
/* loaded from: classes.dex */
public final class a extends com.google.android.exoplayer2.text.a {
    private static final int t = 20;
    private static final int u = 21;
    private static final int v = 22;
    private static final int w = 128;
    private static final byte x = 120;
    private final q o = new q();
    private final C0206a p = new C0206a();
    private Inflater q;
    private byte[] r;
    private int s;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: PgsDecoder.java */
    /* renamed from: com.google.android.exoplayer2.text.l.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static final class C0206a {

        /* renamed from: a  reason: collision with root package name */
        private final q f5395a = new q();

        /* renamed from: b  reason: collision with root package name */
        private final int[] f5396b = new int[256];

        /* renamed from: c  reason: collision with root package name */
        private boolean f5397c;

        /* renamed from: d  reason: collision with root package name */
        private int f5398d;
        private int e;
        private int f;
        private int g;
        private int h;
        private int i;

        /* JADX INFO: Access modifiers changed from: private */
        public void a(q qVar, int i) {
            int A;
            if (i >= 4) {
                qVar.f(3);
                int i2 = i - 4;
                if ((qVar.x() & 128) != 0) {
                    if (i2 >= 7 && (A = qVar.A()) >= 4) {
                        this.h = qVar.D();
                        this.i = qVar.D();
                        this.f5395a.c(A - 4);
                        i2 -= 7;
                    } else {
                        return;
                    }
                }
                int c2 = this.f5395a.c();
                int d2 = this.f5395a.d();
                if (c2 < d2 && i2 > 0) {
                    int min = Math.min(i2, d2 - c2);
                    qVar.a(this.f5395a.f5683a, c2, min);
                    this.f5395a.e(c2 + min);
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void b(q qVar, int i) {
            if (i >= 19) {
                this.f5398d = qVar.D();
                this.e = qVar.D();
                qVar.f(11);
                this.f = qVar.D();
                this.g = qVar.D();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void c(q qVar, int i) {
            if (i % 5 == 2) {
                qVar.f(2);
                Arrays.fill(this.f5396b, 0);
                int i2 = i / 5;
                for (int i3 = 0; i3 < i2; i3++) {
                    int x = qVar.x();
                    int x2 = qVar.x();
                    int x3 = qVar.x();
                    int x4 = qVar.x();
                    int x5 = qVar.x();
                    double d2 = x2;
                    double d3 = x3 - 128;
                    double d4 = x4 - 128;
                    this.f5396b[x] = b0.a((int) (d2 + (d4 * 1.772d)), 0, 255) | (b0.a((int) ((d2 - (0.34414d * d4)) - (d3 * 0.71414d)), 0, 255) << 8) | (x5 << 24) | (b0.a((int) ((1.402d * d3) + d2), 0, 255) << 16);
                }
                this.f5397c = true;
            }
        }

        public void b() {
            this.f5398d = 0;
            this.e = 0;
            this.f = 0;
            this.g = 0;
            this.h = 0;
            this.i = 0;
            this.f5395a.c(0);
            this.f5397c = false;
        }

        public Cue a() {
            if (this.f5398d == 0 || this.e == 0 || this.h == 0 || this.i == 0 || this.f5395a.d() == 0 || this.f5395a.c() != this.f5395a.d() || !this.f5397c) {
                return null;
            }
            this.f5395a.e(0);
            int[] iArr = new int[this.h * this.i];
            int i = 0;
            while (i < iArr.length) {
                int x = this.f5395a.x();
                if (x != 0) {
                    i++;
                    iArr[i] = this.f5396b[x];
                } else {
                    int x2 = this.f5395a.x();
                    if (x2 != 0) {
                        i = ((x2 & 64) == 0 ? x2 & 63 : ((x2 & 63) << 8) | this.f5395a.x()) + i;
                        Arrays.fill(iArr, i, i, (x2 & 128) == 0 ? 0 : this.f5396b[this.f5395a.x()]);
                    }
                }
            }
            Bitmap createBitmap = Bitmap.createBitmap(iArr, this.h, this.i, Bitmap.Config.ARGB_8888);
            int i2 = this.f5398d;
            float f = this.f / i2;
            int i3 = this.e;
            return new Cue(createBitmap, f, 0, this.g / i3, 0, this.h / i2, this.i / i3);
        }
    }

    public a() {
        super("PgsDecoder");
    }

    @Override // com.google.android.exoplayer2.text.a
    protected c a(byte[] bArr, int i, boolean z) throws SubtitleDecoderException {
        if (a(bArr, i)) {
            this.o.a(this.r, this.s);
        } else {
            this.o.a(bArr, i);
        }
        this.p.b();
        ArrayList arrayList = new ArrayList();
        while (this.o.a() >= 3) {
            Cue a2 = a(this.o, this.p);
            if (a2 != null) {
                arrayList.add(a2);
            }
        }
        return new b(Collections.unmodifiableList(arrayList));
    }

    private boolean a(byte[] bArr, int i) {
        if (i != 0 && bArr[0] == 120) {
            if (this.q == null) {
                this.q = new Inflater();
                this.r = new byte[i];
            }
            this.s = 0;
            this.q.setInput(bArr, 0, i);
            while (!this.q.finished() && !this.q.needsDictionary() && !this.q.needsInput()) {
                try {
                    if (this.s == this.r.length) {
                        this.r = Arrays.copyOf(this.r, this.r.length * 2);
                    }
                    this.s += this.q.inflate(this.r, this.s, this.r.length - this.s);
                } catch (DataFormatException unused) {
                } finally {
                    this.q.reset();
                }
            }
            return this.q.finished();
        }
        return false;
    }

    private static Cue a(q qVar, C0206a aVar) {
        int d2 = qVar.d();
        int x2 = qVar.x();
        int D = qVar.D();
        int c2 = qVar.c() + D;
        Cue cue = null;
        if (c2 > d2) {
            qVar.e(d2);
            return null;
        }
        if (x2 != 128) {
            switch (x2) {
                case 20:
                    aVar.c(qVar, D);
                    break;
                case 21:
                    aVar.a(qVar, D);
                    break;
                case 22:
                    aVar.b(qVar, D);
                    break;
            }
        } else {
            cue = aVar.a();
            aVar.b();
        }
        qVar.e(c2);
        return cue;
    }
}
