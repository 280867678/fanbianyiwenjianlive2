package com.google.android.exoplayer2.text.p196c;

import android.graphics.Bitmap;
import com.google.android.exoplayer2.text.Cue;
import com.google.android.exoplayer2.text.SimpleSubtitleDecoder;
import com.google.android.exoplayer2.text.Subtitle;
import com.google.android.exoplayer2.text.SubtitleDecoderException;
import com.google.android.exoplayer2.util.C2855ab;
import com.google.android.exoplayer2.util.ParsableByteArray;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.zip.DataFormatException;
import java.util.zip.Inflater;

/* renamed from: com.google.android.exoplayer2.text.c.a */
/* loaded from: classes.dex */
public final class PgsDecoder extends SimpleSubtitleDecoder {

    /* renamed from: a */
    private static final int f19317a = 20;

    /* renamed from: b */
    private static final int f19318b = 21;

    /* renamed from: c */
    private static final int f19319c = 22;

    /* renamed from: d */
    private static final int f19320d = 128;

    /* renamed from: e */
    private static final byte f19321e = 120;

    /* renamed from: f */
    private final ParsableByteArray f19322f = new ParsableByteArray();

    /* renamed from: g */
    private final C2779a f19323g = new C2779a();

    /* renamed from: h */
    private Inflater f19324h;

    /* renamed from: i */
    private byte[] f19325i;

    /* renamed from: j */
    private int f19326j;

    public PgsDecoder() {
        super("PgsDecoder");
    }

    @Override // com.google.android.exoplayer2.text.SimpleSubtitleDecoder
    /* renamed from: a */
    protected Subtitle mo23613a(byte[] bArr, int i, boolean z) throws SubtitleDecoderException {
        if (m23788a(bArr, i)) {
            this.f19322f.m22780a(this.f19325i, this.f19326j);
        } else {
            this.f19322f.m22780a(bArr, i);
        }
        this.f19323g.m23784b();
        ArrayList arrayList = new ArrayList();
        while (this.f19322f.m22778b() >= 3) {
            Cue a = m23789a(this.f19322f, this.f19323g);
            if (a != null) {
                arrayList.add(a);
            }
        }
        return new PgsSubtitle(Collections.unmodifiableList(arrayList));
    }

    /* renamed from: a */
    private boolean m23788a(byte[] bArr, int i) {
        if (i == 0 || bArr[0] != 120) {
            return false;
        }
        if (this.f19324h == null) {
            this.f19324h = new Inflater();
            this.f19325i = new byte[i];
        }
        this.f19326j = 0;
        this.f19324h.setInput(bArr, 0, i);
        while (!this.f19324h.finished() && !this.f19324h.needsDictionary() && !this.f19324h.needsInput()) {
            try {
                if (this.f19326j == this.f19325i.length) {
                    this.f19325i = Arrays.copyOf(this.f19325i, this.f19325i.length * 2);
                }
                this.f19326j += this.f19324h.inflate(this.f19325i, this.f19326j, this.f19325i.length - this.f19326j);
            } catch (DataFormatException unused) {
                return false;
            } finally {
                this.f19324h.reset();
            }
        }
        return this.f19324h.finished();
    }

    /* renamed from: a */
    private static Cue m23789a(ParsableByteArray qVar, C2779a aVar) {
        int c = qVar.m22776c();
        int h = qVar.m22767h();
        int i = qVar.m22766i();
        int d = qVar.m22774d() + i;
        Cue cue = null;
        if (d > c) {
            qVar.m22775c(c);
            return null;
        }
        if (h != 128) {
            switch (h) {
                case 20:
                    aVar.m23785a(qVar, i);
                    break;
                case 21:
                    aVar.m23782b(qVar, i);
                    break;
                case 22:
                    aVar.m23780c(qVar, i);
                    break;
            }
        } else {
            cue = aVar.m23787a();
            aVar.m23784b();
        }
        qVar.m22775c(d);
        return cue;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: PgsDecoder.java */
    /* renamed from: com.google.android.exoplayer2.text.c.a$a */
    /* loaded from: classes.dex */
    public static final class C2779a {

        /* renamed from: a */
        private final ParsableByteArray f19327a = new ParsableByteArray();

        /* renamed from: b */
        private final int[] f19328b = new int[256];

        /* renamed from: c */
        private boolean f19329c;

        /* renamed from: d */
        private int f19330d;

        /* renamed from: e */
        private int f19331e;

        /* renamed from: f */
        private int f19332f;

        /* renamed from: g */
        private int f19333g;

        /* renamed from: h */
        private int f19334h;

        /* renamed from: i */
        private int f19335i;

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public void m23785a(ParsableByteArray qVar, int i) {
            if (i % 5 == 2) {
                qVar.m22773d(2);
                Arrays.fill(this.f19328b, 0);
                int i2 = i / 5;
                for (int i3 = 0; i3 < i2; i3++) {
                    int h = qVar.m22767h();
                    int h2 = qVar.m22767h();
                    int h3 = qVar.m22767h();
                    int h4 = qVar.m22767h();
                    int h5 = qVar.m22767h();
                    double d = h2;
                    double d2 = h3 - 128;
                    double d3 = h4 - 128;
                    this.f19328b[h] = C2855ab.m22974a((int) (d + (d3 * 1.772d)), 0, 255) | (C2855ab.m22974a((int) ((d - (0.34414d * d3)) - (d2 * 0.71414d)), 0, 255) << 8) | (h5 << 24) | (C2855ab.m22974a((int) ((1.402d * d2) + d), 0, 255) << 16);
                }
                this.f19329c = true;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: b */
        public void m23782b(ParsableByteArray qVar, int i) {
            int m;
            if (i >= 4) {
                qVar.m22773d(3);
                int i2 = i - 4;
                if ((qVar.m22767h() & 128) != 0) {
                    if (i2 >= 7 && (m = qVar.m22762m()) >= 4) {
                        this.f19334h = qVar.m22766i();
                        this.f19335i = qVar.m22766i();
                        this.f19327a.m22784a(m - 4);
                        i2 -= 7;
                    } else {
                        return;
                    }
                }
                int d = this.f19327a.m22774d();
                int c = this.f19327a.m22776c();
                if (d < c && i2 > 0) {
                    int min = Math.min(i2, c - d);
                    qVar.m22779a(this.f19327a.f20508a, d, min);
                    this.f19327a.m22775c(d + min);
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: c */
        public void m23780c(ParsableByteArray qVar, int i) {
            if (i >= 19) {
                this.f19330d = qVar.m22766i();
                this.f19331e = qVar.m22766i();
                qVar.m22773d(11);
                this.f19332f = qVar.m22766i();
                this.f19333g = qVar.m22766i();
            }
        }

        /* renamed from: a */
        public Cue m23787a() {
            if (this.f19330d == 0 || this.f19331e == 0 || this.f19334h == 0 || this.f19335i == 0 || this.f19327a.m22776c() == 0 || this.f19327a.m22774d() != this.f19327a.m22776c() || !this.f19329c) {
                return null;
            }
            this.f19327a.m22775c(0);
            int[] iArr = new int[this.f19334h * this.f19335i];
            int i = 0;
            while (i < iArr.length) {
                int h = this.f19327a.m22767h();
                if (h != 0) {
                    i++;
                    iArr[i] = this.f19328b[h];
                } else {
                    int h2 = this.f19327a.m22767h();
                    if (h2 != 0) {
                        int h3 = ((h2 & 64) == 0 ? h2 & 63 : ((h2 & 63) << 8) | this.f19327a.m22767h()) + i;
                        Arrays.fill(iArr, i, h3, (h2 & 128) == 0 ? 0 : this.f19328b[this.f19327a.m22767h()]);
                        i = h3;
                    }
                }
            }
            Bitmap createBitmap = Bitmap.createBitmap(iArr, this.f19334h, this.f19335i, Bitmap.Config.ARGB_8888);
            int i2 = this.f19330d;
            float f = this.f19332f / i2;
            int i3 = this.f19331e;
            return new Cue(createBitmap, f, 0, this.f19333g / i3, 0, this.f19334h / i2, this.f19335i / i3);
        }

        /* renamed from: b */
        public void m23784b() {
            this.f19330d = 0;
            this.f19331e = 0;
            this.f19332f = 0;
            this.f19333g = 0;
            this.f19334h = 0;
            this.f19335i = 0;
            this.f19327a.m22784a(0);
            this.f19329c = false;
        }
    }
}
