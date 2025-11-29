package com.squareup.okhttp.internal.spdy;

import com.tencent.smtt.sdk.TbsListener;
import com.umeng.commonsdk.proguard.C16075n;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;

/* renamed from: com.squareup.okhttp.internal.spdy.f */
/* loaded from: classes5.dex */
class C11906f {

    /* renamed from: a */
    private static final int[] f40477a = {67108794, 67108795, 67108796, 67108797, 67108798, 67108799, 67108800, 67108801, 67108802, 67108803, 67108804, 67108805, 67108806, 67108807, 67108808, 67108809, 67108810, 67108811, 67108812, 67108813, 67108814, 67108815, 67108816, 67108817, 67108818, 67108819, 67108820, 67108821, 67108822, 67108823, 67108824, 67108825, 6, 8188, 496, 16380, 32764, 30, 100, 8189, 1018, 497, 1019, 1020, 101, 102, 31, 7, 0, 1, 2, 8, 32, 33, 34, 35, 36, 37, 38, TbsListener.ErrorCode.TPATCH_INSTALL_SUCCESS, 131068, 39, 32765, 1021, 32766, 103, TbsListener.ErrorCode.DECOUPLE_TPATCH_INSTALL_SUCCESS, TbsListener.ErrorCode.TPATCH_FAIL, 104, TbsListener.ErrorCode.DECOUPLE_TPATCH_FAIL, 105, 106, 498, 240, 499, 500, 501, 107, 108, TbsListener.ErrorCode.TPATCH_BACKUP_NOT_VALID, TbsListener.ErrorCode.TPATCH_ENABLE_EXCEPTION, 502, 503, 109, 40, 243, 504, 505, 244, TbsListener.ErrorCode.INFO_CODE_FILEREADER_OPENFILEREADER_APKFILE, 507, 2044, 67108826, 2045, 16381, 110, 262142, 9, 111, 10, 41, 11, 112, 42, 43, 12, 245, 246, 44, 45, 46, 13, 47, TbsListener.ErrorCode.INFO_CODE_FILEREADER_OPENFILEREADER_OPENINQB, 48, 49, 14, 113, 114, 115, 116, 117, 247, 131069, 4092, 131070, 4093, 67108827, 67108828, 67108829, 67108830, 67108831, 67108832, 67108833, 67108834, 67108835, 67108836, 67108837, 67108838, 67108839, 67108840, 67108841, 67108842, 67108843, 67108844, 67108845, 67108846, 67108847, 67108848, 67108849, 67108850, 67108851, 67108852, 67108853, 67108854, 67108855, 67108856, 67108857, 67108858, 67108859, 67108860, 67108861, 67108862, 67108863, 33554304, 33554305, 33554306, 33554307, 33554308, 33554309, 33554310, 33554311, 33554312, 33554313, 33554314, 33554315, 33554316, 33554317, 33554318, 33554319, 33554320, 33554321, 33554322, 33554323, 33554324, 33554325, 33554326, 33554327, 33554328, 33554329, 33554330, 33554331, 33554332, 33554333, 33554334, 33554335, 33554336, 33554337, 33554338, 33554339, 33554340, 33554341, 33554342, 33554343, 33554344, 33554345, 33554346, 33554347, 33554348, 33554349, 33554350, 33554351, 33554352, 33554353, 33554354, 33554355, 33554356, 33554357, 33554358, 33554359, 33554360, 33554361, 33554362, 33554363, 33554364, 33554365, 33554366, 33554367, 33554368, 33554369, 33554370, 33554371, 33554372, 33554373, 33554374, 33554375, 33554376, 33554377, 33554378, 33554379, 33554380, 33554381, 33554382, 33554383, 33554384, 33554385, 33554386, 33554387, 33554388, 33554389, 33554390, 33554391, 33554392, 33554393, 33554394, 33554395};

    /* renamed from: b */
    private static final byte[] f40478b = {26, 26, 26, 26, 26, 26, 26, 26, 26, 26, 26, 26, 26, 26, 26, 26, 26, 26, 26, 26, 26, 26, 26, 26, 26, 26, 26, 26, 26, 26, 26, 26, 5, 13, 9, C16075n.f50005l, C16075n.f50006m, 6, 7, 13, 10, 9, 10, 10, 7, 7, 6, 5, 4, 4, 4, 5, 6, 6, 6, 6, 6, 6, 6, 8, 17, 6, C16075n.f50006m, 10, C16075n.f50006m, 7, 8, 8, 7, 8, 7, 7, 9, 8, 9, 9, 9, 7, 7, 8, 8, 9, 9, 7, 6, 8, 9, 9, 8, 9, 9, 11, 26, 11, C16075n.f50005l, 7, 18, 5, 7, 5, 6, 5, 7, 6, 6, 5, 8, 8, 6, 6, 6, 5, 6, 9, 6, 6, 5, 7, 7, 7, 7, 7, 8, 17, 12, 17, 12, 26, 26, 26, 26, 26, 26, 26, 26, 26, 26, 26, 26, 26, 26, 26, 26, 26, 26, 26, 26, 26, 26, 26, 26, 26, 26, 26, 26, 26, 26, 26, 26, 26, 26, 26, 26, 26, 25, 25, 25, 25, 25, 25, 25, 25, 25, 25, 25, 25, 25, 25, 25, 25, 25, 25, 25, 25, 25, 25, 25, 25, 25, 25, 25, 25, 25, 25, 25, 25, 25, 25, 25, 25, 25, 25, 25, 25, 25, 25, 25, 25, 25, 25, 25, 25, 25, 25, 25, 25, 25, 25, 25, 25, 25, 25, 25, 25, 25, 25, 25, 25, 25, 25, 25, 25, 25, 25, 25, 25, 25, 25, 25, 25, 25, 25, 25, 25, 25, 25, 25, 25, 25, 25, 25, 25, 25, 25, 25, 25};

    /* renamed from: c */
    private static final C11906f f40479c = new C11906f();

    /* renamed from: d */
    private final C11907a f40480d = new C11907a();

    /* renamed from: a */
    public static C11906f m32292a() {
        return f40479c;
    }

    private C11906f() {
        m32288b();
    }

    /* renamed from: a */
    void m32289a(byte[] bArr, OutputStream outputStream) throws IOException {
        int i = 0;
        long j = 0;
        byte b = 0;
        while (i < bArr.length) {
            int i2 = bArr[i] & 255;
            int i3 = f40477a[i2];
            byte b2 = f40478b[i2];
            j = (j << b2) | i3;
            int i4 = b + b2;
            while (i4 >= 8) {
                i4 = (i4 == 1 ? 1 : 0) - 8;
                outputStream.write((int) (j >> i4));
            }
            i++;
            b = i4;
        }
        if (b > 0) {
            outputStream.write((int) ((255 >>> b) | (j << (8 - b))));
        }
    }

    /* renamed from: a */
    int m32290a(byte[] bArr) {
        long j = 0;
        for (byte b : bArr) {
            j += f40478b[b & 255];
        }
        return (int) ((j + 7) >> 3);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public byte[] m32287b(byte[] bArr) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        C11907a aVar = this.f40480d;
        int i = 0;
        int i2 = 0;
        for (byte b : bArr) {
            i = (i << 8) | (b & 255);
            i2 += 8;
            while (i2 >= 8) {
                aVar = aVar.f40481a[(i >>> (i2 - 8)) & 255];
                if (aVar.f40481a == null) {
                    byteArrayOutputStream.write(aVar.f40482b);
                    i2 -= aVar.f40483c;
                    aVar = this.f40480d;
                } else {
                    i2 -= 8;
                }
            }
        }
        while (i2 > 0) {
            C11907a aVar2 = aVar.f40481a[(i << (8 - i2)) & 255];
            if (aVar2.f40481a != null || aVar2.f40483c > i2) {
                break;
            }
            byteArrayOutputStream.write(aVar2.f40482b);
            i2 -= aVar2.f40483c;
            aVar = this.f40480d;
        }
        return byteArrayOutputStream.toByteArray();
    }

    /* renamed from: b */
    private void m32288b() {
        int i = 0;
        while (true) {
            byte[] bArr = f40478b;
            if (i < bArr.length) {
                m32291a(i, f40477a[i], bArr[i]);
                i++;
            } else {
                return;
            }
        }
    }

    /* renamed from: a */
    private void m32291a(int i, int i2, byte b) {
        C11907a aVar = new C11907a(i, b);
        C11907a aVar2 = this.f40480d;
        while (b > 8) {
            b = (byte) (b - 8);
            int i3 = (i2 >>> b) & 255;
            if (aVar2.f40481a != null) {
                if (aVar2.f40481a[i3] == null) {
                    aVar2.f40481a[i3] = new C11907a();
                }
                aVar2 = aVar2.f40481a[i3];
            } else {
                throw new IllegalStateException("invalid dictionary: prefix not unique");
            }
        }
        int i4 = 8 - b;
        int i5 = (i2 << i4) & 255;
        int i6 = 1 << i4;
        for (int i7 = i5; i7 < i5 + i6; i7++) {
            aVar2.f40481a[i7] = aVar;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.squareup.okhttp.internal.spdy.f$a */
    /* loaded from: classes5.dex */
    public static final class C11907a {

        /* renamed from: a */
        private final C11907a[] f40481a;

        /* renamed from: b */
        private final int f40482b;

        /* renamed from: c */
        private final int f40483c;

        C11907a() {
            this.f40481a = new C11907a[256];
            this.f40482b = 0;
            this.f40483c = 0;
        }

        C11907a(int i, int i2) {
            this.f40481a = null;
            this.f40482b = i;
            int i3 = i2 & 7;
            this.f40483c = i3 == 0 ? 8 : i3;
        }
    }
}
