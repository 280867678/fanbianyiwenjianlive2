package com.google.zxing.aztec.decoder;

import android.support.p001v4.graphics.PaintCompat;
import com.amazonaws.services.p010s3.model.InstructionFileId;
import com.google.zxing.FormatException;
import com.google.zxing.common.reedsolomon.ReedSolomonException;
import com.slzhibo.library.utils.ConstantUtils;
import com.tencent.qcloud.core.util.IOUtils;
import java.util.Arrays;
import p067e.p103c.p104a.p113k.EncryptManager;
import p067e.p119e.p120a.p121a.p123d.p124c.AbstractC4277b;
import p067e.p119e.p120a.p121a.p123d.p124c.C4294k;
import p067e.p170j.p222b.p223n.AztecDetectorResult;
import p067e.p170j.p222b.p226o.BitMatrix;
import p067e.p170j.p222b.p226o.DecoderResult;
import p067e.p170j.p222b.p226o.p228m.GenericGF;
import p067e.p170j.p222b.p226o.p228m.ReedSolomonDecoder;
import p067e.slzhibo.library.ui.view.widget.matisse.internal.utils.PhotoMetadataUtils;
import p067e.p471v.p472g.ReflectionUtils;

/* loaded from: classes.dex */
public final class Decoder {

    /* renamed from: b */
    public static final String[] f3829b = {"CTRL_PS", ConstantUtils.PLACEHOLDER_STR_ONE, "A", "B", "C", "D", "E", "F", "G", "H", "I", "J", "K", "L", "M", "N", "O", "P", "Q", "R", "S", "T", "U", "V", "W", "X", "Y", "Z", "CTRL_LL", "CTRL_ML", "CTRL_DL", "CTRL_BS"};

    /* renamed from: c */
    public static final String[] f3830c = {"CTRL_PS", ConstantUtils.PLACEHOLDER_STR_ONE, "a", AbstractC4277b.f13091n, "c", PhotoMetadataUtils.f19744a, "e", "f", ReflectionUtils.f20447a, "h", "i", "j", C4294k.f13136d, "l", PaintCompat.EM_STRING, "n", "o", "p", EncryptManager.f13051a, "r", "s", "t", "u", "v", "w", "x", "y", "z", "CTRL_US", "CTRL_ML", "CTRL_DL", "CTRL_BS"};

    /* renamed from: d */
    public static final String[] f3831d = {"CTRL_PS", ConstantUtils.PLACEHOLDER_STR_ONE, "\u0001", "\u0002", "\u0003", "\u0004", "\u0005", "\u0006", "\u0007", "\b", "\t", IOUtils.LINE_SEPARATOR_UNIX, "\u000b", "\f", "\r", "\u001b", "\u001c", "\u001d", "\u001e", "\u001f", "@", "\\", "^", "_", "`", "|", "~", "\u007f", "CTRL_LL", "CTRL_UL", "CTRL_PL", "CTRL_BS"};

    /* renamed from: e */
    public static final String[] f3832e = {"", "\r", "\r\n", ". ", ", ", ": ", "!", "\"", "#", "$", "%", "&", "'", "(", ")", "*", "+", ",", "-", InstructionFileId.DOT, "/", ":", ";", "<", "=", ">", "?", "[", "]", "{", "}", "CTRL_UL"};

    /* renamed from: f */
    public static final String[] f3833f = {"CTRL_PS", ConstantUtils.PLACEHOLDER_STR_ONE, "0", "1", "2", "3", "4", "5", "6", "7", "8", "9", ",", InstructionFileId.DOT, "CTRL_UL", "CTRL_US"};

    /* renamed from: a */
    public AztecDetectorResult f3834a;

    /* loaded from: classes.dex */
    public enum Table {
        UPPER,
        LOWER,
        MIXED,
        DIGIT,
        PUNCT,
        BINARY
    }

    /* renamed from: com.google.zxing.aztec.decoder.Decoder$a */
    /* loaded from: classes.dex */
    public static /* synthetic */ class C1610a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f3835a = new int[Table.values().length];

        static {
            try {
                f3835a[Table.UPPER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f3835a[Table.LOWER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f3835a[Table.MIXED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f3835a[Table.PUNCT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f3835a[Table.DIGIT.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    /* renamed from: a */
    public static int m18854a(int i, boolean z) {
        return ((z ? 88 : 112) + (i << 4)) * i;
    }

    /* renamed from: b */
    public static byte[] m18847b(boolean[] zArr) {
        byte[] bArr = new byte[(zArr.length + 7) / 8];
        for (int i = 0; i < bArr.length; i++) {
            bArr[i] = m18849a(zArr, i << 3);
        }
        return bArr;
    }

    /* renamed from: c */
    public static String m18846c(boolean[] zArr) {
        int length = zArr.length;
        Table table = Table.UPPER;
        StringBuilder sb = new StringBuilder(20);
        Table table2 = table;
        Table table3 = table2;
        int i = 0;
        while (i < length) {
            if (table2 == Table.BINARY) {
                if (length - i < 5) {
                    break;
                }
                int a = m18848a(zArr, i, 5);
                int i2 = i + 5;
                if (a == 0) {
                    if (length - i2 < 11) {
                        break;
                    }
                    a = m18848a(zArr, i2, 11) + 31;
                    i2 += 11;
                }
                int i3 = 0;
                while (true) {
                    if (i3 >= a) {
                        i = i2;
                        break;
                    } else if (length - i2 < 8) {
                        i = length;
                        break;
                    } else {
                        sb.append((char) m18848a(zArr, i2, 8));
                        i2 += 8;
                        i3++;
                    }
                }
                table2 = table3;
            } else {
                int i4 = table2 == Table.DIGIT ? 4 : 5;
                if (length - i < i4) {
                    break;
                }
                int a2 = m18848a(zArr, i, i4);
                i += i4;
                String a3 = m18853a(table2, a2);
                if (a3.startsWith("CTRL_")) {
                    table3 = m18855a(a3.charAt(5));
                    if (a3.charAt(6) != 'L') {
                        table3 = table2;
                        table2 = table3;
                    }
                } else {
                    sb.append(a3);
                }
                table2 = table3;
            }
        }
        return sb.toString();
    }

    /* renamed from: a */
    public DecoderResult m18852a(AztecDetectorResult aVar) throws FormatException {
        this.f3834a = aVar;
        boolean[] a = m18850a(m18851a(aVar.m5791a()));
        DecoderResult dVar = new DecoderResult(m18847b(a), m18846c(a), null, null);
        dVar.m5803a(a.length);
        return dVar;
    }

    /* renamed from: a */
    public static Table m18855a(char c) {
        if (c == 'B') {
            return Table.BINARY;
        }
        if (c == 'D') {
            return Table.DIGIT;
        }
        if (c == 'P') {
            return Table.PUNCT;
        }
        if (c == 'L') {
            return Table.LOWER;
        }
        if (c != 'M') {
            return Table.UPPER;
        }
        return Table.MIXED;
    }

    /* renamed from: a */
    public static String m18853a(Table table, int i) {
        int i2 = C1610a.f3835a[table.ordinal()];
        if (i2 == 1) {
            return f3829b[i];
        }
        if (i2 == 2) {
            return f3830c[i];
        }
        if (i2 == 3) {
            return f3831d[i];
        }
        if (i2 == 4) {
            return f3832e[i];
        }
        if (i2 == 5) {
            return f3833f[i];
        }
        throw new IllegalStateException("Bad table");
    }

    /* renamed from: a */
    public final boolean[] m18850a(boolean[] zArr) throws FormatException {
        GenericGF aVar;
        int i = 8;
        if (this.f3834a.m5901d() <= 2) {
            i = 6;
            aVar = GenericGF.f16715j;
        } else if (this.f3834a.m5901d() <= 8) {
            aVar = GenericGF.f16719n;
        } else if (this.f3834a.m5901d() <= 22) {
            i = 10;
            aVar = GenericGF.f16714i;
        } else {
            i = 12;
            aVar = GenericGF.f16713h;
        }
        int c = this.f3834a.m5902c();
        int length = zArr.length / i;
        if (length >= c) {
            int length2 = zArr.length % i;
            int[] iArr = new int[length];
            int i2 = 0;
            while (i2 < length) {
                iArr[i2] = m18848a(zArr, length2, i);
                i2++;
                length2 += i;
            }
            try {
                new ReedSolomonDecoder(aVar).m5739a(iArr, length - c);
                int i3 = (1 << i) - 1;
                int i4 = 0;
                for (int i5 = 0; i5 < c; i5++) {
                    int i6 = iArr[i5];
                    if (i6 == 0 || i6 == i3) {
                        throw FormatException.getFormatInstance();
                    }
                    if (i6 == 1 || i6 == i3 - 1) {
                        i4++;
                    }
                }
                boolean[] zArr2 = new boolean[(c * i) - i4];
                int i7 = 0;
                for (int i8 = 0; i8 < c; i8++) {
                    int i9 = iArr[i8];
                    if (i9 == 1 || i9 == i3 - 1) {
                        Arrays.fill(zArr2, i7, (i7 + i) - 1, i9 > 1);
                        i7 += i - 1;
                    } else {
                        for (int i10 = i - 1; i10 >= 0; i10--) {
                            i7++;
                            zArr2[i7] = ((1 << i10) & i9) != 0;
                        }
                    }
                }
                return zArr2;
            } catch (ReedSolomonException e) {
                throw FormatException.getFormatInstance(e);
            }
        } else {
            throw FormatException.getFormatInstance();
        }
    }

    /* renamed from: a */
    public final boolean[] m18851a(BitMatrix bVar) {
        boolean e = this.f3834a.m5900e();
        int d = this.f3834a.m5901d();
        int i = (e ? 11 : 14) + (d << 2);
        int[] iArr = new int[i];
        boolean[] zArr = new boolean[m18854a(d, e)];
        int i2 = 2;
        if (e) {
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = i3;
            }
        } else {
            int i4 = i / 2;
            int i5 = ((i + 1) + (((i4 - 1) / 15) * 2)) / 2;
            for (int i6 = 0; i6 < i4; i6++) {
                int i7 = (i6 / 15) + i6;
                iArr[(i4 - i6) - 1] = (i5 - i7) - 1;
                iArr[i4 + i6] = i7 + i5 + 1;
            }
        }
        int i8 = 0;
        int i9 = 0;
        while (i8 < d) {
            int i10 = ((d - i8) << i2) + (e ? 9 : 12);
            int i11 = i8 << 1;
            int i12 = (i - 1) - i11;
            int i13 = 0;
            while (i13 < i10) {
                int i14 = i13 << 1;
                int i15 = 0;
                while (i15 < i2) {
                    int i16 = i11 + i15;
                    int i17 = i11 + i13;
                    zArr[i9 + i14 + i15] = bVar.m5816b(iArr[i16], iArr[i17]);
                    int i18 = i12 - i15;
                    zArr[(i10 * 2) + i9 + i14 + i15] = bVar.m5816b(iArr[i17], iArr[i18]);
                    int i19 = i12 - i13;
                    zArr[(i10 * 4) + i9 + i14 + i15] = bVar.m5816b(iArr[i18], iArr[i19]);
                    zArr[(i10 * 6) + i9 + i14 + i15] = bVar.m5816b(iArr[i19], iArr[i16]);
                    i15++;
                    d = d;
                    e = e;
                    i2 = 2;
                }
                i13++;
                i2 = 2;
            }
            i9 += i10 << 3;
            i8++;
            i2 = 2;
        }
        return zArr;
    }

    /* renamed from: a */
    public static int m18848a(boolean[] zArr, int i, int i2) {
        int i3 = 0;
        for (int i4 = i; i4 < i + i2; i4++) {
            i3 <<= 1;
            if (zArr[i4]) {
                i3 |= 1;
            }
        }
        return i3;
    }

    /* renamed from: a */
    public static byte m18849a(boolean[] zArr, int i) {
        int a;
        int length = zArr.length - i;
        if (length >= 8) {
            a = m18848a(zArr, i, 8);
        } else {
            a = m18848a(zArr, i, length) << (8 - length);
        }
        return (byte) a;
    }
}
