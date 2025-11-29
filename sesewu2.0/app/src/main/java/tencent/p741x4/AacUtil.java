package tencent.p741x4;

import android.util.Log;
import androidx.recyclerview.widget.RecyclerView;
import tencent.p583s1.outline;
import tencent.p679v4.ParserException;
import tencent.p774y6.ParsableBitArray;

/* renamed from: tencent.x4.l */
/* loaded from: classes.dex */
public final class AacUtil {

    /* renamed from: a */
    public static final int[] f25018a = {96000, 88200, 64000, 48000, 44100, 32000, 24000, 22050, 16000, 12000, 11025, 8000, 7350};

    /* renamed from: b */
    public static final int[] f25019b = {0, 1, 2, 3, 4, 5, 6, 8, -1, -1, -1, 7, 8, -1, 8, -1};

    /* compiled from: AacUtil.java */
    /* renamed from: tencent.x4.l$b */
    /* loaded from: classes.dex */
    public static final class C6698b {

        /* renamed from: a */
        public final int f25020a;

        /* renamed from: b */
        public final int f25021b;

        /* renamed from: c */
        public final String f25022c;

        public C6698b(int i, int i2, String str, C6697a aVar) {
            this.f25020a = i;
            this.f25021b = i2;
            this.f25022c = str;
        }
    }

    /* renamed from: a */
    public static byte[] m1438a(int i, int i2) {
        int i3 = 0;
        int i4 = 0;
        int i5 = -1;
        while (true) {
            int[] iArr = f25018a;
            if (i4 >= iArr.length) {
                break;
            }
            if (i == iArr[i4]) {
                i5 = i4;
            }
            i4++;
        }
        int i6 = -1;
        while (true) {
            int[] iArr2 = f25019b;
            if (i3 >= iArr2.length) {
                break;
            }
            if (i2 == iArr2[i3]) {
                i6 = i3;
            }
            i3++;
        }
        if (i != -1 && i6 != -1) {
            return m1437b(2, i5, i6);
        }
        throw new IllegalArgumentException(outline.m3607q(67, "Invalid sample rate or number of channels: ", i, ", ", i2));
    }

    /* renamed from: b */
    public static byte[] m1437b(int i, int i2, int i3) {
        return new byte[]{(byte) (((i << 3) & 248) | ((i2 >> 1) & 7)), (byte) (((i2 << 7) & RecyclerView.AbstractC0155d0.FLAG_IGNORE) | ((i3 << 3) & 120))};
    }

    /* renamed from: c */
    public static int m1436c(int i) {
        if (i == 2) {
            return 10;
        }
        if (i == 5) {
            return 11;
        }
        if (i == 29) {
            return 12;
        }
        if (i == 42) {
            return 16;
        }
        if (i != 22) {
            return i != 23 ? 0 : 15;
        }
        return 1073741824;
    }

    /* renamed from: d */
    public static int m1435d(ParsableBitArray a0Var) {
        int g = a0Var.m745g(4);
        if (g == 15) {
            return a0Var.m745g(24);
        }
        if (g < 13) {
            return f25018a[g];
        }
        throw new ParserException();
    }

    /* renamed from: e */
    public static C6698b m1434e(ParsableBitArray a0Var, boolean z) {
        int g = a0Var.m745g(5);
        if (g == 31) {
            g = a0Var.m745g(6) + 32;
        }
        int d = m1435d(a0Var);
        int g2 = a0Var.m745g(4);
        String p = outline.m3609p(19, "mp4a.40.", g);
        if (g == 5 || g == 29) {
            d = m1435d(a0Var);
            int g3 = a0Var.m745g(5);
            if (g3 == 31) {
                g3 = a0Var.m745g(6) + 32;
            }
            g = g3;
            if (g == 22) {
                g2 = a0Var.m745g(4);
            }
        }
        if (z) {
            if (!(g == 1 || g == 2 || g == 3 || g == 4 || g == 6 || g == 7 || g == 17)) {
                switch (g) {
                    case 19:
                    case 20:
                    case 21:
                    case 22:
                    case 23:
                        break;
                    default:
                        throw new ParserException(outline.m3609p(42, "Unsupported audio object type: ", g));
                }
            }
            if (a0Var.m746f()) {
                Log.w("AacUtil", "Unexpected frameLengthFlag = 1");
            }
            if (a0Var.m746f()) {
                a0Var.m738n(14);
            }
            boolean f = a0Var.m746f();
            if (g2 != 0) {
                if (g == 6 || g == 20) {
                    a0Var.m738n(3);
                }
                if (f) {
                    if (g == 22) {
                        a0Var.m738n(16);
                    }
                    if (g == 17 || g == 19 || g == 20 || g == 23) {
                        a0Var.m738n(3);
                    }
                    a0Var.m738n(1);
                }
                switch (g) {
                    case 17:
                    case 19:
                    case 20:
                    case 21:
                    case 22:
                    case 23:
                        int g4 = a0Var.m745g(2);
                        if (g4 == 2 || g4 == 3) {
                            throw new ParserException(outline.m3609p(33, "Unsupported epConfig: ", g4));
                        }
                }
            } else {
                throw new UnsupportedOperationException();
            }
        }
        int i = f25019b[g2];
        if (i != -1) {
            return new C6698b(d, i, p, null);
        }
        throw new ParserException();
    }

    /* renamed from: f */
    public static C6698b m1433f(byte[] bArr) {
        return m1434e(new ParsableBitArray(bArr), false);
    }
}
