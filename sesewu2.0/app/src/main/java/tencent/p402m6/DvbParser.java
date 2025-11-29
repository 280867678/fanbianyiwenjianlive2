package tencent.p402m6;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.util.SparseArray;
import androidx.recyclerview.widget.RecyclerView;
import com.shuyu.gsyvideoplayer.utils.NeuQuant;
import com.umeng.commonsdk.proguard.TType;
import tencent.p774y6.C6958m0;
import tencent.p774y6.ParsableBitArray;

/* renamed from: tencent.m6.b */
/* loaded from: classes.dex */
public final class DvbParser {

    /* renamed from: h */
    public static final byte[] f13661h = {0, 7, 8, TType.f4285m};

    /* renamed from: i */
    public static final byte[] f13662i = {0, 119, -120, -1};

    /* renamed from: j */
    public static final byte[] f13663j = {0, 17, 34, 51, 68, 85, 102, 119, -120, -103, -86, -69, -52, -35, -18, -1};

    /* renamed from: a */
    public final Paint f13664a;

    /* renamed from: b */
    public final Paint f13665b;

    /* renamed from: c */
    public final Canvas f13666c = new Canvas();

    /* renamed from: d */
    public final C3217b f13667d = new C3217b(719, 575, 0, 719, 0, 575);

    /* renamed from: e */
    public final C3216a f13668e = new C3216a(0, new int[]{0, -1, -16777216, -8421505}, m7068b(), m7067c());

    /* renamed from: f */
    public final C3223h f13669f;

    /* renamed from: g */
    public Bitmap f13670g;

    /* compiled from: DvbParser.java */
    /* renamed from: tencent.m6.b$a */
    /* loaded from: classes.dex */
    public static final class C3216a {

        /* renamed from: a */
        public final int f13671a;

        /* renamed from: b */
        public final int[] f13672b;

        /* renamed from: c */
        public final int[] f13673c;

        /* renamed from: d */
        public final int[] f13674d;

        public C3216a(int i, int[] iArr, int[] iArr2, int[] iArr3) {
            this.f13671a = i;
            this.f13672b = iArr;
            this.f13673c = iArr2;
            this.f13674d = iArr3;
        }
    }

    /* compiled from: DvbParser.java */
    /* renamed from: tencent.m6.b$b */
    /* loaded from: classes.dex */
    public static final class C3217b {

        /* renamed from: a */
        public final int f13675a;

        /* renamed from: b */
        public final int f13676b;

        /* renamed from: c */
        public final int f13677c;

        /* renamed from: d */
        public final int f13678d;

        /* renamed from: e */
        public final int f13679e;

        /* renamed from: f */
        public final int f13680f;

        public C3217b(int i, int i2, int i3, int i4, int i5, int i6) {
            this.f13675a = i;
            this.f13676b = i2;
            this.f13677c = i3;
            this.f13678d = i4;
            this.f13679e = i5;
            this.f13680f = i6;
        }
    }

    /* compiled from: DvbParser.java */
    /* renamed from: tencent.m6.b$c */
    /* loaded from: classes.dex */
    public static final class C3218c {

        /* renamed from: a */
        public final int f13681a;

        /* renamed from: b */
        public final boolean f13682b;

        /* renamed from: c */
        public final byte[] f13683c;

        /* renamed from: d */
        public final byte[] f13684d;

        public C3218c(int i, boolean z, byte[] bArr, byte[] bArr2) {
            this.f13681a = i;
            this.f13682b = z;
            this.f13683c = bArr;
            this.f13684d = bArr2;
        }
    }

    /* compiled from: DvbParser.java */
    /* renamed from: tencent.m6.b$d */
    /* loaded from: classes.dex */
    public static final class C3219d {

        /* renamed from: a */
        public final int f13685a;

        /* renamed from: b */
        public final int f13686b;

        /* renamed from: c */
        public final SparseArray<C3220e> f13687c;

        public C3219d(int i, int i2, int i3, SparseArray<C3220e> sparseArray) {
            this.f13685a = i2;
            this.f13686b = i3;
            this.f13687c = sparseArray;
        }
    }

    /* compiled from: DvbParser.java */
    /* renamed from: tencent.m6.b$e */
    /* loaded from: classes.dex */
    public static final class C3220e {

        /* renamed from: a */
        public final int f13688a;

        /* renamed from: b */
        public final int f13689b;

        public C3220e(int i, int i2) {
            this.f13688a = i;
            this.f13689b = i2;
        }
    }

    /* compiled from: DvbParser.java */
    /* renamed from: tencent.m6.b$f */
    /* loaded from: classes.dex */
    public static final class C3221f {

        /* renamed from: a */
        public final int f13690a;

        /* renamed from: b */
        public final boolean f13691b;

        /* renamed from: c */
        public final int f13692c;

        /* renamed from: d */
        public final int f13693d;

        /* renamed from: e */
        public final int f13694e;

        /* renamed from: f */
        public final int f13695f;

        /* renamed from: g */
        public final int f13696g;

        /* renamed from: h */
        public final int f13697h;

        /* renamed from: i */
        public final int f13698i;

        /* renamed from: j */
        public final SparseArray<C3222g> f13699j;

        public C3221f(int i, boolean z, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, SparseArray<C3222g> sparseArray) {
            this.f13690a = i;
            this.f13691b = z;
            this.f13692c = i2;
            this.f13693d = i3;
            this.f13694e = i5;
            this.f13695f = i6;
            this.f13696g = i7;
            this.f13697h = i8;
            this.f13698i = i9;
            this.f13699j = sparseArray;
        }
    }

    /* compiled from: DvbParser.java */
    /* renamed from: tencent.m6.b$g */
    /* loaded from: classes.dex */
    public static final class C3222g {

        /* renamed from: a */
        public final int f13700a;

        /* renamed from: b */
        public final int f13701b;

        public C3222g(int i, int i2, int i3, int i4, int i5, int i6) {
            this.f13700a = i3;
            this.f13701b = i4;
        }
    }

    /* compiled from: DvbParser.java */
    /* renamed from: tencent.m6.b$h */
    /* loaded from: classes.dex */
    public static final class C3223h {

        /* renamed from: a */
        public final int f13702a;

        /* renamed from: b */
        public final int f13703b;

        /* renamed from: c */
        public final SparseArray<C3221f> f13704c = new SparseArray<>();

        /* renamed from: d */
        public final SparseArray<C3216a> f13705d = new SparseArray<>();

        /* renamed from: e */
        public final SparseArray<C3218c> f13706e = new SparseArray<>();

        /* renamed from: f */
        public final SparseArray<C3216a> f13707f = new SparseArray<>();

        /* renamed from: g */
        public final SparseArray<C3218c> f13708g = new SparseArray<>();

        /* renamed from: h */
        public C3217b f13709h;

        /* renamed from: i */
        public C3219d f13710i;

        public C3223h(int i, int i2) {
            this.f13702a = i;
            this.f13703b = i2;
        }
    }

    public DvbParser(int i, int i2) {
        Paint paint = new Paint();
        this.f13664a = paint;
        paint.setStyle(Paint.Style.FILL_AND_STROKE);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC));
        paint.setPathEffect(null);
        Paint paint2 = new Paint();
        this.f13665b = paint2;
        paint2.setStyle(Paint.Style.FILL);
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OVER));
        paint2.setPathEffect(null);
        this.f13669f = new C3223h(i, i2);
    }

    /* renamed from: a */
    public static byte[] m7069a(int i, int i2, ParsableBitArray a0Var) {
        byte[] bArr = new byte[i];
        for (int i3 = 0; i3 < i; i3++) {
            bArr[i3] = (byte) a0Var.m745g(i2);
        }
        return bArr;
    }

    /* renamed from: b */
    public static int[] m7068b() {
        int[] iArr = new int[16];
        iArr[0] = 0;
        for (int i = 1; i < 16; i++) {
            if (i < 8) {
                iArr[i] = m7066d(NeuQuant.maxnetpos, (i & 1) != 0 ? 255 : 0, (i & 2) != 0 ? 255 : 0, (i & 4) != 0 ? 255 : 0);
            } else {
                int i2 = 127;
                int i3 = (i & 1) != 0 ? 127 : 0;
                int i4 = (i & 2) != 0 ? 127 : 0;
                if ((i & 4) == 0) {
                    i2 = 0;
                }
                iArr[i] = m7066d(NeuQuant.maxnetpos, i3, i4, i2);
            }
        }
        return iArr;
    }

    /* renamed from: c */
    public static int[] m7067c() {
        int[] iArr = new int[256];
        iArr[0] = 0;
        for (int i = 0; i < 256; i++) {
            int i2 = NeuQuant.maxnetpos;
            if (i < 8) {
                int i3 = (i & 1) != 0 ? 255 : 0;
                int i4 = (i & 2) != 0 ? 255 : 0;
                if ((i & 4) == 0) {
                    i2 = 0;
                }
                iArr[i] = m7066d(63, i3, i4, i2);
            } else {
                int i5 = i & 136;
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
                    iArr[i] = m7066d(NeuQuant.maxnetpos, i8, i9, i7 + i6);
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
                        iArr[i] = m7066d(NeuQuant.maxnetpos, i11, i12, i13 + i7);
                    } else if (i5 == 136) {
                        int i14 = ((i & 1) != 0 ? 43 : 0) + ((i & 16) != 0 ? 85 : 0);
                        int i15 = ((i & 2) != 0 ? 43 : 0) + ((i & 32) != 0 ? 85 : 0);
                        if ((i & 4) == 0) {
                            i10 = 0;
                        }
                        if ((i & 64) == 0) {
                            i7 = 0;
                        }
                        iArr[i] = m7066d(NeuQuant.maxnetpos, i14, i15, i10 + i7);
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
                    iArr[i] = m7066d(127, i16, i17, i7 + i6);
                }
            }
        }
        return iArr;
    }

    /* renamed from: d */
    public static int m7066d(int i, int i2, int i3, int i4) {
        return (i << 24) | (i2 << 16) | (i3 << 8) | i4;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0221 A[LOOP:3: B:87:0x0171->B:119:0x0221, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:142:0x021c A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0180  */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void m7065e(byte[] r24, int[] r25, int r26, int r27, int r28, android.graphics.Paint r29, android.graphics.Canvas r30) {
        /*
            Method dump skipped, instructions count: 576
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p402m6.DvbParser.m7065e(byte[], int[], int, int, int, android.graphics.Paint, android.graphics.Canvas):void");
    }

    /* renamed from: f */
    public static C3216a m7064f(ParsableBitArray a0Var, int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6 = 8;
        int g = a0Var.m745g(8);
        a0Var.m738n(8);
        int i7 = i - 2;
        int i8 = 4;
        int[] iArr = {0, -1, -16777216, -8421505};
        int[] b = m7068b();
        int[] c = m7067c();
        while (i7 > 0) {
            int g2 = a0Var.m745g(i6);
            int g3 = a0Var.m745g(i6);
            int i9 = i7 - 2;
            int[] iArr2 = (g3 & RecyclerView.AbstractC0155d0.FLAG_IGNORE) != 0 ? iArr : (g3 & 64) != 0 ? b : c;
            if ((g3 & 1) != 0) {
                i5 = a0Var.m745g(i6);
                i4 = a0Var.m745g(i6);
                i3 = a0Var.m745g(i6);
                i2 = a0Var.m745g(i6);
                i7 = i9 - 4;
            } else {
                i5 = a0Var.m745g(6) << 2;
                i4 = a0Var.m745g(i8) << i8;
                i3 = a0Var.m745g(i8) << i8;
                i2 = a0Var.m745g(2) << 6;
                i7 = i9 - 2;
            }
            if (i5 == 0) {
                i2 = 255;
                i4 = 0;
                i3 = 0;
            }
            g = g;
            double d = i5;
            iArr = iArr;
            double d2 = i4 - 128;
            double d3 = i3 - 128;
            iArr2[g2] = m7066d((byte) (255 - (i2 & NeuQuant.maxnetpos)), C6958m0.m620i((int) ((1.402d * d2) + d), 0, NeuQuant.maxnetpos), C6958m0.m620i((int) ((d - (0.34414d * d3)) - (d2 * 0.71414d)), 0, NeuQuant.maxnetpos), C6958m0.m620i((int) ((d3 * 1.772d) + d), 0, NeuQuant.maxnetpos));
            i6 = 8;
            i8 = 4;
        }
        return new C3216a(g, iArr, b, c);
    }

    /* renamed from: g */
    public static C3218c m7063g(ParsableBitArray a0Var) {
        byte[] bArr;
        int g = a0Var.m745g(16);
        a0Var.m738n(4);
        int g2 = a0Var.m745g(2);
        boolean f = a0Var.m746f();
        a0Var.m738n(1);
        byte[] bArr2 = C6958m0.f26350f;
        if (g2 == 1) {
            a0Var.m738n(a0Var.m745g(8) * 16);
        } else if (g2 == 0) {
            int g3 = a0Var.m745g(16);
            int g4 = a0Var.m745g(16);
            if (g3 > 0) {
                bArr2 = new byte[g3];
                a0Var.m743i(bArr2, 0, g3);
            }
            if (g4 > 0) {
                bArr = new byte[g4];
                a0Var.m743i(bArr, 0, g4);
                return new C3218c(g, f, bArr2, bArr);
            }
        }
        bArr = bArr2;
        return new C3218c(g, f, bArr2, bArr);
    }
}
