package com.google.android.exoplayer2.extractor.ts;

import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.e0.e;
import com.google.android.exoplayer2.e0.f;
import com.google.android.exoplayer2.e0.g;
import com.google.android.exoplayer2.e0.h;
import com.google.android.exoplayer2.e0.l;
import com.google.android.exoplayer2.e0.m;
import com.google.android.exoplayer2.extractor.ts.u;
import com.google.android.exoplayer2.util.b0;
import com.google.android.exoplayer2.util.p;
import com.google.android.exoplayer2.util.q;
import com.google.android.exoplayer2.util.y;
import java.io.IOException;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
public final class TsExtractor implements e {
    public static final int A = 135;
    public static final int B = 2;
    public static final int C = 27;
    public static final int D = 36;
    public static final int E = 21;
    public static final int F = 134;
    public static final int G = 89;
    private static final int H = 188;
    private static final int I = 71;
    private static final int J = 0;
    private static final int K = 8192;
    private static final int O = 9400;
    private static final int P = 5;
    public static final int q = 0;
    public static final int r = 1;
    public static final int s = 2;
    public static final int t = 3;
    public static final int u = 4;
    public static final int v = 15;
    public static final int w = 17;
    public static final int x = 129;
    public static final int y = 138;
    public static final int z = 130;

    /* renamed from: d  reason: collision with root package name */
    private final int f4823d;
    private final List<y> e;
    private final q f;
    private final SparseIntArray g;
    private final u.c h;
    private final SparseArray<u> i;
    private final SparseBooleanArray j;
    private g k;
    private int l;
    private boolean m;
    private u n;
    private int o;
    public static final h p = new a();
    private static final long L = b0.d("AC-3");
    private static final long M = b0.d("EAC3");
    private static final long N = b0.d("HEVC");

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface Mode {
    }

    /* loaded from: classes.dex */
    static class a implements h {
        a() {
        }

        @Override // com.google.android.exoplayer2.e0.h
        public e[] a() {
            return new e[]{new TsExtractor()};
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public class b implements q {

        /* renamed from: a  reason: collision with root package name */
        private final p f4824a = new p(new byte[4]);

        public b() {
        }

        @Override // com.google.android.exoplayer2.extractor.ts.q
        public void a(q qVar) {
            if (qVar.x() == 0) {
                qVar.f(7);
                int a2 = qVar.a() / 4;
                for (int i = 0; i < a2; i++) {
                    qVar.a(this.f4824a, 4);
                    int a3 = this.f4824a.a(16);
                    this.f4824a.c(3);
                    if (a3 == 0) {
                        this.f4824a.c(13);
                    } else {
                        int a4 = this.f4824a.a(13);
                        TsExtractor.this.i.put(a4, new r(new c(a4)));
                        TsExtractor.c(TsExtractor.this);
                    }
                }
                if (TsExtractor.this.f4823d != 2) {
                    TsExtractor.this.i.remove(0);
                }
            }
        }

        @Override // com.google.android.exoplayer2.extractor.ts.q
        public void a(y yVar, g gVar, u.d dVar) {
        }
    }

    public TsExtractor() {
        this(0);
    }

    static /* synthetic */ int c(TsExtractor tsExtractor) {
        int i = tsExtractor.l;
        tsExtractor.l = i + 1;
        return i;
    }

    @Override // com.google.android.exoplayer2.e0.e
    public void release() {
    }

    public TsExtractor(int i) {
        this(1, i);
    }

    private void d() {
        this.j.clear();
        this.i.clear();
        SparseArray<u> a2 = this.h.a();
        int size = a2.size();
        for (int i = 0; i < size; i++) {
            this.i.put(a2.keyAt(i), a2.valueAt(i));
        }
        this.i.put(0, new r(new b()));
        this.n = null;
    }

    public TsExtractor(int i, int i2) {
        this(i, new y(0L), new DefaultTsPayloadReaderFactory(i2));
    }

    public TsExtractor(int i, y yVar, u.c cVar) {
        this.h = (u.c) com.google.android.exoplayer2.util.a.a(cVar);
        this.f4823d = i;
        if (i == 1 || i == 2) {
            this.e = Collections.singletonList(yVar);
        } else {
            this.e = new ArrayList();
            this.e.add(yVar);
        }
        this.f = new q(new byte[O], 0);
        this.j = new SparseBooleanArray();
        this.i = new SparseArray<>();
        this.g = new SparseIntArray();
        d();
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0021, code lost:
        r2 = r2 + 1;
     */
    @Override // com.google.android.exoplayer2.e0.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean a(com.google.android.exoplayer2.e0.f r7) throws java.io.IOException, java.lang.InterruptedException {
        /*
            r6 = this;
            com.google.android.exoplayer2.util.q r0 = r6.f
            byte[] r0 = r0.f5683a
            r1 = 0
            r2 = 940(0x3ac, float:1.317E-42)
            r7.a(r0, r1, r2)
            r2 = 0
        L_0x000b:
            r3 = 188(0xbc, float:2.63E-43)
            if (r2 >= r3) goto L_0x0027
            r3 = 0
        L_0x0010:
            r4 = 5
            if (r3 != r4) goto L_0x0018
            r7.c(r2)
            r7 = 1
            return r7
        L_0x0018:
            int r4 = r3 * 188
            int r4 = r4 + r2
            r4 = r0[r4]
            r5 = 71
            if (r4 == r5) goto L_0x0024
            int r2 = r2 + 1
            goto L_0x000b
        L_0x0024:
            int r3 = r3 + 1
            goto L_0x0010
        L_0x0027:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.extractor.ts.TsExtractor.a(com.google.android.exoplayer2.e0.f):boolean");
    }

    @Override // com.google.android.exoplayer2.e0.e
    public void a(g gVar) {
        this.k = gVar;
        gVar.a(new m.b(C.f4435b));
    }

    @Override // com.google.android.exoplayer2.e0.e
    public void a(long j, long j2) {
        int size = this.e.size();
        for (int i = 0; i < size; i++) {
            this.e.get(i).d();
        }
        this.f.F();
        this.g.clear();
        d();
        this.o = 0;
    }

    @Override // com.google.android.exoplayer2.e0.e
    public int a(f fVar, l lVar) throws IOException, InterruptedException {
        q qVar = this.f;
        byte[] bArr = qVar.f5683a;
        if (9400 - qVar.c() < H) {
            int a2 = this.f.a();
            if (a2 > 0) {
                System.arraycopy(bArr, this.f.c(), bArr, 0, a2);
            }
            this.f.a(bArr, a2);
        }
        while (this.f.a() < H) {
            int d2 = this.f.d();
            int read = fVar.read(bArr, d2, 9400 - d2);
            if (read == -1) {
                return -1;
            }
            this.f.d(d2 + read);
        }
        int d3 = this.f.d();
        int c2 = this.f.c();
        int i = c2;
        while (i < d3 && bArr[i] != 71) {
            i++;
        }
        this.f.e(i);
        int i2 = i + H;
        if (i2 > d3) {
            this.o += i - c2;
            if (this.f4823d != 2 || this.o <= 376) {
                return 0;
            }
            throw new ParserException("Cannot find sync byte. Most likely not a Transport Stream.");
        }
        this.o = 0;
        int i3 = this.f.i();
        if ((8388608 & i3) != 0) {
            this.f.e(i2);
            return 0;
        }
        boolean z2 = (4194304 & i3) != 0;
        int i4 = (2096896 & i3) >> 8;
        boolean z3 = (i3 & 32) != 0;
        u uVar = (i3 & 16) != 0 ? this.i.get(i4) : null;
        if (uVar == null) {
            this.f.e(i2);
            return 0;
        }
        if (this.f4823d != 2) {
            int i5 = i3 & 15;
            int i6 = this.g.get(i4, i5 - 1);
            this.g.put(i4, i5);
            if (i6 == i5) {
                this.f.e(i2);
                return 0;
            } else if (i5 != ((i6 + 1) & 15)) {
                uVar.a();
            }
        }
        if (z3) {
            this.f.f(this.f.x());
        }
        this.f.d(i2);
        uVar.a(this.f, z2);
        this.f.d(d3);
        this.f.e(i2);
        return 0;
    }

    /* loaded from: classes.dex */
    private class c implements q {
        private static final int f = 5;
        private static final int g = 10;
        private static final int h = 106;
        private static final int i = 122;
        private static final int j = 123;
        private static final int k = 89;

        /* renamed from: a  reason: collision with root package name */
        private final p f4826a = new p(new byte[5]);

        /* renamed from: b  reason: collision with root package name */
        private final SparseArray<u> f4827b = new SparseArray<>();

        /* renamed from: c  reason: collision with root package name */
        private final SparseIntArray f4828c = new SparseIntArray();

        /* renamed from: d  reason: collision with root package name */
        private final int f4829d;

        public c(int i2) {
            this.f4829d = i2;
        }

        @Override // com.google.android.exoplayer2.extractor.ts.q
        public void a(q qVar) {
            y yVar;
            if (qVar.x() == 2) {
                int i2 = 0;
                if (TsExtractor.this.f4823d == 1 || TsExtractor.this.f4823d == 2 || TsExtractor.this.l == 1) {
                    yVar = (y) TsExtractor.this.e.get(0);
                } else {
                    yVar = new y(((y) TsExtractor.this.e.get(0)).a());
                    TsExtractor.this.e.add(yVar);
                }
                qVar.f(2);
                int D = qVar.D();
                int i3 = 5;
                qVar.f(5);
                qVar.a(this.f4826a, 2);
                int i4 = 4;
                this.f4826a.c(4);
                qVar.f(this.f4826a.a(12));
                if (TsExtractor.this.f4823d == 2 && TsExtractor.this.n == null) {
                    u.b bVar = new u.b(21, null, null, new byte[0]);
                    TsExtractor tsExtractor = TsExtractor.this;
                    tsExtractor.n = tsExtractor.h.a(21, bVar);
                    TsExtractor.this.n.a(yVar, TsExtractor.this.k, new u.d(D, 21, 8192));
                }
                this.f4827b.clear();
                this.f4828c.clear();
                int a2 = qVar.a();
                while (a2 > 0) {
                    qVar.a(this.f4826a, i3);
                    int a3 = this.f4826a.a(8);
                    this.f4826a.c(3);
                    int a4 = this.f4826a.a(13);
                    this.f4826a.c(i4);
                    int a5 = this.f4826a.a(12);
                    u.b a6 = a(qVar, a5);
                    if (a3 == 6) {
                        a3 = a6.f4913a;
                    }
                    a2 -= a5 + 5;
                    int i5 = TsExtractor.this.f4823d == 2 ? a3 : a4;
                    if (!TsExtractor.this.j.get(i5)) {
                        u a7 = (TsExtractor.this.f4823d == 2 && a3 == 21) ? TsExtractor.this.n : TsExtractor.this.h.a(a3, a6);
                        if (TsExtractor.this.f4823d != 2 || a4 < this.f4828c.get(i5, 8192)) {
                            this.f4828c.put(i5, a4);
                            this.f4827b.put(i5, a7);
                        }
                    }
                    i3 = 5;
                    i4 = 4;
                }
                int size = this.f4828c.size();
                for (int i6 = 0; i6 < size; i6++) {
                    int keyAt = this.f4828c.keyAt(i6);
                    TsExtractor.this.j.put(keyAt, true);
                    u valueAt = this.f4827b.valueAt(i6);
                    if (valueAt != null) {
                        if (valueAt != TsExtractor.this.n) {
                            valueAt.a(yVar, TsExtractor.this.k, new u.d(D, keyAt, 8192));
                        }
                        TsExtractor.this.i.put(this.f4828c.valueAt(i6), valueAt);
                    }
                }
                if (TsExtractor.this.f4823d != 2) {
                    TsExtractor.this.i.remove(this.f4829d);
                    TsExtractor tsExtractor2 = TsExtractor.this;
                    if (tsExtractor2.f4823d != 1) {
                        i2 = TsExtractor.this.l - 1;
                    }
                    tsExtractor2.l = i2;
                    if (TsExtractor.this.l == 0) {
                        TsExtractor.this.k.a();
                        TsExtractor.this.m = true;
                    }
                } else if (!TsExtractor.this.m) {
                    TsExtractor.this.k.a();
                    TsExtractor.this.l = 0;
                    TsExtractor.this.m = true;
                }
            }
        }

        @Override // com.google.android.exoplayer2.extractor.ts.q
        public void a(y yVar, g gVar, u.d dVar) {
        }

        private u.b a(q qVar, int i2) {
            int c2 = qVar.c();
            int i3 = i2 + c2;
            String str = null;
            int i4 = -1;
            ArrayList arrayList = null;
            while (qVar.c() < i3) {
                int x = qVar.x();
                int c3 = qVar.c() + qVar.x();
                if (x == 5) {
                    long z = qVar.z();
                    if (z != TsExtractor.L) {
                        if (z != TsExtractor.M) {
                            if (z == TsExtractor.N) {
                                i4 = 36;
                            }
                            qVar.f(c3 - qVar.c());
                        }
                        i4 = TsExtractor.A;
                        qVar.f(c3 - qVar.c());
                    }
                    i4 = TsExtractor.x;
                    qVar.f(c3 - qVar.c());
                } else {
                    if (x != 106) {
                        if (x != 122) {
                            if (x == 123) {
                                i4 = TsExtractor.y;
                            } else if (x == 10) {
                                str = qVar.b(3).trim();
                            } else if (x == 89) {
                                ArrayList arrayList2 = new ArrayList();
                                while (qVar.c() < c3) {
                                    String trim = qVar.b(3).trim();
                                    int x2 = qVar.x();
                                    byte[] bArr = new byte[4];
                                    qVar.a(bArr, 0, 4);
                                    arrayList2.add(new u.a(trim, x2, bArr));
                                }
                                arrayList = arrayList2;
                                i4 = 89;
                            }
                            qVar.f(c3 - qVar.c());
                        }
                        i4 = TsExtractor.A;
                        qVar.f(c3 - qVar.c());
                    }
                    i4 = TsExtractor.x;
                    qVar.f(c3 - qVar.c());
                }
            }
            qVar.e(i3);
            return new u.b(i4, str, arrayList, Arrays.copyOfRange(qVar.f5683a, c2, i3));
        }
    }
}
