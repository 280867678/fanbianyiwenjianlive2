package tencent.p741x4;

import androidx.recyclerview.widget.RecyclerView;
import com.shuyu.gsyvideoplayer.utils.NeuQuant;
import com.umeng.commonsdk.statistics.UMErrorCode;
import tencent.p774y6.ParsableBitArray;

/* renamed from: tencent.x4.m */
/* loaded from: classes.dex */
public final class Ac3Util {

    /* renamed from: a */
    public static final int[] f25023a = {1, 2, 3, 6};

    /* renamed from: b */
    public static final int[] f25024b = {48000, 44100, 32000};

    /* renamed from: c */
    public static final int[] f25025c = {24000, 22050, 16000};

    /* renamed from: d */
    public static final int[] f25026d = {2, 1, 2, 3, 3, 4, 4, 5};

    /* renamed from: e */
    public static final int[] f25027e = {32, 40, 48, 56, 64, 80, 96, UMErrorCode.E_UM_BE_DEFLATE_FAILED, RecyclerView.AbstractC0155d0.FLAG_IGNORE, 160, 192, 224, 256, 320, 384, 448, 512, 576, 640};

    /* renamed from: f */
    public static final int[] f25028f = {69, 87, 104, 121, 139, 174, 208, 243, 278, 348, 417, NeuQuant.prime3, 557, 696, 835, 975, 1114, 1253, 1393};

    /* compiled from: Ac3Util.java */
    /* renamed from: tencent.x4.m$b */
    /* loaded from: classes.dex */
    public static final class C6700b {

        /* renamed from: a */
        public final String f25029a;

        /* renamed from: b */
        public final int f25030b;

        /* renamed from: c */
        public final int f25031c;

        /* renamed from: d */
        public final int f25032d;

        /* renamed from: e */
        public final int f25033e;

        public C6700b(String str, int i, int i2, int i3, int i4, int i5, C6699a aVar) {
            this.f25029a = str;
            this.f25031c = i2;
            this.f25030b = i3;
            this.f25032d = i4;
            this.f25033e = i5;
        }
    }

    /* renamed from: a */
    public static int m1432a(int i, int i2) {
        int i3 = i2 / 2;
        if (i < 0) {
            return -1;
        }
        int[] iArr = f25024b;
        if (i >= iArr.length || i2 < 0) {
            return -1;
        }
        int[] iArr2 = f25028f;
        if (i3 >= iArr2.length) {
            return -1;
        }
        int i4 = iArr[i];
        if (i4 == 44100) {
            return ((i2 % 2) + iArr2[i3]) * 2;
        }
        int i5 = f25027e[i3];
        return i4 == 32000 ? i5 * 6 : i5 * 4;
    }

    /* renamed from: b */
    public static C6700b m1431b(ParsableBitArray a0Var) {
        int i;
        String str;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int e = a0Var.m747e();
        a0Var.m738n(40);
        boolean z = a0Var.m745g(5) > 10;
        a0Var.m740l(e);
        int i11 = -1;
        if (z) {
            a0Var.m738n(16);
            int g = a0Var.m745g(2);
            if (g == 0) {
                i11 = 0;
            } else if (g == 1) {
                i11 = 1;
            } else if (g == 2) {
                i11 = 2;
            }
            a0Var.m738n(3);
            i4 = (a0Var.m745g(11) + 1) * 2;
            int g2 = a0Var.m745g(2);
            if (g2 == 3) {
                i3 = f25025c[a0Var.m745g(2)];
                i6 = 6;
                i7 = 3;
            } else {
                i7 = a0Var.m745g(2);
                i6 = f25023a[i7];
                i3 = f25024b[g2];
            }
            i5 = i6 * 256;
            int g3 = a0Var.m745g(3);
            boolean f = a0Var.m746f();
            i2 = f25026d[g3] + (f ? 1 : 0);
            a0Var.m738n(10);
            if (a0Var.m746f()) {
                a0Var.m738n(8);
            }
            if (g3 == 0) {
                a0Var.m738n(5);
                if (a0Var.m746f()) {
                    a0Var.m738n(8);
                }
            }
            if (i11 == 1 && a0Var.m746f()) {
                a0Var.m738n(16);
            }
            if (a0Var.m746f()) {
                if (g3 > 2) {
                    a0Var.m738n(2);
                }
                if ((g3 & 1) == 0 || g3 <= 2) {
                    i9 = 6;
                } else {
                    i9 = 6;
                    a0Var.m738n(6);
                }
                if ((g3 & 4) != 0) {
                    a0Var.m738n(i9);
                }
                if (f && a0Var.m746f()) {
                    a0Var.m738n(5);
                }
                if (i11 == 0) {
                    if (a0Var.m746f()) {
                        i10 = 6;
                        a0Var.m738n(6);
                    } else {
                        i10 = 6;
                    }
                    if (g3 == 0 && a0Var.m746f()) {
                        a0Var.m738n(i10);
                    }
                    if (a0Var.m746f()) {
                        a0Var.m738n(i10);
                    }
                    int g4 = a0Var.m745g(2);
                    if (g4 == 1) {
                        a0Var.m738n(5);
                    } else if (g4 == 2) {
                        a0Var.m738n(12);
                    } else if (g4 == 3) {
                        int g5 = a0Var.m745g(5);
                        if (a0Var.m746f()) {
                            a0Var.m738n(5);
                            if (a0Var.m746f()) {
                                a0Var.m738n(4);
                            }
                            if (a0Var.m746f()) {
                                a0Var.m738n(4);
                            }
                            if (a0Var.m746f()) {
                                a0Var.m738n(4);
                            }
                            if (a0Var.m746f()) {
                                a0Var.m738n(4);
                            }
                            if (a0Var.m746f()) {
                                a0Var.m738n(4);
                            }
                            if (a0Var.m746f()) {
                                a0Var.m738n(4);
                            }
                            if (a0Var.m746f()) {
                                a0Var.m738n(4);
                            }
                            if (a0Var.m746f()) {
                                if (a0Var.m746f()) {
                                    a0Var.m738n(4);
                                }
                                if (a0Var.m746f()) {
                                    a0Var.m738n(4);
                                }
                            }
                        }
                        if (a0Var.m746f()) {
                            a0Var.m738n(5);
                            if (a0Var.m746f()) {
                                a0Var.m738n(7);
                                if (a0Var.m746f()) {
                                    a0Var.m738n(8);
                                }
                            }
                        }
                        a0Var.m738n((g5 + 2) * 8);
                        a0Var.m749c();
                    }
                    if (g3 < 2) {
                        if (a0Var.m746f()) {
                            a0Var.m738n(14);
                        }
                        if (g3 == 0 && a0Var.m746f()) {
                            a0Var.m738n(14);
                        }
                    }
                    if (a0Var.m746f()) {
                        if (i7 == 0) {
                            a0Var.m738n(5);
                        } else {
                            for (int i12 = 0; i12 < i6; i12++) {
                                if (a0Var.m746f()) {
                                    a0Var.m738n(5);
                                }
                            }
                        }
                    }
                }
            }
            if (a0Var.m746f()) {
                a0Var.m738n(5);
                if (g3 == 2) {
                    a0Var.m738n(4);
                }
                if (g3 >= 6) {
                    a0Var.m738n(2);
                }
                if (a0Var.m746f()) {
                    a0Var.m738n(8);
                }
                if (g3 == 0 && a0Var.m746f()) {
                    a0Var.m738n(8);
                }
                if (g2 < 3) {
                    a0Var.m739m();
                }
            }
            if (i11 == 0 && i7 != 3) {
                a0Var.m739m();
            }
            if (i11 != 2 || (i7 != 3 && !a0Var.m746f())) {
                i8 = 6;
            } else {
                i8 = 6;
                a0Var.m738n(6);
            }
            str = (a0Var.m746f() && a0Var.m745g(i8) == 1 && a0Var.m745g(8) == 1) ? "audio/eac3-joc" : "audio/eac3";
            i = i11;
        } else {
            a0Var.m738n(32);
            int g6 = a0Var.m745g(2);
            String str2 = g6 == 3 ? null : "audio/ac3";
            i4 = m1432a(g6, a0Var.m745g(6));
            a0Var.m738n(8);
            int g7 = a0Var.m745g(3);
            if (!((g7 & 1) == 0 || g7 == 1)) {
                a0Var.m738n(2);
            }
            if ((g7 & 4) != 0) {
                a0Var.m738n(2);
            }
            if (g7 == 2) {
                a0Var.m738n(2);
            }
            int[] iArr = f25024b;
            i3 = g6 < iArr.length ? iArr[g6] : -1;
            i5 = 1536;
            i2 = f25026d[g7] + (a0Var.m746f() ? 1 : 0);
            i = -1;
            str = str2;
        }
        return new C6700b(str, i, i2, i3, i4, i5, null);
    }
}
