package p067e.p170j.p222b.p244u.p247e;

import com.alibaba.fastjson.asm.Opcodes;
import com.google.zxing.WriterException;
import com.google.zxing.qrcode.decoder.ErrorCorrectionLevel;
import com.tencent.qcloud.core.util.IOUtils;
import com.tencent.smtt.sdk.TbsListener;
import io.agora.rtc.Constants;
import p067e.p170j.p222b.p226o.BitArray;
import p067e.p170j.p222b.p244u.p245c.C4690g;

/* renamed from: e.j.b.u.e.e */
/* loaded from: classes.dex */
public final class MatrixUtil {

    /* renamed from: a */
    public static final int[][] f17024a = {new int[]{1, 1, 1, 1, 1, 1, 1}, new int[]{1, 0, 0, 0, 0, 0, 1}, new int[]{1, 0, 1, 1, 1, 0, 1}, new int[]{1, 0, 1, 1, 1, 0, 1}, new int[]{1, 0, 1, 1, 1, 0, 1}, new int[]{1, 0, 0, 0, 0, 0, 1}, new int[]{1, 1, 1, 1, 1, 1, 1}};

    /* renamed from: b */
    public static final int[][] f17025b = {new int[]{1, 1, 1, 1, 1}, new int[]{1, 0, 0, 0, 1}, new int[]{1, 0, 1, 0, 1}, new int[]{1, 0, 0, 0, 1}, new int[]{1, 1, 1, 1, 1}};

    /* renamed from: c */
    public static final int[][] f17026c = {new int[]{-1, -1, -1, -1, -1, -1, -1}, new int[]{6, 18, -1, -1, -1, -1, -1}, new int[]{6, 22, -1, -1, -1, -1, -1}, new int[]{6, 26, -1, -1, -1, -1, -1}, new int[]{6, 30, -1, -1, -1, -1, -1}, new int[]{6, 34, -1, -1, -1, -1, -1}, new int[]{6, 22, 38, -1, -1, -1, -1}, new int[]{6, 24, 42, -1, -1, -1, -1}, new int[]{6, 26, 46, -1, -1, -1, -1}, new int[]{6, 28, 50, -1, -1, -1, -1}, new int[]{6, 30, 54, -1, -1, -1, -1}, new int[]{6, 32, 58, -1, -1, -1, -1}, new int[]{6, 34, 62, -1, -1, -1, -1}, new int[]{6, 26, 46, 66, -1, -1, -1}, new int[]{6, 26, 48, 70, -1, -1, -1}, new int[]{6, 26, 50, 74, -1, -1, -1}, new int[]{6, 30, 54, 78, -1, -1, -1}, new int[]{6, 30, 56, 82, -1, -1, -1}, new int[]{6, 30, 58, 86, -1, -1, -1}, new int[]{6, 34, 62, 90, -1, -1, -1}, new int[]{6, 28, 50, 72, 94, -1, -1}, new int[]{6, 26, 50, 74, 98, -1, -1}, new int[]{6, 30, 54, 78, 102, -1, -1}, new int[]{6, 28, 54, 80, 106, -1, -1}, new int[]{6, 32, 58, 84, 110, -1, -1}, new int[]{6, 30, 58, 86, 114, -1, -1}, new int[]{6, 34, 62, 90, 118, -1, -1}, new int[]{6, 26, 50, 74, 98, 122, -1}, new int[]{6, 30, 54, 78, 102, 126, -1}, new int[]{6, 26, 52, 78, 104, Constants.ERR_ENCRYPTED_STREAM_NOT_ALLOWED_PUBLISHED, -1}, new int[]{6, 30, 56, 82, 108, 134, -1}, new int[]{6, 34, 60, 86, 112, 138, -1}, new int[]{6, 30, 58, 86, 114, TbsListener.ErrorCode.NEEDDOWNLOAD_3, -1}, new int[]{6, 34, 62, 90, 118, TbsListener.ErrorCode.NEEDDOWNLOAD_7, -1}, new int[]{6, 30, 54, 78, 102, 126, 150}, new int[]{6, 24, 50, 76, 102, 128, 154}, new int[]{6, 28, 54, 80, 106, 132, Opcodes.IFLE}, new int[]{6, 32, 58, 84, 110, 136, 162}, new int[]{6, 26, 54, 82, 110, 138, 166}, new int[]{6, 30, 58, 86, 114, TbsListener.ErrorCode.NEEDDOWNLOAD_3, TbsListener.ErrorCode.NEEDDOWNLOAD_TRUE}};

    /* renamed from: d */
    public static final int[][] f17027d = {new int[]{8, 0}, new int[]{8, 1}, new int[]{8, 2}, new int[]{8, 3}, new int[]{8, 4}, new int[]{8, 5}, new int[]{8, 7}, new int[]{8, 8}, new int[]{7, 8}, new int[]{5, 8}, new int[]{4, 8}, new int[]{3, 8}, new int[]{2, 8}, new int[]{1, 8}, new int[]{0, 8}};

    /* renamed from: a */
    public static void m5155a(ByteMatrix bVar) {
        bVar.m5200a((byte) -1);
    }

    /* renamed from: b */
    public static void m5151b(ByteMatrix bVar) throws WriterException {
        if (bVar.m5199a(8, bVar.m5196b() - 8) != 0) {
            bVar.m5198a(8, bVar.m5196b() - 8, 1);
            return;
        }
        throw new WriterException();
    }

    /* renamed from: b */
    public static boolean m5154b(int i) {
        return i == -1;
    }

    /* renamed from: c */
    public static void m5149c(C4690g gVar, ByteMatrix bVar) throws WriterException {
        if (gVar.m5235e() >= 7) {
            BitArray aVar = new BitArray();
            m5157a(gVar, aVar);
            int i = 0;
            int i2 = 17;
            while (i < 6) {
                for (int i3 = 0; i3 < 3; i3++) {
                    boolean b = aVar.m5833b(i2);
                    i2--;
                    bVar.m5197a(i, (bVar.m5196b() - 11) + i3, b);
                    bVar.m5197a((bVar.m5196b() - 11) + i3, i, b);
                }
                i++;
                i2 = i2;
            }
        }
    }

    /* renamed from: d */
    public static void m5146d(ByteMatrix bVar) {
        int i = 8;
        while (i < bVar.m5195c() - 8) {
            int i2 = i + 1;
            int i3 = i2 % 2;
            if (m5154b(bVar.m5199a(i, 6))) {
                bVar.m5198a(i, 6, i3);
            }
            if (m5154b(bVar.m5199a(6, i))) {
                bVar.m5198a(6, i, i3);
            }
            i = i2;
        }
    }

    /* renamed from: a */
    public static void m5158a(BitArray aVar, ErrorCorrectionLevel errorCorrectionLevel, C4690g gVar, int i, ByteMatrix bVar) throws WriterException {
        m5155a(bVar);
        m5156a(gVar, bVar);
        m5160a(errorCorrectionLevel, i, bVar);
        m5149c(gVar, bVar);
        m5159a(aVar, i, bVar);
    }

    /* renamed from: b */
    public static void m5153b(int i, int i2, ByteMatrix bVar) {
        for (int i3 = 0; i3 < 5; i3++) {
            int[] iArr = f17025b[i3];
            for (int i4 = 0; i4 < 5; i4++) {
                bVar.m5198a(i + i4, i2 + i3, iArr[i4]);
            }
        }
    }

    /* renamed from: b */
    public static void m5152b(C4690g gVar, ByteMatrix bVar) {
        if (gVar.m5235e() >= 2) {
            int[] iArr = f17026c[gVar.m5235e() - 1];
            for (int i : iArr) {
                if (i >= 0) {
                    for (int i2 : iArr) {
                        if (i2 >= 0 && m5154b(bVar.m5199a(i2, i))) {
                            m5153b(i2 - 2, i - 2, bVar);
                        }
                    }
                }
            }
        }
    }

    /* renamed from: a */
    public static void m5156a(C4690g gVar, ByteMatrix bVar) throws WriterException {
        m5148c(bVar);
        m5151b(bVar);
        m5152b(gVar, bVar);
        m5146d(bVar);
    }

    /* renamed from: c */
    public static void m5150c(int i, int i2, ByteMatrix bVar) {
        for (int i3 = 0; i3 < 7; i3++) {
            int[] iArr = f17024a[i3];
            for (int i4 = 0; i4 < 7; i4++) {
                bVar.m5198a(i + i4, i2 + i3, iArr[i4]);
            }
        }
    }

    /* renamed from: d */
    public static void m5147d(int i, int i2, ByteMatrix bVar) throws WriterException {
        for (int i3 = 0; i3 < 7; i3++) {
            int i4 = i2 + i3;
            if (m5154b(bVar.m5199a(i, i4))) {
                bVar.m5198a(i, i4, 0);
            } else {
                throw new WriterException();
            }
        }
    }

    /* renamed from: c */
    public static void m5148c(ByteMatrix bVar) throws WriterException {
        int length = f17024a[0].length;
        m5150c(0, 0, bVar);
        m5150c(bVar.m5195c() - length, 0, bVar);
        m5150c(0, bVar.m5195c() - length, bVar);
        m5162a(0, 7, bVar);
        m5162a(bVar.m5195c() - 8, 7, bVar);
        m5162a(0, bVar.m5195c() - 8, bVar);
        m5147d(7, 0, bVar);
        m5147d((bVar.m5196b() - 7) - 1, 0, bVar);
        m5147d(7, bVar.m5196b() - 7, bVar);
    }

    /* renamed from: a */
    public static void m5160a(ErrorCorrectionLevel errorCorrectionLevel, int i, ByteMatrix bVar) throws WriterException {
        BitArray aVar = new BitArray();
        m5161a(errorCorrectionLevel, i, aVar);
        for (int i2 = 0; i2 < aVar.m5830c(); i2++) {
            boolean b = aVar.m5833b((aVar.m5830c() - 1) - i2);
            int[] iArr = f17027d[i2];
            bVar.m5197a(iArr[0], iArr[1], b);
            if (i2 < 8) {
                bVar.m5197a((bVar.m5195c() - i2) - 1, 8, b);
            } else {
                bVar.m5197a(8, (bVar.m5196b() - 7) + (i2 - 8), b);
            }
        }
    }

    /* renamed from: a */
    public static void m5159a(BitArray aVar, int i, ByteMatrix bVar) throws WriterException {
        boolean z;
        int c = bVar.m5195c() - 1;
        int b = bVar.m5196b() - 1;
        int i2 = 0;
        int i3 = -1;
        while (c > 0) {
            if (c == 6) {
                c--;
            }
            while (b >= 0 && b < bVar.m5196b()) {
                int i4 = i2;
                for (int i5 = 0; i5 < 2; i5++) {
                    int i6 = c - i5;
                    if (m5154b(bVar.m5199a(i6, b))) {
                        if (i4 < aVar.m5830c()) {
                            z = aVar.m5833b(i4);
                            i4++;
                        } else {
                            z = false;
                        }
                        if (i != -1 && MaskUtil.m5172a(i, i6, b)) {
                            z = !z;
                        }
                        bVar.m5197a(i6, b, z);
                    }
                }
                b += i3;
                i2 = i4;
            }
            i3 = -i3;
            b += i3;
            c -= 2;
        }
        if (i2 != aVar.m5830c()) {
            throw new WriterException("Not all bits consumed: " + i2 + IOUtils.DIR_SEPARATOR_UNIX + aVar.m5830c());
        }
    }

    /* renamed from: a */
    public static int m5164a(int i) {
        return 32 - Integer.numberOfLeadingZeros(i);
    }

    /* renamed from: a */
    public static int m5163a(int i, int i2) {
        if (i2 != 0) {
            int a = m5164a(i2);
            int i3 = i << (a - 1);
            while (m5164a(i3) >= a) {
                i3 ^= i2 << (m5164a(i3) - a);
            }
            return i3;
        }
        throw new IllegalArgumentException("0 polynomial");
    }

    /* renamed from: a */
    public static void m5161a(ErrorCorrectionLevel errorCorrectionLevel, int i, BitArray aVar) throws WriterException {
        if (QRCode.m5139b(i)) {
            int bits = (errorCorrectionLevel.getBits() << 3) | i;
            aVar.m5839a(bits, 5);
            aVar.m5839a(m5163a(bits, 1335), 10);
            BitArray aVar2 = new BitArray();
            aVar2.m5839a(21522, 15);
            aVar.m5831b(aVar2);
            if (aVar.m5830c() != 15) {
                throw new WriterException("should not happen but we got: " + aVar.m5830c());
            }
            return;
        }
        throw new WriterException("Invalid mask pattern");
    }

    /* renamed from: a */
    public static void m5157a(C4690g gVar, BitArray aVar) throws WriterException {
        aVar.m5839a(gVar.m5235e(), 6);
        aVar.m5839a(m5163a(gVar.m5235e(), 7973), 12);
        if (aVar.m5830c() != 18) {
            throw new WriterException("should not happen but we got: " + aVar.m5830c());
        }
    }

    /* renamed from: a */
    public static void m5162a(int i, int i2, ByteMatrix bVar) throws WriterException {
        for (int i3 = 0; i3 < 8; i3++) {
            int i4 = i + i3;
            if (m5154b(bVar.m5199a(i4, i2))) {
                bVar.m5198a(i4, i2, 0);
            } else {
                throw new WriterException();
            }
        }
    }
}
