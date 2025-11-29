package e.j.b.u.e;

import com.alibaba.fastjson.asm.Opcodes;
import com.google.zxing.WriterException;
import com.google.zxing.qrcode.decoder.ErrorCorrectionLevel;
import com.tencent.qcloud.core.util.IOUtils;
import com.tencent.smtt.sdk.TbsListener;
import e.j.b.o.a;
import e.j.b.u.c.g;
import io.agora.rtc.Constants;

/* compiled from: MatrixUtil.java */
/* loaded from: classes.dex */
public final class e {

    /* renamed from: a  reason: collision with root package name */
    public static final int[][] f11380a = {new int[]{1, 1, 1, 1, 1, 1, 1}, new int[]{1, 0, 0, 0, 0, 0, 1}, new int[]{1, 0, 1, 1, 1, 0, 1}, new int[]{1, 0, 1, 1, 1, 0, 1}, new int[]{1, 0, 1, 1, 1, 0, 1}, new int[]{1, 0, 0, 0, 0, 0, 1}, new int[]{1, 1, 1, 1, 1, 1, 1}};

    /* renamed from: b  reason: collision with root package name */
    public static final int[][] f11381b = {new int[]{1, 1, 1, 1, 1}, new int[]{1, 0, 0, 0, 1}, new int[]{1, 0, 1, 0, 1}, new int[]{1, 0, 0, 0, 1}, new int[]{1, 1, 1, 1, 1}};

    /* renamed from: c  reason: collision with root package name */
    public static final int[][] f11382c = {new int[]{-1, -1, -1, -1, -1, -1, -1}, new int[]{6, 18, -1, -1, -1, -1, -1}, new int[]{6, 22, -1, -1, -1, -1, -1}, new int[]{6, 26, -1, -1, -1, -1, -1}, new int[]{6, 30, -1, -1, -1, -1, -1}, new int[]{6, 34, -1, -1, -1, -1, -1}, new int[]{6, 22, 38, -1, -1, -1, -1}, new int[]{6, 24, 42, -1, -1, -1, -1}, new int[]{6, 26, 46, -1, -1, -1, -1}, new int[]{6, 28, 50, -1, -1, -1, -1}, new int[]{6, 30, 54, -1, -1, -1, -1}, new int[]{6, 32, 58, -1, -1, -1, -1}, new int[]{6, 34, 62, -1, -1, -1, -1}, new int[]{6, 26, 46, 66, -1, -1, -1}, new int[]{6, 26, 48, 70, -1, -1, -1}, new int[]{6, 26, 50, 74, -1, -1, -1}, new int[]{6, 30, 54, 78, -1, -1, -1}, new int[]{6, 30, 56, 82, -1, -1, -1}, new int[]{6, 30, 58, 86, -1, -1, -1}, new int[]{6, 34, 62, 90, -1, -1, -1}, new int[]{6, 28, 50, 72, 94, -1, -1}, new int[]{6, 26, 50, 74, 98, -1, -1}, new int[]{6, 30, 54, 78, 102, -1, -1}, new int[]{6, 28, 54, 80, 106, -1, -1}, new int[]{6, 32, 58, 84, 110, -1, -1}, new int[]{6, 30, 58, 86, 114, -1, -1}, new int[]{6, 34, 62, 90, 118, -1, -1}, new int[]{6, 26, 50, 74, 98, 122, -1}, new int[]{6, 30, 54, 78, 102, 126, -1}, new int[]{6, 26, 52, 78, 104, Constants.ERR_ENCRYPTED_STREAM_NOT_ALLOWED_PUBLISHED, -1}, new int[]{6, 30, 56, 82, 108, 134, -1}, new int[]{6, 34, 60, 86, 112, 138, -1}, new int[]{6, 30, 58, 86, 114, TbsListener.ErrorCode.NEEDDOWNLOAD_3, -1}, new int[]{6, 34, 62, 90, 118, TbsListener.ErrorCode.NEEDDOWNLOAD_7, -1}, new int[]{6, 30, 54, 78, 102, 126, 150}, new int[]{6, 24, 50, 76, 102, 128, 154}, new int[]{6, 28, 54, 80, 106, 132, Opcodes.IFLE}, new int[]{6, 32, 58, 84, 110, 136, 162}, new int[]{6, 26, 54, 82, 110, 138, 166}, new int[]{6, 30, 58, 86, 114, TbsListener.ErrorCode.NEEDDOWNLOAD_3, TbsListener.ErrorCode.NEEDDOWNLOAD_TRUE}};

    /* renamed from: d  reason: collision with root package name */
    public static final int[][] f11383d = {new int[]{8, 0}, new int[]{8, 1}, new int[]{8, 2}, new int[]{8, 3}, new int[]{8, 4}, new int[]{8, 5}, new int[]{8, 7}, new int[]{8, 8}, new int[]{7, 8}, new int[]{5, 8}, new int[]{4, 8}, new int[]{3, 8}, new int[]{2, 8}, new int[]{1, 8}, new int[]{0, 8}};

    public static void a(b bVar) {
        bVar.a((byte) -1);
    }

    public static void b(b bVar) throws WriterException {
        if (bVar.a(8, bVar.b() - 8) != 0) {
            bVar.a(8, bVar.b() - 8, 1);
            return;
        }
        throw new WriterException();
    }

    public static boolean b(int i2) {
        return i2 == -1;
    }

    public static void c(g gVar, b bVar) throws WriterException {
        if (gVar.e() >= 7) {
            a aVar = new a();
            a(gVar, aVar);
            int i2 = 0;
            int i3 = 17;
            while (i2 < 6) {
                for (int i4 = 0; i4 < 3; i4++) {
                    boolean b2 = aVar.b(i3);
                    i3--;
                    bVar.a(i2, (bVar.b() - 11) + i4, b2);
                    bVar.a((bVar.b() - 11) + i4, i2, b2);
                }
                i2++;
                i3 = i3;
            }
        }
    }

    public static void d(b bVar) {
        int i2 = 8;
        while (i2 < bVar.c() - 8) {
            int i3 = i2 + 1;
            int i4 = i3 % 2;
            if (b(bVar.a(i2, 6))) {
                bVar.a(i2, 6, i4);
            }
            if (b(bVar.a(6, i2))) {
                bVar.a(6, i2, i4);
            }
            i2 = i3;
        }
    }

    public static void a(a aVar, ErrorCorrectionLevel errorCorrectionLevel, g gVar, int i2, b bVar) throws WriterException {
        a(bVar);
        a(gVar, bVar);
        a(errorCorrectionLevel, i2, bVar);
        c(gVar, bVar);
        a(aVar, i2, bVar);
    }

    public static void b(int i2, int i3, b bVar) {
        for (int i4 = 0; i4 < 5; i4++) {
            int[] iArr = f11381b[i4];
            for (int i5 = 0; i5 < 5; i5++) {
                bVar.a(i2 + i5, i3 + i4, iArr[i5]);
            }
        }
    }

    public static void b(g gVar, b bVar) {
        if (gVar.e() >= 2) {
            int[] iArr = f11382c[gVar.e() - 1];
            for (int i2 : iArr) {
                if (i2 >= 0) {
                    for (int i3 : iArr) {
                        if (i3 >= 0 && b(bVar.a(i3, i2))) {
                            b(i3 - 2, i2 - 2, bVar);
                        }
                    }
                }
            }
        }
    }

    public static void a(g gVar, b bVar) throws WriterException {
        c(bVar);
        b(bVar);
        b(gVar, bVar);
        d(bVar);
    }

    public static void c(int i2, int i3, b bVar) {
        for (int i4 = 0; i4 < 7; i4++) {
            int[] iArr = f11380a[i4];
            for (int i5 = 0; i5 < 7; i5++) {
                bVar.a(i2 + i5, i3 + i4, iArr[i5]);
            }
        }
    }

    public static void d(int i2, int i3, b bVar) throws WriterException {
        for (int i4 = 0; i4 < 7; i4++) {
            int i5 = i3 + i4;
            if (b(bVar.a(i2, i5))) {
                bVar.a(i2, i5, 0);
            } else {
                throw new WriterException();
            }
        }
    }

    public static void c(b bVar) throws WriterException {
        int length = f11380a[0].length;
        c(0, 0, bVar);
        c(bVar.c() - length, 0, bVar);
        c(0, bVar.c() - length, bVar);
        a(0, 7, bVar);
        a(bVar.c() - 8, 7, bVar);
        a(0, bVar.c() - 8, bVar);
        d(7, 0, bVar);
        d((bVar.b() - 7) - 1, 0, bVar);
        d(7, bVar.b() - 7, bVar);
    }

    public static void a(ErrorCorrectionLevel errorCorrectionLevel, int i2, b bVar) throws WriterException {
        a aVar = new a();
        a(errorCorrectionLevel, i2, aVar);
        for (int i3 = 0; i3 < aVar.c(); i3++) {
            boolean b2 = aVar.b((aVar.c() - 1) - i3);
            int[] iArr = f11383d[i3];
            bVar.a(iArr[0], iArr[1], b2);
            if (i3 < 8) {
                bVar.a((bVar.c() - i3) - 1, 8, b2);
            } else {
                bVar.a(8, (bVar.b() - 7) + (i3 - 8), b2);
            }
        }
    }

    public static void a(a aVar, int i2, b bVar) throws WriterException {
        boolean z;
        int c2 = bVar.c() - 1;
        int b2 = bVar.b() - 1;
        int i3 = 0;
        int i4 = -1;
        while (c2 > 0) {
            if (c2 == 6) {
                c2--;
            }
            while (b2 >= 0 && b2 < bVar.b()) {
                int i5 = i3;
                for (int i6 = 0; i6 < 2; i6++) {
                    int i7 = c2 - i6;
                    if (b(bVar.a(i7, b2))) {
                        if (i5 < aVar.c()) {
                            z = aVar.b(i5);
                            i5++;
                        } else {
                            z = false;
                        }
                        if (i2 != -1 && d.a(i2, i7, b2)) {
                            z = !z;
                        }
                        bVar.a(i7, b2, z);
                    }
                }
                b2 += i4;
                i3 = i5;
            }
            i4 = -i4;
            b2 += i4;
            c2 -= 2;
        }
        if (i3 != aVar.c()) {
            throw new WriterException("Not all bits consumed: " + i3 + IOUtils.DIR_SEPARATOR_UNIX + aVar.c());
        }
    }

    public static int a(int i2) {
        return 32 - Integer.numberOfLeadingZeros(i2);
    }

    public static int a(int i2, int i3) {
        if (i3 != 0) {
            int a2 = a(i3);
            int i4 = i2 << (a2 - 1);
            while (a(i4) >= a2) {
                i4 ^= i3 << (a(i4) - a2);
            }
            return i4;
        }
        throw new IllegalArgumentException("0 polynomial");
    }

    public static void a(ErrorCorrectionLevel errorCorrectionLevel, int i2, a aVar) throws WriterException {
        if (f.b(i2)) {
            int bits = (errorCorrectionLevel.getBits() << 3) | i2;
            aVar.a(bits, 5);
            aVar.a(a(bits, 1335), 10);
            a aVar2 = new a();
            aVar2.a(21522, 15);
            aVar.b(aVar2);
            if (aVar.c() != 15) {
                throw new WriterException("should not happen but we got: " + aVar.c());
            }
            return;
        }
        throw new WriterException("Invalid mask pattern");
    }

    public static void a(g gVar, a aVar) throws WriterException {
        aVar.a(gVar.e(), 6);
        aVar.a(a(gVar.e(), 7973), 12);
        if (aVar.c() != 18) {
            throw new WriterException("should not happen but we got: " + aVar.c());
        }
    }

    public static void a(int i2, int i3, b bVar) throws WriterException {
        for (int i4 = 0; i4 < 8; i4++) {
            int i5 = i2 + i4;
            if (b(bVar.a(i5, i3))) {
                bVar.a(i5, i3, 0);
            } else {
                throw new WriterException();
            }
        }
    }
}
