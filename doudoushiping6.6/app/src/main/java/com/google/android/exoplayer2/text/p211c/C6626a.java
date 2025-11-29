package com.google.android.exoplayer2.text.p211c;

import android.graphics.Bitmap;
import com.google.android.exoplayer2.text.AbstractC6625c;
import com.google.android.exoplayer2.text.AbstractC6632e;
import com.google.android.exoplayer2.text.C6610b;
import com.google.android.exoplayer2.text.SubtitleDecoderException;
import com.google.android.exoplayer2.util.C6812ad;
import com.google.android.exoplayer2.util.C6836r;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.zip.DataFormatException;
import java.util.zip.Inflater;

/* renamed from: com.google.android.exoplayer2.text.c.a */
/* loaded from: classes4.dex */
public final class C6626a extends AbstractC6625c {

    /* renamed from: a */
    private static final int f21433a = 20;

    /* renamed from: b */
    private static final int f21434b = 21;

    /* renamed from: c */
    private static final int f21435c = 22;

    /* renamed from: d */
    private static final int f21436d = 128;

    /* renamed from: e */
    private static final byte f21437e = 120;

    /* renamed from: f */
    private final C6836r f21438f = new C6836r();

    /* renamed from: g */
    private final C6627a f21439g = new C6627a();

    /* renamed from: h */
    private Inflater f21440h;

    /* renamed from: i */
    private byte[] f21441i;

    /* renamed from: j */
    private int f21442j;

    public C6626a() {
        super("PgsDecoder");
    }

    @Override // com.google.android.exoplayer2.text.AbstractC6625c
    /* renamed from: a */
    protected AbstractC6632e mo48463a(byte[] bArr, int i, boolean z) throws SubtitleDecoderException {
        if (m48626a(bArr, i)) {
            this.f21438f.m47601a(this.f21441i, this.f21442j);
        } else {
            this.f21438f.m47601a(bArr, i);
        }
        this.f21439g.m48622b();
        ArrayList arrayList = new ArrayList();
        while (this.f21438f.m47599b() >= 3) {
            C6610b a = m48627a(this.f21438f, this.f21439g);
            if (a != null) {
                arrayList.add(a);
            }
        }
        return new C6628b(Collections.unmodifiableList(arrayList));
    }

    /* renamed from: a */
    private boolean m48626a(byte[] bArr, int i) {
        if (i != 0 && bArr[0] == 120) {
            if (this.f21440h == null) {
                this.f21440h = new Inflater();
                this.f21441i = new byte[i];
            }
            this.f21442j = 0;
            this.f21440h.setInput(bArr, 0, i);
            while (!this.f21440h.finished() && !this.f21440h.needsDictionary() && !this.f21440h.needsInput()) {
                try {
                    if (this.f21442j == this.f21441i.length) {
                        this.f21441i = Arrays.copyOf(this.f21441i, this.f21441i.length * 2);
                    }
                    this.f21442j += this.f21440h.inflate(this.f21441i, this.f21442j, this.f21441i.length - this.f21442j);
                } catch (DataFormatException unused) {
                } finally {
                    this.f21440h.reset();
                }
            }
            return this.f21440h.finished();
        }
        return false;
    }

    /* renamed from: a */
    private static C6610b m48627a(C6836r rVar, C6627a aVar) {
        int c = rVar.m47597c();
        int h = rVar.m47588h();
        int i = rVar.m47587i();
        int d = rVar.m47595d() + i;
        C6610b bVar = null;
        if (d > c) {
            rVar.m47596c(c);
            return null;
        }
        if (h != 128) {
            switch (h) {
                case 20:
                    aVar.m48623a(rVar, i);
                    break;
                case 21:
                    aVar.m48620b(rVar, i);
                    break;
                case 22:
                    aVar.m48618c(rVar, i);
                    break;
            }
        } else {
            bVar = aVar.m48625a();
            aVar.m48622b();
        }
        rVar.m47596c(d);
        return bVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.exoplayer2.text.c.a$a */
    /* loaded from: classes4.dex */
    public static final class C6627a {

        /* renamed from: a */
        private final C6836r f21443a = new C6836r();

        /* renamed from: b */
        private final int[] f21444b = new int[256];

        /* renamed from: c */
        private boolean f21445c;

        /* renamed from: d */
        private int f21446d;

        /* renamed from: e */
        private int f21447e;

        /* renamed from: f */
        private int f21448f;

        /* renamed from: g */
        private int f21449g;

        /* renamed from: h */
        private int f21450h;

        /* renamed from: i */
        private int f21451i;

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public void m48623a(C6836r rVar, int i) {
            if (i % 5 == 2) {
                rVar.m47594d(2);
                Arrays.fill(this.f21444b, 0);
                int i2 = i / 5;
                int i3 = 0;
                while (i3 < i2) {
                    int h = rVar.m47588h();
                    int h2 = rVar.m47588h();
                    int h3 = rVar.m47588h();
                    int h4 = rVar.m47588h();
                    int h5 = rVar.m47588h();
                    double d = h2;
                    double d2 = h3 - 128;
                    Double.isNaN(d2);
                    Double.isNaN(d);
                    int i4 = i3;
                    double d3 = h4 - 128;
                    Double.isNaN(d3);
                    Double.isNaN(d);
                    Double.isNaN(d2);
                    Double.isNaN(d3);
                    Double.isNaN(d);
                    this.f21444b[h] = C6812ad.m47797a((int) (d + (d3 * 1.772d)), 0, 255) | (C6812ad.m47797a((int) ((d - (0.34414d * d3)) - (d2 * 0.71414d)), 0, 255) << 8) | (h5 << 24) | (C6812ad.m47797a((int) ((1.402d * d2) + d), 0, 255) << 16);
                    i3 = i4 + 1;
                }
                this.f21445c = true;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: b */
        public void m48620b(C6836r rVar, int i) {
            int m;
            if (i >= 4) {
                rVar.m47594d(3);
                int i2 = i - 4;
                if ((rVar.m47588h() & 128) != 0) {
                    if (i2 >= 7 && (m = rVar.m47583m()) >= 4) {
                        this.f21450h = rVar.m47587i();
                        this.f21451i = rVar.m47587i();
                        this.f21443a.m47605a(m - 4);
                        i2 -= 7;
                    } else {
                        return;
                    }
                }
                int d = this.f21443a.m47595d();
                int c = this.f21443a.m47597c();
                if (d < c && i2 > 0) {
                    int min = Math.min(i2, c - d);
                    rVar.m47600a(this.f21443a.f22633a, d, min);
                    this.f21443a.m47596c(d + min);
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: c */
        public void m48618c(C6836r rVar, int i) {
            if (i >= 19) {
                this.f21446d = rVar.m47587i();
                this.f21447e = rVar.m47587i();
                rVar.m47594d(11);
                this.f21448f = rVar.m47587i();
                this.f21449g = rVar.m47587i();
            }
        }

        /* renamed from: a */
        public C6610b m48625a() {
            int i;
            if (this.f21446d == 0 || this.f21447e == 0 || this.f21450h == 0 || this.f21451i == 0 || this.f21443a.m47597c() == 0 || this.f21443a.m47595d() != this.f21443a.m47597c() || !this.f21445c) {
                return null;
            }
            this.f21443a.m47596c(0);
            int[] iArr = new int[this.f21450h * this.f21451i];
            int i2 = 0;
            while (i2 < iArr.length) {
                int h = this.f21443a.m47588h();
                if (h != 0) {
                    i = i2 + 1;
                    iArr[i2] = this.f21444b[h];
                } else {
                    int h2 = this.f21443a.m47588h();
                    if (h2 != 0) {
                        i = ((h2 & 64) == 0 ? h2 & 63 : ((h2 & 63) << 8) | this.f21443a.m47588h()) + i2;
                        Arrays.fill(iArr, i2, i, (h2 & 128) == 0 ? 0 : this.f21444b[this.f21443a.m47588h()]);
                    }
                }
                i2 = i;
            }
            Bitmap createBitmap = Bitmap.createBitmap(iArr, this.f21450h, this.f21451i, Bitmap.Config.ARGB_8888);
            int i3 = this.f21446d;
            float f = this.f21448f / i3;
            int i4 = this.f21447e;
            return new C6610b(createBitmap, f, 0, this.f21449g / i4, 0, this.f21450h / i3, this.f21451i / i4);
        }

        /* renamed from: b */
        public void m48622b() {
            this.f21446d = 0;
            this.f21447e = 0;
            this.f21448f = 0;
            this.f21449g = 0;
            this.f21450h = 0;
            this.f21451i = 0;
            this.f21443a.m47605a(0);
            this.f21445c = false;
        }
    }
}
