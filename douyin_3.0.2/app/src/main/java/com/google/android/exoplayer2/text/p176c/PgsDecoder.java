package com.google.android.exoplayer2.text.p176c;

import android.graphics.Bitmap;
import com.google.android.exoplayer2.text.Cue;
import com.google.android.exoplayer2.text.SimpleSubtitleDecoder;
import com.google.android.exoplayer2.text.Subtitle;
import com.google.android.exoplayer2.text.SubtitleDecoderException;
import com.google.android.exoplayer2.util.C2493ab;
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
    private static final int f17291a = 20;

    /* renamed from: b */
    private static final int f17292b = 21;

    /* renamed from: c */
    private static final int f17293c = 22;

    /* renamed from: d */
    private static final int f17294d = 128;

    /* renamed from: e */
    private static final byte f17295e = 120;

    /* renamed from: f */
    private final ParsableByteArray f17296f = new ParsableByteArray();

    /* renamed from: g */
    private final C2417a f17297g = new C2417a();

    /* renamed from: h */
    private Inflater f17298h;

    /* renamed from: i */
    private byte[] f17299i;

    /* renamed from: j */
    private int f17300j;

    public PgsDecoder() {
        super("PgsDecoder");
    }

    @Override // com.google.android.exoplayer2.text.SimpleSubtitleDecoder
    /* renamed from: a */
    protected Subtitle mo21028a(byte[] bArr, int i, boolean z) throws SubtitleDecoderException {
        if (m21203a(bArr, i)) {
            this.f17296f.m20195a(this.f17299i, this.f17300j);
        } else {
            this.f17296f.m20195a(bArr, i);
        }
        this.f17297g.m21199b();
        ArrayList arrayList = new ArrayList();
        while (this.f17296f.m20193b() >= 3) {
            Cue a = m21204a(this.f17296f, this.f17297g);
            if (a != null) {
                arrayList.add(a);
            }
        }
        return new PgsSubtitle(Collections.unmodifiableList(arrayList));
    }

    /* renamed from: a */
    private boolean m21203a(byte[] bArr, int i) {
        if (i == 0 || bArr[0] != 120) {
            return false;
        }
        if (this.f17298h == null) {
            this.f17298h = new Inflater();
            this.f17299i = new byte[i];
        }
        this.f17300j = 0;
        this.f17298h.setInput(bArr, 0, i);
        while (!this.f17298h.finished() && !this.f17298h.needsDictionary() && !this.f17298h.needsInput()) {
            try {
                if (this.f17300j == this.f17299i.length) {
                    this.f17299i = Arrays.copyOf(this.f17299i, this.f17299i.length * 2);
                }
                this.f17300j += this.f17298h.inflate(this.f17299i, this.f17300j, this.f17299i.length - this.f17300j);
            } catch (DataFormatException unused) {
                return false;
            } finally {
                this.f17298h.reset();
            }
        }
        return this.f17298h.finished();
    }

    /* renamed from: a */
    private static Cue m21204a(ParsableByteArray qVar, C2417a aVar) {
        int c = qVar.m20191c();
        int h = qVar.m20182h();
        int i = qVar.m20181i();
        int d = qVar.m20189d() + i;
        Cue cue = null;
        if (d > c) {
            qVar.m20190c(c);
            return null;
        }
        if (h != 128) {
            switch (h) {
                case 20:
                    aVar.m21200a(qVar, i);
                    break;
                case 21:
                    aVar.m21197b(qVar, i);
                    break;
                case 22:
                    aVar.m21195c(qVar, i);
                    break;
            }
        } else {
            cue = aVar.m21202a();
            aVar.m21199b();
        }
        qVar.m20190c(d);
        return cue;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: PgsDecoder.java */
    /* renamed from: com.google.android.exoplayer2.text.c.a$a */
    /* loaded from: classes.dex */
    public static final class C2417a {

        /* renamed from: a */
        private final ParsableByteArray f17301a = new ParsableByteArray();

        /* renamed from: b */
        private final int[] f17302b = new int[256];

        /* renamed from: c */
        private boolean f17303c;

        /* renamed from: d */
        private int f17304d;

        /* renamed from: e */
        private int f17305e;

        /* renamed from: f */
        private int f17306f;

        /* renamed from: g */
        private int f17307g;

        /* renamed from: h */
        private int f17308h;

        /* renamed from: i */
        private int f17309i;

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public void m21200a(ParsableByteArray qVar, int i) {
            if (i % 5 == 2) {
                qVar.m20188d(2);
                Arrays.fill(this.f17302b, 0);
                int i2 = i / 5;
                for (int i3 = 0; i3 < i2; i3++) {
                    int h = qVar.m20182h();
                    int h2 = qVar.m20182h();
                    int h3 = qVar.m20182h();
                    int h4 = qVar.m20182h();
                    int h5 = qVar.m20182h();
                    double d = h2;
                    double d2 = h3 - 128;
                    double d3 = h4 - 128;
                    this.f17302b[h] = C2493ab.m20389a((int) (d + (d3 * 1.772d)), 0, 255) | (C2493ab.m20389a((int) ((d - (0.34414d * d3)) - (d2 * 0.71414d)), 0, 255) << 8) | (h5 << 24) | (C2493ab.m20389a((int) ((1.402d * d2) + d), 0, 255) << 16);
                }
                this.f17303c = true;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: b */
        public void m21197b(ParsableByteArray qVar, int i) {
            int m;
            if (i >= 4) {
                qVar.m20188d(3);
                int i2 = i - 4;
                if ((qVar.m20182h() & 128) != 0) {
                    if (i2 >= 7 && (m = qVar.m20177m()) >= 4) {
                        this.f17308h = qVar.m20181i();
                        this.f17309i = qVar.m20181i();
                        this.f17301a.m20199a(m - 4);
                        i2 -= 7;
                    } else {
                        return;
                    }
                }
                int d = this.f17301a.m20189d();
                int c = this.f17301a.m20191c();
                if (d < c && i2 > 0) {
                    int min = Math.min(i2, c - d);
                    qVar.m20194a(this.f17301a.f18482a, d, min);
                    this.f17301a.m20190c(d + min);
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: c */
        public void m21195c(ParsableByteArray qVar, int i) {
            if (i >= 19) {
                this.f17304d = qVar.m20181i();
                this.f17305e = qVar.m20181i();
                qVar.m20188d(11);
                this.f17306f = qVar.m20181i();
                this.f17307g = qVar.m20181i();
            }
        }

        /* renamed from: a */
        public Cue m21202a() {
            if (this.f17304d == 0 || this.f17305e == 0 || this.f17308h == 0 || this.f17309i == 0 || this.f17301a.m20191c() == 0 || this.f17301a.m20189d() != this.f17301a.m20191c() || !this.f17303c) {
                return null;
            }
            this.f17301a.m20190c(0);
            int[] iArr = new int[this.f17308h * this.f17309i];
            int i = 0;
            while (i < iArr.length) {
                int h = this.f17301a.m20182h();
                if (h != 0) {
                    i++;
                    iArr[i] = this.f17302b[h];
                } else {
                    int h2 = this.f17301a.m20182h();
                    if (h2 != 0) {
                        int h3 = ((h2 & 64) == 0 ? h2 & 63 : ((h2 & 63) << 8) | this.f17301a.m20182h()) + i;
                        Arrays.fill(iArr, i, h3, (h2 & 128) == 0 ? 0 : this.f17302b[this.f17301a.m20182h()]);
                        i = h3;
                    }
                }
            }
            Bitmap createBitmap = Bitmap.createBitmap(iArr, this.f17308h, this.f17309i, Bitmap.Config.ARGB_8888);
            int i2 = this.f17304d;
            float f = this.f17306f / i2;
            int i3 = this.f17305e;
            return new Cue(createBitmap, f, 0, this.f17307g / i3, 0, this.f17308h / i2, this.f17309i / i3);
        }

        /* renamed from: b */
        public void m21199b() {
            this.f17304d = 0;
            this.f17305e = 0;
            this.f17306f = 0;
            this.f17307g = 0;
            this.f17308h = 0;
            this.f17309i = 0;
            this.f17301a.m20199a(0);
            this.f17303c = false;
        }
    }
}
