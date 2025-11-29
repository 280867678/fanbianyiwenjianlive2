package com.google.android.exoplayer2.text.j;

import android.text.Layout;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.text.style.UnderlineSpan;
import androidx.core.view.i;
import androidx.recyclerview.widget.m;
import com.google.android.exoplayer2.extractor.ts.p;
import com.google.android.exoplayer2.text.Cue;
import com.google.android.exoplayer2.text.SubtitleDecoderException;
import com.google.android.exoplayer2.text.c;
import com.google.android.exoplayer2.text.f;
import com.google.android.exoplayer2.text.g;
import com.google.android.exoplayer2.util.n;
import com.google.android.exoplayer2.util.q;
import com.niming.weipa.model.RefreshEvent;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.ByteCompanionObject;

/* compiled from: Cea608Decoder.java */
/* loaded from: classes.dex */
public final class a extends d {
    private static final int A = 0;
    private static final int B = 1;
    private static final int C = 2;
    private static final int D = 3;
    private static final int H = 7;
    private static final int I = 8;
    private static final int J = 4;
    private static final byte K = -4;
    private static final byte L = 32;
    private static final byte M = 37;
    private static final byte N = 38;
    private static final byte O = 39;
    private static final byte P = 41;
    private static final byte Q = 47;
    private static final byte R = 44;
    private static final byte S = 45;
    private static final byte T = 46;
    private static final byte U = 36;
    private static final byte V = 33;
    private static final int u = 4;
    private static final int v = 2;
    private static final int w = 1;
    private static final int x = 0;
    private static final int y = 1;
    private static final int z = 4;
    private final int j;
    private final int k;
    private List<Cue> n;
    private List<Cue> o;
    private int p;
    private int q;
    private boolean r;
    private byte s;
    private byte t;
    private static final int[] E = {11, 1, 3, 12, 14, 5, 7, 9};
    private static final int[] F = {0, 4, 8, 12, 16, 20, 24, 28};
    private static final int[] G = {-1, -16711936, -16776961, -16711681, androidx.core.d.b.a.f878c, i.u, -65281};
    private static final int[] W = {32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 225, 43, 44, 45, 46, 47, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, 62, 63, 64, 65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 91, RefreshEvent.GET_USER_INFO_EVENT, 93, 237, 243, m.f.f1745c, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 231, 247, 209, 241, 9632};
    private static final int[] X = {174, 176, p.t, 191, 8482, 162, 163, 9834, 224, 32, 232, 226, 234, 238, tv.danmaku.ijk.media.player.i.Y0, 251};
    private static final int[] Y = {193, 201, 211, 218, 220, 252, 8216, 161, 42, 39, 8212, 169, 8480, 8226, 8220, 8221, p.u, 194, 199, 200, 202, 203, 235, 206, 207, 239, com.flyco.tablayout.a.f, 217, 249, 219, 171, 187};
    private static final int[] Z = {195, 227, 205, 204, 236, 210, 242, 213, 245, 123, 125, 92, 94, 95, 124, 126, 196, 228, 214, 246, 223, 165, 164, 9474, 197, 229, 216, 248, 9484, 9488, 9492, 9496};
    private final q i = new q();
    private final ArrayList<C0203a> l = new ArrayList<>();
    private C0203a m = new C0203a(0, 4);

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Cea608Decoder.java */
    /* renamed from: com.google.android.exoplayer2.text.j.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0203a {
        private static final int i = 32;
        private static final int j = 15;

        /* renamed from: a  reason: collision with root package name */
        private final List<C0204a> f5338a = new ArrayList();

        /* renamed from: b  reason: collision with root package name */
        private final List<SpannableString> f5339b = new ArrayList();

        /* renamed from: c  reason: collision with root package name */
        private final StringBuilder f5340c = new StringBuilder();

        /* renamed from: d  reason: collision with root package name */
        private int f5341d;
        private int e;
        private int f;
        private int g;
        private int h;

        /* JADX INFO: Access modifiers changed from: private */
        /* compiled from: Cea608Decoder.java */
        /* renamed from: com.google.android.exoplayer2.text.j.a$a$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        public static class C0204a {

            /* renamed from: a  reason: collision with root package name */
            public final int f5342a;

            /* renamed from: b  reason: collision with root package name */
            public final boolean f5343b;

            /* renamed from: c  reason: collision with root package name */
            public int f5344c;

            public C0204a(int i, boolean z, int i2) {
                this.f5342a = i;
                this.f5343b = z;
                this.f5344c = i2;
            }
        }

        public C0203a(int i2, int i3) {
            a(i2);
            b(i3);
        }

        public void a(int i2) {
            this.g = i2;
            this.f5338a.clear();
            this.f5339b.clear();
            this.f5340c.setLength(0);
            this.f5341d = 15;
            this.e = 0;
            this.f = 0;
        }

        public void b(int i2) {
            this.h = i2;
        }

        public void c(int i2) {
            this.e = i2;
        }

        public int d() {
            return this.f5341d;
        }

        public boolean e() {
            return this.f5338a.isEmpty() && this.f5339b.isEmpty() && this.f5340c.length() == 0;
        }

        public void f() {
            this.f5339b.add(c());
            this.f5340c.setLength(0);
            this.f5338a.clear();
            int min = Math.min(this.h, this.f5341d);
            while (this.f5339b.size() >= min) {
                this.f5339b.remove(0);
            }
        }

        public String toString() {
            return this.f5340c.toString();
        }

        public Cue b() {
            int i2;
            float f;
            int i3;
            int i4;
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            for (int i5 = 0; i5 < this.f5339b.size(); i5++) {
                spannableStringBuilder.append((CharSequence) this.f5339b.get(i5));
                spannableStringBuilder.append('\n');
            }
            spannableStringBuilder.append((CharSequence) c());
            if (spannableStringBuilder.length() == 0) {
                return null;
            }
            int i6 = this.e + this.f;
            int length = (32 - i6) - spannableStringBuilder.length();
            int i7 = i6 - length;
            if (this.g == 2 && (Math.abs(i7) < 3 || length < 0)) {
                f = 0.5f;
                i2 = 1;
            } else if (this.g != 2 || i7 <= 0) {
                f = ((i6 / 32.0f) * 0.8f) + 0.1f;
                i2 = 0;
            } else {
                f = (((32 - length) / 32.0f) * 0.8f) + 0.1f;
                i2 = 2;
            }
            if (this.g == 1 || (i4 = this.f5341d) > 7) {
                i4 = (this.f5341d - 15) - 2;
                i3 = 2;
            } else {
                i3 = 0;
            }
            return new Cue(spannableStringBuilder, Layout.Alignment.ALIGN_NORMAL, i4, 1, i3, f, i2, Float.MIN_VALUE);
        }

        public SpannableString c() {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.f5340c);
            int length = spannableStringBuilder.length();
            int i2 = 0;
            int i3 = -1;
            int i4 = -1;
            int i5 = 0;
            int i6 = -1;
            int i7 = -1;
            boolean z = false;
            while (i2 < this.f5338a.size()) {
                C0204a aVar = this.f5338a.get(i2);
                boolean z2 = aVar.f5343b;
                int i8 = aVar.f5342a;
                if (i8 != 8) {
                    z = i8 == 7;
                    if (i8 != 7) {
                        i7 = a.G[i8];
                    }
                }
                int i9 = aVar.f5344c;
                i2++;
                if (i9 != (i2 < this.f5338a.size() ? this.f5338a.get(i2).f5344c : length)) {
                    if (i3 != -1 && !z2) {
                        b(spannableStringBuilder, i3, i9);
                        i3 = -1;
                    } else if (i3 == -1 && z2) {
                        i3 = i9;
                    }
                    if (i4 != -1 && !z) {
                        a(spannableStringBuilder, i4, i9);
                        i4 = -1;
                    } else if (i4 == -1 && z) {
                        i4 = i9;
                    }
                    if (i7 != i6) {
                        a(spannableStringBuilder, i5, i9, i6);
                        i6 = i7;
                        i5 = i9;
                    }
                }
            }
            if (!(i3 == -1 || i3 == length)) {
                b(spannableStringBuilder, i3, length);
            }
            if (!(i4 == -1 || i4 == length)) {
                a(spannableStringBuilder, i4, length);
            }
            if (i5 != length) {
                a(spannableStringBuilder, i5, length, i6);
            }
            return new SpannableString(spannableStringBuilder);
        }

        public void d(int i2) {
            this.f5341d = i2;
        }

        public void e(int i2) {
            this.f = i2;
        }

        public void a() {
            int length = this.f5340c.length();
            if (length > 0) {
                this.f5340c.delete(length - 1, length);
                for (int size = this.f5338a.size() - 1; size >= 0; size--) {
                    C0204a aVar = this.f5338a.get(size);
                    int i2 = aVar.f5344c;
                    if (i2 == length) {
                        aVar.f5344c = i2 - 1;
                    } else {
                        return;
                    }
                }
            }
        }

        public void a(int i2, boolean z) {
            this.f5338a.add(new C0204a(i2, z, this.f5340c.length()));
        }

        private static void b(SpannableStringBuilder spannableStringBuilder, int i2, int i3) {
            spannableStringBuilder.setSpan(new UnderlineSpan(), i2, i3, 33);
        }

        public void a(char c2) {
            this.f5340c.append(c2);
        }

        private static void a(SpannableStringBuilder spannableStringBuilder, int i2, int i3) {
            spannableStringBuilder.setSpan(new StyleSpan(2), i2, i3, 33);
        }

        private static void a(SpannableStringBuilder spannableStringBuilder, int i2, int i3, int i4) {
            if (i4 != -1) {
                spannableStringBuilder.setSpan(new ForegroundColorSpan(i4), i2, i3, 33);
            }
        }
    }

    public a(String str, int i) {
        this.j = n.c0.equals(str) ? 2 : 3;
        if (i == 3 || i == 4) {
            this.k = 2;
        } else {
            this.k = 1;
        }
        a(0);
        g();
    }

    private static boolean c(byte b2, byte b3) {
        return (b2 & 247) == 17 && (b3 & 240) == 32;
    }

    private static boolean d(byte b2, byte b3) {
        return (b2 & 247) == 20 && (b3 & 240) == 32;
    }

    private static boolean e(byte b2, byte b3) {
        return (b2 & 240) == 16 && (b3 & 192) == 64;
    }

    private void f(byte b2) {
        if (b2 == 32) {
            a(2);
        } else if (b2 != 41) {
            switch (b2) {
                case 37:
                    a(1);
                    b(2);
                    return;
                case 38:
                    a(1);
                    b(3);
                    return;
                case 39:
                    a(1);
                    b(4);
                    return;
                default:
                    int i = this.p;
                    if (i != 0) {
                        if (b2 == 33) {
                            this.m.a();
                            return;
                        } else if (b2 != 36) {
                            switch (b2) {
                                case 44:
                                    this.n = null;
                                    if (i == 1 || i == 3) {
                                        g();
                                        return;
                                    }
                                    return;
                                case 45:
                                    if (i == 1 && !this.m.e()) {
                                        this.m.f();
                                        return;
                                    }
                                    return;
                                case 46:
                                    g();
                                    return;
                                case 47:
                                    this.n = f();
                                    g();
                                    return;
                                default:
                                    return;
                            }
                        } else {
                            return;
                        }
                    } else {
                        return;
                    }
            }
        } else {
            a(3);
        }
    }

    private static boolean f(byte b2, byte b3) {
        return (b2 & 247) == 23 && b3 >= 33 && b3 <= 35;
    }

    private void g() {
        this.m.a(this.p);
        this.l.clear();
        this.l.add(this.m);
    }

    private static boolean g(byte b2) {
        return (b2 & 240) == 16;
    }

    @Override // com.google.android.exoplayer2.text.j.d, com.google.android.exoplayer2.decoder.c
    public /* bridge */ /* synthetic */ g a() throws SubtitleDecoderException {
        return super.a();
    }

    @Override // com.google.android.exoplayer2.text.j.d, com.google.android.exoplayer2.decoder.c
    public /* bridge */ /* synthetic */ f b() throws SubtitleDecoderException {
        return super.b();
    }

    @Override // com.google.android.exoplayer2.text.j.d
    protected c c() {
        List<Cue> list = this.n;
        this.o = list;
        return new e(list);
    }

    @Override // com.google.android.exoplayer2.text.j.d
    protected boolean d() {
        return this.n != this.o;
    }

    @Override // com.google.android.exoplayer2.text.j.d, com.google.android.exoplayer2.decoder.c
    public void flush() {
        super.flush();
        this.n = null;
        this.o = null;
        a(0);
        b(4);
        g();
        this.r = false;
        this.s = (byte) 0;
        this.t = (byte) 0;
    }

    @Override // com.google.android.exoplayer2.text.j.d, com.google.android.exoplayer2.decoder.c
    public String getName() {
        return "Cea608Decoder";
    }

    @Override // com.google.android.exoplayer2.text.j.d, com.google.android.exoplayer2.decoder.c
    public void release() {
    }

    private static char d(byte b2) {
        return (char) X[b2 & 15];
    }

    private void e(byte b2) {
        this.m.a(' ');
        this.m.a((b2 >> 1) & 7, (b2 & 1) == 1);
    }

    @Override // com.google.android.exoplayer2.text.j.d, com.google.android.exoplayer2.text.d
    public /* bridge */ /* synthetic */ void a(long j) {
        super.a(j);
    }

    @Override // com.google.android.exoplayer2.text.j.d
    public /* bridge */ /* synthetic */ void b(f fVar) throws SubtitleDecoderException {
        super.a(fVar);
    }

    private void b(byte b2, byte b3) {
        int i = E[b2 & 7];
        boolean z2 = false;
        if ((b3 & L) != 0) {
            i++;
        }
        if (i != this.m.d()) {
            if (this.p != 1 && !this.m.e()) {
                this.m = new C0203a(this.p, this.q);
                this.l.add(this.m);
            }
            this.m.d(i);
        }
        boolean z3 = (b3 & 16) == 16;
        if ((b3 & 1) == 1) {
            z2 = true;
        }
        int i2 = (b3 >> 1) & 7;
        this.m.a(z3 ? 8 : i2, z2);
        if (z3) {
            this.m.c(F[i2]);
        }
    }

    private static char c(byte b2) {
        return (char) Z[b2 & 31];
    }

    @Override // com.google.android.exoplayer2.text.j.d
    protected void a(f fVar) {
        this.i.a(fVar.q0.array(), fVar.q0.limit());
        boolean z2 = false;
        boolean z3 = false;
        while (true) {
            int a2 = this.i.a();
            int i = this.j;
            if (a2 < i) {
                break;
            }
            byte x2 = i == 2 ? (byte) -4 : (byte) this.i.x();
            byte x3 = (byte) (this.i.x() & kotlinx.coroutines.scheduling.m.f10251c);
            byte x4 = (byte) (this.i.x() & kotlinx.coroutines.scheduling.m.f10251c);
            if ((x2 & 6) == 4 && (this.k != 1 || (x2 & 1) == 0)) {
                if (this.k != 2 || (x2 & 1) == 1) {
                    if (x3 != 0 || x4 != 0) {
                        if ((x3 & 247) == 17 && (x4 & 240) == 48) {
                            this.m.a(d(x4));
                        } else if ((x3 & 246) == 18 && (x4 & 224) == 32) {
                            this.m.a();
                            if ((x3 & 1) == 0) {
                                this.m.a(b(x4));
                            } else {
                                this.m.a(c(x4));
                            }
                        } else if ((x3 & 224) == 0) {
                            z3 = a(x3, x4);
                        } else {
                            this.m.a(a(x3));
                            if ((x4 & 224) != 0) {
                                this.m.a(a(x4));
                            }
                        }
                        z2 = true;
                    }
                }
            }
        }
        if (z2) {
            if (!z3) {
                this.r = false;
            }
            int i2 = this.p;
            if (i2 == 1 || i2 == 3) {
                this.n = f();
            }
        }
    }

    private void b(int i) {
        this.q = i;
        this.m.b(i);
    }

    private static char b(byte b2) {
        return (char) Y[b2 & 31];
    }

    private List<Cue> f() {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < this.l.size(); i++) {
            Cue b2 = this.l.get(i).b();
            if (b2 != null) {
                arrayList.add(b2);
            }
        }
        return arrayList;
    }

    private boolean a(byte b2, byte b3) {
        boolean g = g(b2);
        if (g) {
            if (this.r && this.s == b2 && this.t == b3) {
                this.r = false;
                return true;
            }
            this.r = true;
            this.s = b2;
            this.t = b3;
        }
        if (c(b2, b3)) {
            e(b3);
        } else if (e(b2, b3)) {
            b(b2, b3);
        } else if (f(b2, b3)) {
            this.m.e(b3 - 32);
        } else if (d(b2, b3)) {
            f(b3);
        }
        return g;
    }

    private void a(int i) {
        int i2 = this.p;
        if (i2 != i) {
            this.p = i;
            g();
            if (i2 == 3 || i == 1 || i == 0) {
                this.n = null;
            }
        }
    }

    private static char a(byte b2) {
        return (char) W[(b2 & ByteCompanionObject.MAX_VALUE) - 32];
    }
}
