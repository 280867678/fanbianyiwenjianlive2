package p063c.p120j.p121a.p122a.p156n2.p158o;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.util.SparseArray;
import com.p385uc.crashsdk.export.LogType;
import com.taobao.sophix.PatchStatus;
import com.umeng.analytics.pro.C6879cb;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p063c.p120j.p121a.p122a.p156n2.C2338c;
import p063c.p120j.p121a.p122a.p167p2.C2459a0;
import p063c.p120j.p121a.p122a.p167p2.C2500p0;
import p063c.p120j.p121a.p122a.p167p2.C2509u;

/* renamed from: c.j.a.a.n2.o.b */
/* loaded from: classes.dex */
final class C2367b {

    /* renamed from: a */
    private static final byte[] f9992a = {0, 7, 8, C6879cb.f27188m};

    /* renamed from: b */
    private static final byte[] f9993b = {0, 119, -120, -1};

    /* renamed from: c */
    private static final byte[] f9994c = {0, 17, 34, 51, 68, 85, 102, 119, -120, -103, -86, -69, -52, -35, -18, -1};

    /* renamed from: d */
    private final Paint f9995d;

    /* renamed from: e */
    private final Paint f9996e;

    /* renamed from: f */
    private final Canvas f9997f = new Canvas();

    /* renamed from: g */
    private final C2369b f9998g = new C2369b(719, 575, 0, 719, 0, 575);

    /* renamed from: h */
    private final C2368a f9999h = new C2368a(0, m19010c(), m19009d(), m19008e());

    /* renamed from: i */
    private final C2375h f10000i;

    /* renamed from: j */
    private Bitmap f10001j;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c.j.a.a.n2.o.b$a */
    /* loaded from: classes.dex */
    public static final class C2368a {

        /* renamed from: a */
        public final int f10002a;

        /* renamed from: b */
        public final int[] f10003b;

        /* renamed from: c */
        public final int[] f10004c;

        /* renamed from: d */
        public final int[] f10005d;

        public C2368a(int i, int[] iArr, int[] iArr2, int[] iArr3) {
            this.f10002a = i;
            this.f10003b = iArr;
            this.f10004c = iArr2;
            this.f10005d = iArr3;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c.j.a.a.n2.o.b$b */
    /* loaded from: classes.dex */
    public static final class C2369b {

        /* renamed from: a */
        public final int f10006a;

        /* renamed from: b */
        public final int f10007b;

        /* renamed from: c */
        public final int f10008c;

        /* renamed from: d */
        public final int f10009d;

        /* renamed from: e */
        public final int f10010e;

        /* renamed from: f */
        public final int f10011f;

        public C2369b(int i, int i2, int i3, int i4, int i5, int i6) {
            this.f10006a = i;
            this.f10007b = i2;
            this.f10008c = i3;
            this.f10009d = i4;
            this.f10010e = i5;
            this.f10011f = i6;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c.j.a.a.n2.o.b$c */
    /* loaded from: classes.dex */
    public static final class C2370c {

        /* renamed from: a */
        public final int f10012a;

        /* renamed from: b */
        public final boolean f10013b;

        /* renamed from: c */
        public final byte[] f10014c;

        /* renamed from: d */
        public final byte[] f10015d;

        public C2370c(int i, boolean z, byte[] bArr, byte[] bArr2) {
            this.f10012a = i;
            this.f10013b = z;
            this.f10014c = bArr;
            this.f10015d = bArr2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c.j.a.a.n2.o.b$d */
    /* loaded from: classes.dex */
    public static final class C2371d {

        /* renamed from: a */
        public final int f10016a;

        /* renamed from: b */
        public final int f10017b;

        /* renamed from: c */
        public final int f10018c;

        /* renamed from: d */
        public final SparseArray<C2372e> f10019d;

        public C2371d(int i, int i2, int i3, SparseArray<C2372e> sparseArray) {
            this.f10016a = i;
            this.f10017b = i2;
            this.f10018c = i3;
            this.f10019d = sparseArray;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c.j.a.a.n2.o.b$e */
    /* loaded from: classes.dex */
    public static final class C2372e {

        /* renamed from: a */
        public final int f10020a;

        /* renamed from: b */
        public final int f10021b;

        public C2372e(int i, int i2) {
            this.f10020a = i;
            this.f10021b = i2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c.j.a.a.n2.o.b$f */
    /* loaded from: classes.dex */
    public static final class C2373f {

        /* renamed from: a */
        public final int f10022a;

        /* renamed from: b */
        public final boolean f10023b;

        /* renamed from: c */
        public final int f10024c;

        /* renamed from: d */
        public final int f10025d;

        /* renamed from: e */
        public final int f10026e;

        /* renamed from: f */
        public final int f10027f;

        /* renamed from: g */
        public final int f10028g;

        /* renamed from: h */
        public final int f10029h;

        /* renamed from: i */
        public final int f10030i;

        /* renamed from: j */
        public final int f10031j;

        /* renamed from: k */
        public final SparseArray<C2374g> f10032k;

        public C2373f(int i, boolean z, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, SparseArray<C2374g> sparseArray) {
            this.f10022a = i;
            this.f10023b = z;
            this.f10024c = i2;
            this.f10025d = i3;
            this.f10026e = i4;
            this.f10027f = i5;
            this.f10028g = i6;
            this.f10029h = i7;
            this.f10030i = i8;
            this.f10031j = i9;
            this.f10032k = sparseArray;
        }

        /* renamed from: a */
        public void m18994a(C2373f c2373f) {
            SparseArray<C2374g> sparseArray = c2373f.f10032k;
            for (int i = 0; i < sparseArray.size(); i++) {
                this.f10032k.put(sparseArray.keyAt(i), sparseArray.valueAt(i));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c.j.a.a.n2.o.b$g */
    /* loaded from: classes.dex */
    public static final class C2374g {

        /* renamed from: a */
        public final int f10033a;

        /* renamed from: b */
        public final int f10034b;

        /* renamed from: c */
        public final int f10035c;

        /* renamed from: d */
        public final int f10036d;

        /* renamed from: e */
        public final int f10037e;

        /* renamed from: f */
        public final int f10038f;

        public C2374g(int i, int i2, int i3, int i4, int i5, int i6) {
            this.f10033a = i;
            this.f10034b = i2;
            this.f10035c = i3;
            this.f10036d = i4;
            this.f10037e = i5;
            this.f10038f = i6;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c.j.a.a.n2.o.b$h */
    /* loaded from: classes.dex */
    public static final class C2375h {

        /* renamed from: a */
        public final int f10039a;

        /* renamed from: b */
        public final int f10040b;

        /* renamed from: c */
        public final SparseArray<C2373f> f10041c = new SparseArray<>();

        /* renamed from: d */
        public final SparseArray<C2368a> f10042d = new SparseArray<>();

        /* renamed from: e */
        public final SparseArray<C2370c> f10043e = new SparseArray<>();

        /* renamed from: f */
        public final SparseArray<C2368a> f10044f = new SparseArray<>();

        /* renamed from: g */
        public final SparseArray<C2370c> f10045g = new SparseArray<>();

        /* renamed from: h */
        public C2369b f10046h;

        /* renamed from: i */
        public C2371d f10047i;

        public C2375h(int i, int i2) {
            this.f10039a = i;
            this.f10040b = i2;
        }

        /* renamed from: a */
        public void m18993a() {
            this.f10041c.clear();
            this.f10042d.clear();
            this.f10043e.clear();
            this.f10044f.clear();
            this.f10045g.clear();
            this.f10046h = null;
            this.f10047i = null;
        }
    }

    public C2367b(int i, int i2) {
        Paint paint = new Paint();
        this.f9995d = paint;
        paint.setStyle(Paint.Style.FILL_AND_STROKE);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC));
        paint.setPathEffect(null);
        Paint paint2 = new Paint();
        this.f9996e = paint2;
        paint2.setStyle(Paint.Style.FILL);
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OVER));
        paint2.setPathEffect(null);
        this.f10000i = new C2375h(i, i2);
    }

    /* renamed from: a */
    private static byte[] m19012a(int i, int i2, C2459a0 c2459a0) {
        byte[] bArr = new byte[i];
        for (int i3 = 0; i3 < i; i3++) {
            bArr[i3] = (byte) c2459a0.m18643h(i2);
        }
        return bArr;
    }

    /* renamed from: c */
    private static int[] m19010c() {
        return new int[]{0, -1, -16777216, -8421505};
    }

    /* renamed from: d */
    private static int[] m19009d() {
        int[] iArr = new int[16];
        iArr[0] = 0;
        for (int i = 1; i < 16; i++) {
            if (i < 8) {
                iArr[i] = m19007f(255, (i & 1) != 0 ? 255 : 0, (i & 2) != 0 ? 255 : 0, (i & 4) != 0 ? 255 : 0);
            } else {
                int i2 = 127;
                int i3 = (i & 1) != 0 ? 127 : 0;
                int i4 = (i & 2) != 0 ? 127 : 0;
                if ((i & 4) == 0) {
                    i2 = 0;
                }
                iArr[i] = m19007f(255, i3, i4, i2);
            }
        }
        return iArr;
    }

    /* renamed from: e */
    private static int[] m19008e() {
        int[] iArr = new int[LogType.UNEXP];
        iArr[0] = 0;
        for (int i = 0; i < 256; i++) {
            int i2 = 255;
            if (i < 8) {
                int i3 = (i & 1) != 0 ? 255 : 0;
                int i4 = (i & 2) != 0 ? 255 : 0;
                if ((i & 4) == 0) {
                    i2 = 0;
                }
                iArr[i] = m19007f(63, i3, i4, i2);
            } else {
                int i5 = i & PatchStatus.CODE_LOAD_LIB_INJECT;
                int i6 = 170;
                int i7 = 85;
                if (i5 == 0) {
                    int i8 = ((i & 1) != 0 ? 85 : 0) + ((i & 16) != 0 ? 170 : 0);
                    int i9 = ((i & 2) != 0 ? 85 : 0) + ((i & 32) != 0 ? 170 : 0);
                    if ((i & 4) == 0) {
                        i7 = 0;
                    }
                    if ((i & 64) == 0) {
                        i6 = 0;
                    }
                    iArr[i] = m19007f(255, i8, i9, i7 + i6);
                } else if (i5 != 8) {
                    int i10 = 43;
                    if (i5 == 128) {
                        int i11 = ((i & 1) != 0 ? 43 : 0) + 127 + ((i & 16) != 0 ? 85 : 0);
                        int i12 = ((i & 2) != 0 ? 43 : 0) + 127 + ((i & 32) != 0 ? 85 : 0);
                        if ((i & 4) == 0) {
                            i10 = 0;
                        }
                        int i13 = i10 + 127;
                        if ((i & 64) == 0) {
                            i7 = 0;
                        }
                        iArr[i] = m19007f(255, i11, i12, i13 + i7);
                    } else if (i5 == 136) {
                        int i14 = ((i & 1) != 0 ? 43 : 0) + ((i & 16) != 0 ? 85 : 0);
                        int i15 = ((i & 2) != 0 ? 43 : 0) + ((i & 32) != 0 ? 85 : 0);
                        if ((i & 4) == 0) {
                            i10 = 0;
                        }
                        if ((i & 64) == 0) {
                            i7 = 0;
                        }
                        iArr[i] = m19007f(255, i14, i15, i10 + i7);
                    }
                } else {
                    int i16 = ((i & 1) != 0 ? 85 : 0) + ((i & 16) != 0 ? 170 : 0);
                    int i17 = ((i & 2) != 0 ? 85 : 0) + ((i & 32) != 0 ? 170 : 0);
                    if ((i & 4) == 0) {
                        i7 = 0;
                    }
                    if ((i & 64) == 0) {
                        i6 = 0;
                    }
                    iArr[i] = m19007f(127, i16, i17, i7 + i6);
                }
            }
        }
        return iArr;
    }

    /* renamed from: f */
    private static int m19007f(int i, int i2, int i3, int i4) {
        return (i << 24) | (i2 << 16) | (i3 << 8) | i4;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x007b A[LOOP:0: B:2:0x0009->B:13:0x007b, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x007a A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x005b A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x005f  */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static int m19006g(C2459a0 c2459a0, int[] iArr, byte[] bArr, int i, int i2, Paint paint, Canvas canvas) {
        boolean z;
        int i3;
        int m18643h;
        int i4 = i;
        boolean z2 = false;
        while (true) {
            byte m18643h2 = c2459a0.m18643h(2);
            if (m18643h2 != 0) {
                z = z2;
            } else {
                if (c2459a0.m18644g()) {
                    m18643h = c2459a0.m18643h(3) + 3;
                } else if (c2459a0.m18644g()) {
                    z = z2;
                    m18643h2 = 0;
                } else {
                    int m18643h3 = c2459a0.m18643h(2);
                    if (m18643h3 == 0) {
                        m18643h2 = 0;
                        z = true;
                    } else if (m18643h3 == 1) {
                        z = z2;
                        m18643h2 = 0;
                        i3 = 2;
                        if (i3 != 0 && paint != null) {
                            if (bArr != null) {
                                m18643h2 = bArr[m18643h2];
                            }
                            paint.setColor(iArr[m18643h2]);
                            canvas.drawRect(i4, i2, i4 + i3, i2 + 1, paint);
                        }
                        i4 += i3;
                        if (!z) {
                            return i4;
                        }
                        z2 = z;
                    } else if (m18643h3 == 2) {
                        m18643h = c2459a0.m18643h(4) + 12;
                    } else if (m18643h3 != 3) {
                        z = z2;
                        m18643h2 = 0;
                    } else {
                        m18643h = c2459a0.m18643h(8) + 29;
                    }
                    i3 = 0;
                    if (i3 != 0) {
                        if (bArr != null) {
                        }
                        paint.setColor(iArr[m18643h2]);
                        canvas.drawRect(i4, i2, i4 + i3, i2 + 1, paint);
                    }
                    i4 += i3;
                    if (!z) {
                    }
                }
                z = z2;
                i3 = m18643h;
                m18643h2 = c2459a0.m18643h(2);
                if (i3 != 0) {
                }
                i4 += i3;
                if (!z) {
                }
            }
            i3 = 1;
            if (i3 != 0) {
            }
            i4 += i3;
            if (!z) {
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0085 A[LOOP:0: B:2:0x0009->B:13:0x0085, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0084 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x006b  */
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static int m19005h(C2459a0 c2459a0, int[] iArr, byte[] bArr, int i, int i2, Paint paint, Canvas canvas) {
        boolean z;
        int i3;
        int m18643h;
        int i4 = i;
        boolean z2 = false;
        while (true) {
            byte m18643h2 = c2459a0.m18643h(4);
            if (m18643h2 != 0) {
                z = z2;
            } else {
                if (!c2459a0.m18644g()) {
                    int m18643h3 = c2459a0.m18643h(3);
                    if (m18643h3 != 0) {
                        z = z2;
                        i3 = m18643h3 + 2;
                        m18643h2 = 0;
                    } else {
                        m18643h2 = 0;
                        z = true;
                        i3 = 0;
                    }
                } else {
                    if (!c2459a0.m18644g()) {
                        m18643h = c2459a0.m18643h(2) + 4;
                    } else {
                        int m18643h4 = c2459a0.m18643h(2);
                        if (m18643h4 == 0) {
                            z = z2;
                            m18643h2 = 0;
                        } else if (m18643h4 == 1) {
                            z = z2;
                            m18643h2 = 0;
                            i3 = 2;
                        } else if (m18643h4 == 2) {
                            m18643h = c2459a0.m18643h(4) + 9;
                        } else if (m18643h4 != 3) {
                            z = z2;
                            m18643h2 = 0;
                            i3 = 0;
                        } else {
                            m18643h = c2459a0.m18643h(8) + 25;
                        }
                    }
                    m18643h2 = c2459a0.m18643h(4);
                    z = z2;
                    i3 = m18643h;
                }
                if (i3 != 0 && paint != null) {
                    if (bArr != null) {
                        m18643h2 = bArr[m18643h2];
                    }
                    paint.setColor(iArr[m18643h2]);
                    canvas.drawRect(i4, i2, i4 + i3, i2 + 1, paint);
                }
                i4 += i3;
                if (!z) {
                    return i4;
                }
                z2 = z;
            }
            i3 = 1;
            if (i3 != 0) {
                if (bArr != null) {
                }
                paint.setColor(iArr[m18643h2]);
                canvas.drawRect(i4, i2, i4 + i3, i2 + 1, paint);
            }
            i4 += i3;
            if (!z) {
            }
        }
    }

    /* renamed from: i */
    private static int m19004i(C2459a0 c2459a0, int[] iArr, byte[] bArr, int i, int i2, Paint paint, Canvas canvas) {
        boolean z;
        int m18643h;
        int i3 = i;
        boolean z2 = false;
        while (true) {
            byte m18643h2 = c2459a0.m18643h(8);
            if (m18643h2 != 0) {
                z = z2;
                m18643h = 1;
            } else if (!c2459a0.m18644g()) {
                int m18643h3 = c2459a0.m18643h(7);
                if (m18643h3 != 0) {
                    z = z2;
                    m18643h = m18643h3;
                    m18643h2 = 0;
                } else {
                    m18643h2 = 0;
                    z = true;
                    m18643h = 0;
                }
            } else {
                z = z2;
                m18643h = c2459a0.m18643h(7);
                m18643h2 = c2459a0.m18643h(8);
            }
            if (m18643h != 0 && paint != null) {
                if (bArr != null) {
                    m18643h2 = bArr[m18643h2];
                }
                paint.setColor(iArr[m18643h2]);
                canvas.drawRect(i3, i2, i3 + m18643h, i2 + 1, paint);
            }
            i3 += m18643h;
            if (z) {
                return i3;
            }
            z2 = z;
        }
    }

    /* renamed from: j */
    private static void m19003j(byte[] bArr, int[] iArr, int i, int i2, int i3, Paint paint, Canvas canvas) {
        byte[] bArr2;
        byte[] bArr3;
        byte[] bArr4;
        C2459a0 c2459a0 = new C2459a0(bArr);
        int i4 = i2;
        int i5 = i3;
        byte[] bArr5 = null;
        byte[] bArr6 = null;
        byte[] bArr7 = null;
        while (c2459a0.m18649b() != 0) {
            int m18643h = c2459a0.m18643h(8);
            if (m18643h != 240) {
                switch (m18643h) {
                    case 16:
                        if (i != 3) {
                            if (i != 2) {
                                bArr2 = null;
                                i4 = m19006g(c2459a0, iArr, bArr2, i4, i5, paint, canvas);
                                c2459a0.m18648c();
                                break;
                            } else {
                                bArr3 = bArr7 == null ? f9992a : bArr7;
                            }
                        } else {
                            bArr3 = bArr5 == null ? f9993b : bArr5;
                        }
                        bArr2 = bArr3;
                        i4 = m19006g(c2459a0, iArr, bArr2, i4, i5, paint, canvas);
                        c2459a0.m18648c();
                    case 17:
                        if (i == 3) {
                            bArr4 = bArr6 == null ? f9994c : bArr6;
                        } else {
                            bArr4 = null;
                        }
                        i4 = m19005h(c2459a0, iArr, bArr4, i4, i5, paint, canvas);
                        c2459a0.m18648c();
                        break;
                    case 18:
                        i4 = m19004i(c2459a0, iArr, null, i4, i5, paint, canvas);
                        break;
                    default:
                        switch (m18643h) {
                            case 32:
                                bArr7 = m19012a(4, 4, c2459a0);
                                continue;
                            case 33:
                                bArr5 = m19012a(4, 8, c2459a0);
                                continue;
                            case 34:
                                bArr6 = m19012a(16, 8, c2459a0);
                                continue;
                        }
                }
            } else {
                i5 += 2;
                i4 = i2;
            }
        }
    }

    /* renamed from: k */
    private static void m19002k(C2370c c2370c, C2368a c2368a, int i, int i2, int i3, Paint paint, Canvas canvas) {
        int[] iArr = i == 3 ? c2368a.f10005d : i == 2 ? c2368a.f10004c : c2368a.f10003b;
        m19003j(c2370c.f10014c, iArr, i, i2, i3, paint, canvas);
        m19003j(c2370c.f10015d, iArr, i, i2, i3 + 1, paint, canvas);
    }

    /* renamed from: l */
    private static C2368a m19001l(C2459a0 c2459a0, int i) {
        int m18643h;
        int i2;
        int m18643h2;
        int m18643h3;
        int i3;
        int i4 = 8;
        int m18643h4 = c2459a0.m18643h(8);
        c2459a0.m18633r(8);
        int i5 = 2;
        int i6 = i - 2;
        int[] m19010c = m19010c();
        int[] m19009d = m19009d();
        int[] m19008e = m19008e();
        while (i6 > 0) {
            int m18643h5 = c2459a0.m18643h(i4);
            int m18643h6 = c2459a0.m18643h(i4);
            int i7 = i6 - 2;
            int[] iArr = (m18643h6 & 128) != 0 ? m19010c : (m18643h6 & 64) != 0 ? m19009d : m19008e;
            if ((m18643h6 & 1) != 0) {
                m18643h3 = c2459a0.m18643h(i4);
                i3 = c2459a0.m18643h(i4);
                m18643h = c2459a0.m18643h(i4);
                m18643h2 = c2459a0.m18643h(i4);
                i2 = i7 - 4;
            } else {
                int m18643h7 = c2459a0.m18643h(4) << 4;
                m18643h = c2459a0.m18643h(4) << 4;
                i2 = i7 - 2;
                m18643h2 = c2459a0.m18643h(i5) << 6;
                m18643h3 = c2459a0.m18643h(6) << i5;
                i3 = m18643h7;
            }
            if (m18643h3 == 0) {
                i3 = 0;
                m18643h = 0;
                m18643h2 = 255;
            }
            double d = m18643h3;
            double d2 = i3 - 128;
            double d3 = m18643h - 128;
            iArr[m18643h5] = m19007f((byte) (255 - (m18643h2 & 255)), C2500p0.m18378q((int) (d + (1.402d * d2)), 0, 255), C2500p0.m18378q((int) ((d - (0.34414d * d3)) - (d2 * 0.71414d)), 0, 255), C2500p0.m18378q((int) (d + (d3 * 1.772d)), 0, 255));
            i6 = i2;
            m18643h4 = m18643h4;
            i4 = 8;
            i5 = 2;
        }
        return new C2368a(m18643h4, m19010c, m19009d, m19008e);
    }

    /* renamed from: m */
    private static C2369b m19000m(C2459a0 c2459a0) {
        int i;
        int i2;
        int i3;
        int i4;
        c2459a0.m18633r(4);
        boolean m18644g = c2459a0.m18644g();
        c2459a0.m18633r(3);
        int m18643h = c2459a0.m18643h(16);
        int m18643h2 = c2459a0.m18643h(16);
        if (m18644g) {
            int m18643h3 = c2459a0.m18643h(16);
            int m18643h4 = c2459a0.m18643h(16);
            int m18643h5 = c2459a0.m18643h(16);
            i2 = c2459a0.m18643h(16);
            i = m18643h4;
            i4 = m18643h5;
            i3 = m18643h3;
        } else {
            i = m18643h;
            i2 = m18643h2;
            i3 = 0;
            i4 = 0;
        }
        return new C2369b(m18643h, m18643h2, i3, i, i4, i2);
    }

    /* renamed from: n */
    private static C2370c m18999n(C2459a0 c2459a0) {
        byte[] bArr;
        int m18643h = c2459a0.m18643h(16);
        c2459a0.m18633r(4);
        int m18643h2 = c2459a0.m18643h(2);
        boolean m18644g = c2459a0.m18644g();
        c2459a0.m18633r(1);
        byte[] bArr2 = C2500p0.f10505f;
        if (m18643h2 == 1) {
            c2459a0.m18633r(c2459a0.m18643h(8) * 16);
        } else if (m18643h2 == 0) {
            int m18643h3 = c2459a0.m18643h(16);
            int m18643h4 = c2459a0.m18643h(16);
            if (m18643h3 > 0) {
                bArr2 = new byte[m18643h3];
                c2459a0.m18640k(bArr2, 0, m18643h3);
            }
            if (m18643h4 > 0) {
                bArr = new byte[m18643h4];
                c2459a0.m18640k(bArr, 0, m18643h4);
                return new C2370c(m18643h, m18644g, bArr2, bArr);
            }
        }
        bArr = bArr2;
        return new C2370c(m18643h, m18644g, bArr2, bArr);
    }

    /* renamed from: o */
    private static C2371d m18998o(C2459a0 c2459a0, int i) {
        int m18643h = c2459a0.m18643h(8);
        int m18643h2 = c2459a0.m18643h(4);
        int m18643h3 = c2459a0.m18643h(2);
        c2459a0.m18633r(2);
        int i2 = i - 2;
        SparseArray sparseArray = new SparseArray();
        while (i2 > 0) {
            int m18643h4 = c2459a0.m18643h(8);
            c2459a0.m18633r(8);
            i2 -= 6;
            sparseArray.put(m18643h4, new C2372e(c2459a0.m18643h(16), c2459a0.m18643h(16)));
        }
        return new C2371d(m18643h, m18643h2, m18643h3, sparseArray);
    }

    /* renamed from: p */
    private static C2373f m18997p(C2459a0 c2459a0, int i) {
        int m18643h;
        int m18643h2;
        int m18643h3 = c2459a0.m18643h(8);
        c2459a0.m18633r(4);
        boolean m18644g = c2459a0.m18644g();
        c2459a0.m18633r(3);
        int i2 = 16;
        int m18643h4 = c2459a0.m18643h(16);
        int m18643h5 = c2459a0.m18643h(16);
        int m18643h6 = c2459a0.m18643h(3);
        int m18643h7 = c2459a0.m18643h(3);
        int i3 = 2;
        c2459a0.m18633r(2);
        int m18643h8 = c2459a0.m18643h(8);
        int m18643h9 = c2459a0.m18643h(8);
        int m18643h10 = c2459a0.m18643h(4);
        int m18643h11 = c2459a0.m18643h(2);
        c2459a0.m18633r(2);
        int i4 = i - 10;
        SparseArray sparseArray = new SparseArray();
        while (i4 > 0) {
            int m18643h12 = c2459a0.m18643h(i2);
            int m18643h13 = c2459a0.m18643h(i3);
            int m18643h14 = c2459a0.m18643h(i3);
            int m18643h15 = c2459a0.m18643h(12);
            int i5 = m18643h11;
            c2459a0.m18633r(4);
            int m18643h16 = c2459a0.m18643h(12);
            i4 -= 6;
            if (m18643h13 == 1 || m18643h13 == 2) {
                i4 -= 2;
                m18643h = c2459a0.m18643h(8);
                m18643h2 = c2459a0.m18643h(8);
            } else {
                m18643h = 0;
                m18643h2 = 0;
            }
            sparseArray.put(m18643h12, new C2374g(m18643h13, m18643h14, m18643h15, m18643h16, m18643h, m18643h2));
            m18643h11 = i5;
            i3 = 2;
            i2 = 16;
        }
        return new C2373f(m18643h3, m18644g, m18643h4, m18643h5, m18643h6, m18643h7, m18643h8, m18643h9, m18643h10, m18643h11, sparseArray);
    }

    /* renamed from: q */
    private static void m18996q(C2459a0 c2459a0, C2375h c2375h) {
        C2373f c2373f;
        SparseArray sparseArray;
        C2368a c2368a;
        int i;
        C2368a c2368a2;
        C2370c c2370c;
        int m18643h = c2459a0.m18643h(8);
        int m18643h2 = c2459a0.m18643h(16);
        int m18643h3 = c2459a0.m18643h(16);
        int m18647d = c2459a0.m18647d() + m18643h3;
        if (m18643h3 * 8 > c2459a0.m18649b()) {
            C2509u.m18303h("DvbParser", "Data field length exceeds limit");
            c2459a0.m18633r(c2459a0.m18649b());
            return;
        }
        switch (m18643h) {
            case 16:
                if (m18643h2 == c2375h.f10039a) {
                    C2371d c2371d = c2375h.f10047i;
                    C2371d m18998o = m18998o(c2459a0, m18643h3);
                    if (m18998o.f10018c == 0) {
                        if (c2371d != null && c2371d.f10017b != m18998o.f10017b) {
                            c2375h.f10047i = m18998o;
                            break;
                        }
                    } else {
                        c2375h.f10047i = m18998o;
                        c2375h.f10041c.clear();
                        c2375h.f10042d.clear();
                        c2375h.f10043e.clear();
                        break;
                    }
                }
                break;
            case 17:
                C2371d c2371d2 = c2375h.f10047i;
                if (m18643h2 == c2375h.f10039a && c2371d2 != null) {
                    C2373f m18997p = m18997p(c2459a0, m18643h3);
                    if (c2371d2.f10018c == 0 && (c2373f = c2375h.f10041c.get(m18997p.f10022a)) != null) {
                        m18997p.m18994a(c2373f);
                    }
                    c2375h.f10041c.put(m18997p.f10022a, m18997p);
                    break;
                }
                break;
            case 18:
                if (m18643h2 == c2375h.f10039a) {
                    C2368a m19001l = m19001l(c2459a0, m18643h3);
                    sparseArray = c2375h.f10042d;
                    c2368a = m19001l;
                } else if (m18643h2 == c2375h.f10040b) {
                    C2368a m19001l2 = m19001l(c2459a0, m18643h3);
                    sparseArray = c2375h.f10044f;
                    c2368a = m19001l2;
                }
                i = c2368a.f10002a;
                c2368a2 = c2368a;
                sparseArray.put(i, c2368a2);
                break;
            case 19:
                if (m18643h2 == c2375h.f10039a) {
                    C2370c m18999n = m18999n(c2459a0);
                    sparseArray = c2375h.f10043e;
                    c2370c = m18999n;
                } else if (m18643h2 == c2375h.f10040b) {
                    C2370c m18999n2 = m18999n(c2459a0);
                    sparseArray = c2375h.f10045g;
                    c2370c = m18999n2;
                }
                i = c2370c.f10012a;
                c2368a2 = c2370c;
                sparseArray.put(i, c2368a2);
                break;
            case 20:
                if (m18643h2 == c2375h.f10039a) {
                    c2375h.f10046h = m19000m(c2459a0);
                    break;
                }
                break;
        }
        c2459a0.m18632s(m18647d - c2459a0.m18647d());
    }

    /* renamed from: b */
    public List<C2338c> m19011b(byte[] bArr, int i) {
        int i2;
        SparseArray<C2374g> sparseArray;
        C2459a0 c2459a0 = new C2459a0(bArr, i);
        while (c2459a0.m18649b() >= 48 && c2459a0.m18643h(8) == 15) {
            m18996q(c2459a0, this.f10000i);
        }
        C2375h c2375h = this.f10000i;
        C2371d c2371d = c2375h.f10047i;
        if (c2371d == null) {
            return Collections.emptyList();
        }
        C2369b c2369b = c2375h.f10046h;
        if (c2369b == null) {
            c2369b = this.f9998g;
        }
        Bitmap bitmap = this.f10001j;
        if (bitmap == null || c2369b.f10006a + 1 != bitmap.getWidth() || c2369b.f10007b + 1 != this.f10001j.getHeight()) {
            Bitmap createBitmap = Bitmap.createBitmap(c2369b.f10006a + 1, c2369b.f10007b + 1, Bitmap.Config.ARGB_8888);
            this.f10001j = createBitmap;
            this.f9997f.setBitmap(createBitmap);
        }
        ArrayList arrayList = new ArrayList();
        SparseArray<C2372e> sparseArray2 = c2371d.f10019d;
        for (int i3 = 0; i3 < sparseArray2.size(); i3++) {
            this.f9997f.save();
            C2372e valueAt = sparseArray2.valueAt(i3);
            C2373f c2373f = this.f10000i.f10041c.get(sparseArray2.keyAt(i3));
            int i4 = valueAt.f10020a + c2369b.f10008c;
            int i5 = valueAt.f10021b + c2369b.f10010e;
            this.f9997f.clipRect(i4, i5, Math.min(c2373f.f10024c + i4, c2369b.f10009d), Math.min(c2373f.f10025d + i5, c2369b.f10011f));
            C2368a c2368a = this.f10000i.f10042d.get(c2373f.f10028g);
            if (c2368a == null && (c2368a = this.f10000i.f10044f.get(c2373f.f10028g)) == null) {
                c2368a = this.f9999h;
            }
            SparseArray<C2374g> sparseArray3 = c2373f.f10032k;
            int i6 = 0;
            while (i6 < sparseArray3.size()) {
                int keyAt = sparseArray3.keyAt(i6);
                C2374g valueAt2 = sparseArray3.valueAt(i6);
                C2370c c2370c = this.f10000i.f10043e.get(keyAt);
                C2370c c2370c2 = c2370c == null ? this.f10000i.f10045g.get(keyAt) : c2370c;
                if (c2370c2 != null) {
                    i2 = i6;
                    sparseArray = sparseArray3;
                    m19002k(c2370c2, c2368a, c2373f.f10027f, valueAt2.f10035c + i4, i5 + valueAt2.f10036d, c2370c2.f10013b ? null : this.f9995d, this.f9997f);
                } else {
                    i2 = i6;
                    sparseArray = sparseArray3;
                }
                i6 = i2 + 1;
                sparseArray3 = sparseArray;
            }
            if (c2373f.f10023b) {
                int i7 = c2373f.f10027f;
                this.f9996e.setColor(i7 == 3 ? c2368a.f10005d[c2373f.f10029h] : i7 == 2 ? c2368a.f10004c[c2373f.f10030i] : c2368a.f10003b[c2373f.f10031j]);
                this.f9997f.drawRect(i4, i5, c2373f.f10024c + i4, c2373f.f10025d + i5, this.f9996e);
            }
            arrayList.add(new C2338c.C2340b().m19143f(Bitmap.createBitmap(this.f10001j, i4, i5, c2373f.f10024c, c2373f.f10025d)).m19139j(i4 / c2369b.f10006a).m19138k(0).m19141h(i5 / c2369b.f10007b, 0).m19140i(0).m19137l(c2373f.f10024c / c2369b.f10006a).m19142g(c2373f.f10025d / c2369b.f10007b).m19148a());
            this.f9997f.drawColor(0, PorterDuff.Mode.CLEAR);
            this.f9997f.restore();
        }
        return Collections.unmodifiableList(arrayList);
    }

    /* renamed from: r */
    public void m18995r() {
        this.f10000i.m18993a();
    }
}
