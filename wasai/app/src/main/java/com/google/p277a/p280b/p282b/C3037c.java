package com.google.p277a.p280b.p282b;

import com.google.p277a.EncodeHintType;
import com.google.p277a.WriterException;
import com.google.p277a.p278a.BitArray;
import com.google.p277a.p278a.CharacterSetECI;
import com.google.p277a.p278a.p279a.GenericGF;
import com.google.p277a.p278a.p279a.ReedSolomonEncoder;
import com.google.p277a.p280b.p281a.C3034c;
import com.google.p277a.p280b.p281a.ErrorCorrectionLevel;
import com.google.p277a.p280b.p281a.Mode;
import com.tencent.imsdk.TIMImageElem;
import com.zhihu.matisse.filter.Filter;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Map;
import org.apache.mina.proxy.handlers.socks.SocksProxyConstants;

/* compiled from: Encoder.java */
/* renamed from: com.google.a.b.b.c */
/* loaded from: classes.dex */
public final class C3037c {

    /* renamed from: a */
    private static final int[] f15059a = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 36, -1, -1, -1, 37, 38, -1, -1, -1, -1, 39, 40, -1, 41, 42, 43, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 44, -1, -1, -1, -1, -1, -1, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, -1, -1, -1, -1, -1};

    /* renamed from: a */
    private static int m9756a(ByteMatrix bVar) {
        return MaskUtil.m9745a(bVar) + MaskUtil.m9741b(bVar) + MaskUtil.m9740c(bVar) + MaskUtil.m9739d(bVar);
    }

    /* renamed from: a */
    public static QRCode m9751a(String str, ErrorCorrectionLevel aVar, Map<EncodeHintType, ?> map) throws WriterException {
        C3034c cVar;
        CharacterSetECI a;
        String str2 = "ISO-8859-1";
        if (map != null && map.containsKey(EncodeHintType.CHARACTER_SET)) {
            str2 = map.get(EncodeHintType.CHARACTER_SET).toString();
        }
        Mode a2 = m9749a(str, str2);
        BitArray aVar2 = new BitArray();
        if (a2 == Mode.BYTE && !"ISO-8859-1".equals(str2) && (a = CharacterSetECI.m9795a(str2)) != null) {
            m9760a(a, aVar2);
        }
        m9758a(a2, aVar2);
        BitArray aVar3 = new BitArray();
        m9750a(str, a2, aVar3, str2);
        if (map == null || !map.containsKey(EncodeHintType.QR_VERSION)) {
            cVar = m9759a(aVar, a2, aVar2, aVar3);
        } else {
            cVar = C3034c.m9788a(Integer.parseInt(map.get(EncodeHintType.QR_VERSION).toString()));
            if (!m9764a(m9757a(a2, aVar2, aVar3, cVar), cVar, aVar)) {
                throw new WriterException("Data too big for requested version");
            }
        }
        BitArray aVar4 = new BitArray();
        aVar4.m9826a(aVar2);
        m9763a(a2 == Mode.BYTE ? aVar3.m9824b() : str.length(), cVar, a2, aVar4);
        aVar4.m9826a(aVar3);
        C3034c.C3036b a3 = cVar.m9787a(aVar);
        int b = cVar.m9786b() - a3.m9779c();
        m9766a(b, aVar4);
        BitArray a4 = m9762a(aVar4, cVar.m9786b(), b, a3.m9780b());
        QRCode fVar = new QRCode();
        fVar.m9717a(aVar);
        fVar.m9716a(a2);
        fVar.m9715a(cVar);
        int c = cVar.m9785c();
        ByteMatrix bVar = new ByteMatrix(c, c);
        int a5 = m9761a(a4, aVar, cVar, bVar);
        fVar.m9718a(a5);
        MatrixUtil.m9734a(a4, aVar, cVar, a5, bVar);
        fVar.m9714a(bVar);
        return fVar;
    }

    /* renamed from: a */
    private static C3034c m9759a(ErrorCorrectionLevel aVar, Mode bVar, BitArray aVar2, BitArray aVar3) throws WriterException {
        return m9765a(m9757a(bVar, aVar2, aVar3, m9765a(m9757a(bVar, aVar2, aVar3, C3034c.m9788a(1)), aVar)), aVar);
    }

    /* renamed from: a */
    private static int m9757a(Mode bVar, BitArray aVar, BitArray aVar2, C3034c cVar) {
        return aVar.m9830a() + bVar.m9790a(cVar) + aVar2.m9830a();
    }

    /* renamed from: a */
    static int m9768a(int i) {
        int[] iArr = f15059a;
        if (i < iArr.length) {
            return iArr[i];
        }
        return -1;
    }

    /* renamed from: a */
    private static Mode m9749a(String str, String str2) {
        if ("Shift_JIS".equals(str2) && m9754a(str)) {
            return Mode.KANJI;
        }
        boolean z = false;
        boolean z2 = false;
        for (int i = 0; i < str.length(); i++) {
            char charAt = str.charAt(i);
            if (charAt >= '0' && charAt <= '9') {
                z2 = true;
            } else if (m9768a(charAt) == -1) {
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
    private static boolean m9754a(String str) {
        try {
            byte[] bytes = str.getBytes("Shift_JIS");
            int length = bytes.length;
            if (length % 2 != 0) {
                return false;
            }
            for (int i = 0; i < length; i += 2) {
                int i2 = bytes[i] & SocksProxyConstants.NO_ACCEPTABLE_AUTH_METHOD;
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
    private static int m9761a(BitArray aVar, ErrorCorrectionLevel aVar2, C3034c cVar, ByteMatrix bVar) throws WriterException {
        int i = Filter.MAX;
        int i2 = -1;
        for (int i3 = 0; i3 < 8; i3++) {
            MatrixUtil.m9734a(aVar, aVar2, cVar, i3, bVar);
            int a = m9756a(bVar);
            if (a < i) {
                i2 = i3;
                i = a;
            }
        }
        return i2;
    }

    /* renamed from: a */
    private static C3034c m9765a(int i, ErrorCorrectionLevel aVar) throws WriterException {
        for (int i2 = 1; i2 <= 40; i2++) {
            C3034c a = C3034c.m9788a(i2);
            if (m9764a(i, a, aVar)) {
                return a;
            }
        }
        throw new WriterException("Data too big");
    }

    /* renamed from: a */
    private static boolean m9764a(int i, C3034c cVar, ErrorCorrectionLevel aVar) {
        return cVar.m9786b() - cVar.m9787a(aVar).m9779c() >= (i + 7) / 8;
    }

    /* renamed from: a */
    static void m9766a(int i, BitArray aVar) throws WriterException {
        int i2 = i << 3;
        if (aVar.m9830a() <= i2) {
            for (int i3 = 0; i3 < 4 && aVar.m9830a() < i2; i3++) {
                aVar.m9825a(false);
            }
            int a = aVar.m9830a() & 7;
            if (a > 0) {
                while (a < 8) {
                    aVar.m9825a(false);
                    a++;
                }
            }
            int b = i - aVar.m9824b();
            for (int i4 = 0; i4 < b; i4++) {
                aVar.m9828a((i4 & 1) == 0 ? 236 : 17, 8);
            }
            if (aVar.m9830a() != i2) {
                throw new WriterException("Bits size does not equal capacity");
            }
            return;
        }
        throw new WriterException("data bits cannot fit in the QR Code" + aVar.m9830a() + " > " + i2);
    }

    /* renamed from: a */
    static void m9767a(int i, int i2, int i3, int i4, int[] iArr, int[] iArr2) throws WriterException {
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
    static BitArray m9762a(BitArray aVar, int i, int i2, int i3) throws WriterException {
        if (aVar.m9824b() == i2) {
            ArrayList<BlockPair> arrayList = new ArrayList(i3);
            int i4 = 0;
            int i5 = 0;
            int i6 = 0;
            for (int i7 = 0; i7 < i3; i7++) {
                int[] iArr = new int[1];
                int[] iArr2 = new int[1];
                m9767a(i, i2, i3, i7, iArr, iArr2);
                int i8 = iArr[0];
                byte[] bArr = new byte[i8];
                aVar.m9827a(i4 << 3, bArr, 0, i8);
                byte[] a = m9748a(bArr, iArr2[0]);
                arrayList.add(new BlockPair(bArr, a));
                i5 = Math.max(i5, i8);
                i6 = Math.max(i6, a.length);
                i4 += iArr[0];
            }
            if (i2 == i4) {
                BitArray aVar2 = new BitArray();
                for (int i9 = 0; i9 < i5; i9++) {
                    for (BlockPair aVar3 : arrayList) {
                        byte[] a2 = aVar3.m9777a();
                        if (i9 < a2.length) {
                            aVar2.m9828a(a2[i9], 8);
                        }
                    }
                }
                for (int i10 = 0; i10 < i6; i10++) {
                    for (BlockPair aVar4 : arrayList) {
                        byte[] b = aVar4.m9776b();
                        if (i10 < b.length) {
                            aVar2.m9828a(b[i10], 8);
                        }
                    }
                }
                if (i == aVar2.m9824b()) {
                    return aVar2;
                }
                throw new WriterException("Interleaving error: " + i + " and " + aVar2.m9824b() + " differ.");
            }
            throw new WriterException("Data bytes does not match offset");
        }
        throw new WriterException("Number of bits and data bytes does not match");
    }

    /* renamed from: a */
    static byte[] m9748a(byte[] bArr, int i) {
        int length = bArr.length;
        int[] iArr = new int[length + i];
        for (int i2 = 0; i2 < length; i2++) {
            iArr[i2] = bArr[i2] & SocksProxyConstants.NO_ACCEPTABLE_AUTH_METHOD;
        }
        new ReedSolomonEncoder(GenericGF.f14961e).m9802a(iArr, i);
        byte[] bArr2 = new byte[i];
        for (int i3 = 0; i3 < i; i3++) {
            bArr2[i3] = (byte) iArr[length + i3];
        }
        return bArr2;
    }

    /* renamed from: a */
    static void m9758a(Mode bVar, BitArray aVar) {
        aVar.m9828a(bVar.m9791a(), 4);
    }

    /* renamed from: a */
    static void m9763a(int i, C3034c cVar, Mode bVar, BitArray aVar) throws WriterException {
        int a = bVar.m9790a(cVar);
        int i2 = 1 << a;
        if (i < i2) {
            aVar.m9828a(i, a);
            return;
        }
        throw new WriterException(i + " is bigger than " + (i2 - 1));
    }

    /* renamed from: a */
    static void m9750a(String str, Mode bVar, BitArray aVar, String str2) throws WriterException {
        switch (bVar) {
            case NUMERIC:
                m9755a((CharSequence) str, aVar);
                return;
            case ALPHANUMERIC:
                m9747b(str, aVar);
                return;
            case BYTE:
                m9752a(str, aVar, str2);
                return;
            case KANJI:
                m9753a(str, aVar);
                return;
            default:
                throw new WriterException("Invalid mode: " + bVar);
        }
    }

    /* renamed from: a */
    static void m9755a(CharSequence charSequence, BitArray aVar) {
        int length = charSequence.length();
        int i = 0;
        while (i < length) {
            int charAt = charSequence.charAt(i) - '0';
            int i2 = i + 2;
            if (i2 < length) {
                aVar.m9828a((charAt * 100) + ((charSequence.charAt(i + 1) - '0') * 10) + (charSequence.charAt(i2) - '0'), 10);
                i += 3;
            } else {
                i++;
                if (i < length) {
                    aVar.m9828a((charAt * 10) + (charSequence.charAt(i) - '0'), 7);
                    i = i2;
                } else {
                    aVar.m9828a(charAt, 4);
                }
            }
        }
    }

    /* renamed from: b */
    static void m9747b(CharSequence charSequence, BitArray aVar) throws WriterException {
        int length = charSequence.length();
        int i = 0;
        while (i < length) {
            int a = m9768a(charSequence.charAt(i));
            if (a != -1) {
                int i2 = i + 1;
                if (i2 < length) {
                    int a2 = m9768a(charSequence.charAt(i2));
                    if (a2 != -1) {
                        aVar.m9828a((a * 45) + a2, 11);
                        i += 2;
                    } else {
                        throw new WriterException();
                    }
                } else {
                    aVar.m9828a(a, 6);
                    i = i2;
                }
            } else {
                throw new WriterException();
            }
        }
    }

    /* renamed from: a */
    static void m9752a(String str, BitArray aVar, String str2) throws WriterException {
        try {
            for (byte b : str.getBytes(str2)) {
                aVar.m9828a(b, 8);
            }
        } catch (UnsupportedEncodingException e) {
            throw new WriterException(e);
        }
    }

    /* renamed from: a */
    static void m9753a(String str, BitArray aVar) throws WriterException {
        try {
            byte[] bytes = str.getBytes("Shift_JIS");
            int length = bytes.length;
            for (int i = 0; i < length; i += 2) {
                int i2 = ((bytes[i] & SocksProxyConstants.NO_ACCEPTABLE_AUTH_METHOD) << 8) | (bytes[i + 1] & SocksProxyConstants.NO_ACCEPTABLE_AUTH_METHOD);
                int i3 = (i2 < 33088 || i2 > 40956) ? (i2 < 57408 || i2 > 60351) ? -1 : i2 - 49472 : i2 - 33088;
                if (i3 != -1) {
                    aVar.m9828a(((i3 >> 8) * 192) + (i3 & TIMImageElem.TIM_IMAGE_FORMAT_UNKNOWN), 13);
                } else {
                    throw new WriterException("Invalid byte sequence");
                }
            }
        } catch (UnsupportedEncodingException e) {
            throw new WriterException(e);
        }
    }

    /* renamed from: a */
    private static void m9760a(CharacterSetECI cVar, BitArray aVar) {
        aVar.m9828a(Mode.ECI.m9791a(), 4);
        aVar.m9828a(cVar.m9796a(), 8);
    }
}
