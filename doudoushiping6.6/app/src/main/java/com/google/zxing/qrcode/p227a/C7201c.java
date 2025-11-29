package com.google.zxing.qrcode.p227a;

import com.google.zxing.EncodeHintType;
import com.google.zxing.WriterException;
import com.google.zxing.common.C7057a;
import com.google.zxing.common.CharacterSetECI;
import com.google.zxing.common.reedsolomon.C7071a;
import com.google.zxing.common.reedsolomon.C7074d;
import com.google.zxing.qrcode.decoder.C7222g;
import com.google.zxing.qrcode.decoder.ErrorCorrectionLevel;
import com.google.zxing.qrcode.decoder.Mode;
import com.tencent.smtt.sdk.TbsListener;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Map;

/* renamed from: com.google.zxing.qrcode.a.c */
/* loaded from: classes4.dex */
public final class C7201c {

    /* renamed from: a */
    static final String f23775a = "ISO-8859-1";

    /* renamed from: b */
    private static final int[] f23776b = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 36, -1, -1, -1, 37, 38, -1, -1, -1, -1, 39, 40, -1, 41, 42, 43, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 44, -1, -1, -1, -1, -1, -1, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, -1, -1, -1, -1, -1};

    private C7201c() {
    }

    /* renamed from: a */
    private static int m46125a(C7200b bVar) {
        return C7203d.m46109a(bVar) + C7203d.m46105b(bVar) + C7203d.m46104c(bVar) + C7203d.m46103d(bVar);
    }

    /* renamed from: a */
    public static C7205f m46117a(String str, ErrorCorrectionLevel errorCorrectionLevel) throws WriterException {
        return m46116a(str, errorCorrectionLevel, (Map<EncodeHintType, ?>) null);
    }

    /* renamed from: a */
    public static C7205f m46116a(String str, ErrorCorrectionLevel errorCorrectionLevel, Map<EncodeHintType, ?> map) throws WriterException {
        C7222g gVar;
        CharacterSetECI characterSetECIByName;
        boolean z = true;
        boolean z2 = map != null && map.containsKey(EncodeHintType.CHARACTER_SET);
        String obj = z2 ? map.get(EncodeHintType.CHARACTER_SET).toString() : "ISO-8859-1";
        Mode a = m46114a(str, obj);
        C7057a aVar = new C7057a();
        if (a == Mode.BYTE && z2 && (characterSetECIByName = CharacterSetECI.getCharacterSetECIByName(obj)) != null) {
            m46128a(characterSetECIByName, aVar);
        }
        if (map == null || !map.containsKey(EncodeHintType.GS1_FORMAT)) {
            z = false;
        }
        if (z && Boolean.valueOf(map.get(EncodeHintType.GS1_FORMAT).toString()).booleanValue()) {
            m46123a(Mode.FNC1_FIRST_POSITION, aVar);
        }
        m46123a(a, aVar);
        C7057a aVar2 = new C7057a();
        m46115a(str, a, aVar2, obj);
        if (map == null || !map.containsKey(EncodeHintType.QR_VERSION)) {
            gVar = m46124a(errorCorrectionLevel, a, aVar, aVar2);
        } else {
            gVar = C7222g.m46034b(Integer.parseInt(map.get(EncodeHintType.QR_VERSION).toString()));
            if (!m46130a(m46122a(a, aVar, aVar2, gVar), gVar, errorCorrectionLevel)) {
                throw new WriterException("Data too big for requested version");
            }
        }
        C7057a aVar3 = new C7057a();
        aVar3.m46821a(aVar);
        m46129a(a == Mode.BYTE ? aVar2.m46819b() : str.length(), gVar, a, aVar3);
        aVar3.m46821a(aVar2);
        C7222g.C7224b a2 = gVar.m46036a(errorCorrectionLevel);
        int c = gVar.m46033c() - a2.m46024c();
        m46132a(c, aVar3);
        C7057a a3 = m46127a(aVar3, gVar.m46033c(), c, a2.m46025b());
        C7205f fVar = new C7205f();
        fVar.m46080a(errorCorrectionLevel);
        fVar.m46079a(a);
        fVar.m46078a(gVar);
        int d = gVar.m46031d();
        C7200b bVar = new C7200b(d, d);
        int a4 = m46126a(a3, errorCorrectionLevel, gVar, bVar);
        fVar.m46082a(a4);
        C7204e.m46098a(a3, errorCorrectionLevel, gVar, a4, bVar);
        fVar.m46081a(bVar);
        return fVar;
    }

    /* renamed from: a */
    private static C7222g m46124a(ErrorCorrectionLevel errorCorrectionLevel, Mode mode, C7057a aVar, C7057a aVar2) throws WriterException {
        return m46131a(m46122a(mode, aVar, aVar2, m46131a(m46122a(mode, aVar, aVar2, C7222g.m46034b(1)), errorCorrectionLevel)), errorCorrectionLevel);
    }

    /* renamed from: a */
    private static int m46122a(Mode mode, C7057a aVar, C7057a aVar2, C7222g gVar) {
        return aVar.m46826a() + mode.getCharacterCountBits(gVar) + aVar2.m46826a();
    }

    /* renamed from: a */
    static int m46134a(int i) {
        int[] iArr = f23776b;
        if (i < iArr.length) {
            return iArr[i];
        }
        return -1;
    }

    /* renamed from: a */
    public static Mode m46120a(String str) {
        return m46114a(str, (String) null);
    }

    /* renamed from: a */
    private static Mode m46114a(String str, String str2) {
        if ("Shift_JIS".equals(str2) && m46111b(str)) {
            return Mode.KANJI;
        }
        boolean z = false;
        boolean z2 = false;
        for (int i = 0; i < str.length(); i++) {
            char charAt = str.charAt(i);
            if (charAt >= '0' && charAt <= '9') {
                z2 = true;
            } else if (m46134a(charAt) == -1) {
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
    private static boolean m46111b(String str) {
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
    private static int m46126a(C7057a aVar, ErrorCorrectionLevel errorCorrectionLevel, C7222g gVar, C7200b bVar) throws WriterException {
        int i = Integer.MAX_VALUE;
        int i2 = -1;
        for (int i3 = 0; i3 < 8; i3++) {
            C7204e.m46098a(aVar, errorCorrectionLevel, gVar, i3, bVar);
            int a = m46125a(bVar);
            if (a < i) {
                i2 = i3;
                i = a;
            }
        }
        return i2;
    }

    /* renamed from: a */
    private static C7222g m46131a(int i, ErrorCorrectionLevel errorCorrectionLevel) throws WriterException {
        for (int i2 = 1; i2 <= 40; i2++) {
            C7222g b = C7222g.m46034b(i2);
            if (m46130a(i, b, errorCorrectionLevel)) {
                return b;
            }
        }
        throw new WriterException("Data too big");
    }

    /* renamed from: a */
    private static boolean m46130a(int i, C7222g gVar, ErrorCorrectionLevel errorCorrectionLevel) {
        return gVar.m46033c() - gVar.m46036a(errorCorrectionLevel).m46024c() >= (i + 7) / 8;
    }

    /* renamed from: a */
    static void m46132a(int i, C7057a aVar) throws WriterException {
        int i2 = i << 3;
        if (aVar.m46826a() <= i2) {
            for (int i3 = 0; i3 < 4 && aVar.m46826a() < i2; i3++) {
                aVar.m46820a(false);
            }
            int a = aVar.m46826a() & 7;
            if (a > 0) {
                while (a < 8) {
                    aVar.m46820a(false);
                    a++;
                }
            }
            int b = i - aVar.m46819b();
            for (int i4 = 0; i4 < b; i4++) {
                aVar.m46813c((i4 & 1) == 0 ? TbsListener.ErrorCode.TPATCH_INSTALL_SUCCESS : 17, 8);
            }
            if (aVar.m46826a() != i2) {
                throw new WriterException("Bits size does not equal capacity");
            }
            return;
        }
        throw new WriterException("data bits cannot fit in the QR Code" + aVar.m46826a() + " > " + i2);
    }

    /* renamed from: a */
    static void m46133a(int i, int i2, int i3, int i4, int[] iArr, int[] iArr2) throws WriterException {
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
    static C7057a m46127a(C7057a aVar, int i, int i2, int i3) throws WriterException {
        if (aVar.m46819b() == i2) {
            ArrayList<C7199a> arrayList = new ArrayList(i3);
            int i4 = 0;
            int i5 = 0;
            int i6 = 0;
            for (int i7 = 0; i7 < i3; i7++) {
                int[] iArr = new int[1];
                int[] iArr2 = new int[1];
                m46133a(i, i2, i3, i7, iArr, iArr2);
                int i8 = iArr[0];
                byte[] bArr = new byte[i8];
                aVar.m46822a(i4 << 3, bArr, 0, i8);
                byte[] a = m46113a(bArr, iArr2[0]);
                arrayList.add(new C7199a(bArr, a));
                i5 = Math.max(i5, i8);
                i6 = Math.max(i6, a.length);
                i4 += iArr[0];
            }
            if (i2 == i4) {
                C7057a aVar2 = new C7057a();
                for (int i9 = 0; i9 < i5; i9++) {
                    for (C7199a aVar3 : arrayList) {
                        byte[] a2 = aVar3.m46144a();
                        if (i9 < a2.length) {
                            aVar2.m46813c(a2[i9], 8);
                        }
                    }
                }
                for (int i10 = 0; i10 < i6; i10++) {
                    for (C7199a aVar4 : arrayList) {
                        byte[] b = aVar4.m46143b();
                        if (i10 < b.length) {
                            aVar2.m46813c(b[i10], 8);
                        }
                    }
                }
                if (i == aVar2.m46819b()) {
                    return aVar2;
                }
                throw new WriterException("Interleaving error: " + i + " and " + aVar2.m46819b() + " differ.");
            }
            throw new WriterException("Data bytes does not match offset");
        }
        throw new WriterException("Number of bits and data bytes does not match");
    }

    /* renamed from: a */
    static byte[] m46113a(byte[] bArr, int i) {
        int length = bArr.length;
        int[] iArr = new int[length + i];
        for (int i2 = 0; i2 < length; i2++) {
            iArr[i2] = bArr[i2] & 255;
        }
        new C7074d(C7071a.f23273e).m46704a(iArr, i);
        byte[] bArr2 = new byte[i];
        for (int i3 = 0; i3 < i; i3++) {
            bArr2[i3] = (byte) iArr[length + i3];
        }
        return bArr2;
    }

    /* renamed from: a */
    static void m46123a(Mode mode, C7057a aVar) {
        aVar.m46813c(mode.getBits(), 4);
    }

    /* renamed from: a */
    static void m46129a(int i, C7222g gVar, Mode mode, C7057a aVar) throws WriterException {
        int characterCountBits = mode.getCharacterCountBits(gVar);
        int i2 = 1 << characterCountBits;
        if (i < i2) {
            aVar.m46813c(i, characterCountBits);
            return;
        }
        throw new WriterException(i + " is bigger than " + (i2 - 1));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.zxing.qrcode.a.c$1 */
    /* loaded from: classes4.dex */
    public static /* synthetic */ class C72021 {

        /* renamed from: a */
        static final /* synthetic */ int[] f23777a = new int[Mode.values().length];

        static {
            try {
                f23777a[Mode.NUMERIC.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f23777a[Mode.ALPHANUMERIC.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f23777a[Mode.BYTE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f23777a[Mode.KANJI.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* renamed from: a */
    static void m46115a(String str, Mode mode, C7057a aVar, String str2) throws WriterException {
        int i = C72021.f23777a[mode.ordinal()];
        if (i == 1) {
            m46121a((CharSequence) str, aVar);
        } else if (i == 2) {
            m46112b(str, aVar);
        } else if (i == 3) {
            m46118a(str, aVar, str2);
        } else if (i == 4) {
            m46119a(str, aVar);
        } else {
            throw new WriterException("Invalid mode: ".concat(String.valueOf(mode)));
        }
    }

    /* renamed from: a */
    static void m46121a(CharSequence charSequence, C7057a aVar) {
        int length = charSequence.length();
        int i = 0;
        while (i < length) {
            int charAt = charSequence.charAt(i) - '0';
            int i2 = i + 2;
            if (i2 < length) {
                aVar.m46813c((charAt * 100) + ((charSequence.charAt(i + 1) - '0') * 10) + (charSequence.charAt(i2) - '0'), 10);
                i += 3;
            } else {
                i++;
                if (i < length) {
                    aVar.m46813c((charAt * 10) + (charSequence.charAt(i) - '0'), 7);
                    i = i2;
                } else {
                    aVar.m46813c(charAt, 4);
                }
            }
        }
    }

    /* renamed from: b */
    static void m46112b(CharSequence charSequence, C7057a aVar) throws WriterException {
        int length = charSequence.length();
        int i = 0;
        while (i < length) {
            int a = m46134a(charSequence.charAt(i));
            if (a != -1) {
                int i2 = i + 1;
                if (i2 < length) {
                    int a2 = m46134a(charSequence.charAt(i2));
                    if (a2 != -1) {
                        aVar.m46813c((a * 45) + a2, 11);
                        i += 2;
                    } else {
                        throw new WriterException();
                    }
                } else {
                    aVar.m46813c(a, 6);
                    i = i2;
                }
            } else {
                throw new WriterException();
            }
        }
    }

    /* renamed from: a */
    static void m46118a(String str, C7057a aVar, String str2) throws WriterException {
        try {
            for (byte b : str.getBytes(str2)) {
                aVar.m46813c(b, 8);
            }
        } catch (UnsupportedEncodingException e) {
            throw new WriterException(e);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x003c A[LOOP:0: B:6:0x000f->B:19:0x003c, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x004b A[SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    static void m46119a(java.lang.String r6, com.google.zxing.common.C7057a r7) throws com.google.zxing.WriterException {
        /*
            java.lang.String r0 = "Shift_JIS"
            byte[] r6 = r6.getBytes(r0)     // Catch: java.io.UnsupportedEncodingException -> L5c
            int r0 = r6.length
            int r0 = r0 % 2
            if (r0 != 0) goto L54
            int r0 = r6.length
            int r0 = r0 + (-1)
            r1 = 0
        Lf:
            if (r1 >= r0) goto L53
            r2 = r6[r1]
            r2 = r2 & 255(0xff, float:3.57E-43)
            int r3 = r1 + 1
            r3 = r6[r3]
            r3 = r3 & 255(0xff, float:3.57E-43)
            int r2 = r2 << 8
            r2 = r2 | r3
            r3 = 33088(0x8140, float:4.6366E-41)
            r4 = -1
            if (r2 < r3) goto L2b
            r5 = 40956(0x9ffc, float:5.7392E-41)
            if (r2 > r5) goto L2b
        L29:
            int r2 = r2 - r3
            goto L3a
        L2b:
            r3 = 57408(0xe040, float:8.0446E-41)
            if (r2 < r3) goto L39
            r3 = 60351(0xebbf, float:8.457E-41)
            if (r2 > r3) goto L39
            r3 = 49472(0xc140, float:6.9325E-41)
            goto L29
        L39:
            r2 = -1
        L3a:
            if (r2 == r4) goto L4b
            int r3 = r2 >> 8
            int r3 = r3 * 192
            r2 = r2 & 255(0xff, float:3.57E-43)
            int r3 = r3 + r2
            r2 = 13
            r7.m46813c(r3, r2)
            int r1 = r1 + 2
            goto Lf
        L4b:
            com.google.zxing.WriterException r6 = new com.google.zxing.WriterException
            java.lang.String r7 = "Invalid byte sequence"
            r6.<init>(r7)
            throw r6
        L53:
            return
        L54:
            com.google.zxing.WriterException r6 = new com.google.zxing.WriterException
            java.lang.String r7 = "Kanji byte size not even"
            r6.<init>(r7)
            throw r6
        L5c:
            r6 = move-exception
            com.google.zxing.WriterException r7 = new com.google.zxing.WriterException
            r7.<init>(r6)
            goto L64
        L63:
            throw r7
        L64:
            goto L63
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.qrcode.p227a.C7201c.m46119a(java.lang.String, com.google.zxing.common.a):void");
    }

    /* renamed from: a */
    private static void m46128a(CharacterSetECI characterSetECI, C7057a aVar) {
        aVar.m46813c(Mode.ECI.getBits(), 4);
        aVar.m46813c(characterSetECI.getValue(), 8);
    }
}
