package com.google.android.exoplayer2.text.k;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Region;
import android.util.Log;
import android.util.SparseArray;
import androidx.core.view.ViewCompat;
import com.google.android.exoplayer2.text.Cue;
import com.google.android.exoplayer2.util.b0;
import com.google.android.exoplayer2.util.p;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlinx.coroutines.scheduling.m;

/* compiled from: DvbParser.java */
/* loaded from: classes.dex */
final class b {
    private static final String h = "DvbParser";
    private static final int i = 16;
    private static final int j = 17;
    private static final int k = 18;
    private static final int l = 19;
    private static final int m = 20;
    private static final int n = 0;
    private static final int o = 2;
    private static final int p = 3;
    private static final int q = 0;
    private static final int r = 1;
    private static final int s = 16;
    private static final int t = 17;
    private static final int u = 18;
    private static final int v = 32;
    private static final int w = 33;
    private static final int x = 34;
    private static final int y = 240;

    /* renamed from: a  reason: collision with root package name */
    private final Paint f5361a = new Paint();

    /* renamed from: b  reason: collision with root package name */
    private final Paint f5362b = new Paint();

    /* renamed from: c  reason: collision with root package name */
    private final Canvas f5363c = new Canvas();

    /* renamed from: d  reason: collision with root package name */
    private final C0205b f5364d = new C0205b(719, 575, 0, 719, 0, 575);
    private final a e = new a(0, b(), c(), d());
    private final h f;
    private Bitmap g;
    private static final byte[] z = {0, 7, 8, 15};
    private static final byte[] A = {0, 119, -120, -1};
    private static final byte[] B = {0, 17, 34, 51, 68, 85, 102, 119, -120, -103, -86, -69, -52, -35, -18, -1};

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: DvbParser.java */
    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public final int f5365a;

        /* renamed from: b  reason: collision with root package name */
        public final int[] f5366b;

        /* renamed from: c  reason: collision with root package name */
        public final int[] f5367c;

        /* renamed from: d  reason: collision with root package name */
        public final int[] f5368d;

        public a(int i, int[] iArr, int[] iArr2, int[] iArr3) {
            this.f5365a = i;
            this.f5366b = iArr;
            this.f5367c = iArr2;
            this.f5368d = iArr3;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: DvbParser.java */
    /* renamed from: com.google.android.exoplayer2.text.k.b$b  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static final class C0205b {

        /* renamed from: a  reason: collision with root package name */
        public final int f5369a;

        /* renamed from: b  reason: collision with root package name */
        public final int f5370b;

        /* renamed from: c  reason: collision with root package name */
        public final int f5371c;

        /* renamed from: d  reason: collision with root package name */
        public final int f5372d;
        public final int e;
        public final int f;

        public C0205b(int i, int i2, int i3, int i4, int i5, int i6) {
            this.f5369a = i;
            this.f5370b = i2;
            this.f5371c = i3;
            this.f5372d = i4;
            this.e = i5;
            this.f = i6;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: DvbParser.java */
    /* loaded from: classes.dex */
    public static final class c {

        /* renamed from: a  reason: collision with root package name */
        public final int f5373a;

        /* renamed from: b  reason: collision with root package name */
        public final boolean f5374b;

        /* renamed from: c  reason: collision with root package name */
        public final byte[] f5375c;

        /* renamed from: d  reason: collision with root package name */
        public final byte[] f5376d;

        public c(int i, boolean z, byte[] bArr, byte[] bArr2) {
            this.f5373a = i;
            this.f5374b = z;
            this.f5375c = bArr;
            this.f5376d = bArr2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: DvbParser.java */
    /* loaded from: classes.dex */
    public static final class d {

        /* renamed from: a  reason: collision with root package name */
        public final int f5377a;

        /* renamed from: b  reason: collision with root package name */
        public final int f5378b;

        /* renamed from: c  reason: collision with root package name */
        public final int f5379c;

        /* renamed from: d  reason: collision with root package name */
        public final SparseArray<e> f5380d;

        public d(int i, int i2, int i3, SparseArray<e> sparseArray) {
            this.f5377a = i;
            this.f5378b = i2;
            this.f5379c = i3;
            this.f5380d = sparseArray;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: DvbParser.java */
    /* loaded from: classes.dex */
    public static final class e {

        /* renamed from: a  reason: collision with root package name */
        public final int f5381a;

        /* renamed from: b  reason: collision with root package name */
        public final int f5382b;

        public e(int i, int i2) {
            this.f5381a = i;
            this.f5382b = i2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: DvbParser.java */
    /* loaded from: classes.dex */
    public static final class f {

        /* renamed from: a  reason: collision with root package name */
        public final int f5383a;

        /* renamed from: b  reason: collision with root package name */
        public final boolean f5384b;

        /* renamed from: c  reason: collision with root package name */
        public final int f5385c;

        /* renamed from: d  reason: collision with root package name */
        public final int f5386d;
        public final int e;
        public final int f;
        public final int g;
        public final int h;
        public final int i;
        public final int j;
        public final SparseArray<g> k;

        public f(int i, boolean z, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, SparseArray<g> sparseArray) {
            this.f5383a = i;
            this.f5384b = z;
            this.f5385c = i2;
            this.f5386d = i3;
            this.e = i4;
            this.f = i5;
            this.g = i6;
            this.h = i7;
            this.i = i8;
            this.j = i9;
            this.k = sparseArray;
        }

        public void a(f fVar) {
            if (fVar != null) {
                SparseArray<g> sparseArray = fVar.k;
                for (int i = 0; i < sparseArray.size(); i++) {
                    this.k.put(sparseArray.keyAt(i), sparseArray.valueAt(i));
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: DvbParser.java */
    /* loaded from: classes.dex */
    public static final class g {

        /* renamed from: a  reason: collision with root package name */
        public final int f5387a;

        /* renamed from: b  reason: collision with root package name */
        public final int f5388b;

        /* renamed from: c  reason: collision with root package name */
        public final int f5389c;

        /* renamed from: d  reason: collision with root package name */
        public final int f5390d;
        public final int e;
        public final int f;

        public g(int i, int i2, int i3, int i4, int i5, int i6) {
            this.f5387a = i;
            this.f5388b = i2;
            this.f5389c = i3;
            this.f5390d = i4;
            this.e = i5;
            this.f = i6;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: DvbParser.java */
    /* loaded from: classes.dex */
    public static final class h {

        /* renamed from: a  reason: collision with root package name */
        public final int f5391a;

        /* renamed from: b  reason: collision with root package name */
        public final int f5392b;

        /* renamed from: c  reason: collision with root package name */
        public final SparseArray<f> f5393c = new SparseArray<>();

        /* renamed from: d  reason: collision with root package name */
        public final SparseArray<a> f5394d = new SparseArray<>();
        public final SparseArray<c> e = new SparseArray<>();
        public final SparseArray<a> f = new SparseArray<>();
        public final SparseArray<c> g = new SparseArray<>();
        public C0205b h;
        public d i;

        public h(int i, int i2) {
            this.f5391a = i;
            this.f5392b = i2;
        }

        public void a() {
            this.f5393c.clear();
            this.f5394d.clear();
            this.e.clear();
            this.f.clear();
            this.g.clear();
            this.h = null;
            this.i = null;
        }
    }

    public b(int i2, int i3) {
        this.f5361a.setStyle(Paint.Style.FILL_AND_STROKE);
        this.f5361a.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC));
        this.f5361a.setPathEffect(null);
        this.f5362b.setStyle(Paint.Style.FILL);
        this.f5362b.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OVER));
        this.f5362b.setPathEffect(null);
        this.f = new h(i2, i3);
    }

    private static int a(int i2, int i3, int i4, int i5) {
        return (i2 << 24) | (i3 << 16) | (i4 << 8) | i5;
    }

    private static d b(p pVar, int i2) {
        int a2 = pVar.a(8);
        int a3 = pVar.a(4);
        int a4 = pVar.a(2);
        pVar.c(2);
        int i3 = i2 - 2;
        SparseArray sparseArray = new SparseArray();
        while (i3 > 0) {
            int a5 = pVar.a(8);
            pVar.c(8);
            i3 -= 6;
            sparseArray.put(a5, new e(pVar.a(16), pVar.a(16)));
        }
        return new d(a2, a3, a4, sparseArray);
    }

    private static f c(p pVar, int i2) {
        int i3;
        int i4;
        int a2 = pVar.a(8);
        pVar.c(4);
        boolean e2 = pVar.e();
        pVar.c(3);
        int i5 = 16;
        int a3 = pVar.a(16);
        int a4 = pVar.a(16);
        int a5 = pVar.a(3);
        int a6 = pVar.a(3);
        int i6 = 2;
        pVar.c(2);
        int a7 = pVar.a(8);
        int a8 = pVar.a(8);
        int a9 = pVar.a(4);
        int a10 = pVar.a(2);
        pVar.c(2);
        int i7 = i2 - 10;
        SparseArray sparseArray = new SparseArray();
        while (i7 > 0) {
            int a11 = pVar.a(i5);
            int a12 = pVar.a(i6);
            int a13 = pVar.a(i6);
            int a14 = pVar.a(12);
            pVar.c(4);
            int a15 = pVar.a(12);
            i7 -= 6;
            if (a12 == 1 || a12 == 2) {
                i7 -= 2;
                i4 = pVar.a(8);
                i3 = pVar.a(8);
            } else {
                i4 = 0;
                i3 = 0;
            }
            sparseArray.put(a11, new g(a12, a13, a14, a15, i4, i3));
            a10 = a10;
            i6 = 2;
            i5 = 16;
        }
        return new f(a2, e2, a3, a4, a5, a6, a7, a8, a9, a10, sparseArray);
    }

    private static int[] d() {
        int[] iArr = new int[256];
        iArr[0] = 0;
        for (int i2 = 0; i2 < iArr.length; i2++) {
            int i3 = 255;
            if (i2 < 8) {
                int i4 = (i2 & 1) != 0 ? 255 : 0;
                int i5 = (i2 & 2) != 0 ? 255 : 0;
                if ((i2 & 4) == 0) {
                    i3 = 0;
                }
                iArr[i2] = a(63, i4, i5, i3);
            } else {
                int i6 = i2 & 136;
                int i7 = 170;
                int i8 = 85;
                if (i6 == 0) {
                    int i9 = ((i2 & 1) != 0 ? 85 : 0) + ((i2 & 16) != 0 ? 170 : 0);
                    int i10 = ((i2 & 2) != 0 ? 85 : 0) + ((i2 & 32) != 0 ? 170 : 0);
                    if ((i2 & 4) == 0) {
                        i8 = 0;
                    }
                    if ((i2 & 64) == 0) {
                        i7 = 0;
                    }
                    iArr[i2] = a(255, i9, i10, i8 + i7);
                } else if (i6 != 8) {
                    int i11 = 43;
                    if (i6 == 128) {
                        int i12 = ((i2 & 1) != 0 ? 43 : 0) + m.f10251c + ((i2 & 16) != 0 ? 85 : 0);
                        int i13 = ((i2 & 2) != 0 ? 43 : 0) + m.f10251c + ((i2 & 32) != 0 ? 85 : 0);
                        if ((i2 & 4) == 0) {
                            i11 = 0;
                        }
                        int i14 = i11 + m.f10251c;
                        if ((i2 & 64) == 0) {
                            i8 = 0;
                        }
                        iArr[i2] = a(255, i12, i13, i14 + i8);
                    } else if (i6 == 136) {
                        int i15 = ((i2 & 1) != 0 ? 43 : 0) + ((i2 & 16) != 0 ? 85 : 0);
                        int i16 = ((i2 & 2) != 0 ? 43 : 0) + ((i2 & 32) != 0 ? 85 : 0);
                        if ((i2 & 4) == 0) {
                            i11 = 0;
                        }
                        if ((i2 & 64) == 0) {
                            i8 = 0;
                        }
                        iArr[i2] = a(255, i15, i16, i11 + i8);
                    }
                } else {
                    int i17 = ((i2 & 1) != 0 ? 85 : 0) + ((i2 & 16) != 0 ? 170 : 0);
                    int i18 = ((i2 & 2) != 0 ? 85 : 0) + ((i2 & 32) != 0 ? 170 : 0);
                    if ((i2 & 4) == 0) {
                        i8 = 0;
                    }
                    if ((i2 & 64) == 0) {
                        i7 = 0;
                    }
                    iArr[i2] = a(m.f10251c, i17, i18, i8 + i7);
                }
            }
        }
        return iArr;
    }

    public void a() {
        this.f.a();
    }

    public List<Cue> a(byte[] bArr, int i2) {
        int i3;
        int i4;
        p pVar = new p(bArr, i2);
        while (pVar.a() >= 48 && pVar.a(8) == 15) {
            a(pVar, this.f);
        }
        h hVar = this.f;
        if (hVar.i == null) {
            return Collections.emptyList();
        }
        C0205b bVar = hVar.h;
        if (bVar == null) {
            bVar = this.f5364d;
        }
        Bitmap bitmap = this.g;
        if (!(bitmap != null && bVar.f5369a + 1 == bitmap.getWidth() && bVar.f5370b + 1 == this.g.getHeight())) {
            this.g = Bitmap.createBitmap(bVar.f5369a + 1, bVar.f5370b + 1, Bitmap.Config.ARGB_8888);
            this.f5363c.setBitmap(this.g);
        }
        ArrayList arrayList = new ArrayList();
        SparseArray<e> sparseArray = this.f.i.f5380d;
        for (int i5 = 0; i5 < sparseArray.size(); i5++) {
            e valueAt = sparseArray.valueAt(i5);
            f fVar = this.f.f5393c.get(sparseArray.keyAt(i5));
            int i6 = valueAt.f5381a + bVar.f5371c;
            int i7 = valueAt.f5382b + bVar.e;
            float f2 = i6;
            float f3 = i7;
            this.f5363c.clipRect(f2, f3, Math.min(fVar.f5385c + i6, bVar.f5372d), Math.min(fVar.f5386d + i7, bVar.f), Region.Op.REPLACE);
            a aVar = this.f.f5394d.get(fVar.g);
            if (aVar == null && (aVar = this.f.f.get(fVar.g)) == null) {
                aVar = this.e;
            }
            SparseArray<g> sparseArray2 = fVar.k;
            int i8 = 0;
            while (i8 < sparseArray2.size()) {
                int keyAt = sparseArray2.keyAt(i8);
                g valueAt2 = sparseArray2.valueAt(i8);
                c cVar = this.f.e.get(keyAt);
                c cVar2 = cVar == null ? this.f.g.get(keyAt) : cVar;
                if (cVar2 != null) {
                    i4 = i8;
                    sparseArray2 = sparseArray2;
                    a(cVar2, aVar, fVar.f, valueAt2.f5389c + i6, i7 + valueAt2.f5390d, cVar2.f5374b ? null : this.f5361a, this.f5363c);
                } else {
                    i4 = i8;
                    sparseArray2 = sparseArray2;
                }
                i8 = i4 + 1;
            }
            if (fVar.f5384b) {
                int i9 = fVar.f;
                if (i9 == 3) {
                    i3 = aVar.f5368d[fVar.h];
                } else if (i9 == 2) {
                    i3 = aVar.f5367c[fVar.i];
                } else {
                    i3 = aVar.f5366b[fVar.j];
                }
                this.f5362b.setColor(i3);
                this.f5363c.drawRect(f2, f3, fVar.f5385c + i6, fVar.f5386d + i7, this.f5362b);
            }
            Bitmap createBitmap = Bitmap.createBitmap(this.g, i6, i7, fVar.f5385c, fVar.f5386d);
            int i10 = bVar.f5369a;
            int i11 = bVar.f5370b;
            arrayList.add(new Cue(createBitmap, f2 / i10, 0, f3 / i11, 0, fVar.f5385c / i10, fVar.f5386d / i11));
            this.f5363c.drawColor(0, PorterDuff.Mode.CLEAR);
        }
        return arrayList;
    }

    private static c b(p pVar) {
        byte[] bArr;
        int a2 = pVar.a(16);
        pVar.c(4);
        int a3 = pVar.a(2);
        boolean e2 = pVar.e();
        pVar.c(1);
        byte[] bArr2 = null;
        if (a3 == 1) {
            pVar.c(pVar.a(8) * 16);
        } else if (a3 == 0) {
            int a4 = pVar.a(16);
            int a5 = pVar.a(16);
            if (a4 > 0) {
                bArr2 = new byte[a4];
                pVar.b(bArr2, 0, a4);
            }
            if (a5 > 0) {
                bArr = new byte[a5];
                pVar.b(bArr, 0, a5);
                return new c(a2, e2, bArr2, bArr);
            }
        }
        bArr = bArr2;
        return new c(a2, e2, bArr2, bArr);
    }

    private static int[] b() {
        return new int[]{0, -1, ViewCompat.t, -8421505};
    }

    private static int[] c() {
        int[] iArr = new int[16];
        iArr[0] = 0;
        for (int i2 = 1; i2 < iArr.length; i2++) {
            if (i2 < 8) {
                iArr[i2] = a(255, (i2 & 1) != 0 ? 255 : 0, (i2 & 2) != 0 ? 255 : 0, (i2 & 4) != 0 ? 255 : 0);
            } else {
                int i3 = i2 & 1;
                int i4 = m.f10251c;
                int i5 = i3 != 0 ? m.f10251c : 0;
                int i6 = (i2 & 2) != 0 ? m.f10251c : 0;
                if ((i2 & 4) == 0) {
                    i4 = 0;
                }
                iArr[i2] = a(255, i5, i6, i4);
            }
        }
        return iArr;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x008f A[LOOP:0: B:3:0x0009->B:35:0x008f, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x008e A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static int b(com.google.android.exoplayer2.util.p r13, int[] r14, byte[] r15, int r16, int r17, android.graphics.Paint r18, android.graphics.Canvas r19) {
        /*
            r0 = r13
            r1 = r17
            r8 = r18
            r9 = 0
            r10 = r16
            r2 = 0
        L_0x0009:
            r3 = 4
            int r4 = r13.a(r3)
            r5 = 2
            r6 = 1
            if (r4 == 0) goto L_0x0017
            r12 = r2
            r3 = r4
        L_0x0014:
            r11 = 1
            goto L_0x006f
        L_0x0017:
            boolean r4 = r13.e()
            r7 = 3
            if (r4 != 0) goto L_0x002e
            int r3 = r13.a(r7)
            if (r3 == 0) goto L_0x002a
            int r3 = r3 + 2
            r12 = r2
            r11 = r3
            r3 = 0
            goto L_0x006f
        L_0x002a:
            r3 = 0
            r11 = 0
            r12 = 1
            goto L_0x006f
        L_0x002e:
            boolean r4 = r13.e()
            if (r4 != 0) goto L_0x0040
            int r4 = r13.a(r5)
            int r4 = r4 + r3
            int r3 = r13.a(r3)
        L_0x003d:
            r12 = r2
            r11 = r4
            goto L_0x006f
        L_0x0040:
            int r4 = r13.a(r5)
            if (r4 == 0) goto L_0x006c
            if (r4 == r6) goto L_0x0068
            if (r4 == r5) goto L_0x005d
            if (r4 == r7) goto L_0x0050
            r12 = r2
            r3 = 0
            r11 = 0
            goto L_0x006f
        L_0x0050:
            r4 = 8
            int r4 = r13.a(r4)
            int r4 = r4 + 25
            int r3 = r13.a(r3)
            goto L_0x003d
        L_0x005d:
            int r4 = r13.a(r3)
            int r4 = r4 + 9
            int r3 = r13.a(r3)
            goto L_0x003d
        L_0x0068:
            r12 = r2
            r3 = 0
            r11 = 2
            goto L_0x006f
        L_0x006c:
            r12 = r2
            r3 = 0
            goto L_0x0014
        L_0x006f:
            if (r11 == 0) goto L_0x008b
            if (r8 == 0) goto L_0x008b
            if (r15 == 0) goto L_0x0077
            r3 = r15[r3]
        L_0x0077:
            r2 = r14[r3]
            r8.setColor(r2)
            float r3 = (float) r10
            float r4 = (float) r1
            int r2 = r10 + r11
            float r5 = (float) r2
            int r2 = r1 + 1
            float r6 = (float) r2
            r2 = r19
            r7 = r18
            r2.drawRect(r3, r4, r5, r6, r7)
        L_0x008b:
            int r10 = r10 + r11
            if (r12 == 0) goto L_0x008f
            return r10
        L_0x008f:
            r2 = r12
            goto L_0x0009
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.text.k.b.b(com.google.android.exoplayer2.util.p, int[], byte[], int, int, android.graphics.Paint, android.graphics.Canvas):int");
    }

    private static int c(p pVar, int[] iArr, byte[] bArr, int i2, int i3, Paint paint, Canvas canvas) {
        boolean z2;
        int i4;
        byte b2;
        int i5 = i2;
        boolean z3 = false;
        while (true) {
            int a2 = pVar.a(8);
            if (a2 != 0) {
                z2 = z3;
                b2 = a2;
                i4 = 1;
            } else if (!pVar.e()) {
                int a3 = pVar.a(7);
                if (a3 != 0) {
                    z2 = z3;
                    i4 = a3;
                    b2 = 0;
                } else {
                    b2 = 0;
                    i4 = 0;
                    z2 = true;
                }
            } else {
                int a4 = pVar.a(7);
                b2 = pVar.a(8);
                z2 = z3;
                i4 = a4;
            }
            if (!(i4 == 0 || paint == null)) {
                if (bArr != null) {
                    b2 = bArr[b2];
                }
                paint.setColor(iArr[b2]);
                canvas.drawRect(i5, i3, i5 + i4, i3 + 1, paint);
            }
            i5 += i4;
            if (z2) {
                return i5;
            }
            z3 = z2;
        }
    }

    private static void a(p pVar, h hVar) {
        int a2 = pVar.a(8);
        int a3 = pVar.a(16);
        int a4 = pVar.a(16);
        int c2 = pVar.c() + a4;
        if (a4 * 8 > pVar.a()) {
            Log.w(h, "Data field length exceeds limit");
            pVar.c(pVar.a());
            return;
        }
        switch (a2) {
            case 16:
                if (a3 == hVar.f5391a) {
                    d dVar = hVar.i;
                    d b2 = b(pVar, a4);
                    if (b2.f5379c == 0) {
                        if (!(dVar == null || dVar.f5378b == b2.f5378b)) {
                            hVar.i = b2;
                            break;
                        }
                    } else {
                        hVar.i = b2;
                        hVar.f5393c.clear();
                        hVar.f5394d.clear();
                        hVar.e.clear();
                        break;
                    }
                }
                break;
            case 17:
                d dVar2 = hVar.i;
                if (a3 == hVar.f5391a && dVar2 != null) {
                    f c3 = c(pVar, a4);
                    if (dVar2.f5379c == 0) {
                        c3.a(hVar.f5393c.get(c3.f5383a));
                    }
                    hVar.f5393c.put(c3.f5383a, c3);
                    break;
                }
                break;
            case 18:
                if (a3 != hVar.f5391a) {
                    if (a3 == hVar.f5392b) {
                        a a5 = a(pVar, a4);
                        hVar.f.put(a5.f5365a, a5);
                        break;
                    }
                } else {
                    a a6 = a(pVar, a4);
                    hVar.f5394d.put(a6.f5365a, a6);
                    break;
                }
                break;
            case 19:
                if (a3 != hVar.f5391a) {
                    if (a3 == hVar.f5392b) {
                        c b3 = b(pVar);
                        hVar.g.put(b3.f5373a, b3);
                        break;
                    }
                } else {
                    c b4 = b(pVar);
                    hVar.e.put(b4.f5373a, b4);
                    break;
                }
                break;
            case 20:
                if (a3 == hVar.f5391a) {
                    hVar.h = a(pVar);
                    break;
                }
                break;
        }
        pVar.d(c2 - pVar.c());
    }

    private static C0205b a(p pVar) {
        int i2;
        int i3;
        int i4;
        int i5;
        pVar.c(4);
        boolean e2 = pVar.e();
        pVar.c(3);
        int a2 = pVar.a(16);
        int a3 = pVar.a(16);
        if (e2) {
            int a4 = pVar.a(16);
            int a5 = pVar.a(16);
            int a6 = pVar.a(16);
            i2 = pVar.a(16);
            i4 = a5;
            i3 = a6;
            i5 = a4;
        } else {
            i4 = a2;
            i2 = a3;
            i5 = 0;
            i3 = 0;
        }
        return new C0205b(a2, a3, i5, i4, i3, i2);
    }

    private static a a(p pVar, int i2) {
        int i3;
        int i4;
        int i5;
        int i6;
        int i7 = 8;
        int a2 = pVar.a(8);
        pVar.c(8);
        int i8 = 2;
        int i9 = i2 - 2;
        int[] b2 = b();
        int[] c2 = c();
        int[] d2 = d();
        while (i9 > 0) {
            int a3 = pVar.a(i7);
            int a4 = pVar.a(i7);
            int i10 = i9 - 2;
            int[] iArr = (a4 & 128) != 0 ? b2 : (a4 & 64) != 0 ? c2 : d2;
            if ((a4 & 1) != 0) {
                i6 = pVar.a(i7);
                i5 = pVar.a(i7);
                i4 = pVar.a(i7);
                i3 = pVar.a(i7);
                i9 = i10 - 4;
            } else {
                i6 = pVar.a(6) << i8;
                i5 = pVar.a(4) << 4;
                i4 = pVar.a(4) << 4;
                i3 = pVar.a(i8) << 6;
                i9 = i10 - 2;
            }
            if (i6 == 0) {
                i5 = 0;
                i4 = 0;
                i3 = 255;
            }
            double d3 = i6;
            double d4 = i5 - 128;
            double d5 = i4 - 128;
            iArr[a3] = a((byte) (255 - (i3 & 255)), b0.a((int) (d3 + (1.402d * d4)), 0, 255), b0.a((int) ((d3 - (0.34414d * d5)) - (d4 * 0.71414d)), 0, 255), b0.a((int) (d3 + (d5 * 1.772d)), 0, 255));
            a2 = a2;
            i7 = 8;
            i8 = 2;
        }
        return new a(a2, b2, c2, d2);
    }

    private static void a(c cVar, a aVar, int i2, int i3, int i4, Paint paint, Canvas canvas) {
        int[] iArr;
        if (i2 == 3) {
            iArr = aVar.f5368d;
        } else if (i2 == 2) {
            iArr = aVar.f5367c;
        } else {
            iArr = aVar.f5366b;
        }
        a(cVar.f5375c, iArr, i2, i3, i4, paint, canvas);
        a(cVar.f5376d, iArr, i2, i3, i4 + 1, paint, canvas);
    }

    private static void a(byte[] bArr, int[] iArr, int i2, int i3, int i4, Paint paint, Canvas canvas) {
        byte[] bArr2;
        p pVar = new p(bArr);
        int i5 = i3;
        int i6 = i4;
        byte[] bArr3 = null;
        byte[] bArr4 = null;
        while (pVar.a() != 0) {
            int a2 = pVar.a(8);
            if (a2 != 240) {
                switch (a2) {
                    case 16:
                        if (i2 != 3) {
                            if (i2 != 2) {
                                bArr2 = null;
                                i5 = a(pVar, iArr, bArr2, i5, i6, paint, canvas);
                                pVar.b();
                                break;
                            } else {
                                bArr2 = bArr4 == null ? z : bArr4;
                            }
                        } else {
                            bArr2 = bArr3 == null ? A : bArr3;
                        }
                        i5 = a(pVar, iArr, bArr2, i5, i6, paint, canvas);
                        pVar.b();
                    case 17:
                        i5 = b(pVar, iArr, i2 == 3 ? B : null, i5, i6, paint, canvas);
                        pVar.b();
                        break;
                    case 18:
                        i5 = c(pVar, iArr, null, i5, i6, paint, canvas);
                        break;
                    default:
                        switch (a2) {
                            case 32:
                                bArr4 = a(4, 4, pVar);
                                break;
                            case 33:
                                bArr3 = a(4, 8, pVar);
                                break;
                            case 34:
                                bArr3 = a(16, 8, pVar);
                                break;
                        }
                }
            } else {
                i6 += 2;
                i5 = i3;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0063 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0083 A[LOOP:0: B:3:0x0009->B:32:0x0083, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0082 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static int a(com.google.android.exoplayer2.util.p r13, int[] r14, byte[] r15, int r16, int r17, android.graphics.Paint r18, android.graphics.Canvas r19) {
        /*
            r0 = r13
            r1 = r17
            r8 = r18
            r9 = 0
            r10 = r16
            r2 = 0
        L_0x0009:
            r3 = 2
            int r4 = r13.a(r3)
            r5 = 1
            if (r4 == 0) goto L_0x0015
            r12 = r2
            r3 = r4
        L_0x0013:
            r11 = 1
            goto L_0x0061
        L_0x0015:
            boolean r4 = r13.e()
            r6 = 3
            if (r4 == 0) goto L_0x0028
            int r4 = r13.a(r6)
            int r4 = r4 + r6
            int r3 = r13.a(r3)
        L_0x0025:
            r12 = r2
            r11 = r4
            goto L_0x0061
        L_0x0028:
            boolean r4 = r13.e()
            if (r4 == 0) goto L_0x0031
            r12 = r2
            r3 = 0
            goto L_0x0013
        L_0x0031:
            int r4 = r13.a(r3)
            if (r4 == 0) goto L_0x005e
            if (r4 == r5) goto L_0x005a
            if (r4 == r3) goto L_0x004e
            if (r4 == r6) goto L_0x0041
            r12 = r2
            r3 = 0
            r11 = 0
            goto L_0x0061
        L_0x0041:
            r4 = 8
            int r4 = r13.a(r4)
            int r4 = r4 + 29
            int r3 = r13.a(r3)
            goto L_0x0025
        L_0x004e:
            r4 = 4
            int r4 = r13.a(r4)
            int r4 = r4 + 12
            int r3 = r13.a(r3)
            goto L_0x0025
        L_0x005a:
            r12 = r2
            r3 = 0
            r11 = 2
            goto L_0x0061
        L_0x005e:
            r3 = 0
            r11 = 0
            r12 = 1
        L_0x0061:
            if (r11 == 0) goto L_0x007f
            if (r8 == 0) goto L_0x007f
            if (r15 == 0) goto L_0x0069
            r3 = r15[r3]
        L_0x0069:
            r2 = r14[r3]
            r8.setColor(r2)
            float r3 = (float) r10
            float r4 = (float) r1
            int r2 = r10 + r11
            float r6 = (float) r2
            int r2 = r1 + 1
            float r7 = (float) r2
            r2 = r19
            r5 = r6
            r6 = r7
            r7 = r18
            r2.drawRect(r3, r4, r5, r6, r7)
        L_0x007f:
            int r10 = r10 + r11
            if (r12 == 0) goto L_0x0083
            return r10
        L_0x0083:
            r2 = r12
            goto L_0x0009
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.text.k.b.a(com.google.android.exoplayer2.util.p, int[], byte[], int, int, android.graphics.Paint, android.graphics.Canvas):int");
    }

    private static byte[] a(int i2, int i3, p pVar) {
        byte[] bArr = new byte[i2];
        for (int i4 = 0; i4 < i2; i4++) {
            bArr[i4] = (byte) pVar.a(i3);
        }
        return bArr;
    }
}
