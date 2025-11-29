package com.google.android.exoplayer2.text.pgs;

import android.graphics.Bitmap;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.text.Cue;
import com.google.android.exoplayer2.text.SimpleSubtitleDecoder;
import com.google.android.exoplayer2.text.Subtitle;
import com.google.android.exoplayer2.text.SubtitleDecoderException;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.android.exoplayer2.util.Util;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.zip.Inflater;

/* loaded from: classes.dex */
public final class PgsDecoder extends SimpleSubtitleDecoder {

    /* renamed from: o */
    public final ParsableByteArray f18221o = new ParsableByteArray();

    /* renamed from: p */
    public final ParsableByteArray f18222p = new ParsableByteArray();

    /* renamed from: q */
    public final CueBuilder f18223q = new CueBuilder();
    @Nullable

    /* renamed from: r */
    public Inflater f18224r;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class CueBuilder {

        /* renamed from: a */
        public final ParsableByteArray f18225a = new ParsableByteArray();

        /* renamed from: b */
        public final int[] f18226b = new int[256];

        /* renamed from: c */
        public boolean f18227c;

        /* renamed from: d */
        public int f18228d;

        /* renamed from: e */
        public int f18229e;

        /* renamed from: f */
        public int f18230f;

        /* renamed from: g */
        public int f18231g;

        /* renamed from: h */
        public int f18232h;

        /* renamed from: i */
        public int f18233i;

        /* renamed from: a */
        public final void m26819a(ParsableByteArray parsableByteArray, int i) {
            int z;
            if (i >= 4) {
                parsableByteArray.m25497g(3);
                int i2 = i - 4;
                if ((parsableByteArray.m25481w() & 128) != 0) {
                    if (i2 >= 7 && (z = parsableByteArray.m25478z()) >= 4) {
                        this.f18232h = parsableByteArray.m25518C();
                        this.f18233i = parsableByteArray.m25518C();
                        this.f18225a.m25503d(z - 4);
                        i2 -= 7;
                    } else {
                        return;
                    }
                }
                int d = this.f18225a.m25504d();
                int e = this.f18225a.m25502e();
                if (d < e && i2 > 0) {
                    int min = Math.min(i2, e - d);
                    parsableByteArray.m25509a(this.f18225a.m25506c(), d, min);
                    this.f18225a.m25499f(d + min);
                }
            }
        }

        /* renamed from: b */
        public final void m26816b(ParsableByteArray parsableByteArray, int i) {
            if (i >= 19) {
                this.f18228d = parsableByteArray.m25518C();
                this.f18229e = parsableByteArray.m25518C();
                parsableByteArray.m25497g(11);
                this.f18230f = parsableByteArray.m25518C();
                this.f18231g = parsableByteArray.m25518C();
            }
        }

        /* renamed from: c */
        public final void m26814c(ParsableByteArray parsableByteArray, int i) {
            if (i % 5 == 2) {
                parsableByteArray.m25497g(2);
                Arrays.fill(this.f18226b, 0);
                int i2 = i / 5;
                int i3 = 0;
                while (i3 < i2) {
                    int w = parsableByteArray.m25481w();
                    int w2 = parsableByteArray.m25481w();
                    int w3 = parsableByteArray.m25481w();
                    int w4 = parsableByteArray.m25481w();
                    int w5 = parsableByteArray.m25481w();
                    double d = w2;
                    double d2 = w3 - 128;
                    int i4 = i3;
                    double d3 = w4 - 128;
                    this.f18226b[w] = Util.m25361a((int) (d + (d3 * 1.772d)), 0, 255) | (Util.m25361a((int) ((d - (0.34414d * d3)) - (d2 * 0.71414d)), 0, 255) << 8) | (w5 << 24) | (Util.m25361a((int) ((1.402d * d2) + d), 0, 255) << 16);
                    i3 = i4 + 1;
                }
                this.f18227c = true;
            }
        }

        /* renamed from: b */
        public void m26818b() {
            this.f18228d = 0;
            this.f18229e = 0;
            this.f18230f = 0;
            this.f18231g = 0;
            this.f18232h = 0;
            this.f18233i = 0;
            this.f18225a.m25503d(0);
            this.f18227c = false;
        }

        @Nullable
        /* renamed from: a */
        public Cue m26821a() {
            int i;
            if (this.f18228d == 0 || this.f18229e == 0 || this.f18232h == 0 || this.f18233i == 0 || this.f18225a.m25502e() == 0 || this.f18225a.m25504d() != this.f18225a.m25502e() || !this.f18227c) {
                return null;
            }
            this.f18225a.m25499f(0);
            int[] iArr = new int[this.f18232h * this.f18233i];
            int i2 = 0;
            while (i2 < iArr.length) {
                int w = this.f18225a.m25481w();
                if (w != 0) {
                    i = i2 + 1;
                    iArr[i2] = this.f18226b[w];
                } else {
                    int w2 = this.f18225a.m25481w();
                    if (w2 != 0) {
                        i = ((w2 & 64) == 0 ? w2 & 63 : ((w2 & 63) << 8) | this.f18225a.m25481w()) + i2;
                        Arrays.fill(iArr, i2, i, (w2 & 128) == 0 ? 0 : this.f18226b[this.f18225a.m25481w()]);
                    }
                }
                i2 = i;
            }
            return new Cue.Builder().m26972a(Bitmap.createBitmap(iArr, this.f18232h, this.f18233i, Bitmap.Config.ARGB_8888)).m26968b(this.f18230f / this.f18228d).m26966b(0).m26974a(this.f18231g / this.f18229e, 0).m26973a(0).m26960d(this.f18232h / this.f18228d).m26975a(this.f18233i / this.f18229e).m26976a();
        }
    }

    public PgsDecoder() {
        super("PgsDecoder");
    }

    @Override // com.google.android.exoplayer2.text.SimpleSubtitleDecoder
    /* renamed from: a */
    public Subtitle mo26623a(byte[] bArr, int i, boolean z) throws SubtitleDecoderException {
        this.f18221o.m25510a(bArr, i);
        m26823a(this.f18221o);
        this.f18223q.m26818b();
        ArrayList arrayList = new ArrayList();
        while (this.f18221o.m25516a() >= 3) {
            Cue a = m26822a(this.f18221o, this.f18223q);
            if (a != null) {
                arrayList.add(a);
            }
        }
        return new PgsSubtitle(Collections.unmodifiableList(arrayList));
    }

    /* renamed from: a */
    public final void m26823a(ParsableByteArray parsableByteArray) {
        if (parsableByteArray.m25516a() > 0 && parsableByteArray.m25498g() == 120) {
            if (this.f18224r == null) {
                this.f18224r = new Inflater();
            }
            if (Util.m25339a(parsableByteArray, this.f18222p, this.f18224r)) {
                parsableByteArray.m25510a(this.f18222p.m25506c(), this.f18222p.m25502e());
            }
        }
    }

    @Nullable
    /* renamed from: a */
    public static Cue m26822a(ParsableByteArray parsableByteArray, CueBuilder cueBuilder) {
        int e = parsableByteArray.m25502e();
        int w = parsableByteArray.m25481w();
        int C = parsableByteArray.m25518C();
        int d = parsableByteArray.m25504d() + C;
        Cue cue = null;
        if (d > e) {
            parsableByteArray.m25499f(e);
            return null;
        }
        if (w != 128) {
            switch (w) {
                case 20:
                    cueBuilder.m26814c(parsableByteArray, C);
                    break;
                case 21:
                    cueBuilder.m26819a(parsableByteArray, C);
                    break;
                case 22:
                    cueBuilder.m26816b(parsableByteArray, C);
                    break;
            }
        } else {
            cue = cueBuilder.m26821a();
            cueBuilder.m26818b();
        }
        parsableByteArray.m25499f(d);
        return cue;
    }
}
