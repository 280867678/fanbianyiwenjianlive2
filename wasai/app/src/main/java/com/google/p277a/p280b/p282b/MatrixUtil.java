package com.google.p277a.p280b.p282b;

import com.google.p277a.WriterException;
import com.google.p277a.p278a.BitArray;
import com.google.p277a.p280b.p281a.C3034c;
import com.google.p277a.p280b.p281a.ErrorCorrectionLevel;
import com.tencent.qcloud.core.util.IOUtils;
import com.tencent.qcloud.tim.uikit.modules.message.MessageInfo;
import io.agora.rtc.Constants;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.a.b.b.e */
/* loaded from: classes.dex */
public final class MatrixUtil {

    /* renamed from: a */
    private static final int[][] f15061a = {new int[]{1, 1, 1, 1, 1, 1, 1}, new int[]{1, 0, 0, 0, 0, 0, 1}, new int[]{1, 0, 1, 1, 1, 0, 1}, new int[]{1, 0, 1, 1, 1, 0, 1}, new int[]{1, 0, 1, 1, 1, 0, 1}, new int[]{1, 0, 0, 0, 0, 0, 1}, new int[]{1, 1, 1, 1, 1, 1, 1}};

    /* renamed from: b */
    private static final int[][] f15062b = {new int[]{1, 1, 1, 1, 1}, new int[]{1, 0, 0, 0, 1}, new int[]{1, 0, 1, 0, 1}, new int[]{1, 0, 0, 0, 1}, new int[]{1, 1, 1, 1, 1}};

    /* renamed from: c */
    private static final int[][] f15063c = {new int[]{-1, -1, -1, -1, -1, -1, -1}, new int[]{6, 18, -1, -1, -1, -1, -1}, new int[]{6, 22, -1, -1, -1, -1, -1}, new int[]{6, 26, -1, -1, -1, -1, -1}, new int[]{6, 30, -1, -1, -1, -1, -1}, new int[]{6, 34, -1, -1, -1, -1, -1}, new int[]{6, 22, 38, -1, -1, -1, -1}, new int[]{6, 24, 42, -1, -1, -1, -1}, new int[]{6, 26, 46, -1, -1, -1, -1}, new int[]{6, 28, 50, -1, -1, -1, -1}, new int[]{6, 30, 54, -1, -1, -1, -1}, new int[]{6, 32, 58, -1, -1, -1, -1}, new int[]{6, 34, 62, -1, -1, -1, -1}, new int[]{6, 26, 46, 66, -1, -1, -1}, new int[]{6, 26, 48, 70, -1, -1, -1}, new int[]{6, 26, 50, 74, -1, -1, -1}, new int[]{6, 30, 54, 78, -1, -1, -1}, new int[]{6, 30, 56, 82, -1, -1, -1}, new int[]{6, 30, 58, 86, -1, -1, -1}, new int[]{6, 34, 62, 90, -1, -1, -1}, new int[]{6, 28, 50, 72, 94, -1, -1}, new int[]{6, 26, 50, 74, 98, -1, -1}, new int[]{6, 30, 54, 78, 102, -1, -1}, new int[]{6, 28, 54, 80, 106, -1, -1}, new int[]{6, 32, 58, 84, 110, -1, -1}, new int[]{6, 30, 58, 86, 114, -1, -1}, new int[]{6, 34, 62, 90, 118, -1, -1}, new int[]{6, 26, 50, 74, 98, 122, -1}, new int[]{6, 30, 54, 78, 102, Constants.ERR_WATERMARK_PNG, -1}, new int[]{6, 26, 52, 78, 104, 130, -1}, new int[]{6, 30, 56, 82, 108, 134, -1}, new int[]{6, 34, 60, 86, 112, 138, -1}, new int[]{6, 30, 58, 86, 114, 142, -1}, new int[]{6, 34, 62, 90, 118, 146, -1}, new int[]{6, 30, 54, 78, 102, Constants.ERR_WATERMARK_PNG, 150}, new int[]{6, 24, 50, 76, 102, 128, Constants.ERR_PUBLISH_STREAM_INTERNAL_SERVER_ERROR}, new int[]{6, 28, 54, 80, 106, MessageInfo.MSG_TYPE_CUSTOM_ANCHOR_CALL, 158}, new int[]{6, 32, 58, 84, 110, 136, 162}, new int[]{6, 26, 54, 82, 110, 138, 166}, new int[]{6, 30, 58, 86, 114, 142, 170}};

    /* renamed from: d */
    private static final int[][] f15064d = {new int[]{8, 0}, new int[]{8, 1}, new int[]{8, 2}, new int[]{8, 3}, new int[]{8, 4}, new int[]{8, 5}, new int[]{8, 7}, new int[]{8, 8}, new int[]{7, 8}, new int[]{5, 8}, new int[]{4, 8}, new int[]{3, 8}, new int[]{2, 8}, new int[]{1, 8}, new int[]{0, 8}};

    /* renamed from: b */
    private static boolean m9728b(int i) {
        return i == -1;
    }

    /* renamed from: a */
    static void m9729a(ByteMatrix bVar) {
        bVar.m9774a((byte) -1);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m9734a(BitArray aVar, ErrorCorrectionLevel aVar2, C3034c cVar, int i, ByteMatrix bVar) throws WriterException {
        m9729a(bVar);
        m9730a(cVar, bVar);
        m9732a(aVar2, i, bVar);
        m9726b(cVar, bVar);
        m9735a(aVar, i, bVar);
    }

    /* renamed from: a */
    static void m9730a(C3034c cVar, ByteMatrix bVar) throws WriterException {
        m9720d(bVar);
        m9722c(bVar);
        m9723c(cVar, bVar);
        m9725b(bVar);
    }

    /* renamed from: a */
    static void m9732a(ErrorCorrectionLevel aVar, int i, ByteMatrix bVar) throws WriterException {
        BitArray aVar2 = new BitArray();
        m9733a(aVar, i, aVar2);
        for (int i2 = 0; i2 < aVar2.m9830a(); i2++) {
            boolean a = aVar2.m9829a((aVar2.m9830a() - 1) - i2);
            int[][] iArr = f15064d;
            bVar.m9771a(iArr[i2][0], iArr[i2][1], a);
            if (i2 < 8) {
                bVar.m9771a((bVar.m9770b() - i2) - 1, 8, a);
            } else {
                bVar.m9771a(8, (bVar.m9775a() - 7) + (i2 - 8), a);
            }
        }
    }

    /* renamed from: b */
    static void m9726b(C3034c cVar, ByteMatrix bVar) throws WriterException {
        if (cVar.m9789a() >= 7) {
            BitArray aVar = new BitArray();
            m9731a(cVar, aVar);
            int i = 0;
            int i2 = 17;
            while (i < 6) {
                for (int i3 = 0; i3 < 3; i3++) {
                    boolean a = aVar.m9829a(i2);
                    i2--;
                    bVar.m9771a(i, (bVar.m9775a() - 11) + i3, a);
                    bVar.m9771a((bVar.m9775a() - 11) + i3, i, a);
                }
                i++;
                i2 = i2;
            }
        }
    }

    /* renamed from: a */
    static void m9735a(BitArray aVar, int i, ByteMatrix bVar) throws WriterException {
        boolean z;
        int b = bVar.m9770b() - 1;
        int a = bVar.m9775a() - 1;
        int i2 = 0;
        int i3 = -1;
        while (b > 0) {
            if (b == 6) {
                b--;
            }
            while (a >= 0 && a < bVar.m9775a()) {
                int i4 = i2;
                for (int i5 = 0; i5 < 2; i5++) {
                    int i6 = b - i5;
                    if (m9728b(bVar.m9773a(i6, a))) {
                        if (i4 < aVar.m9830a()) {
                            z = aVar.m9829a(i4);
                            i4++;
                        } else {
                            z = false;
                        }
                        if (i != -1 && MaskUtil.m9746a(i, i6, a)) {
                            z = !z;
                        }
                        bVar.m9771a(i6, a, z);
                    }
                }
                a += i3;
                i2 = i4;
            }
            i3 = -i3;
            a += i3;
            b -= 2;
        }
        if (i2 != aVar.m9830a()) {
            throw new WriterException("Not all bits consumed: " + i2 + IOUtils.DIR_SEPARATOR_UNIX + aVar.m9830a());
        }
    }

    /* renamed from: a */
    static int m9738a(int i) {
        return 32 - Integer.numberOfLeadingZeros(i);
    }

    /* renamed from: a */
    static int m9737a(int i, int i2) {
        if (i2 != 0) {
            int a = m9738a(i2);
            int i3 = i << (a - 1);
            while (m9738a(i3) >= a) {
                i3 ^= i2 << (m9738a(i3) - a);
            }
            return i3;
        }
        throw new IllegalArgumentException("0 polynomial");
    }

    /* renamed from: a */
    static void m9733a(ErrorCorrectionLevel aVar, int i, BitArray aVar2) throws WriterException {
        if (QRCode.m9713b(i)) {
            int a = (aVar.m9792a() << 3) | i;
            aVar2.m9828a(a, 5);
            aVar2.m9828a(m9737a(a, 1335), 10);
            BitArray aVar3 = new BitArray();
            aVar3.m9828a(21522, 15);
            aVar2.m9822b(aVar3);
            if (aVar2.m9830a() != 15) {
                throw new WriterException("should not happen but we got: " + aVar2.m9830a());
            }
            return;
        }
        throw new WriterException("Invalid mask pattern");
    }

    /* renamed from: a */
    static void m9731a(C3034c cVar, BitArray aVar) throws WriterException {
        aVar.m9828a(cVar.m9789a(), 6);
        aVar.m9828a(m9737a(cVar.m9789a(), 7973), 12);
        if (aVar.m9830a() != 18) {
            throw new WriterException("should not happen but we got: " + aVar.m9830a());
        }
    }

    /* renamed from: b */
    private static void m9725b(ByteMatrix bVar) {
        int i = 8;
        while (i < bVar.m9770b() - 8) {
            int i2 = i + 1;
            int i3 = i2 % 2;
            if (m9728b(bVar.m9773a(i, 6))) {
                bVar.m9772a(i, 6, i3);
            }
            if (m9728b(bVar.m9773a(6, i))) {
                bVar.m9772a(6, i, i3);
            }
            i = i2;
        }
    }

    /* renamed from: c */
    private static void m9722c(ByteMatrix bVar) throws WriterException {
        if (bVar.m9773a(8, bVar.m9775a() - 8) != 0) {
            bVar.m9772a(8, bVar.m9775a() - 8, 1);
            return;
        }
        throw new WriterException();
    }

    /* renamed from: a */
    private static void m9736a(int i, int i2, ByteMatrix bVar) throws WriterException {
        for (int i3 = 0; i3 < 8; i3++) {
            int i4 = i + i3;
            if (m9728b(bVar.m9773a(i4, i2))) {
                bVar.m9772a(i4, i2, 0);
            } else {
                throw new WriterException();
            }
        }
    }

    /* renamed from: b */
    private static void m9727b(int i, int i2, ByteMatrix bVar) throws WriterException {
        for (int i3 = 0; i3 < 7; i3++) {
            int i4 = i2 + i3;
            if (m9728b(bVar.m9773a(i, i4))) {
                bVar.m9772a(i, i4, 0);
            } else {
                throw new WriterException();
            }
        }
    }

    /* renamed from: c */
    private static void m9724c(int i, int i2, ByteMatrix bVar) {
        for (int i3 = 0; i3 < 5; i3++) {
            for (int i4 = 0; i4 < 5; i4++) {
                bVar.m9772a(i + i4, i2 + i3, f15062b[i3][i4]);
            }
        }
    }

    /* renamed from: d */
    private static void m9721d(int i, int i2, ByteMatrix bVar) {
        for (int i3 = 0; i3 < 7; i3++) {
            for (int i4 = 0; i4 < 7; i4++) {
                bVar.m9772a(i + i4, i2 + i3, f15061a[i3][i4]);
            }
        }
    }

    /* renamed from: d */
    private static void m9720d(ByteMatrix bVar) throws WriterException {
        int length = f15061a[0].length;
        m9721d(0, 0, bVar);
        m9721d(bVar.m9770b() - length, 0, bVar);
        m9721d(0, bVar.m9770b() - length, bVar);
        m9736a(0, 7, bVar);
        m9736a(bVar.m9770b() - 8, 7, bVar);
        m9736a(0, bVar.m9770b() - 8, bVar);
        m9727b(7, 0, bVar);
        m9727b((bVar.m9775a() - 7) - 1, 0, bVar);
        m9727b(7, bVar.m9775a() - 7, bVar);
    }

    /* renamed from: c */
    private static void m9723c(C3034c cVar, ByteMatrix bVar) {
        if (cVar.m9789a() >= 2) {
            int a = cVar.m9789a() - 1;
            int[][] iArr = f15063c;
            int[] iArr2 = iArr[a];
            int length = iArr[a].length;
            for (int i = 0; i < length; i++) {
                for (int i2 = 0; i2 < length; i2++) {
                    int i3 = iArr2[i];
                    int i4 = iArr2[i2];
                    if (!(i4 == -1 || i3 == -1 || !m9728b(bVar.m9773a(i4, i3)))) {
                        m9724c(i4 - 2, i3 - 2, bVar);
                    }
                }
            }
        }
    }
}
