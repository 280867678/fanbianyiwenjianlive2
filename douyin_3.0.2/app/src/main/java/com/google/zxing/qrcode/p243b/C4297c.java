package com.google.zxing.qrcode.p243b;

import com.google.android.exoplayer2.extractor.p168ts.PsExtractor;
import com.google.zxing.EncodeHintType;
import com.google.zxing.WriterException;
import com.google.zxing.common.BitArray;
import com.google.zxing.common.CharacterSetECI;
import com.google.zxing.common.reedsolomon.GenericGF;
import com.google.zxing.common.reedsolomon.ReedSolomonEncoder;
import com.google.zxing.qrcode.decoder.C4312h;
import com.google.zxing.qrcode.decoder.ErrorCorrectionLevel;
import com.google.zxing.qrcode.decoder.Mode;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Map;

/* compiled from: Encoder.java */
/* renamed from: com.google.zxing.qrcode.b.c */
/* loaded from: classes.dex */
public final class C4297c {

    /* renamed from: a */
    static final String f24451a = "ISO-8859-1";

    /* renamed from: b */
    private static final int[] f24452b = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 36, -1, -1, -1, 37, 38, -1, -1, -1, -1, 39, 40, -1, 41, 42, 43, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 44, -1, -1, -1, -1, -1, -1, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, -1, -1, -1, -1, -1};

    private C4297c() {
    }

    /* renamed from: a */
    private static int m12384a(ByteMatrix bVar) {
        return MaskUtil.m12368a(bVar) + MaskUtil.m12364b(bVar) + MaskUtil.m12363c(bVar) + MaskUtil.m12362d(bVar);
    }

    /* renamed from: a */
    public static QRCode m12376a(String str, ErrorCorrectionLevel errorCorrectionLevel) throws WriterException {
        return m12375a(str, errorCorrectionLevel, (Map<EncodeHintType, ?>) null);
    }

    /* renamed from: a */
    public static QRCode m12375a(String str, ErrorCorrectionLevel errorCorrectionLevel, Map<EncodeHintType, ?> map) throws WriterException {
        C4312h hVar;
        CharacterSetECI characterSetECIByName;
        String str2 = f24451a;
        boolean z = true;
        boolean z2 = map != null && map.containsKey(EncodeHintType.CHARACTER_SET);
        if (z2) {
            str2 = map.get(EncodeHintType.CHARACTER_SET).toString();
        }
        Mode a = m12373a(str, str2);
        BitArray aVar = new BitArray();
        if (a == Mode.BYTE && z2 && (characterSetECIByName = CharacterSetECI.getCharacterSetECIByName(str2)) != null) {
            m12387a(characterSetECIByName, aVar);
        }
        if (map == null || !map.containsKey(EncodeHintType.GS1_FORMAT)) {
            z = false;
        }
        if (z && Boolean.valueOf(map.get(EncodeHintType.GS1_FORMAT).toString()).booleanValue()) {
            m12382a(Mode.FNC1_FIRST_POSITION, aVar);
        }
        m12382a(a, aVar);
        BitArray aVar2 = new BitArray();
        m12374a(str, a, aVar2, str2);
        if (map == null || !map.containsKey(EncodeHintType.QR_VERSION)) {
            hVar = m12383a(errorCorrectionLevel, a, aVar, aVar2);
        } else {
            hVar = C4312h.m12294b(Integer.parseInt(map.get(EncodeHintType.QR_VERSION).toString()));
            if (!m12389a(m12381a(a, aVar, aVar2, hVar), hVar, errorCorrectionLevel)) {
                throw new WriterException("Data too big for requested version");
            }
        }
        BitArray aVar3 = new BitArray();
        aVar3.m13132a(aVar);
        m12388a(a == Mode.BYTE ? aVar2.m13130b() : str.length(), hVar, a, aVar3);
        aVar3.m13132a(aVar2);
        C4312h.C4314b a2 = hVar.m12296a(errorCorrectionLevel);
        int c = hVar.m12293c() - a2.m12284c();
        m12391a(c, aVar3);
        BitArray a3 = m12386a(aVar3, hVar.m12293c(), c, a2.m12285b());
        QRCode fVar = new QRCode();
        fVar.m12339a(errorCorrectionLevel);
        fVar.m12338a(a);
        fVar.m12337a(hVar);
        int d = hVar.m12291d();
        ByteMatrix bVar = new ByteMatrix(d, d);
        int a4 = m12385a(a3, errorCorrectionLevel, hVar, bVar);
        fVar.m12341a(a4);
        MatrixUtil.m12357a(a3, errorCorrectionLevel, hVar, a4, bVar);
        fVar.m12340a(bVar);
        return fVar;
    }

    /* renamed from: a */
    private static C4312h m12383a(ErrorCorrectionLevel errorCorrectionLevel, Mode mode, BitArray aVar, BitArray aVar2) throws WriterException {
        return m12390a(m12381a(mode, aVar, aVar2, m12390a(m12381a(mode, aVar, aVar2, C4312h.m12294b(1)), errorCorrectionLevel)), errorCorrectionLevel);
    }

    /* renamed from: a */
    private static int m12381a(Mode mode, BitArray aVar, BitArray aVar2, C4312h hVar) {
        return aVar.m13137a() + mode.getCharacterCountBits(hVar) + aVar2.m13137a();
    }

    /* renamed from: a */
    static int m12393a(int i) {
        int[] iArr = f24452b;
        if (i < iArr.length) {
            return iArr[i];
        }
        return -1;
    }

    /* renamed from: a */
    public static Mode m12379a(String str) {
        return m12373a(str, (String) null);
    }

    /* renamed from: a */
    private static Mode m12373a(String str, String str2) {
        if ("Shift_JIS".equals(str2) && m12370b(str)) {
            return Mode.KANJI;
        }
        boolean z = false;
        boolean z2 = false;
        for (int i = 0; i < str.length(); i++) {
            char charAt = str.charAt(i);
            if (charAt >= '0' && charAt <= '9') {
                z2 = true;
            } else if (m12393a(charAt) == -1) {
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

    /* renamed from: b */
    private static boolean m12370b(String str) {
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
    private static int m12385a(BitArray aVar, ErrorCorrectionLevel errorCorrectionLevel, C4312h hVar, ByteMatrix bVar) throws WriterException {
        int i = Integer.MAX_VALUE;
        int i2 = -1;
        for (int i3 = 0; i3 < 8; i3++) {
            MatrixUtil.m12357a(aVar, errorCorrectionLevel, hVar, i3, bVar);
            int a = m12384a(bVar);
            if (a < i) {
                i2 = i3;
                i = a;
            }
        }
        return i2;
    }

    /* renamed from: a */
    private static C4312h m12390a(int i, ErrorCorrectionLevel errorCorrectionLevel) throws WriterException {
        for (int i2 = 1; i2 <= 40; i2++) {
            C4312h b = C4312h.m12294b(i2);
            if (m12389a(i, b, errorCorrectionLevel)) {
                return b;
            }
        }
        throw new WriterException("Data too big");
    }

    /* renamed from: a */
    private static boolean m12389a(int i, C4312h hVar, ErrorCorrectionLevel errorCorrectionLevel) {
        return hVar.m12293c() - hVar.m12296a(errorCorrectionLevel).m12284c() >= (i + 7) / 8;
    }

    /* renamed from: a */
    static void m12391a(int i, BitArray aVar) throws WriterException {
        int i2 = i << 3;
        if (aVar.m13137a() <= i2) {
            for (int i3 = 0; i3 < 4 && aVar.m13137a() < i2; i3++) {
                aVar.m13131a(false);
            }
            int a = aVar.m13137a() & 7;
            if (a > 0) {
                while (a < 8) {
                    aVar.m13131a(false);
                    a++;
                }
            }
            int b = i - aVar.m13130b();
            for (int i4 = 0; i4 < b; i4++) {
                aVar.m13124c((i4 & 1) == 0 ? 236 : 17, 8);
            }
            if (aVar.m13137a() != i2) {
                throw new WriterException("Bits size does not equal capacity");
            }
            return;
        }
        throw new WriterException("data bits cannot fit in the QR Code" + aVar.m13137a() + " > " + i2);
    }

    /* renamed from: a */
    static void m12392a(int i, int i2, int i3, int i4, int[] iArr, int[] iArr2) throws WriterException {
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
    static BitArray m12386a(BitArray aVar, int i, int i2, int i3) throws WriterException {
        if (aVar.m13130b() == i2) {
            ArrayList<BlockPair> arrayList = new ArrayList(i3);
            int i4 = 0;
            int i5 = 0;
            int i6 = 0;
            for (int i7 = 0; i7 < i3; i7++) {
                int[] iArr = new int[1];
                int[] iArr2 = new int[1];
                m12392a(i, i2, i3, i7, iArr, iArr2);
                int i8 = iArr[0];
                byte[] bArr = new byte[i8];
                aVar.m13133a(i4 << 3, bArr, 0, i8);
                byte[] a = m12372a(bArr, iArr2[0]);
                arrayList.add(new BlockPair(bArr, a));
                i5 = Math.max(i5, i8);
                i6 = Math.max(i6, a.length);
                i4 += iArr[0];
            }
            if (i2 == i4) {
                BitArray aVar2 = new BitArray();
                for (int i9 = 0; i9 < i5; i9++) {
                    for (BlockPair aVar3 : arrayList) {
                        byte[] a2 = aVar3.m12403a();
                        if (i9 < a2.length) {
                            aVar2.m13124c(a2[i9], 8);
                        }
                    }
                }
                for (int i10 = 0; i10 < i6; i10++) {
                    for (BlockPair aVar4 : arrayList) {
                        byte[] b = aVar4.m12402b();
                        if (i10 < b.length) {
                            aVar2.m13124c(b[i10], 8);
                        }
                    }
                }
                if (i == aVar2.m13130b()) {
                    return aVar2;
                }
                throw new WriterException("Interleaving error: " + i + " and " + aVar2.m13130b() + " differ.");
            }
            throw new WriterException("Data bytes does not match offset");
        }
        throw new WriterException("Number of bits and data bytes does not match");
    }

    /* renamed from: a */
    static byte[] m12372a(byte[] bArr, int i) {
        int length = bArr.length;
        int[] iArr = new int[length + i];
        for (int i2 = 0; i2 < length; i2++) {
            iArr[i2] = bArr[i2] & 255;
        }
        new ReedSolomonEncoder(GenericGF.f23919e).m13015a(iArr, i);
        byte[] bArr2 = new byte[i];
        for (int i3 = 0; i3 < i; i3++) {
            bArr2[i3] = (byte) iArr[length + i3];
        }
        return bArr2;
    }

    /* renamed from: a */
    static void m12382a(Mode mode, BitArray aVar) {
        aVar.m13124c(mode.getBits(), 4);
    }

    /* renamed from: a */
    static void m12388a(int i, C4312h hVar, Mode mode, BitArray aVar) throws WriterException {
        int characterCountBits = mode.getCharacterCountBits(hVar);
        int i2 = 1 << characterCountBits;
        if (i < i2) {
            aVar.m13124c(i, characterCountBits);
            return;
        }
        throw new WriterException(i + " is bigger than " + (i2 - 1));
    }

    /* renamed from: a */
    static void m12374a(String str, Mode mode, BitArray aVar, String str2) throws WriterException {
        switch (mode) {
            case NUMERIC:
                m12380a((CharSequence) str, aVar);
                return;
            case ALPHANUMERIC:
                m12371b(str, aVar);
                return;
            case BYTE:
                m12377a(str, aVar, str2);
                return;
            case KANJI:
                m12378a(str, aVar);
                return;
            default:
                throw new WriterException("Invalid mode: ".concat(String.valueOf(mode)));
        }
    }

    /* renamed from: a */
    static void m12380a(CharSequence charSequence, BitArray aVar) {
        int length = charSequence.length();
        int i = 0;
        while (i < length) {
            int charAt = charSequence.charAt(i) - '0';
            int i2 = i + 2;
            if (i2 < length) {
                aVar.m13124c((charAt * 100) + ((charSequence.charAt(i + 1) - '0') * 10) + (charSequence.charAt(i2) - '0'), 10);
                i += 3;
            } else {
                i++;
                if (i < length) {
                    aVar.m13124c((charAt * 10) + (charSequence.charAt(i) - '0'), 7);
                    i = i2;
                } else {
                    aVar.m13124c(charAt, 4);
                }
            }
        }
    }

    /* renamed from: b */
    static void m12371b(CharSequence charSequence, BitArray aVar) throws WriterException {
        int length = charSequence.length();
        int i = 0;
        while (i < length) {
            int a = m12393a(charSequence.charAt(i));
            if (a != -1) {
                int i2 = i + 1;
                if (i2 < length) {
                    int a2 = m12393a(charSequence.charAt(i2));
                    if (a2 != -1) {
                        aVar.m13124c((a * 45) + a2, 11);
                        i += 2;
                    } else {
                        throw new WriterException();
                    }
                } else {
                    aVar.m13124c(a, 6);
                    i = i2;
                }
            } else {
                throw new WriterException();
            }
        }
    }

    /* renamed from: a */
    static void m12377a(String str, BitArray aVar, String str2) throws WriterException {
        try {
            for (byte b : str.getBytes(str2)) {
                aVar.m13124c(b, 8);
            }
        } catch (UnsupportedEncodingException e) {
            throw new WriterException(e);
        }
    }

    /* renamed from: a */
    static void m12378a(String str, BitArray aVar) throws WriterException {
        try {
            byte[] bytes = str.getBytes("Shift_JIS");
            int length = bytes.length;
            for (int i = 0; i < length; i += 2) {
                int i2 = ((bytes[i] & 255) << 8) | (bytes[i + 1] & 255);
                int i3 = (i2 < 33088 || i2 > 40956) ? (i2 < 57408 || i2 > 60351) ? -1 : i2 - 49472 : i2 - 33088;
                if (i3 != -1) {
                    aVar.m13124c(((i3 >> 8) * PsExtractor.f15100f) + (i3 & 255), 13);
                } else {
                    throw new WriterException("Invalid byte sequence");
                }
            }
        } catch (UnsupportedEncodingException e) {
            throw new WriterException(e);
        }
    }

    /* renamed from: a */
    private static void m12387a(CharacterSetECI characterSetECI, BitArray aVar) {
        aVar.m13124c(Mode.ECI.getBits(), 4);
        aVar.m13124c(characterSetECI.getValue(), 8);
    }
}
