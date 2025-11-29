package com.google.zxing.aztec.decoder;

import android.support.v4.graphics.PaintCompat;
import com.amazonaws.services.s3.model.InstructionFileId;
import com.google.zxing.FormatException;
import com.google.zxing.common.reedsolomon.ReedSolomonException;
import com.slzhibo.library.utils.ConstantUtils;
import com.tencent.qcloud.core.util.IOUtils;
import e.c.a.k.q;
import e.e.a.a.d.c.b;
import e.e.a.a.d.c.k;
import e.j.b.o.m.c;
import e.t.a.h.f.k.w.e.d.d;
import e.v.g.g;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class Decoder {

    /* renamed from: b  reason: collision with root package name */
    public static final String[] f2712b = {"CTRL_PS", ConstantUtils.PLACEHOLDER_STR_ONE, "A", "B", "C", "D", "E", "F", "G", "H", "I", "J", "K", "L", "M", "N", "O", "P", "Q", "R", "S", "T", "U", "V", "W", "X", "Y", "Z", "CTRL_LL", "CTRL_ML", "CTRL_DL", "CTRL_BS"};

    /* renamed from: c  reason: collision with root package name */
    public static final String[] f2713c = {"CTRL_PS", ConstantUtils.PLACEHOLDER_STR_ONE, "a", b.n, "c", d.f13663a, "e", "f", g.f14184a, "h", "i", "j", k.f8667d, "l", PaintCompat.EM_STRING, "n", "o", "p", q.f8590a, "r", "s", "t", "u", "v", "w", "x", "y", "z", "CTRL_US", "CTRL_ML", "CTRL_DL", "CTRL_BS"};

    /* renamed from: d  reason: collision with root package name */
    public static final String[] f2714d = {"CTRL_PS", ConstantUtils.PLACEHOLDER_STR_ONE, "\u0001", "\u0002", "\u0003", "\u0004", "\u0005", "\u0006", "\u0007", "\b", "\t", IOUtils.LINE_SEPARATOR_UNIX, "\u000b", "\f", "\r", "\u001b", "\u001c", "\u001d", "\u001e", "\u001f", "@", "\\", "^", "_", "`", "|", "~", "\u007f", "CTRL_LL", "CTRL_UL", "CTRL_PL", "CTRL_BS"};

    /* renamed from: e  reason: collision with root package name */
    public static final String[] f2715e = {"", "\r", "\r\n", ". ", ", ", ": ", "!", "\"", "#", "$", "%", "&", "'", "(", ")", "*", "+", ",", "-", InstructionFileId.DOT, "/", ":", ";", "<", "=", ">", "?", "[", "]", "{", "}", "CTRL_UL"};

    /* renamed from: f  reason: collision with root package name */
    public static final String[] f2716f = {"CTRL_PS", ConstantUtils.PLACEHOLDER_STR_ONE, "0", "1", "2", "3", "4", "5", "6", "7", "8", "9", ",", InstructionFileId.DOT, "CTRL_UL", "CTRL_US"};

    /* renamed from: a  reason: collision with root package name */
    public e.j.b.n.a f2717a;

    /* loaded from: classes.dex */
    public enum Table {
        UPPER,
        LOWER,
        MIXED,
        DIGIT,
        PUNCT,
        BINARY
    }

    /* loaded from: classes.dex */
    public static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f2718a = new int[Table.values().length];

        static {
            try {
                f2718a[Table.UPPER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f2718a[Table.LOWER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f2718a[Table.MIXED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f2718a[Table.PUNCT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f2718a[Table.DIGIT.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public static int a(int i2, boolean z) {
        return ((z ? 88 : 112) + (i2 << 4)) * i2;
    }

    public static byte[] b(boolean[] zArr) {
        byte[] bArr = new byte[(zArr.length + 7) / 8];
        for (int i2 = 0; i2 < bArr.length; i2++) {
            bArr[i2] = a(zArr, i2 << 3);
        }
        return bArr;
    }

    public static String c(boolean[] zArr) {
        int length = zArr.length;
        Table table = Table.UPPER;
        StringBuilder sb = new StringBuilder(20);
        Table table2 = table;
        Table table3 = table2;
        int i2 = 0;
        while (i2 < length) {
            if (table2 == Table.BINARY) {
                if (length - i2 < 5) {
                    break;
                }
                int a2 = a(zArr, i2, 5);
                int i3 = i2 + 5;
                if (a2 == 0) {
                    if (length - i3 < 11) {
                        break;
                    }
                    a2 = a(zArr, i3, 11) + 31;
                    i3 += 11;
                }
                int i4 = 0;
                while (true) {
                    if (i4 >= a2) {
                        i2 = i3;
                        break;
                    } else if (length - i3 < 8) {
                        i2 = length;
                        break;
                    } else {
                        sb.append((char) a(zArr, i3, 8));
                        i3 += 8;
                        i4++;
                    }
                }
                table2 = table3;
            } else {
                int i5 = table2 == Table.DIGIT ? 4 : 5;
                if (length - i2 < i5) {
                    break;
                }
                int a3 = a(zArr, i2, i5);
                i2 += i5;
                String a4 = a(table2, a3);
                if (a4.startsWith("CTRL_")) {
                    table3 = a(a4.charAt(5));
                    if (a4.charAt(6) != 'L') {
                        table3 = table2;
                        table2 = table3;
                    }
                } else {
                    sb.append(a4);
                }
                table2 = table3;
            }
        }
        return sb.toString();
    }

    public e.j.b.o.d a(e.j.b.n.a aVar) throws FormatException {
        this.f2717a = aVar;
        boolean[] a2 = a(a(aVar.a()));
        e.j.b.o.d dVar = new e.j.b.o.d(b(a2), c(a2), null, null);
        dVar.a(a2.length);
        return dVar;
    }

    public static Table a(char c2) {
        if (c2 == 'B') {
            return Table.BINARY;
        }
        if (c2 == 'D') {
            return Table.DIGIT;
        }
        if (c2 == 'P') {
            return Table.PUNCT;
        }
        if (c2 == 'L') {
            return Table.LOWER;
        }
        if (c2 != 'M') {
            return Table.UPPER;
        }
        return Table.MIXED;
    }

    public static String a(Table table, int i2) {
        int i3 = a.f2718a[table.ordinal()];
        if (i3 == 1) {
            return f2712b[i2];
        }
        if (i3 == 2) {
            return f2713c[i2];
        }
        if (i3 == 3) {
            return f2714d[i2];
        }
        if (i3 == 4) {
            return f2715e[i2];
        }
        if (i3 == 5) {
            return f2716f[i2];
        }
        throw new IllegalStateException("Bad table");
    }

    public final boolean[] a(boolean[] zArr) throws FormatException {
        e.j.b.o.m.a aVar;
        int i2 = 8;
        if (this.f2717a.d() <= 2) {
            i2 = 6;
            aVar = e.j.b.o.m.a.j;
        } else if (this.f2717a.d() <= 8) {
            aVar = e.j.b.o.m.a.n;
        } else if (this.f2717a.d() <= 22) {
            i2 = 10;
            aVar = e.j.b.o.m.a.f11092i;
        } else {
            i2 = 12;
            aVar = e.j.b.o.m.a.f11091h;
        }
        int c2 = this.f2717a.c();
        int length = zArr.length / i2;
        if (length >= c2) {
            int length2 = zArr.length % i2;
            int[] iArr = new int[length];
            int i3 = 0;
            while (i3 < length) {
                iArr[i3] = a(zArr, length2, i2);
                i3++;
                length2 += i2;
            }
            try {
                new c(aVar).a(iArr, length - c2);
                int i4 = (1 << i2) - 1;
                int i5 = 0;
                for (int i6 = 0; i6 < c2; i6++) {
                    int i7 = iArr[i6];
                    if (i7 == 0 || i7 == i4) {
                        throw FormatException.getFormatInstance();
                    }
                    if (i7 == 1 || i7 == i4 - 1) {
                        i5++;
                    }
                }
                boolean[] zArr2 = new boolean[(c2 * i2) - i5];
                int i8 = 0;
                for (int i9 = 0; i9 < c2; i9++) {
                    int i10 = iArr[i9];
                    if (i10 == 1 || i10 == i4 - 1) {
                        Arrays.fill(zArr2, i8, (i8 + i2) - 1, i10 > 1);
                        i8 += i2 - 1;
                    } else {
                        for (int i11 = i2 - 1; i11 >= 0; i11--) {
                            i8++;
                            zArr2[i8] = ((1 << i11) & i10) != 0;
                        }
                    }
                }
                return zArr2;
            } catch (ReedSolomonException e2) {
                throw FormatException.getFormatInstance(e2);
            }
        } else {
            throw FormatException.getFormatInstance();
        }
    }

    public final boolean[] a(e.j.b.o.b bVar) {
        boolean e2 = this.f2717a.e();
        int d2 = this.f2717a.d();
        int i2 = (e2 ? 11 : 14) + (d2 << 2);
        int[] iArr = new int[i2];
        boolean[] zArr = new boolean[a(d2, e2)];
        int i3 = 2;
        if (e2) {
            for (int i4 = 0; i4 < iArr.length; i4++) {
                iArr[i4] = i4;
            }
        } else {
            int i5 = i2 / 2;
            int i6 = ((i2 + 1) + (((i5 - 1) / 15) * 2)) / 2;
            for (int i7 = 0; i7 < i5; i7++) {
                int i8 = (i7 / 15) + i7;
                iArr[(i5 - i7) - 1] = (i6 - i8) - 1;
                iArr[i5 + i7] = i8 + i6 + 1;
            }
        }
        int i9 = 0;
        int i10 = 0;
        while (i9 < d2) {
            int i11 = ((d2 - i9) << i3) + (e2 ? 9 : 12);
            int i12 = i9 << 1;
            int i13 = (i2 - 1) - i12;
            int i14 = 0;
            while (i14 < i11) {
                int i15 = i14 << 1;
                int i16 = 0;
                while (i16 < i3) {
                    int i17 = i12 + i16;
                    int i18 = i12 + i14;
                    zArr[i10 + i15 + i16] = bVar.b(iArr[i17], iArr[i18]);
                    int i19 = i13 - i16;
                    zArr[(i11 * 2) + i10 + i15 + i16] = bVar.b(iArr[i18], iArr[i19]);
                    int i20 = i13 - i14;
                    zArr[(i11 * 4) + i10 + i15 + i16] = bVar.b(iArr[i19], iArr[i20]);
                    zArr[(i11 * 6) + i10 + i15 + i16] = bVar.b(iArr[i20], iArr[i17]);
                    i16++;
                    d2 = d2;
                    e2 = e2;
                    i3 = 2;
                }
                i14++;
                i3 = 2;
            }
            i10 += i11 << 3;
            i9++;
            i3 = 2;
        }
        return zArr;
    }

    public static int a(boolean[] zArr, int i2, int i3) {
        int i4 = 0;
        for (int i5 = i2; i5 < i2 + i3; i5++) {
            i4 <<= 1;
            if (zArr[i5]) {
                i4 |= 1;
            }
        }
        return i4;
    }

    public static byte a(boolean[] zArr, int i2) {
        int a2;
        int length = zArr.length - i2;
        if (length >= 8) {
            a2 = a(zArr, i2, 8);
        } else {
            a2 = a(zArr, i2, length) << (8 - length);
        }
        return (byte) a2;
    }
}
