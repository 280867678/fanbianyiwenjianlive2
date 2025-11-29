package p067e.p170j.p222b.p244u.p247e;

import com.flurry.android.Constants;
import com.google.zxing.EncodeHintType;
import com.google.zxing.WriterException;
import com.google.zxing.common.CharacterSetECI;
import com.google.zxing.qrcode.decoder.ErrorCorrectionLevel;
import com.google.zxing.qrcode.decoder.Mode;
import com.tencent.smtt.sdk.TbsListener;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Map;
import p067e.p170j.p222b.p226o.BitArray;
import p067e.p170j.p222b.p226o.p228m.GenericGF;
import p067e.p170j.p222b.p226o.p228m.ReedSolomonEncoder;
import p067e.p170j.p222b.p244u.p245c.C4690g;

/* compiled from: Encoder.java */
/* renamed from: e.j.b.u.e.c */
/* loaded from: classes.dex */
public final class C4695c {

    /* renamed from: a */
    public static final int[] f17022a = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 36, -1, -1, -1, 37, 38, -1, -1, -1, -1, 39, 40, -1, 41, 42, 43, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 44, -1, -1, -1, -1, -1, -1, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, -1, -1, -1, -1, -1};

    /* compiled from: Encoder.java */
    /* renamed from: e.j.b.u.e.c$a */
    /* loaded from: classes.dex */
    public static /* synthetic */ class C4696a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f17023a = new int[Mode.values().length];

        static {
            try {
                f17023a[Mode.NUMERIC.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f17023a[Mode.ALPHANUMERIC.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f17023a[Mode.BYTE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f17023a[Mode.KANJI.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* renamed from: a */
    public static int m5182a(ByteMatrix bVar) {
        return MaskUtil.m5171a(bVar) + MaskUtil.m5167b(bVar) + MaskUtil.m5166c(bVar) + MaskUtil.m5165d(bVar);
    }

    /* renamed from: b */
    public static void m5173b(CharSequence charSequence, BitArray aVar) {
        int length = charSequence.length();
        int i = 0;
        while (i < length) {
            int charAt = charSequence.charAt(i) - '0';
            int i2 = i + 2;
            if (i2 < length) {
                aVar.m5839a((charAt * 100) + ((charSequence.charAt(i + 1) - '0') * 10) + (charSequence.charAt(i2) - '0'), 10);
                i += 3;
            } else {
                i++;
                if (i < length) {
                    aVar.m5839a((charAt * 10) + (charSequence.charAt(i) - '0'), 7);
                    i = i2;
                } else {
                    aVar.m5839a(charAt, 4);
                }
            }
        }
    }

    /* renamed from: a */
    public static QRCode m5179a(String str, ErrorCorrectionLevel errorCorrectionLevel, Map<EncodeHintType, ?> map) throws WriterException {
        C4690g gVar;
        CharacterSetECI characterSetECIByName;
        boolean z = true;
        boolean z2 = map != null && map.containsKey(EncodeHintType.CHARACTER_SET);
        String obj = z2 ? map.get(EncodeHintType.CHARACTER_SET).toString() : "ISO-8859-1";
        Mode a = m5175a(str, obj);
        BitArray aVar = new BitArray();
        if (a == Mode.BYTE && z2 && (characterSetECIByName = CharacterSetECI.getCharacterSetECIByName(obj)) != null) {
            m5188a(characterSetECIByName, aVar);
        }
        if (map == null || !map.containsKey(EncodeHintType.GS1_FORMAT)) {
            z = false;
        }
        if (z && Boolean.valueOf(map.get(EncodeHintType.GS1_FORMAT).toString()).booleanValue()) {
            m5186a(Mode.FNC1_FIRST_POSITION, aVar);
        }
        m5186a(a, aVar);
        BitArray aVar2 = new BitArray();
        m5178a(str, a, aVar2, obj);
        if (map == null || !map.containsKey(EncodeHintType.QR_VERSION)) {
            gVar = m5187a(errorCorrectionLevel, a, aVar, aVar2);
        } else {
            gVar = C4690g.m5237c(Integer.parseInt(map.get(EncodeHintType.QR_VERSION).toString()));
            if (!m5190a(m5185a(a, aVar, aVar2, gVar), gVar, errorCorrectionLevel)) {
                throw new WriterException("Data too big for requested version");
            }
        }
        BitArray aVar3 = new BitArray();
        aVar3.m5836a(aVar);
        m5189a(a == Mode.BYTE ? aVar2.m5828d() : str.length(), gVar, a, aVar3);
        aVar3.m5836a(aVar2);
        C4690g.C4692b a2 = gVar.m5241a(errorCorrectionLevel);
        int d = gVar.m5236d() - a2.m5228d();
        m5191a(d, aVar3);
        BitArray a3 = m5184a(aVar3, gVar.m5236d(), d, a2.m5229c());
        QRCode fVar = new QRCode();
        fVar.m5143a(errorCorrectionLevel);
        fVar.m5142a(a);
        fVar.m5141a(gVar);
        int c = gVar.m5238c();
        ByteMatrix bVar = new ByteMatrix(c, c);
        int a4 = m5183a(a3, errorCorrectionLevel, gVar, bVar);
        fVar.m5144a(a4);
        MatrixUtil.m5158a(a3, errorCorrectionLevel, gVar, a4, bVar);
        fVar.m5140a(bVar);
        return fVar;
    }

    /* renamed from: a */
    public static C4690g m5187a(ErrorCorrectionLevel errorCorrectionLevel, Mode mode, BitArray aVar, BitArray aVar2) throws WriterException {
        return m5192a(m5185a(mode, aVar, aVar2, m5192a(m5185a(mode, aVar, aVar2, C4690g.m5237c(1)), errorCorrectionLevel)), errorCorrectionLevel);
    }

    /* renamed from: a */
    public static int m5185a(Mode mode, BitArray aVar, BitArray aVar2, C4690g gVar) {
        return aVar.m5830c() + mode.getCharacterCountBits(gVar) + aVar2.m5830c();
    }

    /* renamed from: a */
    public static int m5194a(int i) {
        int[] iArr = f17022a;
        if (i < iArr.length) {
            return iArr[i];
        }
        return -1;
    }

    /* renamed from: a */
    public static Mode m5175a(String str, String str2) {
        if ("Shift_JIS".equals(str2) && m5180a(str)) {
            return Mode.KANJI;
        }
        boolean z = false;
        boolean z2 = false;
        for (int i = 0; i < str.length(); i++) {
            char charAt = str.charAt(i);
            if (charAt >= '0' && charAt <= '9') {
                z2 = true;
            } else if (m5194a(charAt) == -1) {
                return Mode.BYTE;
            } else {
                z = true;
            }
        }
        if (z) {
            return Mode.ALPHANUMERIC;
        }
        if (z2) {
            return Mode.NUMERIC;
        }
        return Mode.BYTE;
    }

    /* renamed from: a */
    public static boolean m5180a(String str) {
        try {
            byte[] bytes = str.getBytes("Shift_JIS");
            int length = bytes.length;
            if (length % 2 != 0) {
                return false;
            }
            for (int i = 0; i < length; i += 2) {
                int i2 = bytes[i] & Constants.UNKNOWN;
                if ((i2 < 129 || i2 > 159) && (i2 < 224 || i2 > 235)) {
                    return false;
                }
            }
            return true;
        } catch (UnsupportedEncodingException unused) {
            return false;
        }
    }

    /* renamed from: a */
    public static int m5183a(BitArray aVar, ErrorCorrectionLevel errorCorrectionLevel, C4690g gVar, ByteMatrix bVar) throws WriterException {
        int i = Integer.MAX_VALUE;
        int i2 = -1;
        for (int i3 = 0; i3 < 8; i3++) {
            MatrixUtil.m5158a(aVar, errorCorrectionLevel, gVar, i3, bVar);
            int a = m5182a(bVar);
            if (a < i) {
                i2 = i3;
                i = a;
            }
        }
        return i2;
    }

    /* renamed from: a */
    public static C4690g m5192a(int i, ErrorCorrectionLevel errorCorrectionLevel) throws WriterException {
        for (int i2 = 1; i2 <= 40; i2++) {
            C4690g c = C4690g.m5237c(i2);
            if (m5190a(i, c, errorCorrectionLevel)) {
                return c;
            }
        }
        throw new WriterException("Data too big");
    }

    /* renamed from: a */
    public static boolean m5190a(int i, C4690g gVar, ErrorCorrectionLevel errorCorrectionLevel) {
        return gVar.m5236d() - gVar.m5241a(errorCorrectionLevel).m5228d() >= (i + 7) / 8;
    }

    /* renamed from: a */
    public static void m5191a(int i, BitArray aVar) throws WriterException {
        int i2 = i << 3;
        if (aVar.m5830c() <= i2) {
            for (int i3 = 0; i3 < 4 && aVar.m5830c() < i2; i3++) {
                aVar.m5835a(false);
            }
            int c = aVar.m5830c() & 7;
            if (c > 0) {
                while (c < 8) {
                    aVar.m5835a(false);
                    c++;
                }
            }
            int d = i - aVar.m5828d();
            for (int i4 = 0; i4 < d; i4++) {
                aVar.m5839a((i4 & 1) == 0 ? TbsListener.ErrorCode.TPATCH_INSTALL_SUCCESS : 17, 8);
            }
            if (aVar.m5830c() != i2) {
                throw new WriterException("Bits size does not equal capacity");
            }
            return;
        }
        throw new WriterException("data bits cannot fit in the QR Code" + aVar.m5830c() + " > " + i2);
    }

    /* renamed from: a */
    public static void m5193a(int i, int i2, int i3, int i4, int[] iArr, int[] iArr2) throws WriterException {
        if (i4 < i3) {
            int i5 = i % i3;
            int i6 = i3 - i5;
            int i7 = i / i3;
            int i8 = i7 + 1;
            int i9 = i2 / i3;
            int i10 = i9 + 1;
            int i11 = i7 - i9;
            int i12 = i8 - i10;
            if (i11 != i12) {
                throw new WriterException("EC bytes mismatch");
            } else if (i3 != i6 + i5) {
                throw new WriterException("RS blocks mismatch");
            } else if (i != ((i9 + i11) * i6) + ((i10 + i12) * i5)) {
                throw new WriterException("Total bytes mismatch");
            } else if (i4 < i6) {
                iArr[0] = i9;
                iArr2[0] = i11;
            } else {
                iArr[0] = i10;
                iArr2[0] = i12;
            }
        } else {
            throw new WriterException("Block ID too large");
        }
    }

    /* renamed from: a */
    public static BitArray m5184a(BitArray aVar, int i, int i2, int i3) throws WriterException {
        if (aVar.m5828d() == i2) {
            ArrayList<BlockPair> arrayList = new ArrayList(i3);
            int i4 = 0;
            int i5 = 0;
            int i6 = 0;
            for (int i7 = 0; i7 < i3; i7++) {
                int[] iArr = new int[1];
                int[] iArr2 = new int[1];
                m5193a(i, i2, i3, i7, iArr, iArr2);
                int i8 = iArr[0];
                byte[] bArr = new byte[i8];
                aVar.m5837a(i4 << 3, bArr, 0, i8);
                byte[] a = m5174a(bArr, iArr2[0]);
                arrayList.add(new BlockPair(bArr, a));
                i5 = Math.max(i5, i8);
                i6 = Math.max(i6, a.length);
                i4 += iArr[0];
            }
            if (i2 == i4) {
                BitArray aVar2 = new BitArray();
                for (int i9 = 0; i9 < i5; i9++) {
                    for (BlockPair aVar3 : arrayList) {
                        byte[] a2 = aVar3.m5203a();
                        if (i9 < a2.length) {
                            aVar2.m5839a(a2[i9], 8);
                        }
                    }
                }
                for (int i10 = 0; i10 < i6; i10++) {
                    for (BlockPair aVar4 : arrayList) {
                        byte[] b = aVar4.m5202b();
                        if (i10 < b.length) {
                            aVar2.m5839a(b[i10], 8);
                        }
                    }
                }
                if (i == aVar2.m5828d()) {
                    return aVar2;
                }
                throw new WriterException("Interleaving error: " + i + " and " + aVar2.m5828d() + " differ.");
            }
            throw new WriterException("Data bytes does not match offset");
        }
        throw new WriterException("Number of bits and data bytes does not match");
    }

    /* renamed from: a */
    public static byte[] m5174a(byte[] bArr, int i) {
        int length = bArr.length;
        int[] iArr = new int[length + i];
        for (int i2 = 0; i2 < length; i2++) {
            iArr[i2] = bArr[i2] & Constants.UNKNOWN;
        }
        new ReedSolomonEncoder(GenericGF.f16717l).m5737a(iArr, i);
        byte[] bArr2 = new byte[i];
        for (int i3 = 0; i3 < i; i3++) {
            bArr2[i3] = (byte) iArr[length + i3];
        }
        return bArr2;
    }

    /* renamed from: a */
    public static void m5186a(Mode mode, BitArray aVar) {
        aVar.m5839a(mode.getBits(), 4);
    }

    /* renamed from: a */
    public static void m5189a(int i, C4690g gVar, Mode mode, BitArray aVar) throws WriterException {
        int characterCountBits = mode.getCharacterCountBits(gVar);
        int i2 = 1 << characterCountBits;
        if (i < i2) {
            aVar.m5839a(i, characterCountBits);
            return;
        }
        throw new WriterException(i + " is bigger than " + (i2 - 1));
    }

    /* renamed from: a */
    public static void m5178a(String str, Mode mode, BitArray aVar, String str2) throws WriterException {
        int i = C4696a.f17023a[mode.ordinal()];
        if (i == 1) {
            m5173b(str, aVar);
        } else if (i == 2) {
            m5181a((CharSequence) str, aVar);
        } else if (i == 3) {
            m5176a(str, aVar, str2);
        } else if (i == 4) {
            m5177a(str, aVar);
        } else {
            throw new WriterException("Invalid mode: ".concat(String.valueOf(mode)));
        }
    }

    /* renamed from: a */
    public static void m5181a(CharSequence charSequence, BitArray aVar) throws WriterException {
        int length = charSequence.length();
        int i = 0;
        while (i < length) {
            int a = m5194a(charSequence.charAt(i));
            if (a != -1) {
                int i2 = i + 1;
                if (i2 < length) {
                    int a2 = m5194a(charSequence.charAt(i2));
                    if (a2 != -1) {
                        aVar.m5839a((a * 45) + a2, 11);
                        i += 2;
                    } else {
                        throw new WriterException();
                    }
                } else {
                    aVar.m5839a(a, 6);
                    i = i2;
                }
            } else {
                throw new WriterException();
            }
        }
    }

    /* renamed from: a */
    public static void m5176a(String str, BitArray aVar, String str2) throws WriterException {
        try {
            for (byte b : str.getBytes(str2)) {
                aVar.m5839a(b, 8);
            }
        } catch (UnsupportedEncodingException e) {
            throw new WriterException(e);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0035 A[LOOP:0: B:4:0x0008->B:17:0x0035, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0044 A[SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void m5177a(java.lang.String r6, p067e.p170j.p222b.p226o.BitArray r7) throws com.google.zxing.WriterException {
        /*
            java.lang.String r0 = "Shift_JIS"
            byte[] r6 = r6.getBytes(r0)     // Catch: UnsupportedEncodingException -> 0x004d
            int r0 = r6.length
            r1 = 0
        L_0x0008:
            if (r1 >= r0) goto L_0x004c
            r2 = r6[r1]
            r2 = r2 & 255(0xff, float:3.57E-43)
            int r3 = r1 + 1
            r3 = r6[r3]
            r3 = r3 & 255(0xff, float:3.57E-43)
            int r2 = r2 << 8
            r2 = r2 | r3
            r3 = 33088(0x8140, float:4.6366E-41)
            r4 = -1
            if (r2 < r3) goto L_0x0024
            r5 = 40956(0x9ffc, float:5.7392E-41)
            if (r2 > r5) goto L_0x0024
        L_0x0022:
            int r2 = r2 - r3
            goto L_0x0033
        L_0x0024:
            r3 = 57408(0xe040, float:8.0446E-41)
            if (r2 < r3) goto L_0x0032
            r3 = 60351(0xebbf, float:8.457E-41)
            if (r2 > r3) goto L_0x0032
            r3 = 49472(0xc140, float:6.9325E-41)
            goto L_0x0022
        L_0x0032:
            r2 = -1
        L_0x0033:
            if (r2 == r4) goto L_0x0044
            int r3 = r2 >> 8
            int r3 = r3 * 192
            r2 = r2 & 255(0xff, float:3.57E-43)
            int r3 = r3 + r2
            r2 = 13
            r7.m5839a(r3, r2)
            int r1 = r1 + 2
            goto L_0x0008
        L_0x0044:
            com.google.zxing.WriterException r6 = new com.google.zxing.WriterException
            java.lang.String r7 = "Invalid byte sequence"
            r6.<init>(r7)
            throw r6
        L_0x004c:
            return
        L_0x004d:
            r6 = move-exception
            com.google.zxing.WriterException r7 = new com.google.zxing.WriterException
            r7.<init>(r6)
            goto L_0x0055
        L_0x0054:
            throw r7
        L_0x0055:
            goto L_0x0054
        */
        throw new UnsupportedOperationException("Method not decompiled: p067e.p170j.p222b.p244u.p247e.C4695c.m5177a(java.lang.String, e.j.b.o.a):void");
    }

    /* renamed from: a */
    public static void m5188a(CharacterSetECI characterSetECI, BitArray aVar) {
        aVar.m5839a(Mode.ECI.getBits(), 4);
        aVar.m5839a(characterSetECI.getValue(), 8);
    }
}
