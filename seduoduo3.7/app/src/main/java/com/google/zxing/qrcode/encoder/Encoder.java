package com.google.zxing.qrcode.encoder;

import com.google.zxing.EncodeHintType;
import com.google.zxing.WriterException;
import com.google.zxing.common.BitArray;
import com.google.zxing.common.CharacterSetECI;
import com.google.zxing.common.reedsolomon.GenericGF;
import com.google.zxing.common.reedsolomon.ReedSolomonEncoder;
import com.google.zxing.qrcode.decoder.ErrorCorrectionLevel;
import com.google.zxing.qrcode.decoder.Mode;
import com.google.zxing.qrcode.decoder.Version;
import com.tencent.smtt.sdk.TbsListener;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Map;

/* loaded from: classes2.dex */
public final class Encoder {

    /* renamed from: a */
    public static final int[] f28497a = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 36, -1, -1, -1, 37, 38, -1, -1, -1, -1, 39, 40, -1, 41, 42, 43, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 44, -1, -1, -1, -1, -1, -1, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, -1, -1, -1, -1, -1};

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.zxing.qrcode.encoder.Encoder$1 */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class C41821 {

        /* renamed from: a */
        public static final /* synthetic */ int[] f28498a = new int[Mode.values().length];

        static {
            try {
                f28498a[Mode.NUMERIC.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f28498a[Mode.ALPHANUMERIC.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f28498a[Mode.BYTE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f28498a[Mode.KANJI.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* renamed from: a */
    public static int m15033a(ByteMatrix byteMatrix) {
        return MaskUtil.m15022a(byteMatrix) + MaskUtil.m15018b(byteMatrix) + MaskUtil.m15017c(byteMatrix) + MaskUtil.m15016d(byteMatrix);
    }

    /* renamed from: b */
    public static void m15024b(CharSequence charSequence, BitArray bitArray) {
        int length = charSequence.length();
        int i = 0;
        while (i < length) {
            int charAt = charSequence.charAt(i) - '0';
            int i2 = i + 2;
            if (i2 < length) {
                bitArray.m15135a((charAt * 100) + ((charSequence.charAt(i + 1) - '0') * 10) + (charSequence.charAt(i2) - '0'), 10);
                i += 3;
            } else {
                i++;
                if (i < length) {
                    bitArray.m15135a((charAt * 10) + (charSequence.charAt(i) - '0'), 7);
                    i = i2;
                } else {
                    bitArray.m15135a(charAt, 4);
                }
            }
        }
    }

    /* renamed from: a */
    public static QRCode m15028a(String str, ErrorCorrectionLevel errorCorrectionLevel, Map<EncodeHintType, ?> map) throws WriterException {
        CharacterSetECI a;
        String str2 = map == null ? null : (String) map.get(EncodeHintType.CHARACTER_SET);
        if (str2 == null) {
            str2 = "ISO-8859-1";
        }
        Mode a2 = m15026a(str, str2);
        BitArray bitArray = new BitArray();
        if (a2 == Mode.BYTE && !"ISO-8859-1".equals(str2) && (a = CharacterSetECI.m15123a(str2)) != null) {
            m15035a(a, bitArray);
        }
        m15034a(a2, bitArray);
        BitArray bitArray2 = new BitArray();
        m15027a(str, a2, bitArray2, str2);
        Version a3 = m15039a(bitArray.m15137a() + a2.m15071a(m15039a(bitArray.m15137a() + a2.m15071a(Version.m15068a(1)) + bitArray2.m15137a(), errorCorrectionLevel)) + bitArray2.m15137a(), errorCorrectionLevel);
        BitArray bitArray3 = new BitArray();
        bitArray3.m15133a(bitArray);
        m15038a(a2 == Mode.BYTE ? bitArray2.m15129c() : str.length(), a3, a2, bitArray3);
        bitArray3.m15133a(bitArray2);
        Version.ECBlocks a4 = a3.m15067a(errorCorrectionLevel);
        int d = a3.m15064d() - a4.m15057d();
        m15040a(d, bitArray3);
        BitArray a5 = m15037a(bitArray3, a3.m15064d(), d, a4.m15058c());
        QRCode qRCode = new QRCode();
        qRCode.m14994a(errorCorrectionLevel);
        qRCode.m14993a(a2);
        qRCode.m14992a(a3);
        int c = a3.m15065c();
        ByteMatrix byteMatrix = new ByteMatrix(c, c);
        int a6 = m15036a(a5, errorCorrectionLevel, a3, byteMatrix);
        qRCode.m14989b(a6);
        MatrixUtil.m15011a(a5, errorCorrectionLevel, a3, a6, byteMatrix);
        qRCode.m14991a(byteMatrix);
        return qRCode;
    }

    /* renamed from: a */
    public static int m15042a(int i) {
        int[] iArr = f28497a;
        if (i < iArr.length) {
            return iArr[i];
        }
        return -1;
    }

    /* renamed from: a */
    public static Mode m15026a(String str, String str2) {
        if ("Shift_JIS".equals(str2)) {
            return m15031a(str) ? Mode.KANJI : Mode.BYTE;
        }
        boolean z = false;
        boolean z2 = false;
        for (int i = 0; i < str.length(); i++) {
            char charAt = str.charAt(i);
            if (charAt >= '0' && charAt <= '9') {
                z2 = true;
            } else if (m15042a(charAt) == -1) {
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
    public static boolean m15031a(String str) {
        try {
            byte[] bytes = str.getBytes("Shift_JIS");
            int length = bytes.length;
            if (length % 2 != 0) {
                return false;
            }
            for (int i = 0; i < length; i += 2) {
                int i2 = bytes[i] & 255;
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
    public static int m15036a(BitArray bitArray, ErrorCorrectionLevel errorCorrectionLevel, Version version, ByteMatrix byteMatrix) throws WriterException {
        int i = Integer.MAX_VALUE;
        int i2 = -1;
        for (int i3 = 0; i3 < 8; i3++) {
            MatrixUtil.m15011a(bitArray, errorCorrectionLevel, version, i3, byteMatrix);
            int a = m15033a(byteMatrix);
            if (a < i) {
                i2 = i3;
                i = a;
            }
        }
        return i2;
    }

    /* renamed from: a */
    public static Version m15039a(int i, ErrorCorrectionLevel errorCorrectionLevel) throws WriterException {
        for (int i2 = 1; i2 <= 40; i2++) {
            Version a = Version.m15068a(i2);
            if (a.m15064d() - a.m15067a(errorCorrectionLevel).m15057d() >= (i + 7) / 8) {
                return a;
            }
        }
        throw new WriterException("Data too big");
    }

    /* renamed from: a */
    public static void m15040a(int i, BitArray bitArray) throws WriterException {
        int i2 = i * 8;
        if (bitArray.m15137a() <= i2) {
            for (int i3 = 0; i3 < 4 && bitArray.m15137a() < i2; i3++) {
                bitArray.m15132a(false);
            }
            int a = bitArray.m15137a() & 7;
            if (a > 0) {
                while (a < 8) {
                    bitArray.m15132a(false);
                    a++;
                }
            }
            int c = i - bitArray.m15129c();
            for (int i4 = 0; i4 < c; i4++) {
                bitArray.m15135a((i4 & 1) == 0 ? TbsListener.ErrorCode.TPATCH_INSTALL_SUCCESS : 17, 8);
            }
            if (bitArray.m15137a() != i2) {
                throw new WriterException("Bits size does not equal capacity");
            }
            return;
        }
        throw new WriterException("data bits cannot fit in the QR Code" + bitArray.m15137a() + " > " + i2);
    }

    /* renamed from: a */
    public static void m15041a(int i, int i2, int i3, int i4, int[] iArr, int[] iArr2) throws WriterException {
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
    public static BitArray m15037a(BitArray bitArray, int i, int i2, int i3) throws WriterException {
        if (bitArray.m15129c() == i2) {
            ArrayList<BlockPair> arrayList = new ArrayList(i3);
            int i4 = 0;
            int i5 = 0;
            int i6 = 0;
            for (int i7 = 0; i7 < i3; i7++) {
                int[] iArr = new int[1];
                int[] iArr2 = new int[1];
                m15041a(i, i2, i3, i7, iArr, iArr2);
                int i8 = iArr[0];
                byte[] bArr = new byte[i8];
                bitArray.m15134a(i4 * 8, bArr, 0, i8);
                byte[] a = m15025a(bArr, iArr2[0]);
                arrayList.add(new BlockPair(bArr, a));
                i5 = Math.max(i5, i8);
                i6 = Math.max(i6, a.length);
                i4 += iArr[0];
            }
            if (i2 == i4) {
                BitArray bitArray2 = new BitArray();
                for (int i9 = 0; i9 < i5; i9++) {
                    for (BlockPair blockPair : arrayList) {
                        byte[] a2 = blockPair.m15052a();
                        if (i9 < a2.length) {
                            bitArray2.m15135a(a2[i9], 8);
                        }
                    }
                }
                for (int i10 = 0; i10 < i6; i10++) {
                    for (BlockPair blockPair2 : arrayList) {
                        byte[] b = blockPair2.m15051b();
                        if (i10 < b.length) {
                            bitArray2.m15135a(b[i10], 8);
                        }
                    }
                }
                if (i == bitArray2.m15129c()) {
                    return bitArray2;
                }
                throw new WriterException("Interleaving error: " + i + " and " + bitArray2.m15129c() + " differ.");
            }
            throw new WriterException("Data bytes does not match offset");
        }
        throw new WriterException("Number of bits and data bytes does not match");
    }

    /* renamed from: a */
    public static byte[] m15025a(byte[] bArr, int i) {
        int length = bArr.length;
        int[] iArr = new int[length + i];
        for (int i2 = 0; i2 < length; i2++) {
            iArr[i2] = bArr[i2] & 255;
        }
        new ReedSolomonEncoder(GenericGF.f28218e).m15097a(iArr, i);
        byte[] bArr2 = new byte[i];
        for (int i3 = 0; i3 < i; i3++) {
            bArr2[i3] = (byte) iArr[length + i3];
        }
        return bArr2;
    }

    /* renamed from: a */
    public static void m15034a(Mode mode, BitArray bitArray) {
        bitArray.m15135a(mode.m15070c(), 4);
    }

    /* renamed from: a */
    public static void m15038a(int i, Version version, Mode mode, BitArray bitArray) throws WriterException {
        int a = mode.m15071a(version);
        int i2 = 1 << a;
        if (i < i2) {
            bitArray.m15135a(i, a);
            return;
        }
        throw new WriterException(i + " is bigger than " + (i2 - 1));
    }

    /* renamed from: a */
    public static void m15027a(String str, Mode mode, BitArray bitArray, String str2) throws WriterException {
        int i = C41821.f28498a[mode.ordinal()];
        if (i == 1) {
            m15024b(str, bitArray);
        } else if (i == 2) {
            m15032a((CharSequence) str, bitArray);
        } else if (i == 3) {
            m15029a(str, bitArray, str2);
        } else if (i == 4) {
            m15030a(str, bitArray);
        } else {
            throw new WriterException("Invalid mode: " + mode);
        }
    }

    /* renamed from: a */
    public static void m15032a(CharSequence charSequence, BitArray bitArray) throws WriterException {
        int length = charSequence.length();
        int i = 0;
        while (i < length) {
            int a = m15042a(charSequence.charAt(i));
            if (a != -1) {
                int i2 = i + 1;
                if (i2 < length) {
                    int a2 = m15042a(charSequence.charAt(i2));
                    if (a2 != -1) {
                        bitArray.m15135a((a * 45) + a2, 11);
                        i += 2;
                    } else {
                        throw new WriterException();
                    }
                } else {
                    bitArray.m15135a(a, 6);
                    i = i2;
                }
            } else {
                throw new WriterException();
            }
        }
    }

    /* renamed from: a */
    public static void m15029a(String str, BitArray bitArray, String str2) throws WriterException {
        try {
            for (byte b : str.getBytes(str2)) {
                bitArray.m15135a(b, 8);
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
    public static void m15030a(java.lang.String r6, com.google.zxing.common.BitArray r7) throws com.google.zxing.WriterException {
        /*
            java.lang.String r0 = "Shift_JIS"
            byte[] r6 = r6.getBytes(r0)     // Catch: java.io.UnsupportedEncodingException -> L4d
            int r0 = r6.length
            r1 = 0
        L8:
            if (r1 >= r0) goto L4c
            r2 = r6[r1]
            r2 = r2 & 255(0xff, float:3.57E-43)
            int r3 = r1 + 1
            r3 = r6[r3]
            r3 = r3 & 255(0xff, float:3.57E-43)
            int r2 = r2 << 8
            r2 = r2 | r3
            r3 = 33088(0x8140, float:4.6366E-41)
            r4 = -1
            if (r2 < r3) goto L24
            r5 = 40956(0x9ffc, float:5.7392E-41)
            if (r2 > r5) goto L24
        L22:
            int r2 = r2 - r3
            goto L33
        L24:
            r3 = 57408(0xe040, float:8.0446E-41)
            if (r2 < r3) goto L32
            r3 = 60351(0xebbf, float:8.457E-41)
            if (r2 > r3) goto L32
            r3 = 49472(0xc140, float:6.9325E-41)
            goto L22
        L32:
            r2 = -1
        L33:
            if (r2 == r4) goto L44
            int r3 = r2 >> 8
            int r3 = r3 * 192
            r2 = r2 & 255(0xff, float:3.57E-43)
            int r3 = r3 + r2
            r2 = 13
            r7.m15135a(r3, r2)
            int r1 = r1 + 2
            goto L8
        L44:
            com.google.zxing.WriterException r6 = new com.google.zxing.WriterException
            java.lang.String r7 = "Invalid byte sequence"
            r6.<init>(r7)
            throw r6
        L4c:
            return
        L4d:
            r6 = move-exception
            com.google.zxing.WriterException r7 = new com.google.zxing.WriterException
            r7.<init>(r6)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.qrcode.encoder.Encoder.m15030a(java.lang.String, com.google.zxing.common.BitArray):void");
    }

    /* renamed from: a */
    public static void m15035a(CharacterSetECI characterSetECI, BitArray bitArray) {
        bitArray.m15135a(Mode.ECI.m15070c(), 4);
        bitArray.m15135a(characterSetECI.m15122c(), 8);
    }
}
