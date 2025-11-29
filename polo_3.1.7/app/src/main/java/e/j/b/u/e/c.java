package e.j.b.u.e;

import com.flurry.android.Constants;
import com.google.zxing.EncodeHintType;
import com.google.zxing.WriterException;
import com.google.zxing.common.CharacterSetECI;
import com.google.zxing.qrcode.decoder.ErrorCorrectionLevel;
import com.google.zxing.qrcode.decoder.Mode;
import com.tencent.smtt.sdk.TbsListener;
import e.j.b.o.m.d;
import e.j.b.u.c.g;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Map;

/* compiled from: Encoder.java */
/* loaded from: classes.dex */
public final class c {

    /* renamed from: a  reason: collision with root package name */
    public static final int[] f11378a = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 36, -1, -1, -1, 37, 38, -1, -1, -1, -1, 39, 40, -1, 41, 42, 43, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 44, -1, -1, -1, -1, -1, -1, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, -1, -1, -1, -1, -1};

    /* compiled from: Encoder.java */
    /* loaded from: classes.dex */
    public static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f11379a = new int[Mode.values().length];

        static {
            try {
                f11379a[Mode.NUMERIC.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f11379a[Mode.ALPHANUMERIC.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f11379a[Mode.BYTE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f11379a[Mode.KANJI.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public static int a(b bVar) {
        return d.a(bVar) + d.b(bVar) + d.c(bVar) + d.d(bVar);
    }

    public static void b(CharSequence charSequence, e.j.b.o.a aVar) {
        int length = charSequence.length();
        int i2 = 0;
        while (i2 < length) {
            int charAt = charSequence.charAt(i2) - '0';
            int i3 = i2 + 2;
            if (i3 < length) {
                aVar.a((charAt * 100) + ((charSequence.charAt(i2 + 1) - '0') * 10) + (charSequence.charAt(i3) - '0'), 10);
                i2 += 3;
            } else {
                i2++;
                if (i2 < length) {
                    aVar.a((charAt * 10) + (charSequence.charAt(i2) - '0'), 7);
                    i2 = i3;
                } else {
                    aVar.a(charAt, 4);
                }
            }
        }
    }

    public static f a(String str, ErrorCorrectionLevel errorCorrectionLevel, Map<EncodeHintType, ?> map) throws WriterException {
        g gVar;
        CharacterSetECI characterSetECIByName;
        boolean z = true;
        boolean z2 = map != null && map.containsKey(EncodeHintType.CHARACTER_SET);
        String obj = z2 ? map.get(EncodeHintType.CHARACTER_SET).toString() : "ISO-8859-1";
        Mode a2 = a(str, obj);
        e.j.b.o.a aVar = new e.j.b.o.a();
        if (a2 == Mode.BYTE && z2 && (characterSetECIByName = CharacterSetECI.getCharacterSetECIByName(obj)) != null) {
            a(characterSetECIByName, aVar);
        }
        if (map == null || !map.containsKey(EncodeHintType.GS1_FORMAT)) {
            z = false;
        }
        if (z && Boolean.valueOf(map.get(EncodeHintType.GS1_FORMAT).toString()).booleanValue()) {
            a(Mode.FNC1_FIRST_POSITION, aVar);
        }
        a(a2, aVar);
        e.j.b.o.a aVar2 = new e.j.b.o.a();
        a(str, a2, aVar2, obj);
        if (map == null || !map.containsKey(EncodeHintType.QR_VERSION)) {
            gVar = a(errorCorrectionLevel, a2, aVar, aVar2);
        } else {
            gVar = g.c(Integer.parseInt(map.get(EncodeHintType.QR_VERSION).toString()));
            if (!a(a(a2, aVar, aVar2, gVar), gVar, errorCorrectionLevel)) {
                throw new WriterException("Data too big for requested version");
            }
        }
        e.j.b.o.a aVar3 = new e.j.b.o.a();
        aVar3.a(aVar);
        a(a2 == Mode.BYTE ? aVar2.d() : str.length(), gVar, a2, aVar3);
        aVar3.a(aVar2);
        g.b a3 = gVar.a(errorCorrectionLevel);
        int d2 = gVar.d() - a3.d();
        a(d2, aVar3);
        e.j.b.o.a a4 = a(aVar3, gVar.d(), d2, a3.c());
        f fVar = new f();
        fVar.a(errorCorrectionLevel);
        fVar.a(a2);
        fVar.a(gVar);
        int c2 = gVar.c();
        b bVar = new b(c2, c2);
        int a5 = a(a4, errorCorrectionLevel, gVar, bVar);
        fVar.a(a5);
        e.a(a4, errorCorrectionLevel, gVar, a5, bVar);
        fVar.a(bVar);
        return fVar;
    }

    public static g a(ErrorCorrectionLevel errorCorrectionLevel, Mode mode, e.j.b.o.a aVar, e.j.b.o.a aVar2) throws WriterException {
        return a(a(mode, aVar, aVar2, a(a(mode, aVar, aVar2, g.c(1)), errorCorrectionLevel)), errorCorrectionLevel);
    }

    public static int a(Mode mode, e.j.b.o.a aVar, e.j.b.o.a aVar2, g gVar) {
        return aVar.c() + mode.getCharacterCountBits(gVar) + aVar2.c();
    }

    public static int a(int i2) {
        int[] iArr = f11378a;
        if (i2 < iArr.length) {
            return iArr[i2];
        }
        return -1;
    }

    public static Mode a(String str, String str2) {
        if ("Shift_JIS".equals(str2) && a(str)) {
            return Mode.KANJI;
        }
        boolean z = false;
        boolean z2 = false;
        for (int i2 = 0; i2 < str.length(); i2++) {
            char charAt = str.charAt(i2);
            if (charAt >= '0' && charAt <= '9') {
                z2 = true;
            } else if (a(charAt) == -1) {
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

    public static boolean a(String str) {
        try {
            byte[] bytes = str.getBytes("Shift_JIS");
            int length = bytes.length;
            if (length % 2 != 0) {
                return false;
            }
            for (int i2 = 0; i2 < length; i2 += 2) {
                int i3 = bytes[i2] & Constants.UNKNOWN;
                if ((i3 < 129 || i3 > 159) && (i3 < 224 || i3 > 235)) {
                    return false;
                }
            }
            return true;
        } catch (UnsupportedEncodingException unused) {
            return false;
        }
    }

    public static int a(e.j.b.o.a aVar, ErrorCorrectionLevel errorCorrectionLevel, g gVar, b bVar) throws WriterException {
        int i2 = Integer.MAX_VALUE;
        int i3 = -1;
        for (int i4 = 0; i4 < 8; i4++) {
            e.a(aVar, errorCorrectionLevel, gVar, i4, bVar);
            int a2 = a(bVar);
            if (a2 < i2) {
                i3 = i4;
                i2 = a2;
            }
        }
        return i3;
    }

    public static g a(int i2, ErrorCorrectionLevel errorCorrectionLevel) throws WriterException {
        for (int i3 = 1; i3 <= 40; i3++) {
            g c2 = g.c(i3);
            if (a(i2, c2, errorCorrectionLevel)) {
                return c2;
            }
        }
        throw new WriterException("Data too big");
    }

    public static boolean a(int i2, g gVar, ErrorCorrectionLevel errorCorrectionLevel) {
        return gVar.d() - gVar.a(errorCorrectionLevel).d() >= (i2 + 7) / 8;
    }

    public static void a(int i2, e.j.b.o.a aVar) throws WriterException {
        int i3 = i2 << 3;
        if (aVar.c() <= i3) {
            for (int i4 = 0; i4 < 4 && aVar.c() < i3; i4++) {
                aVar.a(false);
            }
            int c2 = aVar.c() & 7;
            if (c2 > 0) {
                while (c2 < 8) {
                    aVar.a(false);
                    c2++;
                }
            }
            int d2 = i2 - aVar.d();
            for (int i5 = 0; i5 < d2; i5++) {
                aVar.a((i5 & 1) == 0 ? TbsListener.ErrorCode.TPATCH_INSTALL_SUCCESS : 17, 8);
            }
            if (aVar.c() != i3) {
                throw new WriterException("Bits size does not equal capacity");
            }
            return;
        }
        throw new WriterException("data bits cannot fit in the QR Code" + aVar.c() + " > " + i3);
    }

    public static void a(int i2, int i3, int i4, int i5, int[] iArr, int[] iArr2) throws WriterException {
        if (i5 < i4) {
            int i6 = i2 % i4;
            int i7 = i4 - i6;
            int i8 = i2 / i4;
            int i9 = i8 + 1;
            int i10 = i3 / i4;
            int i11 = i10 + 1;
            int i12 = i8 - i10;
            int i13 = i9 - i11;
            if (i12 != i13) {
                throw new WriterException("EC bytes mismatch");
            } else if (i4 != i7 + i6) {
                throw new WriterException("RS blocks mismatch");
            } else if (i2 != ((i10 + i12) * i7) + ((i11 + i13) * i6)) {
                throw new WriterException("Total bytes mismatch");
            } else if (i5 < i7) {
                iArr[0] = i10;
                iArr2[0] = i12;
            } else {
                iArr[0] = i11;
                iArr2[0] = i13;
            }
        } else {
            throw new WriterException("Block ID too large");
        }
    }

    public static e.j.b.o.a a(e.j.b.o.a aVar, int i2, int i3, int i4) throws WriterException {
        if (aVar.d() == i3) {
            ArrayList<e.j.b.u.e.a> arrayList = new ArrayList(i4);
            int i5 = 0;
            int i6 = 0;
            int i7 = 0;
            for (int i8 = 0; i8 < i4; i8++) {
                int[] iArr = new int[1];
                int[] iArr2 = new int[1];
                a(i2, i3, i4, i8, iArr, iArr2);
                int i9 = iArr[0];
                byte[] bArr = new byte[i9];
                aVar.a(i5 << 3, bArr, 0, i9);
                byte[] a2 = a(bArr, iArr2[0]);
                arrayList.add(new e.j.b.u.e.a(bArr, a2));
                i6 = Math.max(i6, i9);
                i7 = Math.max(i7, a2.length);
                i5 += iArr[0];
            }
            if (i3 == i5) {
                e.j.b.o.a aVar2 = new e.j.b.o.a();
                for (int i10 = 0; i10 < i6; i10++) {
                    for (e.j.b.u.e.a aVar3 : arrayList) {
                        byte[] a3 = aVar3.a();
                        if (i10 < a3.length) {
                            aVar2.a(a3[i10], 8);
                        }
                    }
                }
                for (int i11 = 0; i11 < i7; i11++) {
                    for (e.j.b.u.e.a aVar4 : arrayList) {
                        byte[] b2 = aVar4.b();
                        if (i11 < b2.length) {
                            aVar2.a(b2[i11], 8);
                        }
                    }
                }
                if (i2 == aVar2.d()) {
                    return aVar2;
                }
                throw new WriterException("Interleaving error: " + i2 + " and " + aVar2.d() + " differ.");
            }
            throw new WriterException("Data bytes does not match offset");
        }
        throw new WriterException("Number of bits and data bytes does not match");
    }

    public static byte[] a(byte[] bArr, int i2) {
        int length = bArr.length;
        int[] iArr = new int[length + i2];
        for (int i3 = 0; i3 < length; i3++) {
            iArr[i3] = bArr[i3] & Constants.UNKNOWN;
        }
        new d(e.j.b.o.m.a.l).a(iArr, i2);
        byte[] bArr2 = new byte[i2];
        for (int i4 = 0; i4 < i2; i4++) {
            bArr2[i4] = (byte) iArr[length + i4];
        }
        return bArr2;
    }

    public static void a(Mode mode, e.j.b.o.a aVar) {
        aVar.a(mode.getBits(), 4);
    }

    public static void a(int i2, g gVar, Mode mode, e.j.b.o.a aVar) throws WriterException {
        int characterCountBits = mode.getCharacterCountBits(gVar);
        int i3 = 1 << characterCountBits;
        if (i2 < i3) {
            aVar.a(i2, characterCountBits);
            return;
        }
        throw new WriterException(i2 + " is bigger than " + (i3 - 1));
    }

    public static void a(String str, Mode mode, e.j.b.o.a aVar, String str2) throws WriterException {
        int i2 = a.f11379a[mode.ordinal()];
        if (i2 == 1) {
            b(str, aVar);
        } else if (i2 == 2) {
            a((CharSequence) str, aVar);
        } else if (i2 == 3) {
            a(str, aVar, str2);
        } else if (i2 == 4) {
            a(str, aVar);
        } else {
            throw new WriterException("Invalid mode: ".concat(String.valueOf(mode)));
        }
    }

    public static void a(CharSequence charSequence, e.j.b.o.a aVar) throws WriterException {
        int length = charSequence.length();
        int i2 = 0;
        while (i2 < length) {
            int a2 = a(charSequence.charAt(i2));
            if (a2 != -1) {
                int i3 = i2 + 1;
                if (i3 < length) {
                    int a3 = a(charSequence.charAt(i3));
                    if (a3 != -1) {
                        aVar.a((a2 * 45) + a3, 11);
                        i2 += 2;
                    } else {
                        throw new WriterException();
                    }
                } else {
                    aVar.a(a2, 6);
                    i2 = i3;
                }
            } else {
                throw new WriterException();
            }
        }
    }

    public static void a(String str, e.j.b.o.a aVar, String str2) throws WriterException {
        try {
            for (byte b2 : str.getBytes(str2)) {
                aVar.a(b2, 8);
            }
        } catch (UnsupportedEncodingException e2) {
            throw new WriterException(e2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0035 A[LOOP:0: B:4:0x0008->B:17:0x0035, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0044 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void a(java.lang.String r6, e.j.b.o.a r7) throws com.google.zxing.WriterException {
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
            r7.a(r3, r2)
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
        throw new UnsupportedOperationException("Method not decompiled: e.j.b.u.e.c.a(java.lang.String, e.j.b.o.a):void");
    }

    public static void a(CharacterSetECI characterSetECI, e.j.b.o.a aVar) {
        aVar.a(Mode.ECI.getBits(), 4);
        aVar.a(characterSetECI.getValue(), 8);
    }
}
