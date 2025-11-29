package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Region;
import android.support.v4.view.ViewCompat;
import android.util.Log;
import android.util.SparseArray;
import com.google.android.exoplayer2.util.a0;
import com.google.android.exoplayer2.util.n;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: DvbParser.java */
/* renamed from: gf  reason: default package */
/* loaded from: classes.dex */
final class gf {
    private static final byte[] h = {0, 7, 8, 15};
    private static final byte[] i = {0, 119, -120, -1};
    private static final byte[] j = {0, 17, 34, 51, 68, 85, 102, 119, -120, -103, -86, -69, -52, -35, -18, -1};
    private final Paint a = new Paint();
    private final Paint b = new Paint();
    private final Canvas c = new Canvas();
    private final b d = new b(719, 575, 0, 719, 0, 575);
    private final a e = new a(0, b(), c(), d());
    private final h f;
    private Bitmap g;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: DvbParser.java */
    /* renamed from: gf$a */
    /* loaded from: classes.dex */
    public static final class a {
        public final int a;
        public final int[] b;
        public final int[] c;
        public final int[] d;

        public a(int i, int[] iArr, int[] iArr2, int[] iArr3) {
            this.a = i;
            this.b = iArr;
            this.c = iArr2;
            this.d = iArr3;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: DvbParser.java */
    /* renamed from: gf$b */
    /* loaded from: classes.dex */
    public static final class b {
        public final int a;
        public final int b;
        public final int c;
        public final int d;
        public final int e;
        public final int f;

        public b(int i, int i2, int i3, int i4, int i5, int i6) {
            this.a = i;
            this.b = i2;
            this.c = i3;
            this.d = i4;
            this.e = i5;
            this.f = i6;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: DvbParser.java */
    /* renamed from: gf$c */
    /* loaded from: classes.dex */
    public static final class c {
        public final int a;
        public final boolean b;
        public final byte[] c;
        public final byte[] d;

        public c(int i, boolean z, byte[] bArr, byte[] bArr2) {
            this.a = i;
            this.b = z;
            this.c = bArr;
            this.d = bArr2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: DvbParser.java */
    /* renamed from: gf$d */
    /* loaded from: classes.dex */
    public static final class d {
        public final int a;
        public final int b;
        public final SparseArray<e> c;

        public d(int i, int i2, int i3, SparseArray<e> sparseArray) {
            this.a = i2;
            this.b = i3;
            this.c = sparseArray;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: DvbParser.java */
    /* renamed from: gf$e */
    /* loaded from: classes.dex */
    public static final class e {
        public final int a;
        public final int b;

        public e(int i, int i2) {
            this.a = i;
            this.b = i2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: DvbParser.java */
    /* renamed from: gf$f */
    /* loaded from: classes.dex */
    public static final class f {
        public final int a;
        public final boolean b;
        public final int c;
        public final int d;
        public final int e;
        public final int f;
        public final int g;
        public final int h;
        public final int i;
        public final SparseArray<g> j;

        public f(int i, boolean z, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, SparseArray<g> sparseArray) {
            this.a = i;
            this.b = z;
            this.c = i2;
            this.d = i3;
            this.e = i5;
            this.f = i6;
            this.g = i7;
            this.h = i8;
            this.i = i9;
            this.j = sparseArray;
        }

        public void a(f fVar) {
            if (fVar != null) {
                SparseArray<g> sparseArray = fVar.j;
                for (int i = 0; i < sparseArray.size(); i++) {
                    this.j.put(sparseArray.keyAt(i), sparseArray.valueAt(i));
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: DvbParser.java */
    /* renamed from: gf$g */
    /* loaded from: classes.dex */
    public static final class g {
        public final int a;
        public final int b;

        public g(int i, int i2, int i3, int i4, int i5, int i6) {
            this.a = i3;
            this.b = i4;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: DvbParser.java */
    /* renamed from: gf$h */
    /* loaded from: classes.dex */
    public static final class h {
        public final int a;
        public final int b;
        public final SparseArray<f> c = new SparseArray<>();
        public final SparseArray<a> d = new SparseArray<>();
        public final SparseArray<c> e = new SparseArray<>();
        public final SparseArray<a> f = new SparseArray<>();
        public final SparseArray<c> g = new SparseArray<>();
        public b h;
        public d i;

        public h(int i, int i2) {
            this.a = i;
            this.b = i2;
        }

        public void a() {
            this.c.clear();
            this.d.clear();
            this.e.clear();
            this.f.clear();
            this.g.clear();
            this.h = null;
            this.i = null;
        }
    }

    public gf(int i2, int i3) {
        this.a.setStyle(Paint.Style.FILL_AND_STROKE);
        this.a.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC));
        this.a.setPathEffect(null);
        this.b.setStyle(Paint.Style.FILL);
        this.b.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OVER));
        this.b.setPathEffect(null);
        this.f = new h(i2, i3);
    }

    private static int a(int i2, int i3, int i4, int i5) {
        return (i2 << 24) | (i3 << 16) | (i4 << 8) | i5;
    }

    private static d b(n nVar, int i2) {
        int a2 = nVar.a(8);
        int a3 = nVar.a(4);
        int a4 = nVar.a(2);
        nVar.c(2);
        int i3 = i2 - 2;
        SparseArray sparseArray = new SparseArray();
        while (i3 > 0) {
            int a5 = nVar.a(8);
            nVar.c(8);
            i3 -= 6;
            sparseArray.put(a5, new e(nVar.a(16), nVar.a(16)));
        }
        return new d(a2, a3, a4, sparseArray);
    }

    private static f c(n nVar, int i2) {
        int i3;
        int i4;
        int a2 = nVar.a(8);
        nVar.c(4);
        boolean e2 = nVar.e();
        nVar.c(3);
        int i5 = 16;
        int a3 = nVar.a(16);
        int a4 = nVar.a(16);
        int a5 = nVar.a(3);
        int a6 = nVar.a(3);
        int i6 = 2;
        nVar.c(2);
        int a7 = nVar.a(8);
        int a8 = nVar.a(8);
        int a9 = nVar.a(4);
        int a10 = nVar.a(2);
        nVar.c(2);
        int i7 = i2 - 10;
        SparseArray sparseArray = new SparseArray();
        while (i7 > 0) {
            int a11 = nVar.a(i5);
            int a12 = nVar.a(i6);
            int a13 = nVar.a(i6);
            int a14 = nVar.a(12);
            a10 = a10;
            nVar.c(4);
            int a15 = nVar.a(12);
            i7 -= 6;
            if (a12 == 1 || a12 == 2) {
                i7 -= 2;
                i4 = nVar.a(8);
                i3 = nVar.a(8);
            } else {
                i4 = 0;
                i3 = 0;
            }
            sparseArray.put(a11, new g(a12, a13, a14, a15, i4, i3));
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
                        int i12 = ((i2 & 1) != 0 ? 43 : 0) + 127 + ((i2 & 16) != 0 ? 85 : 0);
                        int i13 = ((i2 & 2) != 0 ? 43 : 0) + 127 + ((i2 & 32) != 0 ? 85 : 0);
                        if ((i2 & 4) == 0) {
                            i11 = 0;
                        }
                        int i14 = i11 + 127;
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
                    iArr[i2] = a(127, i17, i18, i8 + i7);
                }
            }
        }
        return iArr;
    }

    public void a() {
        this.f.a();
    }

    public List<com.google.android.exoplayer2.text.b> a(byte[] bArr, int i2) {
        int i3;
        int i4;
        SparseArray<g> sparseArray;
        n nVar = new n(bArr, i2);
        while (nVar.a() >= 48 && nVar.a(8) == 15) {
            a(nVar, this.f);
        }
        h hVar = this.f;
        if (hVar.i == null) {
            return Collections.emptyList();
        }
        b bVar = hVar.h;
        if (bVar == null) {
            bVar = this.d;
        }
        Bitmap bitmap = this.g;
        if (!(bitmap != null && bVar.a + 1 == bitmap.getWidth() && bVar.b + 1 == this.g.getHeight())) {
            this.g = Bitmap.createBitmap(bVar.a + 1, bVar.b + 1, Bitmap.Config.ARGB_8888);
            this.c.setBitmap(this.g);
        }
        ArrayList arrayList = new ArrayList();
        SparseArray<e> sparseArray2 = this.f.i.c;
        for (int i5 = 0; i5 < sparseArray2.size(); i5++) {
            e valueAt = sparseArray2.valueAt(i5);
            f fVar = this.f.c.get(sparseArray2.keyAt(i5));
            int i6 = valueAt.a + bVar.c;
            int i7 = valueAt.b + bVar.e;
            float f2 = i6;
            float f3 = i7;
            this.c.clipRect(f2, f3, Math.min(fVar.c + i6, bVar.d), Math.min(fVar.d + i7, bVar.f), Region.Op.REPLACE);
            a aVar = this.f.d.get(fVar.f);
            if (aVar == null && (aVar = this.f.f.get(fVar.f)) == null) {
                aVar = this.e;
            }
            SparseArray<g> sparseArray3 = fVar.j;
            int i8 = 0;
            while (i8 < sparseArray3.size()) {
                int keyAt = sparseArray3.keyAt(i8);
                g valueAt2 = sparseArray3.valueAt(i8);
                c cVar = this.f.e.get(keyAt);
                c cVar2 = cVar == null ? this.f.g.get(keyAt) : cVar;
                if (cVar2 != null) {
                    i4 = i8;
                    sparseArray = sparseArray3;
                    a(cVar2, aVar, fVar.e, valueAt2.a + i6, i7 + valueAt2.b, cVar2.b ? null : this.a, this.c);
                } else {
                    i4 = i8;
                    sparseArray = sparseArray3;
                }
                i8 = i4 + 1;
                sparseArray3 = sparseArray;
            }
            if (fVar.b) {
                int i9 = fVar.e;
                if (i9 == 3) {
                    i3 = aVar.d[fVar.g];
                } else if (i9 == 2) {
                    i3 = aVar.c[fVar.h];
                } else {
                    i3 = aVar.b[fVar.i];
                }
                this.b.setColor(i3);
                this.c.drawRect(f2, f3, fVar.c + i6, fVar.d + i7, this.b);
            }
            Bitmap createBitmap = Bitmap.createBitmap(this.g, i6, i7, fVar.c, fVar.d);
            int i10 = bVar.a;
            int i11 = bVar.b;
            arrayList.add(new com.google.android.exoplayer2.text.b(createBitmap, f2 / i10, 0, f3 / i11, 0, fVar.c / i10, fVar.d / i11));
            this.c.drawColor(0, PorterDuff.Mode.CLEAR);
        }
        return arrayList;
    }

    private static c b(n nVar) {
        byte[] bArr;
        int a2 = nVar.a(16);
        nVar.c(4);
        int a3 = nVar.a(2);
        boolean e2 = nVar.e();
        nVar.c(1);
        byte[] bArr2 = null;
        if (a3 == 1) {
            nVar.c(nVar.a(8) * 16);
        } else if (a3 == 0) {
            int a4 = nVar.a(16);
            int a5 = nVar.a(16);
            if (a4 > 0) {
                bArr2 = new byte[a4];
                nVar.b(bArr2, 0, a4);
            }
            if (a5 > 0) {
                bArr = new byte[a5];
                nVar.b(bArr, 0, a5);
                return new c(a2, e2, bArr2, bArr);
            }
        }
        bArr = bArr2;
        return new c(a2, e2, bArr2, bArr);
    }

    private static int[] b() {
        return new int[]{0, -1, ViewCompat.MEASURED_STATE_MASK, -8421505};
    }

    private static int[] c() {
        int[] iArr = new int[16];
        iArr[0] = 0;
        for (int i2 = 1; i2 < iArr.length; i2++) {
            if (i2 < 8) {
                iArr[i2] = a(255, (i2 & 1) != 0 ? 255 : 0, (i2 & 2) != 0 ? 255 : 0, (i2 & 4) != 0 ? 255 : 0);
            } else {
                int i3 = 127;
                int i4 = (i2 & 1) != 0 ? 127 : 0;
                int i5 = (i2 & 2) != 0 ? 127 : 0;
                if ((i2 & 4) == 0) {
                    i3 = 0;
                }
                iArr[i2] = a(255, i4, i5, i3);
            }
        }
        return iArr;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x008f A[LOOP:0: B:3:0x0009->B:35:0x008f, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x008e A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static int b(n nVar, int[] iArr, byte[] bArr, int i2, int i3, Paint paint, Canvas canvas) {
        boolean z;
        int i4;
        byte b2;
        int a2;
        int i5 = i2;
        boolean z2 = false;
        while (true) {
            int a3 = nVar.a(4);
            if (a3 != 0) {
                z = z2;
                b2 = a3;
            } else {
                if (!nVar.e()) {
                    int a4 = nVar.a(3);
                    if (a4 != 0) {
                        i4 = a4 + 2;
                        z = z2;
                        b2 = 0;
                    } else {
                        b2 = 0;
                        i4 = 0;
                        z = true;
                    }
                } else {
                    if (!nVar.e()) {
                        a2 = nVar.a(2) + 4;
                        b2 = nVar.a(4);
                    } else {
                        int a5 = nVar.a(2);
                        if (a5 == 0) {
                            z = z2;
                            b2 = 0;
                        } else if (a5 == 1) {
                            z = z2;
                            b2 = 0;
                            i4 = 2;
                        } else if (a5 == 2) {
                            a2 = nVar.a(4) + 9;
                            b2 = nVar.a(4);
                        } else if (a5 != 3) {
                            z = z2;
                            b2 = 0;
                            i4 = 0;
                        } else {
                            a2 = nVar.a(8) + 25;
                            b2 = nVar.a(4);
                        }
                    }
                    z = z2;
                    i4 = a2;
                }
                if (!(i4 == 0 || paint == null)) {
                    if (bArr != null) {
                        b2 = bArr[b2];
                    }
                    paint.setColor(iArr[b2]);
                    canvas.drawRect(i5, i3, i5 + i4, i3 + 1, paint);
                }
                i5 += i4;
                if (!z) {
                    return i5;
                }
                z2 = z;
            }
            i4 = 1;
            if (i4 == 0) {
                if (bArr != null) {
                }
                paint.setColor(iArr[b2]);
                canvas.drawRect(i5, i3, i5 + i4, i3 + 1, paint);
            }
            i5 += i4;
            if (!z) {
            }
        }
    }

    private static int c(n nVar, int[] iArr, byte[] bArr, int i2, int i3, Paint paint, Canvas canvas) {
        boolean z;
        int i4;
        byte b2;
        int i5 = i2;
        boolean z2 = false;
        while (true) {
            int a2 = nVar.a(8);
            if (a2 != 0) {
                z = z2;
                b2 = a2;
                i4 = 1;
            } else if (!nVar.e()) {
                int a3 = nVar.a(7);
                if (a3 != 0) {
                    z = z2;
                    i4 = a3;
                    b2 = 0;
                } else {
                    b2 = 0;
                    i4 = 0;
                    z = true;
                }
            } else {
                int a4 = nVar.a(7);
                b2 = nVar.a(8);
                z = z2;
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
            if (z) {
                return i5;
            }
            z2 = z;
        }
    }

    private static void a(n nVar, h hVar) {
        int a2 = nVar.a(8);
        int a3 = nVar.a(16);
        int a4 = nVar.a(16);
        int c2 = nVar.c() + a4;
        if (a4 * 8 > nVar.a()) {
            Log.w("DvbParser", "Data field length exceeds limit");
            nVar.c(nVar.a());
            return;
        }
        switch (a2) {
            case 16:
                if (a3 == hVar.a) {
                    d dVar = hVar.i;
                    d b2 = b(nVar, a4);
                    if (b2.b == 0) {
                        if (!(dVar == null || dVar.a == b2.a)) {
                            hVar.i = b2;
                            break;
                        }
                    } else {
                        hVar.i = b2;
                        hVar.c.clear();
                        hVar.d.clear();
                        hVar.e.clear();
                        break;
                    }
                }
                break;
            case 17:
                d dVar2 = hVar.i;
                if (a3 == hVar.a && dVar2 != null) {
                    f c3 = c(nVar, a4);
                    if (dVar2.b == 0) {
                        c3.a(hVar.c.get(c3.a));
                    }
                    hVar.c.put(c3.a, c3);
                    break;
                }
                break;
            case 18:
                if (a3 != hVar.a) {
                    if (a3 == hVar.b) {
                        a a5 = a(nVar, a4);
                        hVar.f.put(a5.a, a5);
                        break;
                    }
                } else {
                    a a6 = a(nVar, a4);
                    hVar.d.put(a6.a, a6);
                    break;
                }
                break;
            case 19:
                if (a3 != hVar.a) {
                    if (a3 == hVar.b) {
                        c b3 = b(nVar);
                        hVar.g.put(b3.a, b3);
                        break;
                    }
                } else {
                    c b4 = b(nVar);
                    hVar.e.put(b4.a, b4);
                    break;
                }
                break;
            case 20:
                if (a3 == hVar.a) {
                    hVar.h = a(nVar);
                    break;
                }
                break;
        }
        nVar.d(c2 - nVar.c());
    }

    private static b a(n nVar) {
        int i2;
        int i3;
        int i4;
        int i5;
        nVar.c(4);
        boolean e2 = nVar.e();
        nVar.c(3);
        int a2 = nVar.a(16);
        int a3 = nVar.a(16);
        if (e2) {
            int a4 = nVar.a(16);
            int a5 = nVar.a(16);
            int a6 = nVar.a(16);
            i2 = nVar.a(16);
            i4 = a5;
            i3 = a6;
            i5 = a4;
        } else {
            i4 = a2;
            i2 = a3;
            i5 = 0;
            i3 = 0;
        }
        return new b(a2, a3, i5, i4, i3, i2);
    }

    private static a a(n nVar, int i2) {
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8 = 8;
        int a2 = nVar.a(8);
        nVar.c(8);
        int i9 = 2;
        int i10 = i2 - 2;
        int[] b2 = b();
        int[] c2 = c();
        int[] d2 = d();
        while (i10 > 0) {
            int a3 = nVar.a(i8);
            int a4 = nVar.a(i8);
            int i11 = i10 - 2;
            int[] iArr = (a4 & 128) != 0 ? b2 : (a4 & 64) != 0 ? c2 : d2;
            if ((a4 & 1) != 0) {
                i6 = nVar.a(i8);
                i5 = nVar.a(i8);
                i4 = nVar.a(i8);
                i3 = nVar.a(i8);
                i7 = i11 - 4;
            } else {
                i6 = nVar.a(6) << i9;
                i5 = nVar.a(4) << 4;
                i4 = nVar.a(4) << 4;
                i3 = nVar.a(i9) << 6;
                i7 = i11 - 2;
            }
            if (i6 == 0) {
                i5 = 0;
                i4 = 0;
                i3 = 255;
            }
            i10 = i7;
            double d3 = i6;
            a2 = a2;
            double d4 = i5 - 128;
            double d5 = i4 - 128;
            iArr[a3] = a((byte) (255 - (i3 & 255)), a0.a((int) (d3 + (1.402d * d4)), 0, 255), a0.a((int) ((d3 - (0.34414d * d5)) - (d4 * 0.71414d)), 0, 255), a0.a((int) (d3 + (d5 * 1.772d)), 0, 255));
            i8 = 8;
            i9 = 2;
        }
        return new a(a2, b2, c2, d2);
    }

    private static void a(c cVar, a aVar, int i2, int i3, int i4, Paint paint, Canvas canvas) {
        int[] iArr;
        if (i2 == 3) {
            iArr = aVar.d;
        } else if (i2 == 2) {
            iArr = aVar.c;
        } else {
            iArr = aVar.b;
        }
        int[] iArr2 = iArr;
        a(cVar.c, iArr2, i2, i3, i4, paint, canvas);
        a(cVar.d, iArr2, i2, i3, i4 + 1, paint, canvas);
    }

    private static void a(byte[] bArr, int[] iArr, int i2, int i3, int i4, Paint paint, Canvas canvas) {
        byte[] a2;
        byte[] bArr2;
        int a3;
        byte[] bArr3;
        n nVar = new n(bArr);
        int i5 = i3;
        int i6 = i4;
        byte[] bArr4 = null;
        byte[] bArr5 = null;
        while (nVar.a() != 0) {
            int a4 = nVar.a(8);
            if (a4 != 240) {
                switch (a4) {
                    case 16:
                        if (i2 != 3) {
                            if (i2 != 2) {
                                bArr2 = null;
                                a3 = a(nVar, iArr, bArr2, i5, i6, paint, canvas);
                                nVar.b();
                                i5 = a3;
                                break;
                            } else {
                                bArr3 = bArr5 == null ? h : bArr5;
                            }
                        } else {
                            bArr3 = bArr4 == null ? i : bArr4;
                        }
                        bArr2 = bArr3;
                        a3 = a(nVar, iArr, bArr2, i5, i6, paint, canvas);
                        nVar.b();
                        i5 = a3;
                    case 17:
                        a3 = b(nVar, iArr, i2 == 3 ? j : null, i5, i6, paint, canvas);
                        nVar.b();
                        i5 = a3;
                        break;
                    case 18:
                        a3 = c(nVar, iArr, null, i5, i6, paint, canvas);
                        i5 = a3;
                        break;
                    default:
                        switch (a4) {
                            case 32:
                                bArr5 = a(4, 4, nVar);
                                break;
                            case 33:
                                a2 = a(4, 8, nVar);
                                bArr4 = a2;
                                break;
                            case 34:
                                a2 = a(16, 8, nVar);
                                bArr4 = a2;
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
    */
    private static int a(n nVar, int[] iArr, byte[] bArr, int i2, int i3, Paint paint, Canvas canvas) {
        boolean z;
        int i4;
        byte b2;
        int a2;
        int i5 = i2;
        boolean z2 = false;
        while (true) {
            int a3 = nVar.a(2);
            if (a3 != 0) {
                z = z2;
                b2 = a3;
            } else {
                if (nVar.e()) {
                    a2 = nVar.a(3) + 3;
                    b2 = nVar.a(2);
                } else if (nVar.e()) {
                    z = z2;
                    b2 = 0;
                } else {
                    int a4 = nVar.a(2);
                    if (a4 == 0) {
                        b2 = 0;
                        i4 = 0;
                        z = true;
                    } else if (a4 == 1) {
                        z = z2;
                        b2 = 0;
                        i4 = 2;
                    } else if (a4 == 2) {
                        a2 = nVar.a(4) + 12;
                        b2 = nVar.a(2);
                    } else if (a4 != 3) {
                        z = z2;
                        b2 = 0;
                        i4 = 0;
                    } else {
                        a2 = nVar.a(8) + 29;
                        b2 = nVar.a(2);
                    }
                    if (!(i4 == 0 || paint == null)) {
                        if (bArr != null) {
                            b2 = bArr[b2];
                        }
                        paint.setColor(iArr[b2]);
                        canvas.drawRect(i5, i3, i5 + i4, i3 + 1, paint);
                    }
                    i5 += i4;
                    if (z) {
                        return i5;
                    }
                    z2 = z;
                }
                z = z2;
                i4 = a2;
                if (i4 == 0) {
                    if (bArr != null) {
                    }
                    paint.setColor(iArr[b2]);
                    canvas.drawRect(i5, i3, i5 + i4, i3 + 1, paint);
                }
                i5 += i4;
                if (z) {
                }
            }
            i4 = 1;
            if (i4 == 0) {
            }
            i5 += i4;
            if (z) {
            }
        }
    }

    private static byte[] a(int i2, int i3, n nVar) {
        byte[] bArr = new byte[i2];
        for (int i4 = 0; i4 < i2; i4++) {
            bArr[i4] = (byte) nVar.a(i3);
        }
        return bArr;
    }
}
