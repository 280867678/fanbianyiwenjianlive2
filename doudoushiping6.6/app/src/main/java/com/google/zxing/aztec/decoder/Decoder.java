package com.google.zxing.aztec.decoder;

import android.support.p014f.C0460a;
import com.alipay.sdk.p086g.C2773a;
import com.alipay.sdk.util.C2794j;
import com.google.zxing.FormatException;
import com.google.zxing.aztec.C7005a;
import com.google.zxing.common.C7061b;
import com.google.zxing.common.C7063d;
import com.google.zxing.common.reedsolomon.C7071a;
import com.google.zxing.common.reedsolomon.C7073c;
import com.google.zxing.common.reedsolomon.ReedSolomonException;
import com.one.cucumber.constants.AbstractC8888a;
import com.one.cucumber.constants.C8899c;
import com.tencent.rtmp.sharp.jni.QLog;
import com.tomatolive.library.utils.ConstantUtils;
import com.umeng.commonsdk.proguard.C16041ao;
import com.xiaomi.mipush.sdk.C16737c;
import io.fabric.sdk.android.services.p462b.AbstractC17582d;
import java.util.Arrays;
import org.fourthline.cling.support.messagebox.parser.MessageElement;
import org.slf4j.Marker;

/* loaded from: classes4.dex */
public final class Decoder {

    /* renamed from: a */
    private static final String[] f23079a = {"CTRL_PS", ConstantUtils.PLACEHOLDER_STR_ONE, C0460a.f1905ek, "B", "C", QLog.TAG_REPORTLEVEL_DEVELOPER, "E", "F", "G", "H", "I", "J", "K", "L", "M", "N", "O", "P", "Q", "R", C0460a.f1900ef, C0460a.f1912er, "U", C0460a.f1906el, "W", "X", "Y", "Z", "CTRL_LL", "CTRL_ML", "CTRL_DL", "CTRL_BS"};

    /* renamed from: b */
    private static final String[] f23080b = {"CTRL_PS", ConstantUtils.PLACEHOLDER_STR_ONE, "a", "b", C8899c.C8901b.f28958c, "d", C8899c.C8901b.f28960e, C8899c.C8901b.f28961f, C8899c.C8901b.f28962g, "h", "i", "j", "k", "l", MessageElement.XPATH_PREFIX, "n", "o", "p", "q", "r", C16041ao.f49863ap, "t", "u", "v", "w", "x", "y", "z", "CTRL_US", "CTRL_ML", "CTRL_DL", "CTRL_BS"};

    /* renamed from: c */
    private static final String[] f23081c = {"CTRL_PS", ConstantUtils.PLACEHOLDER_STR_ONE, "\u0001", "\u0002", "\u0003", "\u0004", "\u0005", "\u0006", "\u0007", "\b", "\t", "\n", "\u000b", "\f", "\r", "\u001b", "\u001c", "\u001d", "\u001e", "\u001f", "@", "\\", "^", AbstractC17582d.f55805a, "`", "|", C16737c.f52580J, "\u007f", "CTRL_LL", "CTRL_UL", "CTRL_PL", "CTRL_BS"};

    /* renamed from: d */
    private static final String[] f23082d = {"", "\r", "\r\n", ". ", ", ", ": ", "!", "\"", "#", "$", "%", C2773a.f5664b, "'", "(", ")", "*", Marker.ANY_NON_NULL_MARKER, C16737c.f52602r, C16737c.f52603s, ".", "/", C16737c.f52579I, C2794j.f5764b, "<", "=", ">", "?", "[", "]", "{", C2794j.f5766d, "CTRL_UL"};

    /* renamed from: e */
    private static final String[] f23083e = {"CTRL_PS", ConstantUtils.PLACEHOLDER_STR_ONE, "0", "1", "2", "3", "4", "5", AbstractC8888a.f28876f, "7", AbstractC8888a.f28878h, AbstractC8888a.f28879i, C16737c.f52602r, ".", "CTRL_UL", "CTRL_US"};

    /* renamed from: f */
    private C7005a f23084f;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes4.dex */
    public enum Table {
        UPPER,
        LOWER,
        MIXED,
        DIGIT,
        PUNCT,
        BINARY
    }

    /* renamed from: a */
    private static int m47013a(int i, boolean z) {
        return ((z ? 88 : 112) + (i << 4)) * i;
    }

    /* renamed from: a */
    public C7063d m47012a(C7005a aVar) throws FormatException {
        this.f23084f = aVar;
        boolean[] d = m47004d(m47010a(aVar.m46753d()));
        C7063d dVar = new C7063d(m47006b(d), m47005c(d), null, null);
        dVar.m46767a(d.length);
        return dVar;
    }

    /* renamed from: a */
    public static String m47009a(boolean[] zArr) {
        return m47005c(zArr);
    }

    /* renamed from: c */
    private static String m47005c(boolean[] zArr) {
        int length = zArr.length;
        Table table = Table.UPPER;
        Table table2 = Table.UPPER;
        StringBuilder sb = new StringBuilder(20);
        Table table3 = table;
        int i = 0;
        while (i < length) {
            if (table2 == Table.BINARY) {
                if (length - i < 5) {
                    break;
                }
                int a = m47007a(zArr, i, 5);
                int i2 = i + 5;
                if (a == 0) {
                    if (length - i2 < 11) {
                        break;
                    }
                    a = m47007a(zArr, i2, 11) + 31;
                    i2 += 11;
                }
                int i3 = i2;
                int i4 = 0;
                while (true) {
                    if (i4 >= a) {
                        i = i3;
                        break;
                    } else if (length - i3 < 8) {
                        i = length;
                        break;
                    } else {
                        sb.append((char) m47007a(zArr, i3, 8));
                        i3 += 8;
                        i4++;
                    }
                }
                table2 = table3;
            } else {
                int i5 = table2 == Table.DIGIT ? 4 : 5;
                if (length - i < i5) {
                    break;
                }
                int a2 = m47007a(zArr, i, i5);
                i += i5;
                String a3 = m47011a(table2, a2);
                if (a3.startsWith("CTRL_")) {
                    table3 = m47014a(a3.charAt(5));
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
    private static Table m47014a(char c) {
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

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.zxing.aztec.decoder.Decoder$1 */
    /* loaded from: classes4.dex */
    public static /* synthetic */ class C70181 {

        /* renamed from: a */
        static final /* synthetic */ int[] f23085a = new int[Table.values().length];

        static {
            try {
                f23085a[Table.UPPER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f23085a[Table.LOWER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f23085a[Table.MIXED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f23085a[Table.PUNCT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f23085a[Table.DIGIT.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    /* renamed from: a */
    private static String m47011a(Table table, int i) {
        int i2 = C70181.f23085a[table.ordinal()];
        if (i2 == 1) {
            return f23079a[i];
        }
        if (i2 == 2) {
            return f23080b[i];
        }
        if (i2 == 3) {
            return f23081c[i];
        }
        if (i2 == 4) {
            return f23082d[i];
        }
        if (i2 == 5) {
            return f23083e[i];
        }
        throw new IllegalStateException("Bad table");
    }

    /* renamed from: d */
    private boolean[] m47004d(boolean[] zArr) throws FormatException {
        C7071a aVar;
        int i = 8;
        if (this.f23084f.m47083a() <= 2) {
            i = 6;
            aVar = C7071a.f23271c;
        } else if (this.f23084f.m47083a() <= 8) {
            aVar = C7071a.f23275g;
        } else if (this.f23084f.m47083a() <= 22) {
            i = 10;
            aVar = C7071a.f23270b;
        } else {
            i = 12;
            aVar = C7071a.f23269a;
        }
        int b = this.f23084f.m47082b();
        int length = zArr.length / i;
        if (length >= b) {
            int length2 = zArr.length % i;
            int[] iArr = new int[length];
            int i2 = 0;
            while (i2 < length) {
                iArr[i2] = m47007a(zArr, length2, i);
                i2++;
                length2 += i;
            }
            try {
                new C7073c(aVar).m46706a(iArr, length - b);
                int i3 = (1 << i) - 1;
                int i4 = 0;
                for (int i5 = 0; i5 < b; i5++) {
                    int i6 = iArr[i5];
                    if (i6 == 0 || i6 == i3) {
                        throw FormatException.getFormatInstance();
                    }
                    if (i6 == 1 || i6 == i3 - 1) {
                        i4++;
                    }
                }
                boolean[] zArr2 = new boolean[(b * i) - i4];
                int i7 = 0;
                for (int i8 = 0; i8 < b; i8++) {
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
    private boolean[] m47010a(C7061b bVar) {
        boolean c = this.f23084f.m47081c();
        int a = this.f23084f.m47083a();
        int i = (c ? 11 : 14) + (a << 2);
        int[] iArr = new int[i];
        boolean[] zArr = new boolean[m47013a(a, c)];
        int i2 = 2;
        if (c) {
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
        while (i8 < a) {
            int i10 = ((a - i8) << i2) + (c ? 9 : 12);
            int i11 = i8 << 1;
            int i12 = (i - 1) - i11;
            int i13 = 0;
            while (i13 < i10) {
                int i14 = i13 << 1;
                int i15 = 0;
                while (i15 < i2) {
                    int i16 = i11 + i15;
                    int i17 = i11 + i13;
                    zArr[i9 + i14 + i15] = bVar.m46793a(iArr[i16], iArr[i17]);
                    int i18 = i12 - i15;
                    c = c;
                    zArr[(i10 * 2) + i9 + i14 + i15] = bVar.m46793a(iArr[i17], iArr[i18]);
                    int i19 = i12 - i13;
                    a = a;
                    zArr[(i10 * 4) + i9 + i14 + i15] = bVar.m46793a(iArr[i18], iArr[i19]);
                    zArr[(i10 * 6) + i9 + i14 + i15] = bVar.m46793a(iArr[i19], iArr[i16]);
                    i15++;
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
    private static int m47007a(boolean[] zArr, int i, int i2) {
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
    private static byte m47008a(boolean[] zArr, int i) {
        int a;
        int length = zArr.length - i;
        if (length >= 8) {
            a = m47007a(zArr, i, 8);
        } else {
            a = m47007a(zArr, i, length) << (8 - length);
        }
        return (byte) a;
    }

    /* renamed from: b */
    static byte[] m47006b(boolean[] zArr) {
        byte[] bArr = new byte[(zArr.length + 7) / 8];
        for (int i = 0; i < bArr.length; i++) {
            bArr[i] = m47008a(zArr, i << 3);
        }
        return bArr;
    }
}
